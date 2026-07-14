package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import interfaces.ICRUD;
import modelos.Cliente;
import utils.ConectaDB;

public class ClienteDao implements ICRUD<Cliente, Integer> {

    @Override
    public Cliente salvar(Cliente cliente) {

        String sql = "INSERT INTO cliente (cpf, nome, email, rua, numero, bairro, cep, cidade, estado) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConectaDB.conectar();
             PreparedStatement stmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, cliente.getCpf());
            stmt.setString(2, cliente.getNome());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getRua());
            stmt.setInt(5, cliente.getNumero());
            stmt.setString(6, cliente.getBairro());
            stmt.setString(7, cliente.getCep());
            stmt.setString(8, cliente.getCidade());
            stmt.setString(9, cliente.getEstado());

            stmt.execute();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    cliente.setId(rs.getInt(1));
                }
            }

            System.out.println("Cliente cadastrado!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return cliente;
    }

    @Override
    public void deletar(Integer id) {

        String sql = "DELETE FROM cliente WHERE id = ?";

        try (Connection con = ConectaDB.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.execute();

            System.out.println("Cliente removido!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void alterar(Cliente cliente) {

        String sql = "UPDATE cliente SET cpf=?, nome=?, email=?, rua=?, numero=?, bairro=?, cep=?, cidade=?, estado=? WHERE id=?";

        try (Connection con = ConectaDB.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, cliente.getCpf());
            stmt.setString(2, cliente.getNome());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getRua());
            stmt.setInt(5, cliente.getNumero());
            stmt.setString(6, cliente.getBairro());
            stmt.setString(7, cliente.getCep());
            stmt.setString(8, cliente.getCidade());
            stmt.setString(9, cliente.getEstado());
            stmt.setInt(10, cliente.getId());

            stmt.execute();

            System.out.println("Cliente atualizado!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Cliente consultar(Integer id) {

        String sql = "SELECT * FROM cliente WHERE id = ?";

        Cliente cliente = null;

        try (Connection con = ConectaDB.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    cliente = new Cliente(
                            rs.getInt("id"),
                            rs.getString("cpf"),
                            rs.getString("nome"),
                            rs.getString("email"),
                            rs.getString("rua"),
                            rs.getInt("numero"),
                            rs.getString("bairro"),
                            rs.getString("cep"),
                            rs.getString("cidade"),
                            rs.getString("estado")
                    );

                }

            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return cliente;
    }

    @Override
    public List<Cliente> consultar() {

        String sql = "SELECT * FROM cliente";

        List<Cliente> clientes = new ArrayList<>();

        try (Connection con = ConectaDB.conectar();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Cliente cliente = new Cliente(
                        rs.getInt("id"),
                        rs.getString("cpf"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("rua"),
                        rs.getInt("numero"),
                        rs.getString("bairro"),
                        rs.getString("cep"),
                        rs.getString("cidade"),
                        rs.getString("estado")
                );

                clientes.add(cliente);

            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return clientes;
    }

}