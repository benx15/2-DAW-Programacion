package apirest.pedidos.restcontroller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import apirest.pedidos.modelo.entities.Pedido;
import apirest.pedidos.modelo.service.PedidosService;

@RestController
@RequestMapping("/pedidos")
public class PedidosRestController {	
	
	@Autowired
	private PedidosService pserv;
	
	@GetMapping("/clientes")
	public List<Pedido> buscarPorCliente(){
		return pserv.porCliente();
		
	}
	
	


}
