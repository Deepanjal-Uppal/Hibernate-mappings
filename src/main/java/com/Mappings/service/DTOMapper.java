package com.Mappings.service;


import java.util.List;

import org.springframework.data.domain.jaxb.SpringDataJaxb.OrderDto;

import com.Mappings.dto.AddressDTO;
import com.Mappings.dto.CustomerDTO;
import com.Mappings.dto.OrderDTO;
import com.Mappings.dto.OrderItemDTO;
import com.Mappings.dto.ProfileDTO;
import com.Mappings.dto.UserDTO;
import com.Mappings.entity.Address;
import com.Mappings.entity.Customer;
import com.Mappings.entity.CustomerOrder;
import com.Mappings.entity.OrderItem;
import com.Mappings.entity.Product;
import com.Mappings.entity.Profile;
import com.Mappings.entity.User;
 
public final class DTOMapper {
 
	private DTOMapper() {}
	
	//user profile
	public static UserDTO toDto(User u) {
		ProfileDTO profile=(u.getProfile()==null)? null:
			new ProfileDTO(u.getProfile().getId(),u.getProfile().getFullName(),u.getProfile().getPhone());
		return new UserDTO(u.getId(),u.getUserName(),u.getEmail(),profile);
	}
	
	
	public static void updateEntityFromDto(User u, UserDTO dto) {
		u.setUserName(dto.username());
		u.setEmail(dto.email());
		if(dto.profile()!=null) {
			Profile p=(u.getProfile()==null)? new Profile(): u.getProfile();
			p.setFullName(dto.profile().fullName());
			p.setPhone(dto.profile().phone());
			u.setProfile(p);
		}
	}
	
	//Address Helper
	
	public static Address toAddress(AddressDTO a) {
		return (a == null) ? null : new Address(a.line1(), a.city(), a.state(), a.zip());
	}
	
	public static AddressDTO toAddressDTO(Address a) {
		return (a==null) ? null : new AddressDTO(a.getLine1(), a.getCity(), a.getState(), a.getZip());
	}
	
	public static CustomerDTO toDto(Customer c) {
		List<OrderDTO> orders = c.getOrders().stream()
				.map(DTOMapper::toDto)
				.toList();
		
	return new CustomerDTO(c.getId(), c.getName(), c.getEmail(), toAddressDTO(c.getAddress()), orders); 	
	}
	
	public static OrderDTO toDto(CustomerOrder o) {
		List<OrderItemDTO> items = o.getItems().stream()
				.map(DTOMapper:: toDto)
				.toList();
//		return new OrderDTO(o.getId(), o.getOrderNumber(), items);
		return new OrderDTO(o.getId(), o.getOrderNumber(), items);
	}
	
	public static OrderItemDTO toDto(OrderItem i) {
		return new OrderItemDTO(i.getId(), i.getProduct().getId(), i.getQuantity());
	}
	
	public static void updateEntityFromDto(Customer c, CustomerDTO dto) {
		c.setName(dto.name());
		c.setEmail(dto.email());
		c.setAddress(toAddress(dto.address()));
	}
	
	
	public static void updateEntityFromDto(Customer c, CustomerDTO dto, List<Product> productLookup) {
		c.setName(dto.name());
		c.setEmail(dto.email());
		c.setAddress(toAddress(dto.address()));
		
		c.getOrders().clear();
		if(dto.orders() != null) {
			for(OrderDTO odto : dto.orders()) {
				CustomerOrder order = new CustomerOrder(odto.orderNumber());
				if(odto.items() != null) {
					for(OrderItemDTO idto : odto.items()) {
						Product p = productLookup.stream().filter(pp->pp.getId().equals(idto.productId())).findFirst().orElseThrow();
						OrderItem item = new OrderItem(idto.quantity(), p);
						order.addItem(item);
					}
				}
				c.addOrder(order);
			}
		}
	}
}