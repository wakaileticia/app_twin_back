package com.twin.sensors.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 🔹 Usuário padrão de exemplo (pode trocar por dados do banco no futuro)
        if ("admin".equals(username)) {
            return new User("admin", "{noop}1234", Collections.emptyList());
        } else if ("teste".equals(username)) {
            return new User("teste", "{noop}senha", Collections.emptyList());
        } else {
            throw new UsernameNotFoundException("Usuário não encontrado: " + username);
        }
    }
}
