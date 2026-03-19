package com.example.gestion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestion.entity.Rol;

public interface RolRepository extends JpaRepository<Rol, Integer> {
}