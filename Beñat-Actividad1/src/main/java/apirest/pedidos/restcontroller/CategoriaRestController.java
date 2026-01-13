package apirest.pedidos.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import apirest.pedidos.modelo.entities.Categoria;
import apirest.pedidos.modelo.service.CategoriaService;

@RestController
@RequestMapping("/categorias")
public class CategoriaRestController {
	@Autowired
	private CategoriaService cserv;
	
	@GetMapping
	public List<Categoria> todas(){
		return cserv.todas();
	}
	@GetMapping("/{idCategoria}")
	public Categoria buscarUna(@PathVariable long idCategoria) {
		return cserv.buscarUna(idCategoria);
	}
	@PostMapping
	public Categoria alta(@RequestBody Categoria categoria) {
		return cserv.insertOne(categoria);
	}
	@PutMapping("/")
	public Categoria modificar(@RequestBody Categoria categoria) {
		return cserv.modificarUno(categoria);
	}
	@DeleteMapping("/{idCategoria}")
	public String eliminarUna(@PathVariable long idCategoria) {
		switch(cserv.eliminarUna(idCategoria)) {
		case 1: 
			return "Categoria eliminada";
		case 0:
			return "Categoria no existe";
		default:
			return "No puedes eliminar esta Categoria ";
		}
	}
}
