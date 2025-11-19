package com.padaria.estoque.model.dao;

import java.sql.SQLException;
import java.util.List;

public interface InterfaceDAO<T>{
    void inserir(T objeto) throws SQLException;
    void atualizar(T objeto) throws SQLException;
    void deletar(int id) throws SQLException;
    List<T> listar() throws SQLException;
}