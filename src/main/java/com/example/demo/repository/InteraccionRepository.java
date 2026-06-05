package com.example.demo.repository;

import com.example.demo.entity.InteraccionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface InteraccionRepository extends JpaRepository<InteraccionEntity, Long> {
    Optional<InteraccionEntity> findFirstByIdPersonaFKOrderByIntFechaDescIdInteraccionDesc(Long personaId);

    List<InteraccionEntity> findByIdPersonaFKOrderByIntFechaDescIdInteraccionDesc(Long personaId);

    List<InteraccionEntity> findAllByOrderByIntFechaDescIdInteraccionDesc();

    long countByIntFecha(LocalDate fecha);

    @Query("select c.canNombre, count(i.idInteraccion) from InteraccionEntity i join CanalEntity c on c.idCanal = i.idCanalFK group by c.canNombre order by c.canNombre")
    List<Object[]> countInteraccionesPorCanal();
}
