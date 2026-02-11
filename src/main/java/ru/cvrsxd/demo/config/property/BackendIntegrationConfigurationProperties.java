package ru.cvrsxd.demo.config.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties("integration.backend")
public class BackendIntegrationConfigurationProperties {

    private String url;
    private String secret;
    private String secretHeaderName;
    private String userIdHeaderName;
}
