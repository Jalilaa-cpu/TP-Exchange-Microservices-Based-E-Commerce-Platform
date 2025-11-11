package org.project.msproduct.repositories;

import org.project.msproduct.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRep extends JpaRepository<Product, Long> {
}
