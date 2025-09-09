package com.examplo.jpa.appjpa.dto;


public record ProdutoDTO(
        Long id,
        String nome,
        String categoria,
        Double preco
) {}
