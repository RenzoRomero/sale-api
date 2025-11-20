package com.tecylab.sale_api.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SaleDTO {

    private Long id;
    private Long productId;
    private Integer quantity;
    private String customerName;
}
