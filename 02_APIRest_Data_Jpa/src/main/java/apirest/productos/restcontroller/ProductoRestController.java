package apirest.productos.restcontroller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import apirest.productos.modelo.dto.ProductoDto;
import apirest.productos.modelo.entities.Producto;
import apirest.productos.modelo.service.FamiliaService;
import apirest.productos.modelo.service.ProductoService;

@RestController
@RequestMapping("/productos")
public class ProductoRestController {
	
	@Autowired
	private ProductoService productoService;
	@Autowired
	private FamiliaService familiaService;
	
	@GetMapping("/")
	public List<Producto> todos(){
		return productoService.todos();
		
	}
	@GetMapping("/{idProducto}")
	public Producto uno(@PathVariable int idProducto){
		return productoService.buscarUno(idProducto);

	}
	
	@PostMapping("/alta")
	public ResponseEntity<?> insert(@RequestBody ProductoDto productoDto) {

		productoDto.setFechaAlta(LocalDate.now());
		Producto producto = productoDto.convertirAProducto(productoDto);
		producto.setFamilia(familiaService.buscarUna(productoDto.getIdFamilia()));
		System.out.println("EL PRODUCTO TIENE: " + producto);
	
		if (productoService.insertOne(producto) != null) {
			return new ResponseEntity<Producto>(producto, HttpStatusCode.valueOf(201));
		}else {
			return new ResponseEntity<String>("No se ha podido insertar", HttpStatusCode.valueOf(400));
		}

	}
}
