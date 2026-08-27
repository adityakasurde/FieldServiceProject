package com.KeyStone.FieldServiceProject.Security;

import java.util.Collection;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.KeyStone.FieldServiceProject.Entity.UserAuth;
import com.KeyStone.FieldServiceProject.Repository.UserAuthRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserAuthRepository userRepo;

    public CustomUserDetailsService(
            UserAuthRepository userRepo
    ) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String userEmail)
            throws UsernameNotFoundException {

        return loadUserByUserEmail(userEmail);
    }

    public UserDetails loadUserByUserEmail(String userEmail) {

        UserAuth user = userRepo.findByUserEmail(userEmail)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found"
                        )
                );

        Collection<SimpleGrantedAuthority> authorities =
                RoleBasedPermissions
                        .getRoleBasedPermission()
                        .getOrDefault(user.getRole(), java.util.Set.of())
                        .stream()
                        .map(permission ->
                                new SimpleGrantedAuthority(
                                        permission.name()
                                )
                        )
                        .toList();

        return new org.springframework.security.core.userdetails.User(
                user.getUserEmail(),
                user.getPassword(),
                authorities
        );
    }
}