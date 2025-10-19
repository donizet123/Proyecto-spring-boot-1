package com.marketapp.demo.service;

import com.marketapp.demo.model.Product;
import com.marketapp.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> listarProductos() {
        return productRepository.findAll();
    }

    public void guardarProducto(Product producto) {
        productRepository.save(producto);
    }

    public void eliminarProducto(Long id) {
        productRepository.deleteById(id);
    }
     // ✅ Nuevo método necesario para SaleController
    public Product obtenerProductoPorId(Long id) {
        Optional<Product> opt = productRepository.findById(id);
        return opt.orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
    }
}
