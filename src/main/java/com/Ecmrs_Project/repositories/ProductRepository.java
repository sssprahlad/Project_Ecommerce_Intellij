package com.Ecmrs_Project.repositories;

import com.Ecmrs_Project.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;


public interface ProductRepository extends JpaRepository<Product, Long> {

}
