package apirest.pedidos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import apirest.pedidos.modelo.entities.LineaPedido;

public interface LineaPedidoRepository extends JpaRepository<LineaPedido, Long> {
	
	public List<LineaPedido> findByPedidoIdPedido(Long idPedido);
	
	
}
