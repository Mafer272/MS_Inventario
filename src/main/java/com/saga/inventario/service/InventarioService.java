package com.saga.inventario.service;
import com.saga.inventario.model.Inventario;
import com.saga.inventario.repository.InventarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
@Service
public class InventarioService {
    private final InventarioRepository repository;
    public InventarioService(InventarioRepository repository) {
        this.repository = repository;
    }
    public Inventario reservarStock(String idProducto, int cantidad) {
        Inventario item = repository.findById(idProducto)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
        if (item.getStock() < cantidad) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Stock insuficiente. Disponible: " + item.getStock());
        }
        item.setStock(item.getStock() - cantidad);
        repository.save(item);
        System.out.println("[MS-INVENTARIO] Stock reservado para " + idProducto + ". Restante: " + item.getStock());
        return item;
    }
    public Inventario liberarStock(String idProducto, int cantidad) {
        Inventario item = repository.findById(idProducto)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
        item.setStock(item.getStock() + cantidad);
        repository.save(item);
        System.out.println("[MS-INVENTARIO] COMPENSACION: Stock liberado para " + idProducto + ". Actual: " + item.getStock());
        return item;
    }
}