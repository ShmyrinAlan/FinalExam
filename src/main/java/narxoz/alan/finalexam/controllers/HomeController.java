package narxoz.alan.finalexam.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class HomeController {
    @GetMapping
    public ResponseEntity<?> home(){
        return ResponseEntity.ok(Map.of("status", "OK"));
    }
}
