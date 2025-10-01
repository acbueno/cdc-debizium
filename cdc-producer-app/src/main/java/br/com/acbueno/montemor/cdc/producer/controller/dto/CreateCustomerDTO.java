package br.com.acbueno.montemor.cdc.producer.controller.dto;

import br.com.acbueno.montemor.cdc.producer.entity.Customer;

public record CreateCustomerDTO(
		String name,
		String email) {
	
	public  Customer toEntity() {
		Customer customers = new Customer();
		customers.setName(this.name);
		customers.setEmail(customers.getEmail());
		
		return customers;
	}
	

}
