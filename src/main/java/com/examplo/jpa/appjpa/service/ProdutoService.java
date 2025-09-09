package com.examplo.jpa.appjpa.service;

import com.examplo.jpa.appjpa.dto.ProdutoDTO;
import com.examplo.jpa.appjpa.model.Produto;
import com.examplo.jpa.appjpa.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    // mapeadores simples
    private ProdutoDTO toDTO(Produto p) {
        return new ProdutoDTO(p.getId(), p.getNome(), p.getCategoria(), p.getPreco());
    }

    private Produto toEntity(ProdutoDTO dto) {
        Produto p = new Produto();
        p.setId(dto.id());
        p.setNome(dto.nome());
        p.setCategoria(dto.categoria());
        p.setPreco(dto.preco());
        return p;
    }

    public Produto salvarProduto(Produto p) {
        return repository.save(p);
    }

    public List<ProdutoDTO> listarTodos() {
        return repository.findAll()
                         .stream()
                         .map(this::toDTO)
                         .toList();
    }

    public ProdutoDTO buscarPorId(Long id) {
        Produto p = repository.findById(id).orElseThrow(() -> new NoSuchElementException("Produto não encontrado: " + id));
        return toDTO(p);
    }

   
}
