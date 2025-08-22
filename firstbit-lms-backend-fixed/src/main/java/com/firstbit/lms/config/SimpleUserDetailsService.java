
package com.firstbit.lms.config;

import com.firstbit.lms.user.User;
import com.firstbit.lms.user.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class SimpleUserDetailsService implements UserDetailsService {

  private final UserRepository users;
  public SimpleUserDetailsService(UserRepository users){ this.users = users; }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    User u = users.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException("not found"));
    return org.springframework.security.core.userdetails.User
      .withUsername(u.getEmail())
      .password(u.getPasswordHash() == null ? "" : u.getPasswordHash())
      .authorities(Collections.emptyList())
      .build();
  }
}
