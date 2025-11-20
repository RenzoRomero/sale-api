package com.tecylab.sale_api.repository;

import com.tecylab.sale_api.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository extends JpaRepository<Sale, Long> {
}
