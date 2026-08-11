package com.utn.tercerosapp.repository;

import com.utn.tercerosapp.models.Tercero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TerceroRepository extends JpaRepository<Tercero, Integer> {
}
