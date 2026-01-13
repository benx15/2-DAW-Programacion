package apirest.productos.modelo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import apirest.productos.modelo.entities.Producto;
import apirest.productos.repository.ProductoRepository;

@Service
public class ProductoServiceImplJpaMy8 implements ProductoService{

	@Autowired
	private ProductoRepository prepo;
	@Override
	public Producto buscarUno(int idProducto) {
		// TODO Auto-generated method stub
		return prepo.findById(idProducto).orElse(null);
	}

	@Override
	public List<Producto> todos() {
		// TODO Auto-generated method stub
		return prepo.findAll();
	}

	@Override
	public Producto insertOne(Producto producto) {
		if (buscarUno(producto.getIdProducto())==null ){
			try {
				return prepo.save(producto);
			}catch(Exception e) {
				e.printStackTrace();
				return null; 
			}
		}else {
			return null;
		}
	}

	@Override
	public Producto modificarUno(Producto producto) {
		if (buscarUno(producto.getIdProducto()) != null) {
			try {
				return prepo.save(producto);
			}catch(Exception e) {
				return null; 
			}
		}else {
			return null;
		}
	}

	@Override
	public int eliminarProducto(int idProducto) {
		if (buscarUno(idProducto) != null) {
			try {
				 prepo.deleteById(idProducto);;
				return 1;
			}catch(Exception e) {
				return -1; 
			}
		}else {
			return 0;
		}
	}

}
