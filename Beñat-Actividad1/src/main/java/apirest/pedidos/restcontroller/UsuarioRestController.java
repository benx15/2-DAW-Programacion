package apirest.pedidos.restcontroller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import apirest.pedidos.modelo.entities.Usuario;
import apirest.pedidos.modelo.service.UsuarioService;

@RestController
@RequestMapping("/clientes")
public class UsuarioRestController {
	@Autowired
	private UsuarioService userv;
	
	@GetMapping("/por-email/{email}")
	public List<Usuario> porEmail(@PathVariable String email){
		return userv.porEmail(email);
		
	}
	
	@GetMapping("/despues-fecha/{fecha}")
	public List<Usuario> porFecha(@PathVariable LocalDate fecha){
		return userv.porFecha(fecha);
		
	}
}
