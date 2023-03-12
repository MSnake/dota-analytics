package com.analytics.dota.config;

import com.analytics.dota.service.OpenDotaClient;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
@RequiredArgsConstructor
public class OpenDotaWebClientConfig {

    @Bean
    public OpenDotaClient openDotaClient(OpenDotaConfiguration openDotaConfiguration) {
        WebClient client = WebClient.builder()
                .baseUrl(openDotaConfiguration.getUrl())
                .build();
        HttpServiceProxyFactory proxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(client)).build();
        return proxyFactory.createClient(OpenDotaClient.class);
    }
}
