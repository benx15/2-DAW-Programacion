package apirest.pedidos.modelo.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "lineas_pedido")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class LineaPedido {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY )
	@Column(name = "numero_orden")
	private long numeroOrden;
	@ManyToOne
	@JoinColumn(name = "id_producto")
	private Producto producto;
	private Integer cantidad;
	@Column(name = "precio_unitario")
	private Double precioUnitario;
	@ManyToOne
	@JoinColumn(name = "id_pedido")
	private Pedido pedido;
}
