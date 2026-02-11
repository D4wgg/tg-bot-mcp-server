package ru.cvrsxd.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;
import ru.cvrsxd.demo.config.property.BackendIntegrationConfigurationProperties;
import ru.cvrsxd.demo.context.UserContext;
import ru.cvrsxd.demo.dto.ViewOrderDto;
import ru.cvrsxd.demo.dto.WorkspaceOrderViewResponse;

import java.util.List;

@Service
@EnableConfigurationProperties(BackendIntegrationConfigurationProperties.class)
@RequiredArgsConstructor
public class ExternalAppClient {

    private final RestClient externalAppRestClient;
    private final BackendIntegrationConfigurationProperties backendIntegrationConfigurationProperties;

    public List<ViewOrderDto> getCurrentOrders() {
        return externalAppRestClient
                .get()
                .uri(backendIntegrationConfigurationProperties.getUrl() + "/api/v1/orders/current")
                .headers(this::enrichHeaders)
                .retrieve()
                .body(new ParameterizedTypeReference<List<ViewOrderDto>>() {
                });
    }

    public List<ViewOrderDto> getCompletedOrders() {
        return externalAppRestClient
                .get()
                .uri(backendIntegrationConfigurationProperties.getUrl() + "/api/v1/orders/completed")
                .headers(this::enrichHeaders)
                .retrieve()
                .body(new ParameterizedTypeReference<List<ViewOrderDto>>() {
                });
    }

    public List<ViewOrderDto> getAllOrders() {
        return externalAppRestClient
                .get()
                .uri(backendIntegrationConfigurationProperties.getUrl() + "/api/v1/orders")
                .headers(this::enrichHeaders)
                .retrieve()
                .body(new ParameterizedTypeReference<List<ViewOrderDto>>() {
                });
    }

    public WorkspaceOrderViewResponse getOrdersByDate(String date) {
        String uri = UriComponentsBuilder
                .fromHttpUrl(backendIntegrationConfigurationProperties.getUrl() + "/api/v1/workspace/orders")
                .queryParam("date", date)
                .toUriString();
        
        return externalAppRestClient
                .get()
                .uri(uri)
                .headers(this::enrichHeaders)
                .retrieve()
                .body(WorkspaceOrderViewResponse.class);
    }

    private void enrichHeaders(HttpHeaders headers) {
        headers.add(
                backendIntegrationConfigurationProperties.getSecretHeaderName(),
                backendIntegrationConfigurationProperties.getSecret()
        );
        headers.add(
                backendIntegrationConfigurationProperties.getUserIdHeaderName(),
                String.valueOf(UserContext.getUserId())
        );
    }
}
