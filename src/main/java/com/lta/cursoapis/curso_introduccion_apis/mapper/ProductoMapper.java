package com.lta.cursoapis.curso_introduccion_apis.mapper;

import com.lta.cursoapis.curso_introduccion_apis.dto.ProductoDTO;
import com.lta.cursoapis.curso_introduccion_apis.model.entity.Producto;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductoMapper {

    private final ModelMapper modelMapper;

    public Producto toEntity(ProductoDTO productoDTO){
        return modelMapper.map(productoDTO,Producto.class);
    }

    public void toEntity(ProductoDTO productoDTO, Producto productoExistente){
        modelMapper.map(productoDTO, productoExistente);
    }

    public ProductoDTO toDTO(Producto producto){
        return modelMapper.map(producto,ProductoDTO.class);
    }

}
