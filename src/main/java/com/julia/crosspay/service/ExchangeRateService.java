package com.julia.crosspay.service;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.julia.crosspay.dto.ExchangeRatePairResponse;
import com.julia.crosspay.model.Currency;

@Service
public class ExchangeRateService {

    private final RestTemplate restTemplate;

    @Value("${exchangerate.api.key}")
    private String apiKey;

    @Value("${exchangerate.api.base-url}")
    private String baseUrl;

    public ExchangeRateService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public BigDecimal getExchangeRate(Currency sourceCurrency, Currency targetCurrency) {

        if (sourceCurrency == targetCurrency) {
            return BigDecimal.ONE;
        }

        String url = String.format(
                "%s/%s/pair/%s/%s",
                baseUrl,
                apiKey,
                sourceCurrency.name(),
                targetCurrency.name()
        );

        ExchangeRatePairResponse response =
                restTemplate.getForObject(url, ExchangeRatePairResponse.class);

        if (response == null) {
            throw new RuntimeException("Erro ao chamar API de câmbio");
        }

        if (!"success".equalsIgnoreCase(response.getResult())) {
            throw new RuntimeException("API de câmbio retornou erro");
        }

        if (response.getConversion_rate() == null) {
            throw new RuntimeException("Taxa de câmbio não encontrada");
        }

        return response.getConversion_rate();
    }
}
