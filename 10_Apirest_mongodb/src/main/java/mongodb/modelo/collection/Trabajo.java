package mongodb.modelo.collection;

import java.time.LocalDate;

import org.springframework.data.mongodb.core.mapping.Field;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class Trabajo {
	
	private String titulo;
	private double salario;
	@Field("fecha_inicio")
	private LocalDate fechaInicio;
	private double bonos;

}
