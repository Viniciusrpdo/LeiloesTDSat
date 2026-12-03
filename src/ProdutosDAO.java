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
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ProdutosDAO {

    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();

    public boolean cadastrarProduto(ProdutosDTO produto) {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        try (Connection conexao = new conectaDAO().connectDB()) {
            if (conexao == null) return false;

            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                stmt.setString(1, produto.getNome());
                stmt.setInt(2, produto.getValor());
                stmt.setString(3, produto.getStatus());

                return stmt.executeUpdate() == 1;
            }

        } catch (java.sql.SQLException e) {
            return false;
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {
        return consultarProdutos("SELECT id, nome, valor, status FROM produtos ORDER BY id");
    }

    private ArrayList<ProdutosDTO> consultarProdutos(String sql) {
        ArrayList<ProdutosDTO> produtos = new ArrayList<>();

        try (Connection conexao = new conectaDAO().connectDB()) {
            if (conexao == null) return produtos;

            try (PreparedStatement stmt = conexao.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    ProdutosDTO produto = new ProdutosDTO();

                    produto.setId(rs.getInt("id"));
                    produto.setNome(rs.getString("nome"));
                    produto.setValor(rs.getInt("valor"));
                    produto.setStatus(rs.getString("status"));

                    produtos.add(produto);
                }
            }

        } catch (java.sql.SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Erro ao listar produtos: " + e.getMessage());
        }

        return produtos;
    }

    public void venderProduto(int id) {
        String sql = "UPDATE produtos SET status = 'Vendido' "
                   + "WHERE id = ? AND status = 'A Venda'";

        try (Connection conexao = new conectaDAO().connectDB()) {
            if (conexao == null) return;

            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                stmt.setInt(1, id);

                if (stmt.executeUpdate() > 0) {
                    JOptionPane.showMessageDialog(null,
                        "Produto vendido com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(null,
                        "Produto não encontrado ou já vendido!");
                }
            }

        } catch (java.sql.SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Erro ao vender produto: " + e.getMessage());
        }
    }
}