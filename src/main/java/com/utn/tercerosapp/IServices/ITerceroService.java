package com.utn.tercerosapp.IServices;

import com.utn.tercerosapp.models.Tercero;
import java.util.List;
import java.util.Optional;

public interface ITerceroService {
    List<Tercero> obtenerTodos();
    Optional<Tercero> buscarPorId(Integer id);
    void guardar(Tercero tercero);
    void eliminar(Integer id);
}