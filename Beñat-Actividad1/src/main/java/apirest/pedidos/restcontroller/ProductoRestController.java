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


import apirest.pedidos.modelo.entities.Producto;

import apirest.pedidos.modelo.service.ProductoService;

@RestController
@RequestMapping("/productos")
public class ProductoRestController {
	@Autowired
	private ProductoService pserv;
	
	
	@GetMapping
	public List<Producto> todas(){
		return pserv.todas();
	}
	
	@GetMapping("/{idProducto}")
	public Producto buscarUna(@PathVariable long idProducto) {
		return pserv.buscarUna(idProducto);
	}
	
	@PostMapping
	public Producto alta(@RequestBody Producto producto) {
		return pserv.insertOne(producto);
	}
	
	@PutMapping("/")
	public Producto modificar(@RequestBody Producto producto) {
		return pserv.modificarUno(producto);
	}
	
	@DeleteMapping("/{idProducto}")
	public String eliminaUna(@PathVariable long idProducto ) {
		switch(pserv.eliminarUna(idProducto)) {
		case 1:
			return "Producto elminado";
		case 0:
			return "Producto no existe";
		default:
			return "No puedes eliminar este Producto";
		}
	}
	
	@GetMapping("/stock-menor/{stock}")
	public List<Producto> stockMenor(@PathVariable Integer stock){
		return pserv.porStockMenor(stock);
		
	}
	
	@GetMapping("/por-categoria/{idCategoria}")
	public List<Producto> porCategoria (@PathVariable Long idCategoria){
		return pserv.porIdCategoria(idCategoria);
		
	}
	
}
