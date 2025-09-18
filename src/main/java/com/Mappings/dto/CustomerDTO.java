package com.Mappings.dto;

import java.util.List;

public record CustomerDTO(Long id, String name, String email, AddressDTO address, List<OrderDTO> orders) {

}
