package com.example.luizfelipe.produto.repository;

import com.example.luizfelipe.produto.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
