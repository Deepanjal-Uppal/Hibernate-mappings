package com.Mappings.dto;

import java.util.Set;

public record ProductDTO(Long id, String name, Set<String> categories) {

}
