package modelos;

import java.time.LocalDate;
import java.util.ArrayList;

public class Pedido {

	private int id;
	private Cliente cliente;
	private LocalDate data;
	private String status;
	private ArrayList<Produto> produtos;

	public Pedido() {
		produtos = new ArrayList<>();
	}

	public Pedido(Cliente cliente, LocalDate data, String status) {
		this.cliente = cliente;
		this.data = data;
		this.status = status;
		this.produtos = new ArrayList<>();
	}

	public Pedido(int id, Cliente cliente, LocalDate data, String status) {
		this.id = id;
		this.cliente = cliente;
		this.data = data;
		this.status = status;
		this.produtos = new ArrayList<>();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public ArrayList<Produto> getProdutos() {
		return produtos;
	}

	public void adicionarProduto(Produto produto) {
		produtos.add(produto);
	}

	public void removerProduto(Produto produto) {
		produtos.remove(produto);
	}

	public void finalizarPedido() {
		status = "Finalizado";
	}

	@Override
	public String toString() {

		return "Pedido: " + id
				+ "\nId Cliente: " + cliente.getId()
				+ "\nData: " + data
				+ "\nStatus: " + status
				+ "\nProdutos: " + produtos.size();

	}

}