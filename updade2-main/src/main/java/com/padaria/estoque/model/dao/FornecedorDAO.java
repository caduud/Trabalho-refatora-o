package com.padaria.estoque.model.dao;

import com.padaria.estoque.model.entidade.Fornecedor;
import com.padaria.estoque.model.entidade.Produto;
import javafx.scene.control.Alert;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FornecedorDAO implements InterfaceDAO<Fornecedor> {

    public void inserir(Fornecedor f) throws SQLException {
        String sql = "INSERT INTO fornecedor (nome, telefone, email, cidade) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexaoBD.getInstance();
             PreparedStatement ps = con.prepareStatement(sql)) {
            setDados(ps, f);
            //Criação de uma função para setar os dados do fornecedor
        }
    }

    public void atualizar(Fornecedor f) throws SQLException {
        String sql = "UPDATE fornecedor SET nome=?, telefone=?, email=?, cidade=? WHERE id=?";
        try (Connection con = ConexaoBD.getInstance();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(5, f.getId());
            setDados(ps, f);
            //Criação de uma função para setar os dados do fornecedor
        }
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM fornecedor WHERE id=?";
        try (Connection con = ConexaoBD.getInstance();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Fornecedor> listar() throws SQLException {
        List<Fornecedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM fornecedor ORDER BY id";
        try (Connection con = ConexaoBD.getInstance();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Fornecedor f = getDados(rs);
                //Criação de uma função para buscar e retornar os dados do fornecedor
                lista.add(f);
            }
        }
        return lista;
    }
    public Fornecedor buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM fornecedor WHERE id=?";
        try (Connection con = ConexaoBD.getInstance();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return getDados(rs);
                    //Criação de uma função para buscar e retornar os dados do fornecedor
                } else {
                    return null;
                }
            }
        }
    }

    // A função cria e retorna um objeto Fornecedor
    public Fornecedor getDados(ResultSet rs) throws SQLException {
        return new Fornecedor(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("telefone"),
                rs.getString("email"),
                rs.getString("cidade")
        );
    }


    //A função seta os dados no banco de dados
    public void setDados(PreparedStatement ps, Fornecedor f) throws SQLException {
        ps.setString(1, f.getNome());
        ps.setString(2, f.getTelefone());
        ps.setString(3, f.getEmail());
        ps.setString(4, f.getCidade());
        ps.executeUpdate();
    }
}
