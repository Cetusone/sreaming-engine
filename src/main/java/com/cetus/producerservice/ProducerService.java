package com.cetus.producerservice;


import com.cetus.producerservice.api.TDataService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProducerService {

    private final TDataService tDataService;
    private final Set<String> figis = new HashSet<>();
    public void addNewFigi(String figi){
        log.info("addNewFigi", figi);
        if(!figis.contains(figi)){
            figis.add(figi);
            tDataService.startStreamForFigis(figis.stream().toList());
        }

    }

}
