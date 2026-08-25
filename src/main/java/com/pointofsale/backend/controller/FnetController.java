package com.pointofsale.backend.controller;

import com.pointofsale.backend.dto.response.LoginResponse;
import com.pointofsale.backend.service.FnetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/fnet")
@CrossOrigin(origins = "http://localhost:4200")
public class FnetController {
    private final FnetService fnetService;

    public FnetController(FnetService fnetService) {
        this.fnetService = fnetService;
    }

    @GetMapping("/login")
    public ResponseEntity<LoginResponse> login() {
        return ResponseEntity.ok(fnetService.login());
    }
}
