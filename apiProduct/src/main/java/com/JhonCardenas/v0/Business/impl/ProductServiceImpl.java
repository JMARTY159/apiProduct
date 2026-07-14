package com.JhonCardenas.v0.Business.impl;

import com.JhonCardenas.v0.Business.ProductService;
import com.JhonCardenas.v0.Business.dao.entity.ProductEntity;
import com.JhonCardenas.v0.Business.dao.mapper.ProductEntityMapper;
import com.JhonCardenas.v0.Business.dao.repository.ProductRepository;
import com.JhonCardenas.v0.Business.dto.ProductBusinessDto;
import com.JhonCardenas.v0.Commons.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductEntityMapper productEntityMapper;

    @Override
    public ProductBusinessDto create(ProductBusinessDto productBusinessDto) {
        ProductEntity entity = productEntityMapper.toEntity(productBusinessDto);
        ProductEntity saved = productRepository.save(entity);
        return productEntityMapper.toBusinessDto(saved);
    }

    @Override
    public List<ProductBusinessDto> findAll() {
        return productEntityMapper.toBusinessDtoList(productRepository.findAll());
    }

    @Override
    public ProductBusinessDto findById(Long id) {
        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));
        return productEntityMapper.toBusinessDto(entity);
    }

    @Override
    public ProductBusinessDto update(Long id, ProductBusinessDto productBusinessDto) {
        ProductEntity existing = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));

        existing.setNombre(productBusinessDto.getNombre());
        existing.setDescripcion(productBusinessDto.getDescripcion());
        existing.setPrecio(productBusinessDto.getPrecio());
        existing.setStock(productBusinessDto.getStock());

        ProductEntity updated = productRepository.save(existing);
        return productEntityMapper.toBusinessDto(updated);
    }

    @Override
    public void delete(Long id) {
        ProductEntity existing = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));
        productRepository.delete(existing);
    }
}
