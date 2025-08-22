
package com.firstbit.lms.security;

import com.firstbit.lms.auth.JwtService;
import com.firstbit.lms.user.User;
import com.firstbit.lms.user.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

  private final JwtService jwtService;
  private final UserRepository users;

  public JwtAuthFilter(JwtService jwtService, UserRepository users) {
    this.jwtService = jwtService;
    this.users = users;
  }

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
      throws ServletException, IOException {
    String auth = request.getHeader("Authorization");
    if (auth == null || !auth.startsWith("Bearer ")) {
      chain.doFilter(request, response);
      return;
    }
    String token = auth.substring(7);
    try {
      String sub = jwtService.extractSubject(token);
      Long uid = Long.parseLong(sub);
      User u = users.findById(uid).orElse(null);
      if (u != null) {
        UsernamePasswordAuthenticationToken at = new UsernamePasswordAuthenticationToken(u, null, Collections.emptyList());
        at.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(at);
      }
    } catch (Exception ignored) {}
    chain.doFilter(request, response);
  }
}
