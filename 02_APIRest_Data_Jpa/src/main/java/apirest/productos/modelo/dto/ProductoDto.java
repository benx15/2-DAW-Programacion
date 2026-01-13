package apirest.productos.modelo.dto;

import java.time.LocalDate;

import apirest.productos.modelo.entities.Producto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder


public class ProductoDto {
	
	private int idProducto;
	private String descripcion;
	private String marca;
	private Double precioUnitario;
	private Integer stock;
	private LocalDate fechaAlta;
	private int idFamilia;
	
	public Producto convertirAProducto(ProductoDto productoDto) {
		
		Producto p = new Producto();
		p.setDescripcion(productoDto.getDescripcion());
		p.setFechaAlta(productoDto.getFechaAlta());
		p.setIdProducto(productoDto.getIdProducto());
		p.setMarca(productoDto.getMarca());
		p.setPrecioUnitario(productoDto.getPrecioUnitario());
		p.setStock(productoDto.getStock());
		//p.setFamilia(familiaService.buscarUna(productoDto.getIdFamilia()));
		
		return p;
		

	}
}
