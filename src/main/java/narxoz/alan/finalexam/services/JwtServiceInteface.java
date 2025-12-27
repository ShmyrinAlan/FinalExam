package narxoz.alan.finalexam.services;

import org.springframework.security.core.userdetails.UserDetails;

public interface JwtServiceInteface {
    String generateToken(String username);

    String extractUsername(String token);

    boolean isTokenValid(String token, UserDetails user);
}
