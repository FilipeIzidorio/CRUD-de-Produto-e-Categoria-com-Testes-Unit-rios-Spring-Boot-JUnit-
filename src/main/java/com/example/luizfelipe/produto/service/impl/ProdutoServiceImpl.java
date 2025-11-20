package com.example.luizfelipe.produto.service.impl;

import com.example.luizfelipe.produto.model.Produto;
import com.example.luizfelipe.produto.repository.ProdutoRepository;
import com.example.luizfelipe.produto.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository repository;

    @Override
    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Optional<Produto> buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public Produto salvar(Produto produto) {

        if (produto.getPreco() == null || produto.getPreco() <= 0) {
            throw new RuntimeException("Preço deve ser maior que zero");
        }

        if (produto.getCategoria() == null) {
            throw new RuntimeException("Categoria não encontrada");
        }

        try {
            return repository.save(produto);
        } catch (Exception ex) {
            throw new RuntimeException("Erro ao salvar Produto: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Produto atualizar(Long id, Produto produto) {

        Produto existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        // Mesmas validações do salvar
        if (produto.getPreco() == null || produto.getPreco() <= 0) {
            throw new RuntimeException("Preço deve ser maior que zero");
        }

        if (produto.getCategoria() == null) {
            throw new RuntimeException("Categoria não encontrada");
        }

        existente.setNome(produto.getNome());
        existente.setPreco(produto.getPreco());
        existente.setQuantidade(produto.getQuantidade());
        existente.setCategoria(produto.getCategoria());

        return repository.save(existente);
    }

    @Override
    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
