package narxoz.alan.finalexam.controllers;

import lombok.RequiredArgsConstructor;
import narxoz.alan.finalexam.models.dtos.SuppliersDto;
import narxoz.alan.finalexam.services.BaseServiceInterface;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/suppliers")
@PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'HELPER', 'USER')")
public class SuppliersController {
    private BaseServiceInterface<SuppliersDto, Long> service;
    @GetMapping
    public ResponseEntity<?> getSome(@RequestParam("page") int page, @RequestParam("num") int num){
        if(page == 0) page = 1;
        if (num == 0) num = 10;
        return ResponseEntity.ok(service.read(page,num));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<?> post(@RequestBody SuppliersDto request){
        return ResponseEntity.ok(service.create(request));
    }

    @PutMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER','HELPER')")
    public ResponseEntity<?> put(@RequestParam("id") Long id, @RequestBody SuppliersDto request){
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@RequestParam("id") Long id){
        return ResponseEntity.ok(service.delete(id));
    }
}
