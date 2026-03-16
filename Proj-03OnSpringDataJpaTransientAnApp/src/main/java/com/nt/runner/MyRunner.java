package com.nt.runner;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import com.nt.Entity.Product;
import com.nt.service.ProductService;

@Component
public class MyRunner implements CommandLineRunner{
	@Autowired
	private ProductService productService;
	
	@Override
	public void run(String... args) throws Exception{
		Scanner sc = new Scanner(System.in);
		
		try{
			System.out.println("1. View All Products\n"
					+ "2. View All Products in Sorted order\n"
					+ "3. View Products by Page No.\n"
					+ "4. View Products by Page No. in Sorted order\n"
					+ "5. View Product by Product ID\n"
					+ "6. View Multiple Products by Product IDs\n"
					+ "7. Insert a new Product\n"
					+ "8. Insert multiple Products\n"
					+ "9. Update a Product\n"
					+ "10. Update multiple Products\n"
					+ "11. Delete a Product\n"
					+ "12. Delete a Product by ID\n"
					+ "13. Delete All\n"
					+ "14. Delete Multiple Products by Ids\n");
			
			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();
			
			System.out.println();
			                       // selectAll returns  only Iterable not list cast throw ClassCastException.
			switch(choice){      // casting bcoz Iterable doesn't have .size() method, list have the method
				case 1:		if(((List<Product>)this.productService.selectAll()).size() != 0)
					
								this.productService.selectAll().forEach(System.out::println);   // traverse
				
							else
								System.out.println("No Products to show...");
				
							break;
							
				case 2:		viewProductsInSortedManner();
							break;
							
				case 3:		viewProductsByPageNo();
							break;
							
				case 4:		viewProductsByPageNoInSortedManner();
							break;
				
				case 5:		viewProductByProdId();	
							break;		
						
				case 6:		viewProductsByProdIds();     // multiple IDs
							break;
						
				case 7:		insert();
							break;
						
				case 8:		insertMultipleProducts();
							break;
						
				case 9:		update();
							break;
						
				case 10:		updateMultipleProducts();
							break;
						
				case 11:		delete();
							break;
						
				case 12:	deleteProductById();
							break;
						
				case 13:	deleteAll();
							break;
							
				case 14:	deleteMultipleProductsById();
							break;
			}
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void viewProductByProdId(){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the Product ID: ");
		int prodId = Integer.parseInt(sc.nextLine());
		
		if(this.productService.selectProductById(prodId).isPresent())
			System.out.println(this.productService.selectProductById(prodId).get());
		
		else
			System.out.println("Invalid Product Id...");
	}
	
	public void viewProductsByProdIds(){     // multiple
		Scanner sc = new Scanner(System.in);
		
		List<Integer> prodIdsList = new ArrayList<>();
		
		boolean flag = true;
		
		while(flag){
			System.out.println("1. Want to enter a new Product Id\n"
					+ "2. Exit\n");
			
			System.out.print("Enter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());
			
			System.out.println();
			
			switch(choice){
				case 1:	System.out.print("Enter Product Id: ");
						prodIdsList.add(Integer.parseInt(sc.nextLine()));
						break;
						
				case 2:	flag = false;
						break;
			}
		}
		
		this.productService.selectMultipleProductsByIds(prodIdsList).forEach(System.out::println);
	}
	
	public void insert(){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Product Name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter Product Price: ");
		double price = Double.parseDouble(sc.nextLine());
		
		System.out.print("Enter Product Quantity: ");
		int quantity = Integer.parseInt(sc.nextLine());
		
		if(this.productService.insert(new Product(name, price, quantity)).isPresent())
			System.out.println("Product inserted successfully....");
		else
			System.out.println("Product insertion failed....");
	}
	
	public void insertMultipleProducts(){
		Scanner sc = new Scanner(System.in);
		
		List<Product> prodList = new ArrayList<>();
		
		boolean flag = true;
		
		while(flag){
			System.out.println("1. Want to enter a new Product\n"
					+ "2. Exit\n");
			
			System.out.print("Enter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());
			
			System.out.println();
			
			switch(choice){
				case 1:	System.out.print("Enter Product Name: ");
						String name = sc.nextLine();
				
						System.out.print("Enter Product Price: ");
						double price = Double.parseDouble(sc.nextLine());
				
						System.out.print("Enter Product Quantity: ");
						int quantity = Integer.parseInt(sc.nextLine());
						
						prodList.add(new Product(name, price, quantity));
						break;
						
				case 2:	flag = false;
						break;
			}
		}
		
		System.out.println(this.productService.insertInBulk(prodList) + " Products inserted....");
	}
	
	public void update(){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Product Id: ");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter Product Name: ");
		String name = sc.nextLine();
		
		System.out.println("Enter Product Price: ");
		double price = Double.parseDouble(sc.nextLine());
		
		System.out.println("Enter Product Quantity: ");
		int quantity = Integer.parseInt(sc.nextLine());
		
		if(this.productService.update(new Product(id, name, price, quantity)).isPresent())
			System.out.println("Product updated successfully....");
		else
			System.out.println("Product updation failed....");
	}
	
	public void updateMultipleProducts(){
		Scanner sc = new Scanner(System.in);
		
		List<Product> updateProdList = new ArrayList<>();
		
		boolean flag = true;
		
		while(flag){
			System.out.println("1. Want to update a new Product\n"
					+ "2. Exit\n");
			
			System.out.print("Enter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());
			
			System.out.println();
			
			switch(choice){
				case 1:	System.out.print("Enter Product Id: ");
						int id = Integer.parseInt(sc.nextLine());
						
						System.out.print("Enter Product Name: ");
						String name = sc.nextLine();
				
						System.out.print("Enter Product Price: ");
						double price = Double.parseDouble(sc.nextLine());
				
						System.out.print("Enter Product Quantity: ");
						int quantity = Integer.parseInt(sc.nextLine());
						
						updateProdList.add(new Product(id, name, price, quantity));
						break;
						
				case 2:	flag = false;
						break;
			}
		}
		
		System.out.println(this.productService.updateInBulk(updateProdList) + " Products updated....");
	}
	
	public void delete(){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Product Id: ");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Product Name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter Product Price: ");
		double price = Double.parseDouble(sc.nextLine());
		
		System.out.print("Enter Product Quantity: ");
		int quantity = Integer.parseInt(sc.nextLine());
		
		if(this.productService.delete(new Product(id, name, price, quantity)))
			System.out.println("Product found and deleted successfully....");
		else
			System.out.println("Product not found....");
	}
	
	public void deleteProductById(){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Product Id: ");
		int id = Integer.parseInt(sc.nextLine());
		
		if(this.productService.deleteById(id))
			System.out.println("Product found and deleted successfully....");
		else
			System.out.println("Product not found....");
	}
	
	public void deleteAll(){
		long count = this.productService.count();
		
		if(count > 0){
			this.productService.deleteAll();
			System.out.println(count + "Products deleted...");
		}
		else
			System.out.println("No Products to delete....");
	}
	
	public void deleteMultipleProductsById(){
		Scanner sc = new Scanner(System.in);
		
		List<Integer> deleteIdList = new ArrayList<>();
		
		boolean flag = true;
		
		while(flag){
			System.out.println("1. Want to delete a new Product by Id\n"
					+ "2. Exit\n");
			
			System.out.print("Enter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());
			
			System.out.println();
			
			switch(choice){
				case 1:	System.out.print("Enter Product Id: ");
						int id = Integer.parseInt(sc.nextLine());
						
						deleteIdList.add(id);
						break;
						
				case 2:	flag = false;
						break;
			}
		}
		
		System.out.println(this.productService.deleteInBulkById(deleteIdList) + " Products Deleted....");
	}
	
	public void viewProductsInSortedManner(){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("1. Sorting should be in Ascending Order\n"
				+ "2. Sorting should be in Descending Order\n");
		
		System.out.print("Enter your choice: ");
		int choice = Integer.parseInt(sc.nextLine());
		
		System.out.println();
		
		boolean asc = false;
		
		switch(choice){
			case 1:	asc = true;
					break;
			
			case 2:	break;
		}
		
		System.out.println("Sorting should be done on the basis of:\n"
				+ "1. Name\n"
				+ "2. Price\n"
				+ "3. Quantity\n");
		
		System.out.print("Enter your choice (Can enter multiple values like 1, 2, 3): ");
		String options = sc.nextLine();
		
		options = options.replaceAll("[ ,]", "");
		
		String[] props = new String[options.length()];
		
		for(int i = 0; i < options.length(); i++){
			int temp = Integer.parseInt("" + options.charAt(i));
			
			switch(temp){
				case 1:	props[i] = "name";
						break;
						
				case 2:	props[i] = "price";
						break;
						
				case 3:	props[i] = "quantity";
						break;
			}
		}
		
		List<Product> sortedProductList = (List<Product>)this.productService.selectInSortedOrder(asc, props);
		
		if(sortedProductList.size() == 0)
			System.out.println("No Products to show...");
		else
			sortedProductList.forEach(System.out::println);
	}
	
	public void viewProductsByPageNo(){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the no. of records you want to have in each page: ");
		int records = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter the Page no. you want to view: ");
		int pageNo = Integer.parseInt(sc.nextLine());
		
		Page<Product> page = this.productService.selectProductsByPageNo(pageNo, records);
		
//		System.out.println("Page Number: " + page.getNumber());
//		System.out.println("Pages Count: " + page.getTotalPages());
//		System.out.println("Is it first page: " + page.isFirst());
//		System.out.println("Is it last page: " + page.isLast());
//		System.out.println("Page Size: " + page.getSize());
//		System.out.println("Page Elements Count: " + page.getNumberOfElements());
		
		if(!page.isEmpty()){
			List<Product> prodList = page.getContent();
			
			prodList.forEach(System.out::println);
		}
		else
			System.out.println("No records found...");
	}
	
	public void viewProductsByPageNoInSortedManner(){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the no. of records you want to have in each page: ");
		int records = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter the Page no. you want to view: ");
		int pageNo = Integer.parseInt(sc.nextLine());
		
		System.out.println();
		
		System.out.println("1. Sorting should be in Ascending Order\n"
				+ "2. Sorting should be in Descending Order\n");
		
		System.out.print("Enter your choice: ");
		int choice = Integer.parseInt(sc.nextLine());
		
		System.out.println();
		
		boolean asc = false;
		
		switch(choice){
			case 1:	asc = true;
					break;
			
			case 2:	break;
		}
		
		System.out.println("Sorting should be done on the basis of:\n"
				+ "1. Name\n"
				+ "2. Price\n"
				+ "3. Quantity\n");
		
		System.out.print("Enter your choice (Can enter multiple values like 1, 2, 3): ");
		String options = sc.nextLine();
		
		options = options.replaceAll("[ ,]", "");
		
		String[] props = new String[options.length()];
		
		for(int i = 0; i < options.length(); i++){
			int temp = Integer.parseInt("" + options.charAt(i));
			
			switch(temp){
				case 1:	props[i] = "name";
						break;
						
				case 2:	props[i] = "price";
						break;
						
				case 3:	props[i] = "quantity";
						break;
			}
		}
		
		Page<Product> page = this.productService.selectProductsByPageNoInSortedManner(pageNo, records, asc, props);
		
		if(!page.isEmpty()){
			List<Product> prodList = page.getContent();
			
			prodList.forEach(System.out::println);
		}
		else
			System.out.println("No records found...");
	}
}
