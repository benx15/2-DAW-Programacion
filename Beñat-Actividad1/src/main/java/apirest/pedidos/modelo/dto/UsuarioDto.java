package apirest.pedidos.modelo.dto;

import java.time.LocalDate;

import apirest.pedidos.modelo.entities.Usuario;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class UsuarioDto {
	
	private long idUsuario;
	private String nombre;
	private String email;
	private String password;
	private Integer enabled;
	private String rol ;
	private LocalDate fechaRegistro;
	
	public Usuario convertirADto(UsuarioDto usuariodto) {
		Usuario u = new Usuario();
		u.setIdUsuario(usuariodto.getIdUsuario());
		u.setNombre(usuariodto.getNombre());
		u.setEmail(usuariodto.getEmail());
		u.setPassword(usuariodto.getPassword());
		u.setEnabled(usuariodto.getEnabled());
		u.setRol(usuariodto.getRol());
		u.setFechaRegistro(usuariodto.getFechaRegistro());
		
		return u;
	}
	
}
