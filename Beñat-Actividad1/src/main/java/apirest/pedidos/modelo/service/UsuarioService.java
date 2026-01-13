package apirest.pedidos.modelo.service;

import java.time.LocalDate;
import java.util.List;

import apirest.pedidos.modelo.entities.Usuario;

public interface UsuarioService {

	Usuario buscarUna(long idUsuario);
	List<Usuario> todas();
	Usuario insertOne(Usuario usuario);
	int eliminarUsuario(long idUsuario);
	List<Usuario> porEmail(String email);
	List<Usuario> porFecha(LocalDate fecha);
	
}
