package com.example.demo.adapter;

import com.example.demo.entity.InteraccionEntity;
import com.example.demo.model.Interaccion;
import org.springframework.stereotype.Component;

@Component
public class InteraccionMapper {
    private final PersonaMapper personaMapper;
    private final CanalMapper canalMapper;

    public InteraccionMapper(PersonaMapper personaMapper, CanalMapper canalMapper) {
        this.personaMapper = personaMapper;
        this.canalMapper = canalMapper;
    }

    public Interaccion toModel(InteraccionEntity entity) {
        if (entity == null) {
            return null;
        }
        Interaccion model = new Interaccion();
        model.setId(entity.getId());
        model.setDescripcion(entity.getIntDescripcion());
        model.setFechaHora(entity.getIntFecha());
        return model;
    }

    public Interaccion toModel(InteraccionEntity entity, com.example.demo.entity.PersonaEntity persona, com.example.demo.entity.CanalEntity canal) {
        if (entity == null) {
            return null;
        }
        Interaccion model = new Interaccion();
        model.setId(entity.getId());
        model.setPersona(personaMapper.toModel(persona));
        model.setCanal(canalMapper.toModel(canal));
        model.setContactoCanal(persona == null ? null : persona.getPerTelefono());
        model.setDescripcion(entity.getIntDescripcion());
        model.setFechaHora(entity.getIntFecha());
        return model;
    }
}
