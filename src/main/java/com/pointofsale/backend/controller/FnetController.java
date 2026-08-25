package com.pointofsale.backend.controller;

import com.pointofsale.backend.dto.request.SaleRequest;
import com.pointofsale.backend.dto.response.CustomerResponse;
import com.pointofsale.backend.dto.response.LoginResponse;
import com.pointofsale.backend.dto.response.SaleResponse;
import com.pointofsale.backend.service.FnetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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

    @GetMapping("/customer")
    public ResponseEntity<CustomerResponse> getCustomer(
            @RequestParam String sessionId,
            @RequestParam String card) {
        return ResponseEntity.ok(fnetService.getCustomer(sessionId, card));
    }

    @PostMapping("/sale")
    public ResponseEntity<SaleResponse> sale(@RequestBody SaleRequest request) {
        return ResponseEntity.ok(fnetService.sale(request));
    }
}
