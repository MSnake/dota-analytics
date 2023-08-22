package com.analytics.dota.config;

import com.analytics.dota.service.opendota.OpenDotaClient;
import liquibase.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.util.DefaultUriBuilderFactory;
import org.springframework.web.util.UriComponentsBuilder;

@Configuration
@EnableRetry
@RequiredArgsConstructor
@Slf4j
public class OpenDotaWebClientConfig {

    private static final String TOKEN_QUERY_PARAMETER = "api_key";

    @Bean
    public OpenDotaClient openDotaClient(OpenDotaConfiguration openDotaConfiguration) {
        final int size = 32 * 1024 * 1024;
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromHttpUrl(openDotaConfiguration.getUrl());
        if (StringUtil.isNotEmpty(openDotaConfiguration.getApiKey())) {
            uriComponentsBuilder.queryParam(TOKEN_QUERY_PARAMETER, openDotaConfiguration.getApiKey());
        }
        final ExchangeStrategies strategies = ExchangeStrategies.builder()
                .codecs(codecs -> codecs.defaultCodecs().maxInMemorySize(size))
                .build();
        WebClient client = WebClient.builder()
                .uriBuilderFactory(new DefaultUriBuilderFactory(uriComponentsBuilder))
                .exchangeStrategies(strategies)
                .build();
        HttpServiceProxyFactory proxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(client)).build();
        return proxyFactory.createClient(OpenDotaClient.class);
    }
}
