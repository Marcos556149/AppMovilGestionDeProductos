package com.example.service;

import com.example.dto.request.ProductoCreateRequestDTO;
import com.example.dto.request.ProductoUpdateRequestDTO;
import com.example.dto.response.ProductoResponseDTO;
import org.springframework.stereotype.Service;
import com.example.model.Producto;

import java.util.List;

/**
 * Servicio encargado de la lógica de negocio de la entidad {@link Producto}
 */
@Service
public class ProductoServiceImpl implements ProductoService{


    @Override
    public List<ProductoResponseDTO> getProducts() {
        return List.of();
    }


    @Override
    public ProductoResponseDTO getProductByCode(String codigoProducto) {
        return null;
    }


    @Override
    public ProductoResponseDTO createProduct(ProductoCreateRequestDTO productoCreateRequestDTO) {
        return null;
    }

    @Override
    public ProductoResponseDTO updateProduct(String codigoProducto, ProductoUpdateRequestDTO productoUpdateRequestDTO) {
        return null;
    }

    @Override
    public void deleteProduct(String codigoProducto) {

    }
}
