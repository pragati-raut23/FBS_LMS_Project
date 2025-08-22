
package com.firstbit.lms.auth;

import com.firstbit.lms.auth.dto.AuthResponse;
import com.firstbit.lms.auth.dto.LoginRequest;
import com.firstbit.lms.auth.dto.OtpRequest;
import com.firstbit.lms.auth.dto.OtpVerifyRequest;
import com.firstbit.lms.user.Role;
import com.firstbit.lms.user.User;
import com.firstbit.lms.user.UserRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;

@Service
public class AuthService {
  private final UserRepository users;
  private final PasswordEncoder encoder;
  private final JwtService jwt;
  private final SecureRandom random = new SecureRandom();

  public AuthService(UserRepository users, PasswordEncoder encoder, JwtService jwt) {
    this.users = users; this.encoder = encoder; this.jwt = jwt;
  }

  public AuthResponse login(LoginRequest req){
    User u = users.findByEmail(req.getEmail()).orElseThrow(() -> new RuntimeException("Invalid email credentials"));
    PasswordEncoder encoder = new BCryptPasswordEncoder();
    boolean match = encoder.matches(req.getPassword(), u.getPasswordHash());
    System.out.println(match);
    if (u.getPasswordHash() == null || match) {
      throw new RuntimeException("Invalid password credentials "+u.getPasswordHash()+" "+req.getPassword());
    }
    return new AuthResponse(jwt.createToken(u));
  }

  public void requestOtp(OtpRequest req){
    String mobile = normalize(req.getMobile());
    User u = users.findByMobile(mobile).orElseThrow(() -> new RuntimeException("Mobile not registered"));
    if (u.getRole() != Role.STUDENT) throw new RuntimeException("OTP login allowed for students only");
    String code = String.format("%06d", random.nextInt(1_000_000));
    u.setOtpCode(code);
    u.setOtpExpiresAt(Instant.now().plus(Duration.ofMinutes(5)));
    users.save(u);
    System.out.println("[DEV] OTP for " + mobile + " = " + code);
  }

  public AuthResponse verifyOtp(OtpVerifyRequest req){
    String mobile = normalize(req.getMobile());
    User u = users.findByMobile(mobile).orElseThrow(() -> new RuntimeException("Mobile not registered"));
    if (u.getRole() != Role.STUDENT) throw new RuntimeException("OTP login allowed for students only");
    if (u.getOtpCode() == null || u.getOtpExpiresAt() == null) throw new RuntimeException("No OTP requested");
    if (Instant.now().isAfter(u.getOtpExpiresAt())) throw new RuntimeException("OTP expired");
    if (!u.getOtpCode().equals(req.getOtp())) throw new RuntimeException("Invalid OTP");
    u.setOtpCode(null); u.setOtpExpiresAt(null); users.save(u);
    return new AuthResponse(jwt.createToken(u));
  }

  private String normalize(String m){ return m == null ? null : m.trim().replaceAll("\\s+", ""); }
}
