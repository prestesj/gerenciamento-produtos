package com.trabalho.trabalho.repository;

import com.trabalho.trabalho.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
