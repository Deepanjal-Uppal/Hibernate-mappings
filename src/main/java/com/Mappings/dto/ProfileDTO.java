package com.Mappings.dto;

/**
 * Java record used as a DTO for user
 * Note: id is nullable for create requests; server generates it.
 */

public record ProfileDTO(Long id, String fullName, String phone) {

}
