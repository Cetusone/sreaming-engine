package com.cetus.producerservice.api;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.tinkoff.piapi.contract.v1.MarketDataResponse;
import ru.tinkoff.piapi.core.InvestApi;
import ru.tinkoff.piapi.core.stream.MarketDataStreamService;
import ru.tinkoff.piapi.core.stream.StreamProcessor;

import java.time.Instant;
import java.util.List;
import java.util.function.Consumer;

@Service
@RequiredArgsConstructor
@Slf4j
public class TDataService {

    private final InvestApi investApi;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private static final String TOPIC = "market-data-stream";

    private MarketDataStreamService stream;

    public void startStreamForFigis(List<String> figis) {
        log.info("Start Stream for Figis");
        MarketDataStreamService streamService = investApi.getMarketDataStreamService();
        StreamProcessor<MarketDataResponse> processor = response -> {
         if(response.hasLastPrice()) {
             var lastPrice = response.getLastPrice();
             log.info("Last Price: {}", lastPrice,
             lastPrice.getFigi(),
             lastPrice.getPrice().getUnits(),
             lastPrice.getPrice().getNano());
             kafkaTemplate.send(TOPIC, lastPrice.getFigi(), new QuoteMessage(lastPrice.getFigi(), TInvestMapper.toBigDecimal(lastPrice.getPrice()), Instant.now()));
         }

        };
        Consumer<Throwable> onError = error-> log.error("Ошибка в стриме", error);
        var stream = streamService.newStream("data_listener_stream", processor, onError);
        stream.subscribeLastPrices(figis);
    }

}
