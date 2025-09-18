package com.Mappings.Controller;


import java.util.List;
 
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Mappings.Repository.CustomerRepository;
import com.Mappings.Repository.ProductRepository;
import com.Mappings.dto.CustomerDTO;
import com.Mappings.entity.Customer;
import com.Mappings.service.DTOMapper;
 
 
@RestController
@RequestMapping("/api/customers")
public class CustomerController {
	
	private final CustomerRepository customerRepo;
	private final ProductRepository productRepository;
	
	public CustomerController(CustomerRepository customerRepo, ProductRepository productRepository) {
		super();
		this.customerRepo = customerRepo;
		this.productRepository = productRepository;
	}

	@PostMapping
	public ResponseEntity<CustomerDTO> create(@RequestBody @Validated CustomerDTO dto){
		Customer c = new Customer();
		var products = productRepository.findAll();
		DTOMapper.updateEntityFromDto(c, dto, products);
		Customer saved = customerRepo.save(c);
		return ResponseEntity.status(HttpStatus.CREATED).body(DTOMapper.toDto(saved));
	}
	
	@GetMapping
	public List<CustomerDTO> list(){
		return customerRepo.findAll().stream().map(DTOMapper:: toDto).toList();
	}
}
 
 