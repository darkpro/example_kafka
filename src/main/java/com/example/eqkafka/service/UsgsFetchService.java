package com.example.eqkafka.service;

import com.example.eqkafka.kafka.ProducerService;
import com.example.eqkafka.model.UsgsModels.Feature;
import com.example.eqkafka.model.UsgsModels.FeatureCollection;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

@Service
public class UsgsFetchService {

    private final WebClient webClient;
    private final ProducerService producer;
    private final ObjectMapper mapper;
    private final String usgsUrl;
    private final String topic;

    public UsgsFetchService(
            ProducerService producer,
            ObjectMapper mapper,
            @Value("${app.usgs.url}") String usgsUrl,
            @Value("${app.kafka.topic}") String topic) {

        this.webClient = WebClient.builder().build();
        this.producer = producer;
        this.mapper = mapper;
        this.usgsUrl = usgsUrl;
        this.topic = topic;
    }

    // ejecuta según app.fetch.interval-ms (p.ej., cada 60s)
    @Scheduled(fixedDelayString = "${app.fetch.interval-ms}")
    public void fetchAndPublish() {
        FeatureCollection fc = webClient.get()
                .uri(usgsUrl)
                .retrieve()
                .bodyToMono(FeatureCollection.class)
                .block();

        if (fc == null || fc.features == null) return;

        for (Feature f : fc.features) {
            try {
                String msg = mapper.writeValueAsString(new SimplifiedEq(
                        f.id,
                        f.properties != null ? f.properties.mag : null,
                        f.properties != null ? f.properties.place : null,
                        f.properties != null ? f.properties.timeEpochMs : null,
                        f.properties != null ? f.properties.url : null
                ));
                producer.send(topic, f.id, msg);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
        }
    }


    static class SimplifiedEq {
        public final String id;
        public final Double magnitude;
        public final String place;
        public final String time_iso;
        public final String url;

        SimplifiedEq(String id, Double magnitude, String place, Long epochMs, String url) {
            this.id = id;
            this.magnitude = magnitude;
            this.place = place;
            this.time_iso = epochMs != null
                    ? DateTimeFormatter.ISO_INSTANT.format(Instant.ofEpochMilli(epochMs).atOffset(ZoneOffset.UTC))
                    : null;
            this.url = url;
        }
    }
}

