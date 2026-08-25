package com.pointofsale.backend.service;

import com.pointofsale.backend.client.FnetSoapClient;
import com.pointofsale.backend.dto.response.CustomerResponse;
import com.pointofsale.backend.dto.response.LoginResponse;
import org.springframework.stereotype.Service;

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
}
