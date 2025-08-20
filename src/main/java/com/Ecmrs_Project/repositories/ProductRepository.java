package com.Ecmrs_Project.repositories;

import com.Ecmrs_Project.dto.ProductListDto;
import com.Ecmrs_Project.model.Product;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.*;


public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("SELECT new com.Ecmrs_Project.dto.ProductListDto(p.id, p.name, p.description, p.price, p.quantity, p.image) FROM Product p")
    Page<ProductListDto> findAllWithoutComments(Pageable pageable);
}
