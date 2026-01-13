package apirest.pedidos.modelo.dto;

import apirest.pedidos.modelo.entities.LineaPedido;
import apirest.pedidos.modelo.service.PedidosService;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder

public class LineaPedidoDto {
	private long numeroOrden;
	private long idProducto;
	private Integer cantidad;
	private Double precioUnitario;
	private long idPedido;
	
	private PedidosService pserv;
	
	public LineaPedido convertirALineaPedido(LineaPedidoDto lpdto) {
		
		
		LineaPedido lp = new LineaPedido();
		lp.setNumeroOrden(lpdto.getNumeroOrden());
		lp.setCantidad(lpdto.getCantidad());
		lp.setPrecioUnitario(lpdto.getPrecioUnitario());
		lp.setPedido(pserv.buscarUno(lpdto.getIdPedido()));
		
		return lp;
		
	}
}
