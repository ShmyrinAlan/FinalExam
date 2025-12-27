package narxoz.alan.finalexam.controllers;

import lombok.RequiredArgsConstructor;
import narxoz.alan.finalexam.models.dtos.CompaniesDto;
import narxoz.alan.finalexam.services.BaseServiceInterface;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/companies")
public class CompaniesController {
        private final BaseServiceInterface<CompaniesDto, Long> service;

        @GetMapping
        public ResponseEntity<?> getSome(@RequestParam("page") int page, @RequestParam("num") int num){
            if(page == 0) page = 1;
            if (num == 0) num = 10;
            return ResponseEntity.ok(service.read(page,num));
        }
        public ResponseEntity<?> get(@PathVariable Long id){
            return ResponseEntity.ok(service.read(id));
        }

        @PostMapping
        @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_MANAGER')")
        public ResponseEntity<?> post(@RequestBody CompaniesDto request){
            return ResponseEntity.ok(service.create(request));
        }

        @PutMapping
        @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_MANAGER', 'ROLE_HELPER')")
        public ResponseEntity<?> put(@RequestParam("id") Long id, @RequestBody CompaniesDto request){
            return ResponseEntity.ok(service.update(id, request));
        }

        @DeleteMapping
        @PreAuthorize("hasRole('ROLE_ADMIN')")
        public ResponseEntity<?> delete(@RequestParam("id") Long id){
            return ResponseEntity.ok(service.delete(id));
        }
    }
