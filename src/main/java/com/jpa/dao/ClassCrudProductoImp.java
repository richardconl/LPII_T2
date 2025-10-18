package com.jpa.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.jpa.interfaces.IProducto;
import com.jpa.modelo.TblProductoT2;

public class ClassCrudProductoImp implements IProducto{

	public void registrarProducto(TblProductoT2 tblproducto) {
		// TODO Auto-generated method stub
		EntityManagerFactory  conex=Persistence.createEntityManagerFactory("LPII_T2_CONDORILUQUERICHARD");

			EntityManager em=conex.createEntityManager();

			em.getTransaction().begin();

			em.persist(tblproducto);
			//confirmamos
			em.getTransaction().commit();
			//cerramos
			em.close();
	}

	public void actualizarProducto(TblProductoT2 tblproducto) {
		// TODO Auto-generated method stub
		EntityManagerFactory  conex=Persistence.createEntityManagerFactory("LPII_T2_CONDORILUQUERICHARD");

		EntityManager em=conex.createEntityManager();

		em.getTransaction().begin();

		em.merge(tblproducto);
		//confirmamos
		em.getTransaction().commit();
		//cerramos
		em.close();
	}

	public void eliminarProducto(TblProductoT2 tblproducto) {
		// TODO Auto-generated method stub
		EntityManagerFactory  conex=Persistence.createEntityManagerFactory("LPII_T2_CONDORILUQUERICHARD");

			EntityManager em=conex.createEntityManager();

			em.getTransaction().begin();

			TblProductoT2 elim=em.merge(tblproducto);

			em.remove(elim);

			System.out.println("Dato eliminado de la BD");
			//confirmamos
			em.getTransaction().commit();
			//cerramos
			em.close();
	}

	public List<TblProductoT2> listadoProducto() {
		// TODO Auto-generated method stub
		EntityManagerFactory conex=Persistence.createEntityManagerFactory("LPII_T2_CONDORILUQUERICHARD");

		EntityManager em=conex.createEntityManager();

		em.getTransaction().begin();

		List<TblProductoT2> listado=em.createQuery("select e from TblProductoT2 e",TblProductoT2.class).getResultList();
		//confirmamos...
		em.getTransaction().commit();
		//cerramos
		em.close();
		//retornamos el listado...
		return listado;
	}

	public TblProductoT2 buscarProducto(TblProductoT2 tblproducto) {
		// TODO Auto-generated method stub
		return null;
	}

}
