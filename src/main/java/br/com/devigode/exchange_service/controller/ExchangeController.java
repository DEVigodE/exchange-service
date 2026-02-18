package br.com.devigode.exchange_service.controller;

import br.com.devigode.exchange_service.environment.InstanceInformationService;
import br.com.devigode.exchange_service.model.Exchange;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("exchange-service")
public class ExchangeController {

    @Autowired
    InstanceInformationService informationService;

    @GetMapping(value = "/from/{from}/to/{to}/amount/{amount}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Exchange getExchange(
            @PathVariable BigDecimal amount,
            @PathVariable String from,
            @PathVariable String to) {


        return Exchange.builder()
                .id(1001L)
                .from(from)
                .to(to)
                .conversionFactor(BigDecimal.ONE)
                .conversionValue(amount)
                .environment("PORT " + informationService.retrieveServerPort())
                .build();
    }
}
