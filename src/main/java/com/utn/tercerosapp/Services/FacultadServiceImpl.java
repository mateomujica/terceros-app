package com.utn.tercerosapp.Services;

import com.utn.tercerosapp.IServices.IFacultadService;
import com.utn.tercerosapp.models.Facultad;
import com.utn.tercerosapp.repository.FacultadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FacultadServiceImpl implements IFacultadService {

    private final FacultadRepository facultadRepository;

    @Autowired
    public FacultadServiceImpl(FacultadRepository facultadRepository) {
        this.facultadRepository = facultadRepository;
    }

    @Override
    public List<Facultad> obtenerTodos() {
        return facultadRepository.findAll();
    }

    @Override
    public void guardar(Facultad facultad) {
        facultadRepository.save(facultad);
    }

    @Override
    public void eliminar(Integer id) {
        facultadRepository.deleteById(id);
    }
}
