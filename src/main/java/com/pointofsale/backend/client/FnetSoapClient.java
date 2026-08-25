package com.pointofsale.backend.client;

import com.pointofsale.backend.config.FnetProperties;
import com.pointofsale.backend.dto.response.LoginResponse;
import jakarta.xml.ws.BindingProvider;
import local.fidelynet3_ws_01_89_00.FNETWS018900X;
import local.fidelynet3_ws_01_89_00.FNETWS018900XService;
import local.fidelynet3_ws_01_89_00.SynchroAndLoginRequest;
import local.fidelynet3_ws_01_89_00.SynchroAndLoginResponse;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.Objects;

@Component
public class FnetSoapClient {

    private final FnetProperties properties;
    private final FNETWS018900X port;

    public FnetSoapClient(FnetProperties properties) {
        this.properties = properties;
        URL wsdl = Objects.requireNonNull(
                getClass().getResource("/wsdl/fnet3.wsdl"),
                "No se encontró /wsdl/fnet3.wsdl en el classpath"
        );
        this.port = new FNETWS018900XService(wsdl).getFNETWS018900XSoap11();

        ((BindingProvider) port).getRequestContext().put(
                BindingProvider.ENDPOINT_ADDRESS_PROPERTY,
                properties.getEndpoint()
        );
    }

    public LoginResponse synchroAndLogin() {
        SynchroAndLoginRequest request = new SynchroAndLoginRequest();
        request.setSerialNumber(properties.getSerialNumber());
        request.setUsername(properties.getUsername());
        request.setPassword(properties.getPassword());
        request.setForeignID(properties.getForeignId());

        SynchroAndLoginResponse response = port.synchroAndLogin(request);
        return new LoginResponse(response.getAnswerCode(), response.getSessionID());
    }
}
