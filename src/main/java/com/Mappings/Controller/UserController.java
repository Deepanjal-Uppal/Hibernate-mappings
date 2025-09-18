package com.Mappings.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Mappings.Repository.UserRepository;
import com.Mappings.dto.UserDTO;
import com.Mappings.entity.User;
import com.Mappings.service.DTOMapper;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	private final UserRepository userRepository;

	public UserController(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}
	
	@PostMapping
	public ResponseEntity<UserDTO> create(@RequestBody @Validated UserDTO dto){
		User u = new User();
		DTOMapper.updateEntityFromDto(u, dto);
		User saved = userRepository.save(u);
		return ResponseEntity.status(HttpStatus.CREATED).body(DTOMapper.toDto(saved));
	}

}
