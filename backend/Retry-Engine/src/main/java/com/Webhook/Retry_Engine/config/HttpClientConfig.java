package com.Webhook.Retry_Engine.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class HttpClientConfig {

    @Bean
    public RestClient restClient(RestClient.Builder builder){
        SimpleClientHttpRequestFactory Factory = new SimpleClientHttpRequestFactory();
        Factory.setConnectTimeout(5000);
        Factory.setReadTimeout(10000);

        return builder.requestFactory(Factory).build();
    }
}
