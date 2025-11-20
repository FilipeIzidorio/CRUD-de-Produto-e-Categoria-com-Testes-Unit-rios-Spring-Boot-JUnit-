package com.example.luizfelipe.produto.service.impl;

import com.example.luizfelipe.produto.model.Categoria;
import com.example.luizfelipe.produto.repository.CategoriaRepository;
import com.example.luizfelipe.produto.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository repository;

    @Override
    public List<Categoria> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Optional<Categoria> buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public Categoria salvar(Categoria categoria) {
        return repository.save(categoria);
    }

    @Override
    public Categoria atualizar(Long id, Categoria categoria) {
        Categoria categoria1 = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrado"));
        categoria1.setNome(categoria.getNome());
        return repository.save(categoria1);
    }

    @Override
    public void deletar(Long id) {
        repository.deleteById(id);

    }
}
