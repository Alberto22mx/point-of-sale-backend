package com.pointofsale.backend.service;

import com.pointofsale.backend.client.FnetSoapClient;
import com.pointofsale.backend.dto.request.SaleRequest;
import com.pointofsale.backend.dto.response.CustomerResponse;
import com.pointofsale.backend.dto.response.LoginResponse;
import com.pointofsale.backend.dto.response.SaleResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class FnetService {
    private final FnetSoapClient fnetSoapClient;

    public FnetService(FnetSoapClient fnetSoapClient) {
        this.fnetSoapClient = fnetSoapClient;
    }

    public LoginResponse login() {
        return fnetSoapClient.synchroAndLogin();
    }

    public CustomerResponse getCustomer(String sessionId, String card) {
        return fnetSoapClient.getInfo(sessionId, card);
    }

    public SaleResponse sale(SaleRequest request) {
        if (request == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Los datos de la venta son obligatorios");
        }
        if (request.sessionId() == null || request.sessionId().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "sessionId es obligatorio");
        }
        if (request.customerId() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "customerId debe ser mayor que 0");
        }
        if (request.totalMoney() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "totalMoney debe ser mayor que 0");
        }

        return fnetSoapClient.saleByCard(
                request.sessionId(),
                request.customerId(),
                request.totalMoney(),
                request.notes()
        );
    }
}
