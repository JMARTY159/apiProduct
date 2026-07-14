package com.JhonCardenas.v0.Business;

import com.JhonCardenas.v0.Business.dto.ProductBusinessDto;

import java.util.List;

public interface ProductService {

    ProductBusinessDto create(ProductBusinessDto productBusinessDto);

    List<ProductBusinessDto> findAll();

    ProductBusinessDto findById(Long id);

    ProductBusinessDto update(Long id, ProductBusinessDto productBusinessDto);

    void delete(Long id);
}
