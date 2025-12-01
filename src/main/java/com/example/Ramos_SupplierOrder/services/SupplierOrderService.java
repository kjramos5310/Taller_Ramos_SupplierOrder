package com.example.Ramos_SupplierOrder.services;

import java.util.List;
import java.util.Optional;

import com.example.Ramos_SupplierOrder.models.SupplierOrder;

public interface SupplierOrderService {
    List<SupplierOrder> buscarTodos();
    Optional<SupplierOrder> buscarPorId(Long id);
    SupplierOrder guardar(SupplierOrder supplierOrder);
    void eliminarPorId(Long id);
}
