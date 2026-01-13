package apirest.saludo.restcontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Saludo {
	
	@GetMapping("/saludo") 
	public String saludar() {
		return ("Hola me llamo Tomasin y soy tu profe  ");
	}
	
	@GetMapping("/saludo/parametros") 
	
	public String saludarParametros(@RequestParam String nombre, @RequestParam int edad) {
		return ("Hola te llamas " + nombre + " y tu edad es : " +edad);
	}
	
	@GetMapping("/saludo/variables/{nombre}/{edad}") 
	
	public String saludarVariablesPath(@PathVariable String nombre, @PathVariable int edad) {
		return ("Hola te llamas desde el path variable: " + nombre + " y tu edad es : " +edad);
	}
	
}
