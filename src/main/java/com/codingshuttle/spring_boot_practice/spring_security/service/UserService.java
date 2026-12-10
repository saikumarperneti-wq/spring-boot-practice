package com.codingshuttle.spring_boot_practice.spring_security.service;

import com.codingshuttle.spring_boot_practice.excercises.module2.exception.ResourceNotFoundException;
import com.codingshuttle.spring_boot_practice.spring_security.dto.LoginDTO;
import com.codingshuttle.spring_boot_practice.spring_security.dto.SignUpDTO;
import com.codingshuttle.spring_boot_practice.spring_security.dto.UserDTO;
import com.codingshuttle.spring_boot_practice.spring_security.entity.User;
import com.codingshuttle.spring_boot_practice.spring_security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username).orElseThrow(
                () -> new BadCredentialsException("User not found for email :"+ username)
        );
    }

    public UserDTO signUp(SignUpDTO signUpDTO) {

        Optional<User> existingUser = userRepository.findByEmail(signUpDTO.getEmail());

        if(existingUser.isPresent()){
            throw new BadCredentialsException("User already exist with email: "+ signUpDTO.getEmail());
        }

        User toBeSavedUser = modelMapper.map(signUpDTO, User.class);

        toBeSavedUser.setPassword(passwordEncoder.encode(toBeSavedUser.getPassword()));

        User savedUser = userRepository.save(toBeSavedUser);

        return modelMapper.map(savedUser, UserDTO.class);
    }

    public User getUserById(Long userId) {

        return userRepository.findById(userId).orElseThrow(
                () -> new ResourceNotFoundException("User not found for id :"+ userId)
        );
    }

    public String deleteUserById(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
        return "User has been deleted";
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    public User createUser(User newUser) {
        return userRepository.save(newUser);
    }
}
