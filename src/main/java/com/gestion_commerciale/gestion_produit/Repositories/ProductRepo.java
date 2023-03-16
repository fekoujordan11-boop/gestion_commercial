package com.gestion_commerciale.gestion_produit.Repositories;

import com.gestion_commerciale.gestion_produit.Models.Product;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product,Long>, ProductRepoCustum {

    List<Product> findAll(Specification<Product> specification);
}
