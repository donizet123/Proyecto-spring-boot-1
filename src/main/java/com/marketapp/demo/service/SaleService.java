package com.marketapp.demo.service;

import com.marketapp.demo.model.Sale;
import com.marketapp.demo.model.DetailSale;
import com.marketapp.demo.model.Product;
import com.marketapp.demo.repository.SaleRepository;
import com.marketapp.demo.repository.DetailSaleRepository;
import com.marketapp.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SaleService {

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private DetailSaleRepository detailSaleRepository;

    @Autowired
    private ProductRepository productRepository;

    public List<Sale> listarVentas() {
        return saleRepository.findAll();
    }

    public Sale guardarVenta(List<DetailSale> detalles, double total) {
        Sale venta = new Sale();
        venta.setTotal(total);
        venta.setEstado("ACTIVA");
        saleRepository.save(venta);

        for (DetailSale detalle : detalles) {
            detalle.setVenta(venta);
            detailSaleRepository.save(detalle);

            Product producto = detalle.getProducto();
            producto.setStock(producto.getStock() - detalle.getCantidad());
            productRepository.save(producto);
        }

        return venta;
    }
}
