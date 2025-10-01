package br.com.acbueno.montemor.cdc.producer.controller.dto;

import br.com.acbueno.montemor.cdc.producer.entity.Customer;

public record ResposeCustomerDTO(Long id,
		String name,
		String email)
	{
	
	public static ResposeCustomerDTO fromEntity(Customer customer) {
		return new ResposeCustomerDTO(customer.getId(),
				customer.getName(), 
				customer.getEmail());
	}
	

}
