package com.eb.gerenciamentopedidos.repository;

import com.eb.gerenciamentopedidos.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
