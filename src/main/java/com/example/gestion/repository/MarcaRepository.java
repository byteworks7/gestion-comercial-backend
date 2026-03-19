package com.example.gestion.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestion.entity.Marca;

public interface MarcaRepository extends JpaRepository<Marca, Integer> {

    List<Marca> findByEstadoTrue();

}