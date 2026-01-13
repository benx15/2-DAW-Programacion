package apirest.pedidos.modelo.service;

import java.util.List;

import apirest.pedidos.modelo.entities.Pedido;


public interface PedidosService {
	List<Pedido> porCliente();
	List<Pedido> todos();
	Pedido buscarUno(long idPedido);

}
