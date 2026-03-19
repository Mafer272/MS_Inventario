package com.saga.inventario.repository;
import com.saga.inventario.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface InventarioRepository extends JpaRepository<Inventario, String> {}