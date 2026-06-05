package com.example.demo.repository;

import com.example.demo.entity.PersonaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PersonaRepository extends JpaRepository<PersonaEntity, Long> {
    Optional<PersonaEntity> findByPerDNI(String perDNI);

    boolean existsByPerNombreAndPerApellido(String perNombre, String perApellido);

    boolean existsByPerNombreAndPerApellidoAndIdPersonaNot(String perNombre, String perApellido, Long idPersona);

    long countByPerEstado(String perEstado);

    List<PersonaEntity> findByPerEstadoOrderByPerApellidoAscPerNombreAsc(String perEstado);

    List<PersonaEntity> findByPerDNIContainingIgnoreCaseOrPerNombreContainingIgnoreCaseOrPerApellidoContainingIgnoreCase(
            String perDNI, String perNombre, String perApellido);

    @Query("SELECT p FROM PersonaEntity p WHERE p.perEstado = 'CLIENTE' AND (LOWER(p.perDNI) LIKE LOWER(CONCAT('%', :busqueda, '%')) OR LOWER(p.perNombre) LIKE LOWER(CONCAT('%', :busqueda, '%')) OR LOWER(p.perApellido) LIKE LOWER(CONCAT('%', :busqueda, '%')))")
    List<PersonaEntity> buscarClientes(@Param("busqueda") String busqueda);

    @Query("SELECT p FROM PersonaEntity p WHERE p.perEstado = :estado AND (LOWER(p.perDNI) LIKE LOWER(CONCAT('%', :busqueda, '%')) OR LOWER(p.perNombre) LIKE LOWER(CONCAT('%', :busqueda, '%')) OR LOWER(p.perApellido) LIKE LOWER(CONCAT('%', :busqueda, '%')))")
    List<PersonaEntity> buscarPorEstadoYTexto(@Param("estado") String estado, @Param("busqueda") String busqueda);

    @Query("SELECT p FROM PersonaEntity p WHERE LOWER(p.perDNI) LIKE LOWER(CONCAT('%', :busqueda, '%')) OR LOWER(p.perNombre) LIKE LOWER(CONCAT('%', :busqueda, '%')) OR LOWER(p.perApellido) LIKE LOWER(CONCAT('%', :busqueda, '%'))")
    List<PersonaEntity> buscarPorTexto(@Param("busqueda") String busqueda);
}
