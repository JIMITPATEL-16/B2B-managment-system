package com.B2B_managment_system.B2B_managment_system.config;

import com.B2B_managment_system.B2B_managment_system.user.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class AppUserPrincipal implements UserDetails {

    private final User user;
    private final List<GrantedAuthority> authorities;

    public AppUserPrincipal(User user) {
        this.user = user;
        List<GrantedAuthority> granted = new ArrayList<>();
        if (user.isBuyer()) {
            granted.add(new SimpleGrantedAuthority("ROLE_BUYER"));
        }
        if (user.isSeller()) {
            granted.add(new SimpleGrantedAuthority("ROLE_SELLER"));
        }
        this.authorities = List.copyOf(granted);
    }

    public User getUser() {
        return user;
    }

    public Long getId() {
        return user.getId();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return user.getPasswordHash();
    }

    @Override
    public String getUsername() {
        return user.getEmail();
    }
}
