package com.JhonCardenas.v0.Business.dao.mapper;

import com.JhonCardenas.v0.Business.dao.entity.ProductEntity;
import com.JhonCardenas.v0.Business.dto.ProductBusinessDto;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-14T15:37:58-0500",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class ProductEntityMapperImpl implements ProductEntityMapper {

    @Override
    public ProductBusinessDto toBusinessDto(ProductEntity entity) {
        if ( entity == null ) {
            return null;
        }

        ProductBusinessDto.ProductBusinessDtoBuilder productBusinessDto = ProductBusinessDto.builder();

        productBusinessDto.descripcion( entity.getDescripcion() );
        productBusinessDto.id( entity.getId() );
        productBusinessDto.nombre( entity.getNombre() );
        productBusinessDto.precio( entity.getPrecio() );
        productBusinessDto.stock( entity.getStock() );

        return productBusinessDto.build();
    }

    @Override
    public ProductEntity toEntity(ProductBusinessDto businessDto) {
        if ( businessDto == null ) {
            return null;
        }

        ProductEntity.ProductEntityBuilder productEntity = ProductEntity.builder();

        productEntity.descripcion( businessDto.getDescripcion() );
        productEntity.id( businessDto.getId() );
        productEntity.nombre( businessDto.getNombre() );
        productEntity.precio( businessDto.getPrecio() );
        productEntity.stock( businessDto.getStock() );

        return productEntity.build();
    }

    @Override
    public List<ProductBusinessDto> toBusinessDtoList(List<ProductEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ProductBusinessDto> list = new ArrayList<ProductBusinessDto>( entities.size() );
        for ( ProductEntity productEntity : entities ) {
            list.add( toBusinessDto( productEntity ) );
        }

        return list;
    }
}
