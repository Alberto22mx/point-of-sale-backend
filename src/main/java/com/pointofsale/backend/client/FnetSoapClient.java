package com.pointofsale.backend.client;

import com.pointofsale.backend.config.FnetProperties;
import com.pointofsale.backend.dto.response.CustomerResponse;
import com.pointofsale.backend.dto.response.LoginResponse;
import com.pointofsale.backend.dto.response.SaleResponse;
import fidelynet3_sw_01_89_00.WSBalance;
import fidelynet3_sw_01_89_00.WSCustomerComplete;
import fidelynet3_sw_01_89_00.WSMovement;
import fidelynet3_sw_01_89_00.WSPersonalInfo;
import jakarta.xml.ws.BindingProvider;
import local.fidelynet3_ws_01_89_00.FNETWS018900X;
import local.fidelynet3_ws_01_89_00.FNETWS018900XService;
import local.fidelynet3_ws_01_89_00.GetInfoRequest;
import local.fidelynet3_ws_01_89_00.GetInfoResponse;
import local.fidelynet3_ws_01_89_00.SaleByCardRequest;
import local.fidelynet3_ws_01_89_00.SaleByCardResponse;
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

    public CustomerResponse getInfo(String sessionId, String card) {
        GetInfoRequest request = new GetInfoRequest();
        request.setSessionID(sessionId);
        request.setCustomerID(0);
        request.setCard(card);
        request.setMobile("");
        request.setEmail("");
        request.setIdentityCard("");
        request.setForeignId("");

        GetInfoResponse response = port.getInfo(request);
        WSCustomerComplete customer = response.getCustomer();
        WSPersonalInfo personalInfo = customer.getPersonalInfo();
        WSBalance balanceData = customer.getBalanceData();

        return new CustomerResponse(
                customer.getId(),
                customer.getCard(),
                personalInfo.getName(),
                personalInfo.getSurname(),
                personalInfo.getMailContactData(),
                personalInfo.getIdentityCard(),
                balanceData.getStatus(),
                balanceData.getBalancePoints(),
                balanceData.getBalanceCredits(),
                balanceData.getBalanceGiftCredits()
        );
    }

    public SaleResponse saleByCard(String sessionId, long customerId, double totalMoney, String notes) {
        SaleByCardRequest request = new SaleByCardRequest();
        request.setSessionID(sessionId);
        request.setCustomerID(customerId);
        request.setTotalMoney(totalMoney);
        request.setNotes(notes);

        SaleByCardResponse response = port.saleByCard(request);
        if (response == null) {
            throw new IllegalStateException("FNET devolvió una respuesta vacía para SaleByCard");
        }

        WSMovement movement = response.getMovement();
        if (movement == null) {
            throw new IllegalStateException("FNET devolvió una respuesta de SaleByCard sin movimiento");
        }

        return new SaleResponse(
                response.getAnswerCode(),
                movement.getId(),
                movement.getCustomer(),
                movement.getCard(),
                movement.getCustomerName(),
                movement.getCustomerSurname(),
                movement.getDateTime() == null ? null : movement.getDateTime().toXMLFormat(),
                movement.getTotalMoney(),
                movement.getTotalMoneyPaid(),
                movement.getNotes()
        );
    }
}
