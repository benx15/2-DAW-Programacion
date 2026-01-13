package apirest.pedidos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import apirest.pedidos.modelo.entities.Pedido;


public interface PedidosRepository extends JpaRepository<Pedido, Long> {
	
	@Query("  from  Pedido p join p.cliente u")
	public List<Pedido> buscarClientes();
	
}
