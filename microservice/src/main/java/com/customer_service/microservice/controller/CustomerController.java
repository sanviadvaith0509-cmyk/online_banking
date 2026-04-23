package com.customer_service.microservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.customer_service.microservice.model.Customer;
import com.customer_service.microservice.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {
	
	@Autowired
	CustomerService service;

	// localhost:8080/customer/2
	
	@GetMapping("/{id}")
	public Customer getCustomer(@PathVariable Long id) throws Exception {
		
		
		return service.getCustomer(id);
		
	}
	
	//CRUD  -> 
	// localhost:8080/customer/create
	@RequestMapping(value ="/create", method= RequestMethod.POST , consumes = "application/json")
	public String createCustomer(@RequestBody Customer customer) throws Exception {
		
		return service.createCustomer(customer);	
	
	}
	
	
	@RequestMapping(value ="/update/{id}", method=RequestMethod.PUT, consumes = "application/json")
	public String updateCustomer(@RequestBody Customer customer, @PathVariable Long id) throws Exception {
		return service.updateCustomer(customer,id);
	}
	
	@RequestMapping(value="/patch/{id}", method=RequestMethod.PATCH, consumes = "application/json")
     	public String patchCustomer(@RequestBody Customer customer, @PathVariable Long id) throws Exception {
		return service.patchCustomer(customer,id);
	}	
	
	
@RequestMapping(value="/delete/{id}", method=RequestMethod.DELETE)
public String deleteCustomer(@PathVariable Long id) throws Exception {
	return service.deleteCustomer(id);
}

}



