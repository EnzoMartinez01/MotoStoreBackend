package com.store.motostore.service.impl;

import com.store.motostore.entity.user.CustomUserDetails;
import com.store.motostore.entity.user.User;
import com.store.motostore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> userOpt = userRepository.findByEmail(username);

        if (userOpt.isPresent()) {
            User usuarios = userOpt.get();
            return new CustomUserDetails(usuarios);
        }

        throw new UsernameNotFoundException("Username not found: " + username);
    }
}
