package apirest.pedidos.modelo.dto;

import apirest.pedidos.modelo.entities.Producto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class ProductoDto {
	private long idProducto;
	private String nombre;
	private double precio;
	private Integer stock;
	private int idCategoria;
	
	public Producto convertirAProducto(ProductoDto productoDto) {
		Producto p = new Producto();
		p.setIdProducto(productoDto.getIdProducto());
		p.setNombre(productoDto.getNombre());
		p.setPrecio(productoDto.getPrecio());
		p.setStock(productoDto.getStock());
		
		return p;
	}
}
