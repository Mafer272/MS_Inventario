package com.saga.inventario;
import com.saga.inventario.model.Inventario;
import com.saga.inventario.repository.InventarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
@Component
public class DataInitializer implements CommandLineRunner {
    private final InventarioRepository repository;
    public DataInitializer(InventarioRepository repository) {
        this.repository = repository;
    }
    @Override
    public void run(String... args) {
        repository.save(new Inventario("PROD-1", 100));
        repository.save(new Inventario("PROD-2", 50));
        repository.save(new Inventario("PROD-3", 10));
        System.out.println("[MS-INVENTARIO] Productos cargados.");
    }
}