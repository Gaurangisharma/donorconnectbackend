package org.donnerconnect.donnerconnectapp.service;

import org.donnerconnect.donnerconnectapp.dto.UserDTO;
import org.donnerconnect.donnerconnectapp.entity.Users;
import org.donnerconnect.donnerconnectapp.exceptions.InvalidEmailException;
import org.donnerconnect.donnerconnectapp.exceptions.UserAlreadyExistsException;
import org.donnerconnect.donnerconnectapp.exceptions.WeakPasswordException;
import org.donnerconnect.donnerconnectapp.repository.UserRepo;
import org.donnerconnect.donnerconnectapp.utility.Validation;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    ModelMapper mapper;

    @Autowired
    UserRepo repo;

    Validation validate =new Validation();

    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepo userRepository,
                           PasswordEncoder passwordEncoder) {

        this.repo = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDTO registerUser(UserDTO userDTO) {
        if (repo.existsByUsername(userDTO.getUsername())) {
            throw new UserAlreadyExistsException("Username already exists.");
        }
        if (repo.existsByEmail(userDTO.getEmail())) {
            throw new RuntimeException("Email already exists.");
        }

        if (!validate.isValidEmail(userDTO.getEmail())) {
            throw new InvalidEmailException("Invalid Email Entered");
        }

        if (!validate.isStrongPassword(userDTO.getPassword())) {
            throw new WeakPasswordException(
                    "Password must contain at least 8 characters, one uppercase letter, one lowercase letter, one digit and one special character.");
        }

        if (repo.existsByPhoneNumber(userDTO.getPhoneNumber())) {
            throw new RuntimeException("Phone number already exists.");
        }

        Users user = new Users();

        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());

        user.setPasswordHash(passwordEncoder.encode(userDTO.getPassword()));

        user.setPhoneNumber(userDTO.getPhoneNumber());

        user.setRole(userDTO.getRole());

        user.setIsActive(true);
        Users savedUser=this.repo.save(user);
        return mapper.map(savedUser,UserDTO.class);

    }


}
