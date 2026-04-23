package com.customer_service.microservice.service;

import com.customer_service.microservice.model.Customer;
import com.customer_service.microservice.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomerServiceTest {

    @Mock
    private CustomerRepository repo;

    @InjectMocks
    private CustomerService service;

    private Customer customer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        customer = new Customer();
        customer.setId(1L);
        customer.setName("John Doe");
        customer.setEmail("john@example.com");
        customer.setPhone("1234567890");
    }

    @Test
    void testGetCustomer() throws Exception {
        when(repo.getById(1L)).thenReturn(customer);
        Customer result = service.getCustomer(1L);
        assertEquals("John Doe", result.getName());
        verify(repo, times(1)).getById(1L);
    }

    @Test
    void testCreateCustomer() throws Exception {
        when(repo.save(customer)).thenReturn(customer);
        String result = service.createCustomer(customer);
        assertEquals("Customer details created successfully", result);
        verify(repo, times(1)).save(customer);
    }

    @Test
    void testUpdateCustomer() throws Exception {
        when(repo.save(customer)).thenReturn(customer);
        String result = service.updateCustomer(customer, 1L);
        assertEquals("Customer details updated successfully", result);
        verify(repo, times(1)).save(customer);
    }

    @Test
    void testPatchCustomer() throws Exception {
        when(repo.patchUpdate(1L, customer.getEmail(), customer.getName(), customer.getPhone())).thenReturn(1);
        String result = service.patchCustomer(customer, 1L);
        assertEquals("Customer details updated successfully", result);
        verify(repo, times(1)).patchUpdate(1L, customer.getEmail(), customer.getName(), customer.getPhone());
    }

    @Test
    void testDeleteCustomer() throws Exception {
        doNothing().when(repo).deleteById(1L);
        String result = service.deleteCustomer(1L);
        assertEquals("Customer details deleted successfully", result);
        verify(repo, times(1)).deleteById(1L);
    }
}
