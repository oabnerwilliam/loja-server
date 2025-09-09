package com.examplo.jpa.appjpa.controller;



import com.examplo.jpa.appjpa.model.Produto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examplo.jpa.appjpa.dto.ProdutoDTO;
import com.examplo.jpa.appjpa.service.ProdutoService;
import java.util.List;
import java.util.NoSuchElementException;

@CrossOrigin(origins = "http://localhost:5173")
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

    @PostMapping()
    public ResponseEntity<Produto> criar(@RequestBody Produto p) {
        Produto novoProduto = service.salvarProduto(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoProduto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> editar(@RequestBody Produto p) {
        Produto novoProduto = service.salvarProduto(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoProduto);
    }
}
