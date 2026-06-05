package com.example.demo.service;

import com.example.demo.model.Canal;

import java.util.List;

public interface CanalService {
    List<Canal> listarTodos();

    List<Canal> listarActivos();

    Canal guardar(Canal canal);
}
