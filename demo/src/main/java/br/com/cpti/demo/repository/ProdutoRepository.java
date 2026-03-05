package br.com.cpti.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.cpti.demo.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto,Long>{
    
}
