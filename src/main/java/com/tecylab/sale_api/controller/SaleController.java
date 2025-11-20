package com.tecylab.sale_api.controller;

import com.tecylab.sale_api.dto.SaleCreateDTO;
import com.tecylab.sale_api.mapper.SaleMapper;
import com.tecylab.sale_api.model.Sale;
import com.tecylab.sale_api.service.SaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sale")
@RequiredArgsConstructor
public class SaleController {

    private final SaleService saleService;
    private final SaleMapper saleMapper;

    @GetMapping
    public List<Sale> getAllSales() {
        return saleService.getAllSales();
    }

    @PostMapping
    public ResponseEntity<Sale> createSale(@RequestBody SaleCreateDTO saleCreateDTO) {
        Sale sale = saleMapper.toEntity(saleCreateDTO);
        return ResponseEntity.ok(saleService.createSale(sale));
    }

}
