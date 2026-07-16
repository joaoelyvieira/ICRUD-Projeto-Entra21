package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import interfaces.ICRUD;
import modelos.Cliente;
import modelos.Pedido;
import utils.ConectaDB;

public class PedidoDao implements ICRUD<Pedido, Integer> {

    @Override
    public Pedido salvar(Pedido pedido) {

        String sql = "INSERT INTO pedido (id_cliente, data, status) VALUES (?, ?, ?)";

        try (Connection con = ConectaDB.conectar();
             PreparedStatement stmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, pedido.getCliente().getId());
            stmt.setDate(2, Date.valueOf(pedido.getData()));
            stmt.setString(3, pedido.getStatus());

            stmt.execute();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    pedido.setId(rs.getInt(1));
                }
            }

            System.out.println("Pedido cadastrado!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return pedido;
    }

    @Override
    public void deletar(Integer id) {

        String sql = "DELETE FROM pedido WHERE id = ?";

        try (Connection con = ConectaDB.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.execute();

            System.out.println("Pedido removido!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void alterar(Pedido pedido) {

        String sql = "UPDATE pedido SET id_cliente = ?, data = ?, status = ? WHERE id = ?";

        try (Connection con = ConectaDB.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, pedido.getCliente().getId());
            stmt.setDate(2, Date.valueOf(pedido.getData()));
            stmt.setString(3, pedido.getStatus());
            stmt.setInt(4, pedido.getId());

            stmt.execute();

            System.out.println("Pedido atualizado!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Pedido consultar(Integer id) {

        String sql = "SELECT * FROM pedido WHERE id = ?";

        Pedido pedido = null;

        try (Connection con = ConectaDB.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Cliente cliente = new Cliente();
                    cliente.setId(rs.getInt("id_cliente"));

                    pedido = new Pedido(
                            rs.getInt("id"),
                            cliente,
                            rs.getDate("data").toLocalDate(),
                            rs.getString("status"));
                }

            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return pedido;
    }

    @Override
    public List<Pedido> consultar() {

        String sql = "SELECT * FROM pedido";

        List<Pedido> pedidos = new ArrayList<>();

        try (Connection con = ConectaDB.conectar();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt("id_cliente"));

                Pedido pedido = new Pedido(
                        rs.getInt("id"),
                        cliente,
                        rs.getDate("data").toLocalDate(),
                        rs.getString("status"));

                pedidos.add(pedido);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return pedidos;
    }

}