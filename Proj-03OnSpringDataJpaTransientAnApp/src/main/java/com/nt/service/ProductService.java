package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.nt.Entity.Product;

public interface ProductService{
	
	Optional<Product> insert(Product product);
	
	Integer insertInBulk(List<Product> prodList);
	
	Optional<Product> update(Product product);     // Inserting purpose avoid null values
	
	Integer updateInBulk(List<Product> prodList);
	
	Iterable<Product> selectAll();   // traversing (general) , it is used in myRunner class
	
	Optional<Product> selectProductById(Integer id);
	
	Iterable<Product> selectMultipleProductsByIds(Iterable<Integer> ids);
	Iterable<Product> selectInSortedOrder(boolean asc, String... props);
	Boolean delete(Product product);
	
	Boolean deleteById(Integer productId);
	Long count();
	
	void deleteAll();
	Integer deleteInBulkById(Iterable<Integer> ids);
	
	Page<Product> selectProductsByPageNo(int pageNo, int pageSize);
	
	Page<Product> selectProductsByPageNoInSortedManner(int pageNo, int pageSize, boolean asc, String... props);
}
