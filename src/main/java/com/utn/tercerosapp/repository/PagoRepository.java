package com.utn.tercerosapp.repository;
import com.utn.tercerosapp.models.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Integer> {
    @Query("SELECT p FROM Pago p JOIN FETCH p.tercero")
    List<Pago> findAllWithTercero();
}
