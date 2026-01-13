package apirest.productos.restcontroller;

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

import apirest.productos.modelo.entities.Familia;
import apirest.productos.modelo.service.FamiliaService;

@RestController
@RequestMapping("/familias")
public class FamiliaRestController {
	@Autowired
	private FamiliaService fserv;
	
	
	@GetMapping("/{idFamilia}")
	
	public Familia  buscarUna(@PathVariable int idFamilia) {
		return fserv.buscarUna(idFamilia);
	}
	
	@GetMapping("/mayorQue/{idFamilia}")
	public  List<Familia> buscarPorMayorQue(@PathVariable int idFamilia){
		return fserv.porIdMayor(idFamilia);
	}
	
	@PostMapping("/alta")
	public Familia alta(@RequestBody Familia familia ) {
		return fserv.insertOne(familia);
	}
	@GetMapping("/todas")
	public List<Familia> todas(){
		return fserv.todas();
	}
	@PutMapping("/modificar")
	public Familia update(@RequestBody Familia familia ) {
		return fserv.modificarUno(familia);
	}
	@DeleteMapping("/{idFamilia}")
	public String delete(@PathVariable int idFamilia) {
		
		switch(fserv.eliminarFamilia(idFamilia)) {
			case 1: 
				return "Familia eliminada";
			case 0:
				return "Familia no existe";
			default:
				return "No puedes eliminar esta familia porque tienes productos asociados";
		}
	}

}
