package narxoz.alan.finalexam.controllers;

import lombok.RequiredArgsConstructor;
import narxoz.alan.finalexam.mappers.Impl.UsersMapper;
import narxoz.alan.finalexam.models.dtos.UsersRequestDto;
import narxoz.alan.finalexam.services.UsersServiceInterface;
import narxoz.alan.finalexam.services.impl.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UsersServiceInterface service;
    private final UsersMapper mapper;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UsersRequestDto request) {

        Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        String token = jwtService.generateToken(request.getEmail());

        return ResponseEntity.ok(token);
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signUp(@RequestBody UsersRequestDto request){
        try {
            service.create(request);
            String token = jwtService.generateToken(request.getEmail());
            return ResponseEntity.status(HttpStatus.CREATED).body(token);
        } catch (DataIntegrityViolationException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Signup failed");
        }
    }
}
