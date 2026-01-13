package apirest.pedidos.modelo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import apirest.pedidos.modelo.entities.Producto;
import apirest.pedidos.repository.ProductoRepository;

@Service
public class ProductoServiceImplJpaMy8 implements ProductoService {
	
	@Autowired
	private ProductoRepository prepo;

	@Override
	public Producto buscarUna(long idProducto) {
		// TODO Auto-generated method stub
		return prepo.findById(idProducto).orElse(null);
	}

	@Override
	public List<Producto> todas() {
		// TODO Auto-generated method stub
		return prepo.findAll();
	}

	@Override
	public Producto insertOne(Producto producto) {
		if (buscarUna(producto.getIdProducto()) == null) {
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
	public Producto modificarUno(Producto producto) {
		if (buscarUna(producto.getIdProducto()) != null) {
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
	public int eliminarUna(long idProducto) {
		if (buscarUna(idProducto) != null) {
			try {
				 prepo.deleteById(idProducto);
				return 1;
			}catch(Exception e) {
				return -1; 
			}
		}else {
			return 0;
		}
	}

	@Override
	public List<Producto> porStockMenor(Integer stock) {
		return prepo.findByStockLessThan(stock);
	}

	@Override
	public List<Producto> porIdCategoria(Long idCategoria) {
		return prepo.findByCategoriaIdCategoria(idCategoria);
	}

	

	

}
