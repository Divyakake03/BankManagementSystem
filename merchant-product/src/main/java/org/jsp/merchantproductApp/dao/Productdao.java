package org.jsp.merchantproductApp.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.jsp.merchantproductApp.dto.Merchant;
import org.jsp.merchantproductApp.dto.Product;

public class Productdao {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	EntityManager em=emf.createEntityManager();

	public Product addProduct(int mid, Product p) {
		Merchant m=em.find(Merchant.class,mid);
		if(m!=null) {
			EntityTransaction etran=em.getTransaction();
			etran.begin();
			p.setM(m);
			em.persist(p);
			etran.commit();
			return p;	
		}
		else {
			return null;
		}
		
	}

	public Product updateProduct(Product p) {
		EntityTransaction etran=em.getTransaction();
		etran.begin();
		Product pdb=em.find(Product.class, p.getId());
		if(pdb!=null){
			pdb.setName(p.getName());
			pdb.setBrand(p.getBrand());
			pdb.setCategory(p.getCategory());
			pdb.setCost(p.getCost());
			em.merge(pdb);
			etran.commit();
			return pdb;
		}
		else {
			return null;
		}
		
	}

	public List<Product> findProductByMerchantId(int mid) {
		Query q= em.createQuery("select m.prods from Merchant m where m.id=?1");
		q.setParameter(1,mid);
		java.util.List l=q.getResultList();
		return l;
	}

	public java.util.List<Product> findProductByBrand(String br) {
		Query q=em.createQuery("select p from Product p where p.brand=?1");
		q.setParameter(1, br);
		java.util.List l=q.getResultList();
		return l;
	}

	public java.util.List<Product> findProductByCategory(String category) {
		Query q=em.createQuery("select p from Product p where p.category=?1");
		q.setParameter(1, category);
		java.util.List l=q.getResultList();
		return l;
	}

}
