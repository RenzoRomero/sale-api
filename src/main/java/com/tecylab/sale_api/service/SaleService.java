package com.tecylab.sale_api.service;

import com.tecylab.sale_api.dto.ProductDTO;
import com.tecylab.sale_api.model.Sale;
import com.tecylab.sale_api.repository.SaleRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SaleService {

    private final SaleRepository saleRepository;
    private final RestTemplate restTemplate;

    @Value("${api.product.url}")
    private String productApiUrl;

    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    @CircuitBreaker(name = "productService", fallbackMethod = "productServiceFallback")
    public Sale createSale(Sale sale) {
        String url = productApiUrl + "/" + sale.getProductId();
        ProductDTO product = getProductById(url);

        sale.setTotal(product.getPrice() * sale.getQuantity());
        return saleRepository.save(sale);
    }

    private ProductDTO getProductById(String url) {
        ResponseEntity<ProductDTO> response = restTemplate.getForEntity(url, ProductDTO.class);
        ProductDTO product = response.getBody();

        if (product == null) {
            throw new EntityNotFoundException("El producto no existe en el sistema");
        }
        return product;
    }

    // Fallback
    public Sale productServiceFallback(Sale sale, Throwable ex) {
        // Aquí puedes decidir:
        // - Lanzar una excepción controlada
        // - Crear un "sale" con total = 0
        // - Registrar alerta/log
        System.out.println("Fallo el servicio de productos: " + ex.getMessage());
        sale.setTotal(0.0); // fallback temporal
        return sale;
    }
}
