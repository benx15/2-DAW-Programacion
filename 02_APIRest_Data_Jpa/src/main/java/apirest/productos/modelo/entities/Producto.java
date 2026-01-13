package apirest.productos.modelo.entities;

import java.time.LocalDate;
import java.util.Objects;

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

@Entity
@Table(name="productos")
public class Producto {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_producto")
	private int idProducto;
	private String descripcion;
	private String marca;
	@Column(name="precio_unitario")
	private Double precioUnitario;
	private Integer stock;
	@Column(name="fecha_alta")
	@Temporal(TemporalType.DATE)
	private LocalDate fechaAlta;
	@ManyToOne
	@JoinColumn(name="id_familia")
	private Familia familia;
	
	public Producto() {
		// TODO Auto-generated constructor stub
	}

	public Producto(int idProducto, String descripcion, String marca, Double precioUnitario, Integer stock,
			LocalDate fechaAlta, Familia familia) {
		super();
		this.idProducto = idProducto;
		this.descripcion = descripcion;
		this.marca = marca;
		this.precioUnitario = precioUnitario;
		this.stock = stock;
		this.fechaAlta = fechaAlta;
		this.familia = familia;
	}

	public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public Double getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(Double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	public LocalDate getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public Familia getFamilia() {
		return familia;
	}

	public void setFamilia(Familia familia) {
		this.familia = familia;
	}

	@Override
	public int hashCode() {
		return Objects.hash(idProducto);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Producto))
			return false;
		Producto other = (Producto) obj;
		return Objects.equals(idProducto, other.idProducto);
	}
	
	
	
	@Override
	public String toString() {
		return "Productos [idProducto=" + idProducto + ", descripcion=" + descripcion + ", marca=" + marca
				+ ", precioUnitario=" + precioUnitario + ", stock=" + stock + ", fechaAlta=" + fechaAlta + ", idFamilia="
				+ familia + "]";
	}

	public void aumentarStock(int cantidad) {
		stock +=cantidad;
	}
	public void disminuirStock(int cantidad) {
		if(cantidad <= stock)
		stock -=cantidad;
	}
	
	

}
