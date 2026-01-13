package apirest.pedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import apirest.pedidos.modelo.entities.Usuario;
import java.util.List;
import java.time.LocalDate;



public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
	
	public List<Usuario> findByEmailContains(String email);
	
	public List<Usuario> findByFechaRegistroAfter(LocalDate fecha);

}
