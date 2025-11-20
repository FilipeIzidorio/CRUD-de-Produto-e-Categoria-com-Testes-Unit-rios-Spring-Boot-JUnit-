package com.example.luizfelipe.produto.service.impl;

import com.example.luizfelipe.produto.model.Categoria;
import com.example.luizfelipe.produto.model.Produto;
import com.example.luizfelipe.produto.repository.ProdutoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceImplTest {

    @Mock
    private ProdutoRepository repository;

    @InjectMocks
    private ProdutoServiceImpl service;

    @Test
    void TestarListarTodos() {
        List<Produto> produtos = Arrays.asList(
              new Produto(1L,"coca",6.0,1,new Categoria(1L,"Bebida")),
              new Produto(2L,"fanta",5.0,2,new Categoria(1L,"Bebida")));

        when(repository.findAll()).thenReturn(produtos);
        List<Produto> resultado = service.listarTodos();

        assertEquals(2, resultado.size());
        assertEquals("coca", resultado.get(0).getNome());
        assertEquals("fanta", resultado.get(1).getNome());

        verify(repository).findAll();



    }

    @Test
    void TestarBuscarPorId() {

        Produto produto = new Produto(1L,"coca",6.0,1,new Categoria(1L,"Bebida"));
        when(repository.findById(1l)).thenReturn(Optional.of(produto));

        Optional<Produto> resultado = service.buscarPorId(1L);
        assertTrue(resultado.isPresent());
        assertEquals("coca", resultado.get().getNome());

        verify(repository).findById(anyLong());


    }

    @Test
    void TestarSalvar() {
        Produto produto = new Produto(null,"coca-cola",5.99,5,new Categoria(null,"Bebida"));

        when(repository.save(produto)).thenReturn(new Produto(1L,"coca-cola",5.99,5,new Categoria(1L,"Bebida")));

        Produto resultado = service.salvar(produto);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("coca-cola", resultado.getNome());
        assertEquals(5.99, resultado.getPreco());
        assertEquals(5, resultado.getQuantidade());
        assertEquals(1L, resultado.getCategoria().getId());
        assertEquals("Bebida", resultado.getCategoria().getNome());
        verify(repository).save(produto);

    }

    @Test
    void TestarAtualizar() {
        Produto produto = new Produto(1L, "coca-cola", 5.99, 5, new Categoria(1L, "Bebida"));



        when(repository.findById(1L)).thenReturn(Optional.of(produto));

        when(repository.save(any(Produto.class))).thenReturn(produto);

        Produto novo = new Produto(1L, "coca-cola zero", 6.49, 10, new Categoria(1L, "Bebida"));

        Produto resultado = service.atualizar(1L, novo);

        assertEquals("coca-cola zero", resultado.getNome());
        assertEquals(6.49, resultado.getPreco());
        assertEquals(10, resultado.getQuantidade());
        verify(repository).save(novo);
    }






    @Test
    void TestarDeletar() {
        Long id = 1l;

        service.deletar(id);

        verify(repository).deleteById(id);

    }

    @Test
    void testarSalvar_QuandoRepositorioLancaExcecao_DeveLancarRuntimeException() {
        Produto produto = new Produto(null,"coca-cola",5.99,5,new Categoria(null,"Bebida"));


        when(repository.save(produto)).thenThrow(new RuntimeException("Erro no banco"));

        RuntimeException excecao = assertThrows(RuntimeException.class, () -> {
            service.salvar(produto);
        });

        assertEquals("Erro ao salvar Produto: Erro no banco", excecao.getMessage());

        verify(repository).save(produto);
    }

    @Test
    void Excecao_QuandoPrecoMenorIgualZero() {
        Produto produto = new Produto(null, "Coca", 0.0, 5, new Categoria(1L, "Bebida"));


        RuntimeException excecao = assertThrows(RuntimeException.class, () -> {
            service.salvar(produto);
        });

        assertEquals("Preço deve ser maior que zero", excecao.getMessage());
    }

    @Test
    void deveLancarExcecao_QuandoCategoriaNaoExistir() {
        Produto produto = new Produto(null, "Coca", 6.0, 5, null);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            service.salvar(produto);
        });

        assertEquals("Categoria não encontrada", ex.getMessage());
    }


}