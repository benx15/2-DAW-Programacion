package apirest.pedidos.modelo.service;

import java.util.List;

import apirest.pedidos.modelo.entities.Producto;



public interface ProductoService {
	Producto buscarUna(long idProducto);
	List<Producto> todas();
	Producto insertOne(Producto producto);
	Producto modificarUno(Producto producto);
	int eliminarUna(long idProducto);
	List<Producto> porStockMenor(Integer stock); 
	List<Producto> porIdCategoria(Long idCategoria);

}
