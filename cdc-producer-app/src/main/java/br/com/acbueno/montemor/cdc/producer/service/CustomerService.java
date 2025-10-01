package br.com.acbueno.montemor.cdc.producer.service;

import java.util.Optional;
import java.util.function.Supplier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.stereotype.Service;

import br.com.acbueno.montemor.cdc.producer.controller.dto.CreateCustomerDTO;
import br.com.acbueno.montemor.cdc.producer.entity.Customer;
import br.com.acbueno.montemor.cdc.producer.repository.CustomerRepository;

@Service
public class CustomerService {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	public Customer createCustomer(Customer customer) {
		return customerRepository.save(customer);
	}
	
	public Customer update(Long id, CreateCustomerDTO customer) {
		Customer entity = customerRepository.findById(id).orElseThrow();
		entity.setName(customer.name());
		entity.setEmail(customer.email());
		customerRepository.save(entity);
		return entity;
	}
	
	public void delete(Long id) {
		customerRepository.deleteById(id);
	}

}
