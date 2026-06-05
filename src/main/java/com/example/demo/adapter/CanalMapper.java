package com.example.demo.adapter;

import com.example.demo.entity.CanalEntity;
import com.example.demo.model.Canal;
import org.springframework.stereotype.Component;

@Component
public class CanalMapper {
    public Canal toModel(CanalEntity entity) {
        if (entity == null) {
            return null;
        }
        Canal model = new Canal();
        model.setId(entity.getId());
        model.setNombre(entity.getNombre());
        model.setDescripcion(entity.getDescripcion());
        return model;
    }

    public CanalEntity toEntity(Canal model) {
        CanalEntity entity = new CanalEntity();
        entity.setId(model.getId());
        entity.setNombre(model.getNombre());
        entity.setDescripcion(model.getDescripcion());
        return entity;
    }
}
