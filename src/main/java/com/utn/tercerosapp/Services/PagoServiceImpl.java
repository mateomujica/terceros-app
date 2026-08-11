package com.utn.tercerosapp.Services;

import com.utn.tercerosapp.IServices.IPagoService;
import com.utn.tercerosapp.models.Pago;
import com.utn.tercerosapp.repository.PagoRepository;
import com.utn.tercerosapp.repository.TerceroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PagoServiceImpl implements IPagoService {

    private final PagoRepository pagoRepo;
    private final TerceroRepository terceroRepo;

    public PagoServiceImpl(PagoRepository pagoRepo, TerceroRepository terceroRepo) {
        this.pagoRepo = pagoRepo;
        this.terceroRepo = terceroRepo;
    }

    public List<Pago> obtenerTodos() {
        List<Pago> lista = pagoRepo.findAll();
        System.out.println("DEBUG: Se encontraron " + lista.size() + " pagos en la base de datos.");
        return lista;
    }

    @Override
    public Optional<Pago> buscarPorId(Integer id) {
        return pagoRepo.findById(id);
    }

    @Override
    @Transactional
    public void guardarPago(Pago pago) {

        if (pago.getTercero() == null || pago.getTercero().getIdTercero() == null) {
            throw new IllegalArgumentException("Error: El pago debe estar asignado a un proveedor");
        }

        if (!terceroRepo.existsById(pago.getTercero().getIdTercero())) {
            throw new IllegalArgumentException("Error: El proveedor seleccionado no existe en el sistema.");
        }

        if (pago.getMontoPago() == null || pago.getMontoPago() <= 0) {
            throw new IllegalArgumentException("Error: El monto del pago debe ser mayor a cero.");
        }

        if (pago.getModoPago() == null || pago.getModoPago().trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Se debe especificar un modo de pago (ej: Efectivo, Transferencia).");
        }

        pagoRepo.save(pago);
    }

    @Override
    public void eliminar(Integer id) {
        pagoRepo.deleteById(id);
    }


}