package org.jsp.merchantproductApp.controller;

import java.util.List;
import java.util.Scanner;

import org.jsp.merchantproductApp.dao.Merchantdao;
import org.jsp.merchantproductApp.dao.Productdao;
import org.jsp.merchantproductApp.dto.Merchant;
import org.jsp.merchantproductApp.dto.Product;

public class MerchantProductController {
	
	static Scanner sc=new Scanner(System.in);
	static Merchantdao mdao= new Merchantdao();
	static Productdao pdao=new Productdao();
	public static void main(String[] args) {
		while(true) {
			System.out.println("1.Save Merchant");
			System.out.println("2.Update Merchant");
			System.out.println("3.Find Merchant By Id");
			System.out.println("4.Verify Merchant by email and password");
			System.out.println("5.Verify Merchant by phone and password");
			
			System.out.println("6.Add Product");
			System.out.println("7.Update Product");
			System.out.println("8.Find Products by Merchant id");
			System.out.println("9.Find Products by brand");
			System.out.println("10.Find Products by category");
			System.out.println("11.Exit");
			System.out.println("Enter your choice: ");
		
		int choice=sc.nextInt();
		switch (choice) {
		case 1:saveMerchant();
			
		break;
		case 2:updateMerchant();
		
		break;
		case 3:findMerchantById();
		
		break;
		case 4:verifyMerchantByEmailIdAndPassword();
		
		break;
		case 5:verifyMerchantByPhoneAndPassword();
		
		break;
		case 6:addProduct();
		
		break;
		case 7:updateProduct();
		
		break;
		case 8:findProductByMerchantId();
		
		break;
		case 9:findProductByBrand();	
		break;
		case 10:findProductByCategory();
		
		break;
		case 11: System.out.println("Exiting...");
        		 return ;
		default:System.err.println("Enter valid option");
			break;
		}
		
	}
	}


	
	//1.Save Merchant
	private static void saveMerchant() {
		System.out.println("Insert the Merchant info...name,gst_num,email,phone,password");
		Merchant m= new Merchant();
		m.setName(sc.next());
		m.setGst_num(sc.next());
		m.setEmail(sc.next());
		m.setPhone(sc.nextLong());
		m.setPassword(sc.next());
		Merchant mdb=mdao.saveMerchant(m);
		System.out.println("Merchant record is inserted with id :"+mdb.getId());
		
	}
	
	
//2. Update Merchant
	private static void updateMerchant() {
		System.out.println("Update the Merchant info...id,name,gst_num,email,phone,password");
		Merchant m= new Merchant();
		m.setId(sc.nextInt());
		m.setName(sc.next());
		m.setGst_num(sc.next());
		m.setEmail(sc.next());
		m.setPhone(sc.nextLong());
		m.setPassword(sc.next());
		Merchant mdb=mdao.updateMerchant(m);
		if(mdb!=null) {
			System.out.println("Merchant info is updated : "+mdb.getId());
		}
		else {
			System.out.println("Id is invalid");
		}
		
		
	}
	
	//3.findMerchantById
	private static void findMerchantById() {
		System.out.println("Enter Merchant Id to find Merchant ");
		int mid=sc.nextInt();
		Merchant mdb=mdao.findMerchantById(mid);
		if(mdb!=null) {
			System.out.println(mdb);
		}
		else {
			System.out.println("No record Found");
		}	
	}
	
	//4.Verify Merchant by email and password
	
	private static void verifyMerchantByEmailIdAndPassword() {
		System.out.println("Enter email");
		String em=sc.next();
		System.out.println("Enter password");
		String pw=sc.next();
		Merchant mdb=mdao.verifyMerchantByEmailIdAndPassword(em,pw);
		if(mdb!=null) {
			System.out.println(mdb);
		}
		else {
			System.err.println("Merchant is not found since email id and password is invalid");
		}
	}
	
	//5.verifyMerchantByPhoneAndPassword
	
	private static void verifyMerchantByPhoneAndPassword() {
		System.out.println("Enter phone");
		long ph=sc.nextLong();
		System.out.println("Enter password");
		String pw=sc.next();
		Merchant mdb=mdao.verifyMerchantByPhoneAndPassword(ph, pw);
		if(mdb!=null) {
			System.out.println(mdb);
		}
		else {
			System.out.println("Merchant is not found since Phone and password is invalid");
		}
		
	}
	
	//6. Add Product
	private static void addProduct() {
		System.out.println("Enter Merchant id to add the product");
		int mid = sc.nextInt();
		System.out.println("Enter the product info---name,brand,category,cost");
		Product p = new Product();
		p.setName(sc.next());
		p.setBrand(sc.next());
		p.setCategory(sc.next());
		p.setCost(sc.nextDouble());
		
		Product pdb = pdao.addProduct(mid,p);
		if(pdb!=null) {
			System.out.println("Product is added to the Merchant with an id "+pdb.getId());
		}
		else {
			System.out.println("Unable to add the product since merchant is inavlid");
		}
		
	}
	//7. update Product
	private static void updateProduct() {
		System.out.println("Enter the product info---id,name,brand,category,cost");
		Product p = new Product();
		p.setId(sc.nextInt());
		p.setName(sc.next());
		p.setBrand(sc.next());
		p.setCategory(sc.next());
		p.setCost(sc.nextDouble());
		Product pdb=pdao.updateProduct(p);
		if(pdb!=null) {
			System.out.println("Product is updated : "+pdb);
		}
		else {
			System.err.println("Unable to update the product since id is invalid");
		}
	}
	
	//8.Find Products by Merchant id
	
	private static void findProductByMerchantId() {
		System.out.println("Enter Merchant id to find Products");
		int mid=sc.nextInt();
		List<Product> lpdb=pdao.findProductByMerchantId(mid);
		if(lpdb.size()>0) {
			for (Product product : lpdb) {
				System.out.println(product);
			}
		}
		else {
			System.out.println("No products are found since Merchant id is inavlid");
		}
	}

	//9.Find Products by brand
	
	private static void findProductByBrand() {
		System.out.println("Enter the brand");
		String br=sc.next();
		List<Product> lpList=pdao.findProductByBrand(br);
		if(lpList.size()>0) {
			for (Product product : lpList) {
				System.out.println(product);
			}
		}
		else {
			System.err.println("No products is found since brand is not present in the database table");
		}
	}
	
	//10.find Product By Category
		
		private static void findProductByCategory() {
			System.out.println("Enter the category");
			String category=sc.next();
			List<Product> lpList=pdao.findProductByCategory(category);
			if(lpList.size()>0) {
				for (Product product : lpList) {
					System.out.println(product);
				}
			}
			else {
				System.err.println("No Products is find since category is not present in the database");
			}
		}		

		}


