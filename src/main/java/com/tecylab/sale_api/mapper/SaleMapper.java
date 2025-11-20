package com.tecylab.sale_api.mapper;

import com.tecylab.sale_api.dto.SaleCreateDTO;
import com.tecylab.sale_api.dto.SaleDTO;
import com.tecylab.sale_api.model.Sale;
import org.springframework.stereotype.Component;

@Component
public class SaleMapper {

    public SaleDTO toDTO(Sale sale) {
        return SaleDTO.builder()
                .id(sale.getId())
                .productId(sale.getProductId())
                .quantity(sale.getQuantity())
                .customerName(sale.getCustomerName())
                .build();
    }

    public Sale toEntity(SaleCreateDTO saleCreateDTO) {
        return Sale.builder()
                .productId(saleCreateDTO.getProductId())
                .quantity(saleCreateDTO.getQuantity())
                .customerName(saleCreateDTO.getCustomerName())
                .build();
    }
}
