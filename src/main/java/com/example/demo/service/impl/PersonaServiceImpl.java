package com.example.demo.service.impl;

import com.example.demo.adapter.PersonaMapper;
import com.example.demo.entity.PersonaEntity;
import com.example.demo.model.EstadoPersona;
import com.example.demo.model.Persona;
import com.example.demo.repository.PersonaRepository;
import com.example.demo.service.PersonaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PersonaServiceImpl implements PersonaService {
    private final PersonaRepository personaRepository;
    private final PersonaMapper personaMapper;

    public PersonaServiceImpl(PersonaRepository personaRepository, PersonaMapper personaMapper) {
        this.personaRepository = personaRepository;
        this.personaMapper = personaMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Persona> listar(String busqueda) {
        List<PersonaEntity> personas = busqueda == null || busqueda.isBlank()
                ? personaRepository.findAll()
                : personaRepository.findByPerDNIContainingIgnoreCaseOrPerNombreContainingIgnoreCaseOrPerApellidoContainingIgnoreCase(
                        busqueda.trim(), busqueda.trim(), busqueda.trim());
        return personas.stream().map(personaMapper::toModel).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Persona> listarClientes(String busqueda) {
        List<PersonaEntity> personas = busqueda == null || busqueda.isBlank()
                ? personaRepository.findByPerEstadoOrderByPerApellidoAscPerNombreAsc(EstadoPersona.CLIENTE.name())
                : personaRepository.buscarClientes(busqueda.trim());
        return personas.stream().map(personaMapper::toModel).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Persona obtener(Long id) {
        return personaMapper.toModel(buscarPersona(id));
    }

    @Override
    public Persona guardar(Persona persona) {
        validarDni(persona.getDni());
        PersonaEntity entity = persona.getId() == null
                ? new PersonaEntity()
                : buscarPersona(persona.getId());
        persona.setEstado(persona.getEstado() == null ? EstadoPersona.INTERESADO : persona.getEstado());
        personaMapper.updateEntity(entity, persona);
        return personaMapper.toModel(personaRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public Persona prepararCompra(Long id) {
        return obtener(id);
    }

    @Override
    public Persona cerrarCompra(Long id, Persona datosCompra) {
        validarDni(datosCompra.getDni());
        if (esVacio(datosCompra.getCelular()) || esVacio(datosCompra.getCorreo()) || esVacio(datosCompra.getDireccionEnvio())) {
            throw new IllegalArgumentException("DNI, celular, correo y direccion de envio son obligatorios.");
        }

        PersonaEntity entity = buscarPersona(id);
        entity.setDni(datosCompra.getDni());
        entity.setCelular(datosCompra.getCelular());
        entity.setCorreo(datosCompra.getCorreo());
        entity.setDireccionEnvio(datosCompra.getDireccionEnvio());
        entity.setPerEstado(EstadoPersona.CLIENTE.name());
        return personaMapper.toModel(personaRepository.save(entity));
    }

    @Override
    public void descartar(Long id) {
        PersonaEntity entity = buscarPersona(id);
        entity.setPerEstado(EstadoPersona.DESCARTADO.name());
        personaRepository.save(entity);
    }

    @Override
    public void rescatar(Long id) {
        PersonaEntity entity = buscarPersona(id);
        boolean teniaDireccion = entity.getPerDireccion() != null && !entity.getPerDireccion().isBlank();
        entity.setPerEstado(teniaDireccion ? EstadoPersona.CLIENTE.name() : EstadoPersona.INTERESADO.name());
        personaRepository.save(entity);
    }

    @Override
    public Persona actualizarDatosCliente(Long id, String perDireccion, String perTelefono, String perEmail) {
        if (esVacio(perDireccion) || esVacio(perTelefono) || esVacio(perEmail)) {
            throw new IllegalArgumentException("Direccion, telefono y correo son obligatorios.");
        }
        PersonaEntity entity = buscarPersona(id);
        if (!EstadoPersona.CLIENTE.name().equals(entity.getPerEstado())) {
            throw new IllegalArgumentException("Solo se pueden editar personas con estado CLIENTE desde esta vista.");
        }
        entity.setPerDireccion(perDireccion.trim());
        entity.setPerTelefono(perTelefono.trim());
        entity.setPerEmail(perEmail.trim());
        return personaMapper.toModel(personaRepository.save(entity));
    }

    @Override
    public Persona actualizarIdentidadInteraccion(Long id, String perNombre, String perApellido, String perDNI) {
        validarTexto(perNombre, "El nombre es obligatorio.");
        validarTexto(perApellido, "El apellido es obligatorio.");
        validarDni(perDNI);
        PersonaEntity entity = buscarPersona(id);
        String nombreLimpio = perNombre.trim();
        String apellidoLimpio = perApellido.trim();
        if (personaRepository.existsByPerNombreAndPerApellidoAndIdPersonaNot(nombreLimpio, apellidoLimpio, id)) {
            throw new IllegalArgumentException("Esta persona ya se encuentra registrada en el sistema");
        }
        entity.setPerNombre(nombreLimpio);
        entity.setPerApellido(apellidoLimpio);
        entity.setPerDNI(perDNI);
        return personaMapper.toModel(personaRepository.save(entity));
    }

    private PersonaEntity buscarPersona(Long id) {
        return personaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Persona no encontrada."));
    }

    private void validarDni(String dni) {
        if (dni == null || !dni.matches("\\d{8}")) {
            throw new IllegalArgumentException("El DNI debe ser numerico y tener exactamente 8 digitos.");
        }
    }

    private void validarTexto(String valor, String mensaje) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(mensaje);
        }
    }

    private boolean esVacio(String valor) {
        return valor == null || valor.isBlank();
    }
}
