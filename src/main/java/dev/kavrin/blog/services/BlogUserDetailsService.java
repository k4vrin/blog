package dev.kavrin.blog.services;

import dev.kavrin.blog.respositories.UserRepository;
import dev.kavrin.blog.security.BlogUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@RequiredArgsConstructor
public class BlogUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email)
                .map(BlogUserDetails::new)
                .orElseThrow(() -> new UsernameNotFoundException("User with email '" + email + "' not found."));
    }
}
