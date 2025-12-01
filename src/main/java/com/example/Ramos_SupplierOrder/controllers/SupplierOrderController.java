package com.example.Ramos_SupplierOrder.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Ramos_SupplierOrder.models.SupplierOrder;
import com.example.Ramos_SupplierOrder.services.SupplierOrderService;

@RestController
@RequestMapping("/supplier-orders")
public class SupplierOrderController {
    @Autowired
    private SupplierOrderService supplierOrderService;

    @GetMapping
    public ResponseEntity<List<SupplierOrder>> listar() {
        return ResponseEntity.ok(supplierOrderService.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupplierOrder> buscarPorId(@PathVariable Long id) {
        Optional<SupplierOrder> libroOptional = supplierOrderService.buscarPorId(id);
        if (libroOptional.isPresent()) {
            return ResponseEntity.ok(libroOptional.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<SupplierOrder> crear(@RequestBody SupplierOrder supplierOrder) {
        SupplierOrder supplierOrderDB = supplierOrderService.guardar(supplierOrder);
        return ResponseEntity.status(HttpStatus.CREATED).body(supplierOrderDB);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SupplierOrder> editar(@RequestBody SupplierOrder supplierOrder, @PathVariable Long id) {
        Optional<SupplierOrder> supplierOrderOptional = supplierOrderService.buscarPorId(id);
        if (supplierOrderOptional.isPresent()) {
            SupplierOrder supplierOrderDB = supplierOrderOptional.get();
            supplierOrderDB.setOrderNumber(supplierOrder.getOrderNumber());
            supplierOrderDB.setSupplierName(supplierOrder.getSupplierName());
            supplierOrderDB.setTotalAmount(supplierOrder.getTotalAmount());
            supplierOrderDB.setStatus(supplierOrder.getStatus());
            return ResponseEntity.ok(supplierOrderService.guardar(supplierOrderDB));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<SupplierOrder> supplierOrderOptional = supplierOrderService.buscarPorId(id);
        if (supplierOrderOptional.isPresent()) {
            supplierOrderService.eliminarPorId(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }


}
