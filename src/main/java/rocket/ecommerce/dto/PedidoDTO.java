package rocket.ecommerce.dto;

import rocket.ecommerce.model.enums.StatusPagamento;
import rocket.ecommerce.model.enums.StatusPedido;

import java.time.LocalDateTime;
import java.util.List;

public class PedidoDTO {

    private Long id;
    private Long clienteId;
    private String nomeCliente;
    private LocalDateTime dataCriacao;
    private StatusPedido statusPedido;
    private StatusPagamento statusPagamento;
    private List<ItemPedidoDTO> itens;
    private Double valorTotal;
    private Double valorDesconto;

    // Construtores
    public PedidoDTO() {}

    public PedidoDTO(Long id, Long clienteId, String nomeCliente, LocalDateTime dataCriacao, StatusPedido statusPedido, StatusPagamento statusPagamento, List<ItemPedidoDTO> itens, Double valorTotal, Double valorDesconto) {
        this.id = id;
        this.clienteId = clienteId;
        this.nomeCliente = nomeCliente;
        this.dataCriacao = dataCriacao;
        this.statusPedido = statusPedido;
        this.statusPagamento = statusPagamento;
        this.itens = itens;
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

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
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

    public List<ItemPedidoDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedidoDTO> itens) {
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

    public static class ItemPedidoDTO {
        private Long id;
        private Long produtoId;
        private String nomeProduto;
        private Integer quantidade;
        private Double precoVenda;
        private Double subTotal;

        // Construtores
        public ItemPedidoDTO() {}

        public ItemPedidoDTO(Long id, Long produtoId, String nomeProduto, Integer quantidade, Double precoVenda, Double subTotal) {
            this.id = id;
            this.produtoId = produtoId;
            this.nomeProduto = nomeProduto;
            this.quantidade = quantidade;
            this.precoVenda = precoVenda;
            this.subTotal = subTotal;
        }

        // Getters e Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Long getProdutoId() {
            return produtoId;
        }

        public void setProdutoId(Long produtoId) {
            this.produtoId = produtoId;
        }

        public String getNomeProduto() {
            return nomeProduto;
        }

        public void setNomeProduto(String nomeProduto) {
            this.nomeProduto = nomeProduto;
        }

        public Integer getQuantidade() {
            return quantidade;
        }

        public void setQuantidade(Integer quantidade) {
            this.quantidade = quantidade;
        }

        public Double getPrecoVenda() {
            return precoVenda;
        }

        public void setPrecoVenda(Double precoVenda) {
            this.precoVenda = precoVenda;
        }

        public Double getSubTotal() {
            return subTotal;
        }

        public void setSubTotal(Double subTotal) {
            this.subTotal = subTotal;
        }
    }
}