package com.example.Ramos_SupplierOrder.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Ramos_SupplierOrder.models.SupplierOrder;
import com.example.Ramos_SupplierOrder.repositories.SupplierOrderRepository;

import jakarta.transaction.Transactional;

@Service
public class SupplierOrderServiceImpl implements SupplierOrderService {

    @Autowired
    private SupplierOrderRepository supplierOrderRepository;

    @Override
    @Transactional
    public List<SupplierOrder> buscarTodos() {
        return (List<SupplierOrder>) supplierOrderRepository.findAll();
    }

    @Override
    @Transactional
    public Optional<SupplierOrder> buscarPorId(Long id) {
        return supplierOrderRepository.findById(id); 
    }

    @Override
    @Transactional
     public SupplierOrder guardar(SupplierOrder supplierOrder) {
        return supplierOrderRepository.save(supplierOrder); 
    }


    @Override
    @Transactional
    public void eliminarPorId(Long id) {
        supplierOrderRepository.deleteById(id);
    }

}
