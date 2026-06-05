package com.example.demo.service.impl;

import com.example.demo.adapter.InteraccionMapper;
import com.example.demo.adapter.PersonaMapper;
import com.example.demo.entity.CanalEntity;
import com.example.demo.entity.InteraccionEntity;
import com.example.demo.entity.PersonaEntity;
import com.example.demo.model.DashboardResumen;
import com.example.demo.model.EstadoPersona;
import com.example.demo.model.Interaccion;
import com.example.demo.model.MetricaItem;
import com.example.demo.repository.CanalRepository;
import com.example.demo.repository.InteraccionRepository;
import com.example.demo.repository.PersonaRepository;
import com.example.demo.service.InteraccionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InteraccionServiceImpl implements InteraccionService {
    private final InteraccionRepository interaccionRepository;
    private final PersonaRepository personaRepository;
    private final CanalRepository canalRepository;
    private final InteraccionMapper interaccionMapper;
    private final PersonaMapper personaMapper;

    public InteraccionServiceImpl(InteraccionRepository interaccionRepository,
                                  PersonaRepository personaRepository,
                                  CanalRepository canalRepository,
                                  InteraccionMapper interaccionMapper,
                                  PersonaMapper personaMapper) {
        this.interaccionRepository = interaccionRepository;
        this.personaRepository = personaRepository;
        this.canalRepository = canalRepository;
        this.interaccionMapper = interaccionMapper;
        this.personaMapper = personaMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Interaccion> listarAgrupadasPorPersona(String estado, String busqueda) {
        String estadoFiltro = estado == null || estado.isBlank() ? EstadoPersona.INTERESADO.name() : estado.trim().toUpperCase();
        boolean tieneBusqueda = busqueda != null && !busqueda.isBlank();
        List<PersonaEntity> personas;
        if ("TODOS".equals(estadoFiltro)) {
            personas = tieneBusqueda
                    ? personaRepository.buscarPorTexto(busqueda.trim())
                    : personaRepository.findAll();
        } else {
            personas = tieneBusqueda
                    ? personaRepository.buscarPorEstadoYTexto(estadoFiltro, busqueda.trim())
                    : personaRepository.findByPerEstadoOrderByPerApellidoAscPerNombreAsc(estadoFiltro);
        }
        return personas.stream()
                .map(this::armarFilaPersona)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Interaccion> listarUltimas(int limite) {
        return interaccionRepository.findAllByOrderByIntFechaDescIdInteraccionDesc().stream()
                .limit(limite)
                .map(interaccion -> {
                    PersonaEntity persona = personaRepository.findById(interaccion.getIdPersonaFK()).orElse(null);
                    CanalEntity canal = canalRepository.findById(interaccion.getIdCanalFK()).orElse(null);
                    return interaccionMapper.toModel(interaccion, persona, canal);
                })
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Interaccion> historialPersona(Long personaId) {
        return interaccionRepository.findByIdPersonaFKOrderByIntFechaDescIdInteraccionDesc(personaId)
                .stream()
                .map(interaccion -> {
                    PersonaEntity persona = personaRepository.findById(interaccion.getIdPersonaFK()).orElse(null);
                    CanalEntity canal = canalRepository.findById(interaccion.getIdCanalFK()).orElse(null);
                    return interaccionMapper.toModel(interaccion, persona, canal);
                })
                .toList();
    }

    @Override
    public Interaccion registrarNueva(String perNombre, String perApellido, String perDNI, Long perCanalInicialFK, String perTelefono) {
        validarObligatorio(perNombre, "El nombre es obligatorio.");
        validarObligatorio(perApellido, "El apellido es obligatorio.");
        validarDni(perDNI);
        validarObligatorio(perTelefono, "El telefono es obligatorio.");
        if (personaRepository.existsByPerNombreAndPerApellido(perNombre.trim(), perApellido.trim())) {
            throw new IllegalArgumentException("Esta persona ya se encuentra registrada en el sistema");
        }
        PersonaEntity persona = crearPersona(perNombre, perApellido, perDNI, perCanalInicialFK, perTelefono);
        return registrar(persona, perCanalInicialFK, "Interaccion inicial registrada desde el formulario de interesados.");
    }

    @Override
    public Interaccion agregarHistorial(Long personaId, Long canalId, String descripcion) {
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripcion de la interaccion es obligatoria.");
        }
        PersonaEntity persona = personaRepository.findById(personaId)
                .orElseThrow(() -> new IllegalArgumentException("Persona no encontrada."));
        return registrar(persona, canalId, descripcion);
    }

    @Override
    @Transactional(readOnly = true)
    public DashboardResumen obtenerResumen() {
        LocalDate hoy = LocalDate.now();
        long interaccionesHoy = interaccionRepository.countByIntFecha(hoy);
        String canalMasUtilizado = interaccionesPorCanal().stream()
                .max(Comparator.comparingLong(MetricaItem::getValor))
                .map(MetricaItem::getEtiqueta)
                .orElse("Sin datos");
        return new DashboardResumen(
                personaRepository.countByPerEstado(EstadoPersona.CLIENTE.name()),
                personaRepository.countByPerEstado(EstadoPersona.INTERESADO.name()),
                personaRepository.countByPerEstado(EstadoPersona.DESCARTADO.name()),
                interaccionesHoy,
                canalMasUtilizado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MetricaItem> interaccionesPorCanal() {
        List<Object[]> conteos = interaccionRepository.countInteraccionesPorCanal();
        long total = conteos.stream().mapToLong(row -> (Long) row[1]).sum();
        return conteos.stream()
                .map(row -> new MetricaItem(String.valueOf(row[0]), (Long) row[1], porcentaje((Long) row[1], total)))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MetricaItem> personasPorEstado() {
        long interesados = personaRepository.countByPerEstado(EstadoPersona.INTERESADO.name());
        long clientes = personaRepository.countByPerEstado(EstadoPersona.CLIENTE.name());
        long descartados = personaRepository.countByPerEstado(EstadoPersona.DESCARTADO.name());
        long total = interesados + clientes + descartados;
        return List.of(
                new MetricaItem("Interesados", interesados, porcentaje(interesados, total)),
                new MetricaItem("Clientes", clientes, porcentaje(clientes, total)),
                new MetricaItem("Descartados", descartados, porcentaje(descartados, total)));
    }

    private Interaccion registrar(PersonaEntity persona, Long canalId, String descripcion) {
        CanalEntity canal = canalRepository.findById(canalId)
                .orElseThrow(() -> new IllegalArgumentException("Canal no encontrado."));
        InteraccionEntity entity = new InteraccionEntity();
        entity.setIdPersonaFK(persona.getIdPersona());
        entity.setIdCanalFK(canal.getIdCanal());
        entity.setIntDescripcion(descripcion);
        entity.setIntFecha(LocalDate.now());
        return interaccionMapper.toModel(interaccionRepository.save(entity), persona, canal);
    }

    private Interaccion armarFilaPersona(PersonaEntity persona) {
        Optional<InteraccionEntity> ultimaInteraccion = interaccionRepository
                .findFirstByIdPersonaFKOrderByIntFechaDescIdInteraccionDesc(persona.getIdPersona());
        if (ultimaInteraccion.isEmpty()) {
            Interaccion interaccion = new Interaccion();
            interaccion.setPersona(personaMapper.toModel(persona));
            return interaccion;
        }
        InteraccionEntity interaccion = ultimaInteraccion.get();
        CanalEntity canal = canalRepository.findById(interaccion.getIdCanalFK()).orElse(null);
        return interaccionMapper.toModel(interaccion, persona, canal);
    }

    private PersonaEntity crearPersona(String perNombre, String perApellido, String perDNI, Long canalId, String perTelefono) {
        CanalEntity canal = canalRepository.findById(canalId)
                .orElseThrow(() -> new IllegalArgumentException("Canal no encontrado."));
        PersonaEntity persona = new PersonaEntity();
        persona.setPerDNI(perDNI);
        persona.setPerNombre(perNombre.trim());
        persona.setPerApellido(perApellido.trim());
        persona.setPerTelefono(perTelefono.trim());
        persona.setPerCanalInicialFK(canal.getIdCanal());
        persona.setPerCanalNombre(canal.getCanNombre());
        persona.setPerEstado(EstadoPersona.INTERESADO.name());
        return personaRepository.save(persona);
    }

    private void validarDni(String dni) {
        if (dni == null || !dni.matches("\\d{8}")) {
            throw new IllegalArgumentException("El DNI debe ser numerico y tener exactamente 8 digitos.");
        }
    }

    private void validarObligatorio(String valor, String mensaje) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(mensaje);
        }
    }

    private double porcentaje(long valor, long total) {
        if (total == 0) {
            return 0;
        }
        return Math.round((valor * 10000.0) / total) / 100.0;
    }
}
