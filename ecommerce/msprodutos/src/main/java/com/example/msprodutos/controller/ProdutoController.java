package com.example.msprodutos.controller;

import com.example.msprodutos.model.Produto;
import com.example.msprodutos.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;
    
    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @GetMapping
    public List<Produto> getAllProdutos() {
        return produtoService.findAll();
    }
    
    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @GetMapping("/{id}")
    public ResponseEntity<Produto> getProdutoById(@PathVariable Long id) {
        return produtoService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @PostMapping
    public ResponseEntity<Produto> createProduto(@RequestBody Produto produto) {
        Produto savedProduto = produtoService.save(produto);
        return new ResponseEntity<>(savedProduto, HttpStatus.CREATED);
    }
    
    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @PutMapping("/{id}")
    public ResponseEntity<Produto> updateProduto(@PathVariable Long id, @RequestBody Produto produtoDetails) {
        return produtoService.findById(id)
                .map(produto -> {
                    produto.setNome(produtoDetails.getNome());
                    produto.setDescricao(produtoDetails.getDescricao());
                    produto.setPreco(produtoDetails.getPreco());
                    produto.setQuantidadeEmEstoque(produtoDetails.getQuantidadeEmEstoque());
                    Produto updatedProduto = produtoService.save(produto);
                    return ResponseEntity.ok(updatedProduto);
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduto(@PathVariable Long id) {
        if (!produtoService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        produtoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    
    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @PatchMapping("/{id}/estoque")
    public ResponseEntity<Produto> updateEstoque(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        Integer quantidade = body.get("quantidade");
        if (quantidade == null) {
            return ResponseEntity.badRequest().body(null);
        }
        
        try {
            return produtoService.updateStock(id, quantidade)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
        }
    }
}
