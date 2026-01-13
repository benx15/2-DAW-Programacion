package apirest.pedidos.modelo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import apirest.pedidos.modelo.entities.Pedido;
import apirest.pedidos.repository.PedidosRepository;

@Service
public class PedidosServiceImplJpaMy8 implements PedidosService {
	@Autowired
	private PedidosRepository perepo;

	@Override
	public List<Pedido> porCliente() {
		return perepo.buscarClientes();
	}

	@Override
	public List<Pedido> todos() {
		return perepo.findAll();
	}

	@Override
	public Pedido buscarUno(long idPedido) {
		return perepo.findById(idPedido).orElse(null);
	}

	

}
