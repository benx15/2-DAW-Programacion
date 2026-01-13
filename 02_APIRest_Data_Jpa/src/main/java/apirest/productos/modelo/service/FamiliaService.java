package apirest.productos.modelo.service;

import java.util.List;

import apirest.productos.modelo.entities.Familia;

public interface FamiliaService  {
	
	Familia buscarUna(int idFamilia);
	List<Familia> todas();
	List<Familia> porIdMayor(int idFamilia);
	Familia insertOne(Familia familia);
	Familia modificarUno(Familia familia);
	int eliminarFamilia(int idFamilia);
	
}
