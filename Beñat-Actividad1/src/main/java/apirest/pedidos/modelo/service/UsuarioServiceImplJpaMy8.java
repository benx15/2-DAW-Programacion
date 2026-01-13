package apirest.pedidos.modelo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import apirest.pedidos.modelo.entities.Usuario;
import apirest.pedidos.repository.UsuarioRepository;

@Service
public class UsuarioServiceImplJpaMy8 implements UsuarioService {
	
	@Autowired
	private UsuarioRepository urepo;

	@Override
	public Usuario buscarUna(long idUsuario) {
		return urepo.findById(idUsuario).orElse(null);
	}

	@Override
	public List<Usuario> todas() {
		return urepo.findAll();
	}

	@Override
	public Usuario insertOne(Usuario usuario) {
		if (buscarUna(usuario.getIdUsuario()) == null) {
			try {
				return urepo.save(usuario);
			}catch(Exception e) {
				return null; 
			}
		}else {
			return null;
		}
	}

	@Override
	public int eliminarUsuario(long idUsuario) {
		if (buscarUna(idUsuario) != null) {
			try {
				 urepo.deleteById(idUsuario);
				return 1;
			}catch(Exception e) {
				return -1; 
			}
		}else {
			return 0;
		}
	}

	@Override
	public List<Usuario> porEmail(String email) {
		return urepo.findByEmailContains(email);
	}

	@Override
	public List<Usuario> porFecha(LocalDate fecha) {
		return urepo.findByFechaRegistroAfter(fecha);
	}

}
