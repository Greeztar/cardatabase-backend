package com.packt.Cardatabase.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.stereotype.Service;

import com.packt.Cardatabase.domain.AppUser;
import com.packt.Cardatabase.domain.AppUserRepository;

@Service
public class UserDetailsServiceImpl
        implements UserDetailsService {

    private final AppUserRepository repository;

    public UserDetailsServiceImpl(
            AppUserRepository repository) {

        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(
            String username)
            throws UsernameNotFoundException {

        AppUser currentUser =
                repository.findByUsername(username)
                        .orElseThrow(() ->
                                new UsernameNotFoundException(
                                        "User not found."
                                )
                        );

        return User
                .withUsername(currentUser.getUsername())
                .password(currentUser.getPassword())
                .roles(currentUser.getRole())
                .build();
    }
}