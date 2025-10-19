package com.marketapp.demo.controller;

import com.marketapp.demo.model.Sale;
import com.marketapp.demo.model.DetailSale;
import com.marketapp.demo.model.Product;
import com.marketapp.demo.service.SaleService;
import com.marketapp.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/modules/sale")
public class SaleController {

    @Autowired
    private SaleService saleService;

    @Autowired
    private ProductService productService;

    @GetMapping
    public String listarVentas(Model model) {
        model.addAttribute("ventas", saleService.listarVentas());
        return "modules/sale :: content";
    }

    // Buscar productos por nombre (para el buscador)
    @GetMapping("/buscar")
    @ResponseBody
    public List<Product> buscarProductos(@RequestParam("q") String query) {
        List<Product> all = productService.listarProductos();
        List<Product> result = new ArrayList<>();
        for (Product p : all) {
            if (p.getNombre().toLowerCase().contains(query.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    // Guardar venta completa con detalle
    @PostMapping("/guardar")
    @ResponseBody
    public Map<String, Object> guardarVenta(@RequestBody Map<String, Object> payload) {
        List<Map<String, Object>> productos = (List<Map<String, Object>>) payload.get("productos");
        List<DetailSale> detalles = new ArrayList<>();

        double total = 0;
        for (Map<String, Object> prod : productos) {
            Long productoId = Long.valueOf(prod.get("productoId").toString());
            int cantidad = Integer.parseInt(prod.get("cantidad").toString());
            Product producto = productService.obtenerProductoPorId(productoId);
            double subtotal = producto.getPrecio() * cantidad;
            total += subtotal;

            DetailSale detalle = new DetailSale();
            detalle.setProducto(producto);
            detalle.setCantidad(cantidad);
            detalle.setSubtotal(subtotal);
            detalles.add(detalle);
        }

        Sale venta = saleService.guardarVenta(detalles, total);

        Map<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("ventaId", venta.getId());
        return resp;
    }
}
