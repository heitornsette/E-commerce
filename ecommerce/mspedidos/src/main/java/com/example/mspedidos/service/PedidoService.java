package com.example.mspedidos.service;

import com.example.mspedidos.dto.ProdutoDTO;
import com.example.mspedidos.model.ItemPedido;
import com.example.mspedidos.model.Pedido;
import com.example.mspedidos.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Value("${api.produtos.url}")
    private String produtosApiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    @Transactional
    public Pedido criarPedido(Long clienteId, List<ItemPedido> itens) {
        Pedido novoPedido = new Pedido();
        novoPedido.setClienteId(clienteId);
        double total = 0.0;

        for (ItemPedido item : itens) {
            String urlProduto = produtosApiUrl + "/" + item.getProdutoId();
            
            try {
                ResponseEntity<ProdutoDTO> response = restTemplate.getForEntity(urlProduto, ProdutoDTO.class);
                ProdutoDTO produto = response.getBody();

                if (produto == null) {
                    throw new RuntimeException("Produto não encontrado: " + item.getProdutoId());
                }

                item.setPrecoUnitario(produto.getPreco());
                total += item.getPrecoUnitario() * item.getQuantidade();
                
            } catch (Exception e) {
                throw new RuntimeException("Erro ao buscar produto " + item.getProdutoId() + ": " + e.getMessage());
            }
        }

        novoPedido.setItens(itens);
        novoPedido.setValorTotal(total);
        
        Pedido pedidoSalvo = pedidoRepository.save(novoPedido);

        atualizarEstoque(itens);

        return pedidoSalvo;
    }

    private void atualizarEstoque(List<ItemPedido> itens) {
        for (ItemPedido item : itens) {
            String urlEstoque = produtosApiUrl + "/" + item.getProdutoId() + "/estoque";
            
            Map<String, Integer> body = new HashMap<>();
            body.put("quantidade", -item.getQuantidade());

            try {
                restTemplate.patchForObject(urlEstoque, body, Void.class);
            } catch (Exception e) {
                System.err.println("ERRO CRÍTICO: Falha ao baixar estoque do produto " + item.getProdutoId());
            }
        }
    }

    public List<Pedido> listarPorCliente(Long clienteId) {
        return pedidoRepository.findByClienteId(clienteId);
    }
}