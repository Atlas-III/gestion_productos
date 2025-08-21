/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.DeliciasdeAriana.gestion_productos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "productos")
public class producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre_Producto;
    private String descripcion;
    
    public producto() {}
    
    public producto(String nombre_Producto, String descripcion){
        this.nombre_Producto = nombre_Producto;
        this.descripcion = descripcion;
    }
    //Getters y Setters
    public Long getId(){return id;}
    public void setId(Long id){this.id = id;}
    public String getNombre(){return nombre_Producto;}
    public void setNombre(String nombre_Producto){this.nombre_Producto = nombre_Producto;}
    public String getDescripcion(){return descripcion;}
    public void setDescripcion(String descripcion){this.descripcion = descripcion;}
}
