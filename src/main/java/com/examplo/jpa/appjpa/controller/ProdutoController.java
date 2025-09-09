package com.examplo.jpa.appjpa.controller;



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examplo.jpa.appjpa.dto.ProdutoDTO;
import com.examplo.jpa.appjpa.service.ProdutoService;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProdutoDTO> listar() {
        return service.listarTodos(); // retorna List<ProdutoDTO>
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoDTO> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.buscarPorId(id));
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }


}
