package com.example.controller;

import com.example.dto.request.ProductoCreateRequestDTO;
import com.example.dto.request.ProductoUpdateRequestDTO;
import com.example.dto.response.ProductoResponseDTO;
import com.example.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador que maneja las peticiones HTTP relacionadas con el recurso productos
 */
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    /**
     * Servicio encargado de las operaciones relacionadas con el recurso producto
     */
    private final ProductoService productoService;

    /**
     * Endpoint que devuelve la lista completa de productos registrados en la base de datos
     * por medio del DTO {@link ProductoResponseDTO}
     *
     * @return Lista de {@link ProductoResponseDTO} si hay productos registrados,
     * o Lista vacía si no hay productos registrados
     */
    @GetMapping
    @PreAuthorize("hasAuthority('PRODUCT_READ')")
    public ResponseEntity<List<ProductoResponseDTO>> getProducts(){
        List<ProductoResponseDTO> listProductoResponseDTO=productoService.getProducts();
        return ResponseEntity.ok(listProductoResponseDTO);
    }

    /**
     * Endpoint que devuelve un producto dado su código
     *
     * @param codigoProducto Código único del producto
     * @return objeto {@link ProductoResponseDTO} con los datos del producto encontrado
     */
    @GetMapping("/{codigoProducto}")
    @PreAuthorize("hasAuthority('PRODUCT_READ')")
    public ResponseEntity<ProductoResponseDTO> getProductByCode(@PathVariable String codigoProducto){
        ProductoResponseDTO productoResponseDTO=productoService.getProductByCode(codigoProducto);
        return ResponseEntity.ok(productoResponseDTO);
    }

    /**
     * Endpoint encargado de crear un producto
     *
     * @param productoCreateRequestDTO objeto de entrada con los datos necesarios para crear un producto
     * @return un {@link ResponseEntity} con un {@link ProductoResponseDTO} en el cuerpo y código de
     * estado HTTP 201(created)
     */
    @PostMapping
    @PreAuthorize("hasAuthority('PRODUCT_CREATE')")
    public ResponseEntity<ProductoResponseDTO> createProduct(@Valid @RequestBody ProductoCreateRequestDTO productoCreateRequestDTO){
        ProductoResponseDTO productoResponseDTO=productoService.createProduct(productoCreateRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoResponseDTO);
    }

    /**
     * Endpoint encargado de actualizar un producto
     * @param codigoProducto el código del producto que se desea modificar
     * @param productoUpdateRequestDTO un DTO con los datos a actualizar de un producto
     * @return un {@link ProductoResponseDTO} el cual es una representación del producto modificado
     */
    @PutMapping("/{codigoProducto}")
    @PreAuthorize("hasAuthority('PRODUCT_UPDATE')")
    public ResponseEntity<ProductoResponseDTO> updateProduct(@PathVariable String codigoProducto, @Valid @RequestBody ProductoUpdateRequestDTO productoUpdateRequestDTO){
        ProductoResponseDTO productoResponseDTO=productoService.updateProduct(codigoProducto,productoUpdateRequestDTO);
        return ResponseEntity.ok(productoResponseDTO);
    }

    /**
     * Endpoint encargado de eliminar un producto
     * @param codigoProducto el código del producto que se desea eliminar
     * @return un {@link ResponseEntity} sin cuerpo, con código de estado HTTP 204 (No Content)
     */
    @DeleteMapping("/{codigoProducto}")
    @PreAuthorize("hasAuthority('PRODUCT_DELETE')")
    public ResponseEntity<Void> deleteProduct(@PathVariable String codigoProducto){
        productoService.deleteProduct(codigoProducto);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
