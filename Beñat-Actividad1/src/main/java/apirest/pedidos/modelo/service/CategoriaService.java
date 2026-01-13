package apirest.pedidos.modelo.service;

import java.util.List;

import apirest.pedidos.modelo.entities.Categoria;

public interface CategoriaService {
	Categoria buscarUna(long idCategoria);
	List<Categoria> todas();
	Categoria insertOne(Categoria categoria);
	Categoria modificarUno(Categoria categoria);
	int eliminarUna(long idCategoria);

}
