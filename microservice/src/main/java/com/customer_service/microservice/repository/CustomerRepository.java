package com.customer_service.microservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.customer_service.microservice.model.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long>{
	
	@Modifying
	@Query("UPDATE Customer c SET c.email = :email, c.name = :name, c.phone = :phone WHERE c.id = :id")
	int patchUpdate(@Param("id") Long id,
	                @Param("email") String email,
	                @Param("name") String name,
	                @Param("phone") String phone);
}
