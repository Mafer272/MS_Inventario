package com.saga.inventario.model;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "inventario")
@Data
@NoArgsConstructor
public class Inventario {
    @Id
    @Column(name = "id_producto")
    private String idProducto;
    @Column(nullable = false)
    private Integer stock;
    public Inventario(String idProducto, Integer stock) {
        this.idProducto = idProducto;
        this.stock = stock;
    }
}