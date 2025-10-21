package com.health.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Entity
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProduct;

    @NotBlank(message = "El nombre del producto es obligatorio")
    private String name;

    @PositiveOrZero(message = "El precio no puede ser negativo")
    private Double price;

    @PositiveOrZero(message = "El stock no puede ser negativo")
    private Integer stock;

    // Relaciones con otras entidades
    @ManyToOne
    @JoinColumn(name = "idCategory")
    private Category category;

    @ManyToOne
    @JoinColumn(name = "idFamily")
    private Family family;

    @ManyToOne
    @JoinColumn(name = "idLaboratory")
    private Laboratory laboratory;
}


