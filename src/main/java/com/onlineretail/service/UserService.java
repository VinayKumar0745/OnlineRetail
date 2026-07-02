package com.onlineretail.service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.onlineretail.dto.UserRequestDTO;
import com.onlineretail.dto.UserResponseDTO;
import com.onlineretail.entity.User;
import com.onlineretail.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public User saveUser(User user) {
		user.setRole("ROLE_USER");

		user.setPassword(passwordEncoder.encode(user.getPassword()));

		return userRepository.save(user);
	}

	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	public User getUserById(Long id) {
		return userRepository.findById(id).orElse(null);
	}

	public User updateUser(Long id, User updatedUser) {
		User user = userRepository.findById(id).orElse(null);
		if (user != null) {
			user.setName(updatedUser.getName());
			user.setEmail(updatedUser.getEmail());
			user.setPassword(updatedUser.getPassword());

			return userRepository.save(user);
		}
		return null;
	}

	public void deleteUser(Long id) {
		userRepository.deleteById(id);
	}

	public UserResponseDTO saveUser(UserRequestDTO requestDTO) {

		User user = new User();

		user.setName(requestDTO.getName());
		user.setEmail(requestDTO.getEmail());

		user.setRole("ROLE_USER");

		user.setPassword(passwordEncoder.encode(requestDTO.getPassword()));

		User savedUser = userRepository.save(user);

		UserResponseDTO responseDTO = new UserResponseDTO();
		responseDTO.setId(savedUser.getId());
		responseDTO.setName(savedUser.getName()); // <-- fix this too
		responseDTO.setEmail(savedUser.getEmail());

		return responseDTO;
	}
}
