package com.utn.tercerosapp.IServices;

import com.utn.tercerosapp.models.Facultad;
import java.util.List;

public interface IFacultadService {
    List<Facultad> obtenerTodos();
    void guardar(Facultad facultad);
    void eliminar(Integer id);
}