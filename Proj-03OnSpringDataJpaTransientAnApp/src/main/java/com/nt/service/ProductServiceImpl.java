package com.nt.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.nt.Entity.Product;
import com.nt.repository.ProductRepository;

@Service("productService")
public class ProductServiceImpl implements ProductService{
	@Autowired
	private ProductRepository productRepository;
	
	@Override
	public Optional<Product> insert(Product product){
		return Optional.ofNullable(this.productRepository.save(product));
	}

	@Override
	public Integer insertInBulk(List<Product> prodList){
		return (int) StreamSupport.stream(productRepository.saveAll(prodList).spliterator(), false).count();
	}

	@Override
	public Optional<Product> update(Product product){
		Optional<Product> productToUpdateContainer = this.productRepository.findById(product.getProdId());
		
		if(productToUpdateContainer.isPresent()){
			Product productToUpdate = productToUpdateContainer.get();
			productToUpdate.setName(product.getName());
			productToUpdate.setPrice(product.getPrice());
			productToUpdate.setQuantity(product.getQuantity());
			
			return Optional.ofNullable(this.productRepository.save(productToUpdate));
		}
		
		return Optional.ofNullable(null);
	}

	@Override
	public Integer updateInBulk(List<Product> prodList){
		int numOfProductsUpdated = 0;
		
		for(Product p: prodList){
			Optional<Product> productToUpdateContainer = this.productRepository.findById(p.getProdId());
			
			if(productToUpdateContainer.isPresent()){
				Product productToUpdate = productToUpdateContainer.get();
				
				productToUpdate.setName(p.getName());
				productToUpdate.setPrice(p.getPrice());
				productToUpdate.setQuantity(p.getQuantity());
				
				this.productRepository.save(productToUpdate);
				
				numOfProductsUpdated++;
			}
		}
		
		return numOfProductsUpdated;
	}

	@Override
	public Iterable<Product> selectAll(){
		return this.productRepository.findAll();
	}

	@Override
	public Optional<Product> selectProductById(Integer id){
		return this.productRepository.findById(id);
	}

	@Override
	public Iterable<Product> selectMultipleProductsByIds(Iterable<Integer> ids){
		return this.productRepository.findAllById(ids);
	}

	@Override
	public Boolean delete(Product product){
		Optional<Product> deleteContainer = this.productRepository.findById(product.getProdId());
		
		if(deleteContainer.isPresent()){
			this.productRepository.delete(product);// return type is void
			return true;
		}
		
		return false;
	}

	@Override
	public Boolean deleteById(Integer productId){
		Optional<Product> deleteContainer = this.productRepository.findById(productId);
		
		if(deleteContainer.isPresent()){
			this.productRepository.deleteById(productId);// return type is void
			return true;
		}
		
		return false;
	}

	@Override
	public Long count(){
		return this.productRepository.count();
	}

	@Override
	public void deleteAll() {
		this.productRepository.deleteAll();
	}

	@Override
	public Integer deleteInBulkById(Iterable<Integer> ids){
		List<Product> productList = (List<Product>)this.productRepository.findAllById(ids);
		int count = productList.size();
		
		this.productRepository.deleteAllById(ids);
		
		return count;
	}

	@Override
	public Iterable<Product> selectInSortedOrder(boolean asc, String... props){
		Sort sort = Sort.by(asc ? Direction.ASC : Direction.DESC, props);
		return this.productRepository.findAll(sort);
	}

	@Override
	public Page<Product> selectProductsByPageNo(int pageNo, int pageSize){
		Pageable pageable = PageRequest.of(pageNo, pageSize);
		Page<Product> page = this.productRepository.findAll(pageable);
		return page;
	}

	@Override
	public Page<Product> selectProductsByPageNoInSortedManner(int pageNo, int pageSize, boolean asc, String... props){
		Sort sort = Sort.by(asc ? Direction.ASC : Direction.DESC, props);
		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
		Page<Product> page = this.productRepository.findAll(pageable);
		return page;
	}
}
