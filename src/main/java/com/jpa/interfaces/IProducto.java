package com.jpa.interfaces;

import java.util.List;

import com.jpa.modelo.TblProductoT2;

public interface IProducto {

	void registrarProducto(TblProductoT2 tblproducto);
	void actualizarProducto(TblProductoT2 tblproducto);
	void eliminarProducto(TblProductoT2 tblproducto);
	List<TblProductoT2> listadoProducto();
	TblProductoT2 buscarProducto(TblProductoT2 tblproducto);
}
