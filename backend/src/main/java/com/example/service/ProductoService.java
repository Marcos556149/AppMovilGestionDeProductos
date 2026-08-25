package com.example.service;

import com.example.dto.request.ProductoCreateRequestDTO;
import com.example.dto.request.ProductoUpdateRequestDTO;
import com.example.dto.response.ProductoResponseDTO;
import java.util.List;
import com.example.model.Producto;
import jakarta.validation.Valid;

/**
 * Interfaz que define los métodos que deben implementar los servicios encargados
 * de las operaciones relacionadas con la entidad {@link Producto}
 */
public interface ProductoService {

    /**
     * Devuelve la lista de todos los productos
     * @return una Lista de {@link ProductoResponseDTO}
     */
    List<ProductoResponseDTO> getProducts();

    /**
     * Devuelve un producto por su código
     * @param codigoProducto el código del producto que se desea obtener
     * @return un {@link ProductoResponseDTO} con los datos del producto encontrado
     */
    ProductoResponseDTO getProductByCode(String codigoProducto);

    /**
     * Crea un producto nuevo
     * @param productoCreateRequestDTO contiene los datos necesarios para crear una entidad {@link Producto}
     * @return una representación del producto creado en el formato {@link ProductoResponseDTO}
     */
    ProductoResponseDTO createProduct(ProductoCreateRequestDTO productoCreateRequestDTO);

    /**
     * Actualiza un producto existente
     * @param codigoProducto el código de la entidad {@link Producto} que se desea modificar
     * @param productoUpdateRequestDTO un DTO que contiene los datos para actualizar una entidad {@link Producto}
     * @return un {@link ProductoResponseDTO} que es una representación de la entidad {@link Producto} actualizada
     */
    ProductoResponseDTO updateProduct(String codigoProducto, @Valid ProductoUpdateRequestDTO productoUpdateRequestDTO);

    /**
     * Elimina un producto existente dado su código
     * @param codigoProducto el código del producto que se desea eliminar
     */
    void deleteProduct(String codigoProducto);
}
