package com.example.luizfelipe.produto.service;

import com.example.luizfelipe.produto.model.Categoria;
import com.example.luizfelipe.produto.model.Produto;

import java.util.List;
import java.util.Optional;

public interface CategoriaService {

    List<Categoria> listarTodos();
    Optional<Categoria> buscarPorId(Long id);
    Categoria salvar(Categoria categoria);
    Categoria atualizar(Long id, Categoria categoria);
    void deletar(Long id);
}
