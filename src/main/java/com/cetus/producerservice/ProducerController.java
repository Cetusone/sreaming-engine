package com.cetus.producerservice;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
public class ProducerController {

    private final ProducerService producerService;

    @PostMapping
    public void addNewFigi(String figi){
        log.info("addNewFigi");
        producerService.addNewFigi(figi);
    }
}
