
package com.sales.salesstore.controller;

import com.sales.salesstore.model.Pedido;
import com.sales.salesstore.model.Cliente;
import com.sales.salesstore.model.Produto;

import com.sales.salesstore.repository.PedidoRepository;
import com.sales.salesstore.repository.ClienteRepository;
import com.sales.salesstore.repository.ProdutoRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoController(
            PedidoRepository pedidoRepository,
            ClienteRepository clienteRepository,
            ProdutoRepository produtoRepository) {

        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    // POST - Cadastrar pedido
    @PostMapping
    public ResponseEntity<Pedido> cadastrar(
            @RequestBody Pedido pedido) {

        if (pedido.getCliente() == null ||
            pedido.getCliente().getId() == null ||
            pedido.getProduto() == null ||
            pedido.getProduto().getId() == null ||
            pedido.getQuantidade() == null ||
            pedido.getQuantidade() <= 0) {

            return ResponseEntity.badRequest().build();
        }

        Cliente cliente = clienteRepository
                .findById(pedido.getCliente().getId())
                .orElse(null);

        Produto produto = produtoRepository
                .findById(pedido.getProduto().getId())
                .orElse(null);

        if (cliente == null || produto == null) {
            return ResponseEntity.notFound().build();
        }

        pedido.setId(null);
        pedido.setCliente(cliente);
        pedido.setProduto(produto);

        Pedido novoPedido = pedidoRepository.save(pedido);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(novoPedido);
    }

    // GET - Listar todos os pedidos
    @GetMapping
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    // GET - Buscar pedido pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(
            @PathVariable Long id) {

        return pedidoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT - Atualizar pedido
    @PutMapping("/{id}")
    public ResponseEntity<Pedido> atualizar(
            @PathVariable Long id,
            @RequestBody Pedido pedidoAtualizado) {

        Pedido pedido = pedidoRepository
                .findById(id)
                .orElse(null);

        if (pedido == null) {
            return ResponseEntity.notFound().build();
        }

        if (pedidoAtualizado.getCliente() == null ||
            pedidoAtualizado.getCliente().getId() == null ||
            pedidoAtualizado.getProduto() == null ||
            pedidoAtualizado.getProduto().getId() == null ||
            pedidoAtualizado.getQuantidade() == null ||
            pedidoAtualizado.getQuantidade() <= 0) {

            return ResponseEntity.badRequest().build();
        }

        Cliente cliente = clienteRepository
                .findById(pedidoAtualizado.getCliente().getId())
                .orElse(null);

        Produto produto = produtoRepository
                .findById(pedidoAtualizado.getProduto().getId())
                .orElse(null);

        if (cliente == null || produto == null) {
            return ResponseEntity.notFound().build();
        }

        pedido.setCliente(cliente);
        pedido.setProduto(produto);
        pedido.setQuantidade(pedidoAtualizado.getQuantidade());

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        return ResponseEntity.ok(pedidoSalvo);
    }

    // DELETE - Excluir pedido
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id) {

        if (!pedidoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        pedidoRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}

