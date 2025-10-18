package com.jpa.modelo;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name="tbl_producto2")
public class TblProductoT2 {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int idProductoT2;
	private String nombreT2;
	private double precioT2;
	private double cantidadT2;
	private String nroLoteT2;
	private String descripcionT2;
	private String estadoT2;
	private Date fechavencimT2;
	private Date fechafabriT2;
	
	public TblProductoT2(int idProductoT2, String nombreT2, double precioT2, double cantidadT2, String nroLoteT2,
			String descripcionT2, String estadoT2, Date fechavencimT2, Date fechafabriT2) {
		super();
		this.idProductoT2 = idProductoT2;
		this.nombreT2 = nombreT2;
		this.precioT2 = precioT2;
		this.cantidadT2 = cantidadT2;
		this.nroLoteT2 = nroLoteT2;
		this.descripcionT2 = descripcionT2;
		this.estadoT2 = estadoT2;
		this.fechavencimT2 = fechavencimT2;
		this.fechafabriT2 = fechafabriT2;
	}

	public TblProductoT2() {
	}

	public int getIdProductoT2() {
		return idProductoT2;
	}

	public void setIdProductoT2(int idProductoT2) {
		this.idProductoT2 = idProductoT2;
	}

	public String getNombreT2() {
		return nombreT2;
	}

	public void setNombreT2(String nombreT2) {
		this.nombreT2 = nombreT2;
	}

	public double getPrecioT2() {
		return precioT2;
	}

	public void setPrecioT2(double precioT2) {
		this.precioT2 = precioT2;
	}

	public double getCantidadT2() {
		return cantidadT2;
	}

	public void setCantidadT2(double cantidadT2) {
		this.cantidadT2 = cantidadT2;
	}

	public String getNroLoteT2() {
		return nroLoteT2;
	}

	public void setNroLoteT2(String nroLoteT2) {
		this.nroLoteT2 = nroLoteT2;
	}

	public String getDescripcionT2() {
		return descripcionT2;
	}

	public void setDescripcionT2(String descripcionT2) {
		this.descripcionT2 = descripcionT2;
	}

	public String getEstadoT2() {
		return estadoT2;
	}

	public void setEstadoT2(String estadoT2) {
		this.estadoT2 = estadoT2;
	}

	public Date getFechavencimT2() {
		return fechavencimT2;
	}

	public void setFechavencimT2(Date fechavencimT2) {
		this.fechavencimT2 = fechavencimT2;
	}

	public Date getFechafabriT2() {
		return fechafabriT2;
	}

	public void setFechafabriT2(Date fechafabriT2) {
		this.fechafabriT2 = fechafabriT2;
	}
	
	
}
