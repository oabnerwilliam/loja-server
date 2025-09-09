package com.examplo.jpa.appjpa.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.examplo.jpa.appjpa.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> { }
