package com.jpa.test;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.jpa.dao.ClassCrudProductoImp;
import com.jpa.modelo.TblProductoT2;

public class TestProducto {

	public static void main(String[] args) throws ParseException {
		// TODO Auto-generated method stub
		ClassCrudProductoImp crud = new ClassCrudProductoImp();
		TblProductoT2 pro = new TblProductoT2();
		SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");
		
		//INSERT DATOS
		pro.setNombreT2("yogurt");
		pro.setPrecioT2(Double.parseDouble("15"));
		pro.setCantidadT2(Double.parseDouble("5"));
		pro.setNroLoteT2("2");
		pro.setDescripcionT2("rico yogurt");
		pro.setEstadoT2("vencido");
		Date fechaFabricacion = f.parse("17/10/2025");
		Date fechaVencimiento = f.parse("17/10/2028");
		pro.setFechafabriT2(fechaFabricacion);
		pro.setFechavencimT2(fechaVencimiento);
		
		//invocamos el metodo registrar...
		crud.registrarProducto(pro);
		//enviamos mensaje por pantalla
		System.out.println("datos registrados en BD ****");
		
		//ELIMINAR DATOS
		/*pro.setIdProductoT2(1);
		//invocamos el metodo eliminar...
		crud.eliminarProducto(pro);*/
		
		//LISTAR PRODUCTOS
		/*List<TblProductoT2> listaproductos = crud.listadoProducto();
		for(TblProductoT2 lista:listaproductos){
			//imprimimos por pantalla
			System.out.println("Nombre: "+lista.getNombreT2()+
					" Precio: "+lista.getPrecioT2()+" Cantidad: "+
					lista.getCantidadT2()+ " NroLote: "+lista.getNroLoteT2()+
					" Descripcion: "+lista.getDescripcionT2()
				+" Estado: "+lista.getEstadoT2()+
					" Fecha Fabricacion: "+f.format(lista.getFechafabriT2()) + 
					f.format(lista.getFechavencimT2()));
		}*/
	}

}
