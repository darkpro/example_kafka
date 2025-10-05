package com.example.eqkafka.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class UsgsModels {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class FeatureCollection {
        public String type;
        public List<Feature> features;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Feature {
        public String id;
        public Properties properties;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Properties {
        public Double mag;
        public String place;
        @JsonProperty("time")
        public Long timeEpochMs; // epoch ms
        public String url;
    }
}

