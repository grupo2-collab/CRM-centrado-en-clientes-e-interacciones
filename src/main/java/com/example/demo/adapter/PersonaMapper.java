package com.example.demo.adapter;

import com.example.demo.entity.PersonaEntity;
import com.example.demo.model.EstadoPersona;
import com.example.demo.model.Persona;
import org.springframework.stereotype.Component;

@Component
public class PersonaMapper {
    public Persona toModel(PersonaEntity entity) {
        if (entity == null) {
            return null;
        }
        Persona model = new Persona();
        model.setId(entity.getId());
        model.setDni(entity.getDni());
        model.setNombre(entity.getNombre());
        model.setApellido(entity.getApellido());
        model.setCelular(entity.getCelular());
        model.setCorreo(entity.getCorreo());
        model.setDireccionEnvio(entity.getDireccionEnvio());
        model.setCanalNombre(entity.getPerCanalNombre());
        model.setCanalInicialId(entity.getPerCanalInicialFK());
        model.setEstado(EstadoPersona.valueOf(entity.getPerEstado()));
        return model;
    }

    public PersonaEntity toEntity(Persona model) {
        PersonaEntity entity = new PersonaEntity();
        updateEntity(entity, model);
        return entity;
    }

    public void updateEntity(PersonaEntity entity, Persona model) {
        entity.setId(model.getId());
        entity.setDni(model.getDni());
        entity.setNombre(model.getNombre());
        entity.setApellido(model.getApellido());
        entity.setCelular(model.getCelular());
        entity.setCorreo(model.getCorreo());
        entity.setDireccionEnvio(model.getDireccionEnvio());
        entity.setPerCanalNombre(model.getCanalNombre());
        entity.setPerCanalInicialFK(model.getCanalInicialId());
        entity.setPerEstado(model.getEstado().name());
    }
}
