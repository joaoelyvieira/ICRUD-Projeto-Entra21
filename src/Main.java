import dao.ClienteDao;
import dao.PedidoDao;
import dao.ProdutoDao;
import modelos.Cliente;
import modelos.Pedido;
import modelos.Produto;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

	static Scanner sc = new Scanner(System.in);

	static ProdutoDao produtoDao = new ProdutoDao();
	static ClienteDao clienteDao = new ClienteDao();
	static PedidoDao pedidoDao = new PedidoDao();

	public static void main(String[] args) {

		int opcao;

		do {

			System.out.println("\n========== MENU ==========");
			System.out.println("1 - Produtos");
			System.out.println("2 - Clientes");
			System.out.println("3 - Pedidos");
			System.out.println("0 - Sair");
			System.out.print("Opção: ");

			opcao = lerOpcao();

			switch (opcao) {

				case 1:
					menuProduto();
					break;

				case 2:
					menuCliente();
					break;

				case 3:
					menuPedido();
					break;

				case 0:
					System.out.println("Programa encerrado.");
					break;

				default:
					System.out.println("Opção inválida.");

			}

		} while (opcao != 0);

	}

	// =================================================
	// PRODUTO
	// =================================================

	static void menuProduto() {

		int opcao;

		do {

			System.out.println("\n===== PRODUTOS =====");
			System.out.println("1 - Cadastrar");
			System.out.println("2 - Listar");
			System.out.println("3 - Consultar");
			System.out.println("4 - Atualizar");
			System.out.println("5 - Excluir");
			System.out.println("0 - Voltar");
			System.out.print("Opção: ");

			opcao = lerOpcao();

			switch (opcao) {

				case 1:
					cadastrarProduto();
					break;

				case 2:
					listarProdutos();
					break;

				case 3:
					consultarProduto();
					break;

				case 4:
					atualizarProduto();
					break;

				case 5:
					excluirProduto();
					break;

			}

		} while (opcao != 0);

	}

	static void cadastrarProduto() {

		System.out.print("Descrição: ");
		String descricao = sc.nextLine();

		System.out.print("Preço: ");
		double preco = lerDouble();

		System.out.print("Estoque: ");
		int estoque = lerInt();

		Produto produto = new Produto(descricao, preco, estoque);

		produtoDao.salvar(produto);

		System.out.println("Produto cadastrado.");

	}

	static void listarProdutos() {

		List<Produto> produtos = produtoDao.consultar();

		if (produtos.isEmpty()) {

			System.out.println("Nenhum produto cadastrado.");
			return;

		}

		for (Produto p : produtos) {

			System.out.println(p);

		}

	}

	static void consultarProduto() {

		System.out.print("Id: ");
		int id = lerInt();

		Produto produto = produtoDao.consultar(id);

		if (produto == null) {

			System.out.println("Produto não encontrado.");
			return;

		}

		System.out.println(produto);

	}

	static void atualizarProduto() {

		System.out.print("Id: ");
		int id = lerInt();

		Produto produto = produtoDao.consultar(id);

		if (produto == null) {

			System.out.println("Produto não encontrado.");
			return;

		}

		System.out.print("Descrição: ");
		produto.setDescricao(sc.nextLine());

		System.out.print("Preço: ");
		produto.setPreco(lerDouble());

		System.out.print("Estoque: ");
		produto.setEstoque(lerInt());

		produtoDao.alterar(produto);

		System.out.println("Produto atualizado.");

	}

	static void excluirProduto() {

		System.out.print("Id: ");
		int id = lerInt();

		Produto produto = produtoDao.consultar(id);

		if (produto == null) {

			System.out.println("Produto não encontrado.");
			return;

		}

		produtoDao.deletar(id);

		System.out.println("Produto excluído.");

	}
	// =================================================
	// CLIENTE
	// =================================================

	static void menuCliente() {

		int opcao;

		do {

			System.out.println("\n===== CLIENTES =====");
			System.out.println("1 - Cadastrar");
			System.out.println("2 - Listar");
			System.out.println("3 - Consultar");
			System.out.println("4 - Atualizar");
			System.out.println("5 - Excluir");
			System.out.println("0 - Voltar");
			System.out.print("Opção: ");

			opcao = lerOpcao();

			switch (opcao) {

				case 1:
					cadastrarCliente();
					break;

				case 2:
					listarClientes();
					break;

				case 3:
					consultarCliente();
					break;

				case 4:
					atualizarCliente();
					break;

				case 5:
					excluirCliente();
					break;

			}

		} while (opcao != 0);

	}

	static void cadastrarCliente() {

		System.out.print("CPF: ");
		String cpf = sc.nextLine();

		System.out.print("Nome: ");
		String nome = sc.nextLine();

		System.out.print("Email: ");
		String email = sc.nextLine();

		System.out.print("Rua: ");
		String rua = sc.nextLine();

		System.out.print("Número: ");
		int numero = lerInt();

		System.out.print("Bairro: ");
		String bairro = sc.nextLine();

		System.out.print("CEP: ");
		String cep = sc.nextLine();

		System.out.print("Cidade: ");
		String cidade = sc.nextLine();

		System.out.print("Estado: ");
		String estado = sc.nextLine();

		Cliente cliente = new Cliente(
				cpf,
				nome,
				email,
				rua,
				numero,
				bairro,
				cep,
				cidade,
				estado);

		clienteDao.salvar(cliente);

		System.out.println("Cliente cadastrado.");

	}

	static void listarClientes() {

		List<Cliente> clientes = clienteDao.consultar();

		if (clientes.isEmpty()) {

			System.out.println("Nenhum cliente cadastrado.");
			return;

		}

		for (Cliente cliente : clientes) {

			System.out.println(cliente);

		}

	}

	static void consultarCliente() {

		System.out.print("Id: ");
		int id = lerInt();

		Cliente cliente = clienteDao.consultar(id);

		if (cliente == null) {

			System.out.println("Cliente não encontrado.");
			return;

		}

		System.out.println(cliente);

	}

	static void atualizarCliente() {

		System.out.print("Id: ");
		int id = lerInt();

		Cliente cliente = clienteDao.consultar(id);

		if (cliente == null) {

			System.out.println("Cliente não encontrado.");
			return;

		}

		System.out.print("CPF: ");
		cliente.setCpf(sc.nextLine());

		System.out.print("Nome: ");
		cliente.setNome(sc.nextLine());

		System.out.print("Email: ");
		cliente.setEmail(sc.nextLine());

		System.out.print("Rua: ");
		cliente.setRua(sc.nextLine());

		System.out.print("Número: ");
		cliente.setNumero(lerInt());

		System.out.print("Bairro: ");
		cliente.setBairro(sc.nextLine());

		System.out.print("CEP: ");
		cliente.setCep(sc.nextLine());

		System.out.print("Cidade: ");
		cliente.setCidade(sc.nextLine());

		System.out.print("Estado: ");
		cliente.setEstado(sc.nextLine());

		clienteDao.alterar(cliente);

		System.out.println("Cliente atualizado.");

	}

	static void excluirCliente() {

		System.out.print("Id: ");
		int id = lerInt();

		Cliente cliente = clienteDao.consultar(id);

		if (cliente == null) {

			System.out.println("Cliente não encontrado.");
			return;

		}

		clienteDao.deletar(id);

		System.out.println("Cliente excluído.");

	}
	// =================================================
	// PEDIDOS
	// =================================================

	static void menuPedido() {

		int opcao;

		do {

			System.out.println("\n===== PEDIDOS =====");
			System.out.println("1 - Novo pedido");
			System.out.println("2 - Listar pedidos");
			System.out.println("3 - Consultar pedido");
			System.out.println("4 - Excluir pedido");
			System.out.println("0 - Voltar");
			System.out.print("Opção: ");

			opcao = lerOpcao();

			switch (opcao) {

				case 1:
					cadastrarPedido();
					break;

				case 2:
					listarPedidos();
					break;

				case 3:
					consultarPedido();
					break;

				case 4:
					excluirPedido();
					break;

			}

		} while (opcao != 0);

	}

	static void cadastrarPedido() {

		System.out.print("Id do cliente: ");
		int idCliente = lerInt();

		Cliente cliente = clienteDao.consultar(idCliente);

		if (cliente == null) {

			System.out.println("Cliente não encontrado.");
			return;

		}

		Pedido pedido = new Pedido(cliente, LocalDate.now(), "ABERTO");

		int opcao;

		do {

			System.out.println("\n===== CARRINHO =====");
			System.out.println("1 - Adicionar produto");
			System.out.println("2 - Remover produto");
			System.out.println("3 - Finalizar pedido");
			System.out.print("Opção: ");

			opcao = lerOpcao();

			switch (opcao) {

				case 1:

					listarProdutos();

					System.out.print("Id do produto: ");
					int idProduto = lerInt();

					Produto produto = produtoDao.consultar(idProduto);

					if (produto == null) {

						System.out.println("Produto não encontrado.");

					} else {

						pedido.adicionarProduto(produto);
						System.out.println("Produto adicionado.");

					}

					break;

				case 2:

					if (pedido.getProdutos().isEmpty()) {

						System.out.println("Carrinho vazio.");
						break;

					}

					for (Produto p : pedido.getProdutos()) {

						System.out.println(p);

					}

					System.out.print("Id do produto: ");
					int remover = lerInt();

					Produto produtoRemover = null;

					for (Produto p : pedido.getProdutos()) {

						if (p.getId() == remover) {

							produtoRemover = p;
							break;

						}

					}

					if (produtoRemover != null) {

						pedido.removerProduto(produtoRemover);
						System.out.println("Produto removido.");

					} else {

						System.out.println("Produto não encontrado.");

					}

					break;

				case 3:

					pedido.finalizarPedido();

					pedidoDao.salvar(pedido);

					System.out.println("Pedido finalizado.");
					System.out.println("Código: " + pedido.getId());

					break;

			}

		} while (opcao != 3);

	}

	static void listarPedidos() {

		List<Pedido> pedidos = pedidoDao.consultar();

		if (pedidos.isEmpty()) {

			System.out.println("Nenhum pedido cadastrado.");
			return;

		}

		for (Pedido pedido : pedidos) {

			System.out.println(pedido);

		}

	}

	static void consultarPedido() {

		System.out.print("Id: ");
		int id = lerInt();

		Pedido pedido = pedidoDao.consultar(id);

		if (pedido == null) {

			System.out.println("Pedido não encontrado.");
			return;

		}

		System.out.println(pedido);

	}

	static void excluirPedido() {

		System.out.print("Id: ");
		int id = lerInt();

		Pedido pedido = pedidoDao.consultar(id);

		if (pedido == null) {

			System.out.println("Pedido não encontrado.");
			return;

		}

		pedidoDao.deletar(id);

		System.out.println("Pedido excluído.");

	}
	// =================================================
	// MÉTODOS AUXILIARES
	// =================================================

	static int lerOpcao() {

		try {

			return Integer.parseInt(sc.nextLine());

		} catch (Exception e) {

			return -1;

		}

	}

	static int lerInt() {

		try {

			return Integer.parseInt(sc.nextLine());

		} catch (Exception e) {

			System.out.println("Número inválido.");
			return 0;

		}

	}

	static double lerDouble() {

		try {

			return Double.parseDouble(sc.nextLine().replace(",", "."));

		} catch (Exception e) {

			System.out.println("Valor inválido.");
			return 0;

		}

	}

}