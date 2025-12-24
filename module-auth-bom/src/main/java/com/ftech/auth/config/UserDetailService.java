package com.ftech.auth.config;

import com.ftech.auth.entity.User;
import com.ftech.auth.repository.UserRepository;
import com.ftech.auth.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserDetailService implements UserDetailsService {
    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "User not found with username: " + username));
        List<GrantedAuthority> authorities = userRoleRepository.findByUserName(username).stream()
                .map(userRole -> new SimpleGrantedAuthority(userRole.getRoleCode()))
                .collect(Collectors.toList());

        return new CustomUserDetail(user, authorities);
    }
}
