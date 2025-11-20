package com.example.luizfelipe.produto.controller;

import com.example.luizfelipe.produto.model.Categoria;
import com.example.luizfelipe.produto.model.Produto;
import com.example.luizfelipe.produto.service.ProdutoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = ProdutoController.class)
class ProdutoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProdutoService service;

    @Autowired
    private ObjectMapper objectMapper;



    @Test
    void TestarCriar() throws Exception {
        Produto produto = new Produto(null, "coca-cola", 5.99, 5, new Categoria(null, "Bebida"));
        Produto salvo = new Produto(1L, "coca-cola", 5.99, 5, new Categoria(1L, "Bebida"));

        when(service.salvar(produto)).thenReturn(salvo);

        mockMvc.perform(MockMvcRequestBuilders.post("/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(produto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("coca-cola"));

        verify(service).salvar(produto);
    }



    @Test
    void TestarBuscarPorId() throws Exception {
        Produto produto = new Produto(1L, "coca", 6.0, 2, new Categoria(1L, "Bebida"));

        when(service.buscarPorId(1L)).thenReturn(Optional.of(produto));

        mockMvc.perform(MockMvcRequestBuilders.get("/produtos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("coca"))
                .andExpect(jsonPath("$.preco").value(6.0));

        verify(service).buscarPorId(1L);
    }

    @Test
    void TestarBuscar_NotFound() throws Exception {

        when(service.buscarPorId(1L)).thenReturn(Optional.empty());

        mockMvc.perform(MockMvcRequestBuilders.get("/produtos/1"))
                .andExpect(status().isNotFound());
    }



    @Test
    void TestarListar() throws Exception {
        List<Produto> produtos = Arrays.asList(
                new Produto(1L, "coca", 6.0, 1, new Categoria(1L, "Bebida")),
                new Produto(2L, "fanta", 5.0, 2, new Categoria(1L, "Bebida"))
        );

        when(service.listarTodos()).thenReturn(produtos);

        mockMvc.perform(MockMvcRequestBuilders.get("/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("coca"))
                .andExpect(jsonPath("$[1].nome").value("fanta"));

        verify(service).listarTodos();
    }



    @Test
    void TestarExcluir() throws Exception {

        doNothing().when(service).deletar(1L);

        mockMvc.perform(MockMvcRequestBuilders.delete("/produtos/1"))
                .andExpect(status().isNoContent());

        verify(service).deletar(1L);
    }

    @Test
    void TestarAtualizar() throws Exception {
        Produto produto = new Produto(1L, "coca-cola", 5.99, 5, new Categoria(1L, "Bebida"));
        Produto atualizado = new Produto(1L, "coca-zero", 6.49, 10, new Categoria(1L, "Bebida"));

        when(service.atualizar(eq(1L), any(Produto.class))).thenReturn(atualizado);

        mockMvc.perform(MockMvcRequestBuilders.put("/produtos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(produto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("coca-zero"))
                .andExpect(jsonPath("$.preco").value(6.49))
                .andExpect(jsonPath("$.quantidade").value(10));

        verify(service).atualizar(eq(1L), any(Produto.class));
    }

    @Test
    void testarCriar_QuandoServiceLancaExcecao_DeveRetornar500() throws Exception {

        Produto produto = new Produto(null, "coca-cola", 5.99, 5, new Categoria(null, "Bebida"));


        when(service.salvar(any(Produto.class)))
                .thenThrow(new RuntimeException("Erro ao salvar Produto: Erro no banco"));

        mockMvc.perform(post("/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(produto)))
                .andExpect(status().isInternalServerError());
    }


}
