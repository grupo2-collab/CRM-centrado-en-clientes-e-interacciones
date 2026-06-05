package com.example.demo.repository;

import com.example.demo.entity.CanalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CanalRepository extends JpaRepository<CanalEntity, Long> {
    List<CanalEntity> findAllByOrderByCanNombreAsc();
}
