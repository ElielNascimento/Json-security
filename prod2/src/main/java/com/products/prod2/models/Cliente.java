package com.products.prod2.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cliente;

    @OneToMany(fetch = FetchType.EAGER, cascade =  CascadeType.ALL)
    private List<Produto> produtoList;

}


