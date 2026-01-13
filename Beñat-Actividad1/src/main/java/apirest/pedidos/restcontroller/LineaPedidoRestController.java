package apirest.pedidos.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import apirest.pedidos.modelo.service.LineaPedidoService;

@RestController
@RequestMapping("/lineapedido")
public class LineaPedidoRestController {
	
	@Autowired
	private LineaPedidoService lpserv;
	
	@GetMapping("/venta-producto/{idPedido}")
	public double importeTotal(@PathVariable long idPedido) {
		
		
		return lpserv.importeTotal(idPedido);
	}

}
