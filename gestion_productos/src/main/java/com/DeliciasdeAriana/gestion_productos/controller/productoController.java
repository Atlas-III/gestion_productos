/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.DeliciasdeAriana.gestion_productos.controller;

/**
 *
 * @author gomez
 */
import com.DeliciasdeAriana.gestion_productos.model.producto;
import com.DeliciasdeAriana.gestion_productos.repository.productoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class productoController {
    private final productoRepository repo;
    public productoController(productoRepository repo) {
        this.repo = repo;
    }
    
    @GetMapping
    public List<producto> listar() {
        return repo.findAll();
    }
    @PostMapping
    public producto agregar(@RequestBody producto est) {
        return repo.save(est);
    }
    @GetMapping("/{id}")
    public producto obtener(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
