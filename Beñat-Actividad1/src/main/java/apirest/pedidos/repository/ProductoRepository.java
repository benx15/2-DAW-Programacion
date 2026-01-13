package apirest.pedidos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import apirest.pedidos.modelo.entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

	public List<Producto> findByStockLessThan(Integer stock);
	
	public List<Producto> findByCategoriaIdCategoria(Long idCategoria);
}
