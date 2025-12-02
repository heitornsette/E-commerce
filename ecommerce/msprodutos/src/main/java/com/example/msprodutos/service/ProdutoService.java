package com.example.msprodutos.service;

import com.example.msprodutos.model.Produto;
import com.example.msprodutos.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public List<Produto> findAll() {
        return produtoRepository.findAll();
    }

    public Optional<Produto> findById(Long id) {
        return produtoRepository.findById(id);
    }

    public Produto save(Produto produto) {
        return produtoRepository.save(produto);
    }

    public void deleteById(Long id) {
        produtoRepository.deleteById(id);
    }

    @Transactional
    public Optional<Produto> updateStock(Long id, Integer quantidade) {
        return produtoRepository.findById(id).map(produto -> {
            int estoqueAtual = produto.getQuantidadeEmEstoque() != null ? produto.getQuantidadeEmEstoque() : 0;
            int novoEstoque = estoqueAtual + quantidade;
            if (novoEstoque < 0) {
                throw new IllegalStateException("Estoque insuficiente.");
            }
            produto.setQuantidadeEmEstoque(novoEstoque);
            return produtoRepository.save(produto);
        });
    }
}
