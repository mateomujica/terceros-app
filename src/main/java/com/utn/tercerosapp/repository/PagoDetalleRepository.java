package com.utn.tercerosapp.repository;
import com.utn.tercerosapp.models.PagoDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PagoDetalleRepository extends JpaRepository<PagoDetalle, Integer> {}
