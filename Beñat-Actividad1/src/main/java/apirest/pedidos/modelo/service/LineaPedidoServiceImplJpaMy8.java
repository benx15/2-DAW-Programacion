package apirest.pedidos.modelo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import apirest.pedidos.modelo.entities.LineaPedido;
import apirest.pedidos.repository.LineaPedidoRepository;



@Service
public class LineaPedidoServiceImplJpaMy8 implements LineaPedidoService {

	@Autowired
	private LineaPedidoRepository lprepo;

	@Override
	public double importeTotal(long idPedido) {
		List<LineaPedido> lineas =  lprepo.findByPedidoIdPedido(idPedido);
		
		double total =0;
		
		for(LineaPedido linea : lineas) {
			total+= linea.getCantidad() * linea.getPrecioUnitario();
		}
		
		return total;
		
	}
}
