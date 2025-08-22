
package com.firstbit.lms.auth;

import com.firstbit.lms.auth.dto.AuthResponse;
import com.firstbit.lms.auth.dto.LoginRequest;
import com.firstbit.lms.auth.dto.OtpRequest;
import com.firstbit.lms.auth.dto.OtpVerifyRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final AuthService auth;
  public AuthController(AuthService auth){ this.auth = auth; }

  @PostMapping("/login")
  public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest req){ return ResponseEntity.ok(auth.login(req)); }

  @PostMapping("/request-otp")
  public ResponseEntity<?> requestOtp(@RequestBody OtpRequest req){ auth.requestOtp(req); return ResponseEntity.ok().build(); }

  @PostMapping("/verify-otp")
  public ResponseEntity<AuthResponse> verify(@RequestBody OtpVerifyRequest req){ return ResponseEntity.ok(auth.verifyOtp(req)); }
}
