package com.customer_service.microservice.controller;

import com.customer_service.microservice.model.Customer;
import com.customer_service.microservice.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class CustomerControllerTest {

    private MockMvc mockMvc;

    @Mock
    private CustomerService service;

    @InjectMocks
    private CustomerController controller;

    private Customer customer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
        customer = new Customer();
        customer.setId(1L);
        customer.setName("John Doe");
        customer.setEmail("john@example.com");
        customer.setPhone("1234567890");
    }

    @Test
    void testGetCustomer() throws Exception {
        when(service.getCustomer(1L)).thenReturn(customer);
        mockMvc.perform(get("/customer/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John Doe"));
    }

    @Test
    void testCreateCustomer() throws Exception {
        when(service.createCustomer(any(Customer.class))).thenReturn("Customer details created successfully");
        String json = "{\"name\":\"John Doe\",\"email\":\"john@example.com\",\"phone\":\"1234567890\"}";
        mockMvc.perform(post("/customer/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(content().string("Customer details created successfully"));
    }

    @Test
    void testUpdateCustomer() throws Exception {
        when(service.updateCustomer(any(Customer.class), eq(1L))).thenReturn("Customer details updated successfully");
        String json = "{\"name\":\"John Doe\",\"email\":\"john@example.com\",\"phone\":\"1234567890\"}";
        mockMvc.perform(put("/customer/update/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(content().string("Customer details updated successfully"));
    }

    @Test
    void testPatchCustomer() throws Exception {
        when(service.patchCustomer(any(Customer.class), eq(1L))).thenReturn("Customer details updated successfully");
        String json = "{\"name\":\"John Doe\",\"email\":\"john@example.com\",\"phone\":\"1234567890\"}";
        mockMvc.perform(patch("/customer/patch/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(content().string("Customer details updated successfully"));
    }

    @Test
    void testDeleteCustomer() throws Exception {
        when(service.deleteCustomer(1L)).thenReturn("Customer details deleted successfully");
        mockMvc.perform(delete("/customer/delete/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Customer details deleted successfully"));
    }
}
