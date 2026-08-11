package com.utn.tercerosapp.Services;

import com.utn.tercerosapp.models.Factura;
import com.utn.tercerosapp.models.FacturaItem;
import com.utn.tercerosapp.repository.FacturaItemRepository;
import com.utn.tercerosapp.repository.FacturaRepository;
import com.utn.tercerosapp.repository.TerceroRepository;
import com.utn.tercerosapp.IServices.IFacturaService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class FacturaServiceImpl implements IFacturaService {

    private final FacturaRepository facturaRepo;
    private final FacturaItemRepository itemRepo;
    private final TerceroRepository terceroRepo;

    public FacturaServiceImpl(FacturaRepository facturaRepo, FacturaItemRepository itemRepo, TerceroRepository terceroRepo) {
        this.facturaRepo = facturaRepo;
        this.itemRepo = itemRepo;
        this.terceroRepo = terceroRepo;
    }

    @Override
    public List<Factura> obtenerTodas() {
        return facturaRepo.findAll();
    }

    @Override
    public Optional<Factura> buscarPorId(Integer id) {
        return facturaRepo.findById(id);
    }

    @Override
    @Transactional
    public void guardarFacturaConItem(Factura factura, FacturaItem item) {

        if (factura.getTercero() == null || factura.getTercero().getIdTercero() == null) {
            throw new IllegalArgumentException("La factura debe estar asignada a un proveedor");
        }

        if (!terceroRepo.existsById(factura.getTercero().getIdTercero())) {
            throw new IllegalArgumentException("El proveedor seleccionado no existe");
        }

        if (item.getMonto() == null || item.getMonto() <= 0) {
            throw new IllegalArgumentException("El monto del ítem debe ser mayor a cero");
        }

        Factura facturaGuardada = facturaRepo.save(factura);
        item.setFactura(facturaGuardada);
        itemRepo.save(item);
    }

    @Override
    public void eliminar(Integer id) {
        facturaRepo.deleteById(id);
    }
}
