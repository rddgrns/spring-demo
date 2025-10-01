package com.rddgrns.manager.config;

import com.rddgrns.manager.client.RestClientProductsRestClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.support.BasicAuthenticationInterceptor;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientBeans {

    @Bean
    public RestClientProductsRestClient restClientProductsRestClient(
            @Value("${impulse.services.catalogue.uri:http://localhost:8082}") String catalogueBaseUri,
            @Value("${impulse.services.catalogue.username:}") String catalogueUsername,
            @Value("${impulse.services.catalogue.password:}") String cataloguePassword) {
        return new RestClientProductsRestClient(RestClient.builder()
                .baseUrl(catalogueBaseUri)
                .requestInterceptor(new BasicAuthenticationInterceptor(catalogueUsername, cataloguePassword))
                .build());
    }

}
