package com.utn.tercerosapp.repository;
import com.utn.tercerosapp.models.Factura;
import com.utn.tercerosapp.models.FacturaItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FacturaItemRepository extends JpaRepository<FacturaItem, Integer> {
    Optional<FacturaItem> findByFactura(Factura factura);
}
