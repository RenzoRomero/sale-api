package com.tecylab.sale_api.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SaleCreateDTO {

    private Long productId;
    private Integer quantity;
    private String customerName;
}
