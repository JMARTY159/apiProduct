package com.JhonCardenas.v0.Business.dao.repository;

import com.JhonCardenas.v0.Business.dao.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
}
