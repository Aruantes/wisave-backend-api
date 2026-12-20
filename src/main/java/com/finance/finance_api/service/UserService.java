package com.finance.finance_api.service;

import com.finance.finance_api.dto.UserRequestDTO;
import com.finance.finance_api.dto.UserResponseDTO;
import com.finance.finance_api.exception.DuplicateEmailException;
import com.finance.finance_api.exception.ResourceNotFoundException;
import com.finance.finance_api.model.User;
import com.finance.finance_api.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Locale;

@Service
public class UserService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponseDTO register(UserRequestDTO dto) {
        String normalizedEmail = dto.email().strip().toLowerCase(Locale.ROOT);
    //impede a duplicidade de email no banco de dados
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new DuplicateEmailException("Email already exists: " + normalizedEmail);
        }

        //converte o DTO para a entidade User jpa
        User user = new User();
        user.setName(dto.name());
        user.setEmail(normalizedEmail);
        user.setPasswordHash(passwordEncoder.encode(dto.password()));

        User savedUser = userRepository.save(user);

        return new UserResponseDTO(savedUser);
    }

    @Transactional (readOnly = true)
    public UserResponseDTO findById(Long id) {
       User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        return new UserResponseDTO(user);
    }

    @Transactional (readOnly = true)
    public List<UserResponseDTO> findAll() {
        return userRepository.findAll()
                .stream()
                .map(UserResponseDTO::new)
                .toList();
    }
}
