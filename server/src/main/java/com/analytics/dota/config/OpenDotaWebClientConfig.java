package com.analytics.dota.config;

import com.analytics.dota.service.opendota.OpenDotaClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
@EnableRetry
@RequiredArgsConstructor
@Slf4j
public class OpenDotaWebClientConfig {

    @Bean
    public OpenDotaClient openDotaClient(OpenDotaConfiguration openDotaConfiguration) {
        final int size = 16 * 1024 * 1024;
        final ExchangeStrategies strategies = ExchangeStrategies.builder()
                .codecs(codecs -> codecs.defaultCodecs().maxInMemorySize(size))
                .build();
        WebClient client = WebClient.builder()
                .baseUrl(openDotaConfiguration.getUrl())
                .exchangeStrategies(strategies)
                .build();
        HttpServiceProxyFactory proxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(client)).build();
        return proxyFactory.createClient(OpenDotaClient.class);
    }
}
