package com.saga.inventario.controller;
import com.saga.inventario.model.Inventario;
import com.saga.inventario.repository.InventarioRepository;
import com.saga.inventario.service.InventarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/inventario")
public class InventarioController {
    private final InventarioService service;
    private final InventarioRepository repository;
    public InventarioController(InventarioService service, InventarioRepository repository) {
        this.service = service;
        this.repository = repository;
    }
    @GetMapping
    public ResponseEntity<List<Inventario>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }
    @PostMapping("/reservar")
    public ResponseEntity<Map<String, Object>> reservar(@RequestBody Map<String, Object> request) {
        String idProducto = request.get("idProducto").toString();
        int cantidad = Integer.parseInt(request.get("cantidad").toString());
        Inventario resultado = service.reservarStock(idProducto, cantidad);
        return ResponseEntity.ok(Map.of("status", "RESERVADO", "idProducto", idProducto, "stockRestante", resultado.getStock()));
    }
    @PostMapping("/liberar")
    public ResponseEntity<Map<String, Object>> liberar(@RequestBody Map<String, Object> request) {
        String idProducto = request.get("idProducto").toString();
        int cantidad = Integer.parseInt(request.get("cantidad").toString());
        Inventario resultado = service.liberarStock(idProducto, cantidad);
        return ResponseEntity.ok(Map.of("status", "LIBERADO", "idProducto", idProducto, "stockActual", resultado.getStock()));
    }
}