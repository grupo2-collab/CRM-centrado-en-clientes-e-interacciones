package com.example.demo.service.impl;

import com.example.demo.adapter.CanalMapper;
import com.example.demo.model.Canal;
import com.example.demo.repository.CanalRepository;
import com.example.demo.service.CanalService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CanalServiceImpl implements CanalService {
    private final CanalRepository canalRepository;
    private final CanalMapper canalMapper;

    public CanalServiceImpl(CanalRepository canalRepository, CanalMapper canalMapper) {
        this.canalRepository = canalRepository;
        this.canalMapper = canalMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Canal> listarTodos() {
        return canalRepository.findAll().stream().map(canalMapper::toModel).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Canal> listarActivos() {
        return canalRepository.findAllByOrderByCanNombreAsc().stream().map(canalMapper::toModel).toList();
    }

    @Override
    public Canal guardar(Canal canal) {
        return canalMapper.toModel(canalRepository.save(canalMapper.toEntity(canal)));
    }
}
