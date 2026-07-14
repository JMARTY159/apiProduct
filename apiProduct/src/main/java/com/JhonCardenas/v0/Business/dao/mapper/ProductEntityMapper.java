package com.JhonCardenas.v0.Business.dao.mapper;

import com.JhonCardenas.v0.Business.dao.entity.ProductEntity;
import com.JhonCardenas.v0.Business.dto.ProductBusinessDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductEntityMapper {

    ProductBusinessDto toBusinessDto(ProductEntity entity);

    ProductEntity toEntity(ProductBusinessDto businessDto);

    List<ProductBusinessDto> toBusinessDtoList(List<ProductEntity> entities);
}
