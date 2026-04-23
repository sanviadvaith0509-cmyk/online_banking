package com.customer_service.microservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.customer_service.microservice.model.Customer;
import com.customer_service.microservice.repository.CustomerRepository;

@Service
public class CustomerService {
	
	
	@Autowired
	CustomerRepository repo;
	
	
	
	public Customer getCustomer (Long id) throws Exception{
		
		@SuppressWarnings("deprecation")
		Customer customerDetails= repo.getById(id);
		
		return customerDetails;
			
	}
	
	
	public String createCustomer(Customer customer) throws Exception{
		
		repo.save(customer);
		
		return "Customer details created successfully";
	}

	
	public String updateCustomer(Customer customer, Long id) throws Exception{
		
		repo.save(customer);
		
		return "Customer details updated successfully";
	}
	
	public String patchCustomer(Customer customer, Long id) throws Exception{
		
		repo.patchUpdate(id, customer.getEmail(), customer.getName(), customer.getPhone());
		
		return "Customer details updated successfully";
	}
	
	public String deleteCustomer(Long id) throws Exception{
		
		repo.deleteById(id);
		
		return "Customer details deleted successfully";
		
	}

}
