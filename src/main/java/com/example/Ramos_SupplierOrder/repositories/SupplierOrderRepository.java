package com.example.Ramos_SupplierOrder.repositories;

import org.springframework.data.repository.CrudRepository;

import com.example.Ramos_SupplierOrder.models.SupplierOrder;

import jakarta.transaction.Transactional;

@Transactional
public interface SupplierOrderRepository extends CrudRepository<SupplierOrder, Long> {
    
}
