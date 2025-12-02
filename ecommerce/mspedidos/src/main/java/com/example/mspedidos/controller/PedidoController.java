package com.example.mspedidos.controller;

import com.example.mspedidos.model.ItemPedido;
import com.example.mspedidos.model.Pedido;
import com.example.mspedidos.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    record PedidoRequest(Long clienteId, List<ItemPedido> itens) {}

    @PostMapping
    public ResponseEntity<Pedido> criarPedido(@RequestBody PedidoRequest request) {
        Pedido pedido = pedidoService.criarPedido(request.clienteId(), request.itens());
        return ResponseEntity.ok(pedido);
    }

    @GetMapping("/cliente/{clienteId}")
    public List<Pedido> listarPedidosDoCliente(@PathVariable Long clienteId) {
        return pedidoService.listarPorCliente(clienteId);
    }
}