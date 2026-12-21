/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProdutosDAO {

    public boolean cadastrarProduto(ProdutosDTO produto) {

        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        try (Connection conn = new conectaDAO().connectDB()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql)) {

                prep.setString(1, produto.getNome());
                prep.setInt(2, produto.getValor());
                prep.setString(3, produto.getStatus());

                prep.executeUpdate();

                return true;
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao cadastrar produto: " + erro.getMessage());
            return false;
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {

        ArrayList<ProdutosDTO> listagem = new ArrayList<>();

        String sql = "SELECT * FROM produtos";

        try (Connection conn = new conectaDAO().connectDB()) {

            if (conn == null) {
                return listagem;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql);
                 ResultSet resultset = prep.executeQuery()) {

                while (resultset.next()) {

                    ProdutosDTO produto = new ProdutosDTO();

                    produto.setId(resultset.getInt("id"));
                    produto.setNome(resultset.getString("nome"));
                    produto.setValor(resultset.getInt("valor"));
                    produto.setStatus(resultset.getString("status"));

                    listagem.add(produto);
                }
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao listar produtos: " + erro.getMessage());
        }

        return listagem;
    }

// Atualizar o status do produto para Vendido
    public boolean venderProduto(int id) {

        String sql = "UPDATE produtos SET status = ? WHERE id = ?";

        try (Connection conn = new conectaDAO().connectDB()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql)) {

                prep.setString(1, "Vendido");
                prep.setInt(2, id);

                return prep.executeUpdate() > 0;
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao vender produto: " + erro.getMessage());
            return false;
        }
    }

    // Listar somente os produtos vendidos
    public ArrayList<ProdutosDTO> listarProdutosVendidos() {

        ArrayList<ProdutosDTO> listagem = new ArrayList<>();

        String sql = "SELECT * FROM produtos WHERE status = ?";

        try (Connection conn = new conectaDAO().connectDB()) {

            if (conn == null) {
                return listagem;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql)) {

                prep.setString(1, "Vendido");

                try (ResultSet resultset = prep.executeQuery()) {

                    while (resultset.next()) {

                        ProdutosDTO produto = new ProdutosDTO();

                        produto.setId(resultset.getInt("id"));
                        produto.setNome(resultset.getString("nome"));
                        produto.setValor(resultset.getInt("valor"));
                        produto.setStatus(resultset.getString("status"));

                        listagem.add(produto);
                    }
                }
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao listar produtos vendidos: " + erro.getMessage());
        }

        return listagem;
    }
}