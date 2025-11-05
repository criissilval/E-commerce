package rocket.ecommerce.model;

import jakarta.persistence.*;
import rocket.ecommerce.model.enums.StatusPagamento;
import rocket.ecommerce.model.enums.StatusPedido;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Column(name = "data_criacao", nullable = false)
    private LocalDateTime dataCriacao;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_pedido", nullable = false)
    private StatusPedido statusPedido;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_pagamento", nullable = false)
    private StatusPagamento statusPagamento;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPedido> itens = new ArrayList<>();

    @Column(name = "valor_total")
    private Double valorTotal;

    @Column(name = "valor_desconto")
    private Double valorDesconto;

    // Construtores
    public Pedido() {}

    public Pedido(Long id, Cliente cliente, LocalDateTime dataCriacao, StatusPedido statusPedido, StatusPagamento statusPagamento, List<ItemPedido> itens, Double valorTotal, Double valorDesconto) {
        this.id = id;
        this.cliente = cliente;
        this.dataCriacao = dataCriacao;
        this.statusPedido = statusPedido;
        this.statusPagamento = statusPagamento;
        this.itens = itens != null ? itens : new ArrayList<>();
        this.valorTotal = valorTotal;
        this.valorDesconto = valorDesconto;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public StatusPedido getStatusPedido() {
        return statusPedido;
    }

    public void setStatusPedido(StatusPedido statusPedido) {
        this.statusPedido = statusPedido;
    }

    public StatusPagamento getStatusPagamento() {
        return statusPagamento;
    }

    public void setStatusPagamento(StatusPagamento statusPagamento) {
        this.statusPagamento = statusPagamento;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedido> itens) {
        this.itens = itens;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Double getValorDesconto() {
        return valorDesconto;
    }

    public void setValorDesconto(Double valorDesconto) {
        this.valorDesconto = valorDesconto;
    }

    @PrePersist
    protected void onCreate() {
        dataCriacao = LocalDateTime.now();
        if (statusPedido == null) {
            statusPedido = StatusPedido.ABERTO;
        }
        if (statusPagamento == null) {
            statusPagamento = StatusPagamento.AGUARDANDO_PAGAMENTO;
        }
    }
}