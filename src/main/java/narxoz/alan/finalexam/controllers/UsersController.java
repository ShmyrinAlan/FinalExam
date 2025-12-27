package narxoz.alan.finalexam.controllers;

import lombok.RequiredArgsConstructor;
import narxoz.alan.finalexam.models.dtos.UsersDto;
import narxoz.alan.finalexam.services.UsersServiceInterface;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UsersController {
    private final UsersServiceInterface service;

    @GetMapping
    public ResponseEntity<?> getSome(@RequestParam("page") int page, @RequestParam("num") int num){
        if(page == 0) page = 1;
        if (num == 0) num = 10;
        return ResponseEntity.ok(service.read(page,num));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<?> post(@RequestBody UsersDto request){
        return ResponseEntity.ok(service.create(request));
    }

    @PutMapping
    public ResponseEntity<?> put(@RequestParam("id") Long id, @RequestBody UsersDto request){
        return ResponseEntity.ok(service.update(id, request));
    }

    @GetMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> getCurrentUser(Authentication authentication) {
        return ResponseEntity.ok(authentication.getPrincipal());
    }

    @DeleteMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@RequestParam("id") Long id){
        return ResponseEntity.ok(service.delete(id));
    }
}
