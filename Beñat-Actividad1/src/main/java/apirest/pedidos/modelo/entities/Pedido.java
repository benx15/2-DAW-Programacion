package apirest.pedidos.modelo.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pedidos")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Pedido {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY )
	@Column(name = "id_pedido")
	private long idPedido;
	@ManyToOne
	@JoinColumn(name = "id_usuario")
	private Usuario cliente;
	@Temporal(TemporalType.DATE)
	private LocalDate fecha;

}
