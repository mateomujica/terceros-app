package com.utn.tercerosapp.IServices;
import com.utn.tercerosapp.models.Factura;
import com.utn.tercerosapp.models.FacturaItem;
import java.util.List;
import java.util.Optional;

public interface IFacturaService {
    List<Factura> obtenerTodas();
    Optional<Factura> buscarPorId(Integer id);
    void guardarFacturaConItem(Factura factura, FacturaItem item);
    void eliminar(Integer id);
}
