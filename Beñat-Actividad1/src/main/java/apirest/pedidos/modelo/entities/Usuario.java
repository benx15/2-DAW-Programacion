package apirest.pedidos.modelo.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="usuarios")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Usuario {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY )
	@Column(name = "id_usuario")
	private long idUsuario;
	private String nombre;
	private String email;
	private String password;
	private Integer enabled;
	private String rol ;
	@Column(name="fecha_registro")
	@Temporal(TemporalType.DATE)
	private LocalDate fechaRegistro;

}
