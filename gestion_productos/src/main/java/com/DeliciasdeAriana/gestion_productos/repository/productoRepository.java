/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.DeliciasdeAriana.gestion_productos.repository;

/**
 *
 * @author gomez
 */
import com.DeliciasdeAriana.gestion_productos.model.producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface productoRepository extends JpaRepository<producto, Long> {
}

