package com.utn.tercerosapp.IServices;

import com.utn.tercerosapp.models.Pago;
import java.util.List;
import java.util.Optional;

public interface IPagoService {
    List<Pago> obtenerTodos();
    Optional<Pago> buscarPorId(Integer id);
    void guardarPago(Pago pago);
    void eliminar(Integer id);
}