package com.sweetsugar.sweetsugar.repository;

import com.sweetsugar.sweetsugar.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository  extends JpaRepository<Producto, Long> {
}
