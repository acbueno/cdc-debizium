package br.com.acbueno.montemor.cdc.producer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.com.acbueno.montemor.cdc.producer.controller.dto.CreateCustomerDTO;
import br.com.acbueno.montemor.cdc.producer.controller.dto.ResposeCustomerDTO;
import br.com.acbueno.montemor.cdc.producer.entity.Customer;
import br.com.acbueno.montemor.cdc.producer.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
	
	@Autowired
	private CustomerService service;
	
	@PostMapping
	public ResposeCustomerDTO create(@RequestBody CreateCustomerDTO dto) {
		Customer customer = service.createCustomer(dto.toEntity());
		
		return ResposeCustomerDTO.fromEntity(customer);
	}
	
	@PutMapping("/{id}")
	public ResposeCustomerDTO update(@PathVariable Long id, @RequestBody CreateCustomerDTO dto) {
		Customer entityUpdate = service.update(id, dto);
		
		return ResposeCustomerDTO.fromEntity(entityUpdate);
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		service.delete(id);
	}

}
