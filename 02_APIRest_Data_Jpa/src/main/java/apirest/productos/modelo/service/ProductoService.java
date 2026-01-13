package apirest.productos.modelo.service;

import java.util.List;


import apirest.productos.modelo.entities.Producto;

public interface ProductoService {
	Producto buscarUno(int idProducto);
	List<Producto> todos();
	Producto insertOne(Producto producto);
	Producto modificarUno(Producto producto);
	int eliminarProducto(int idProducto);
	
}
