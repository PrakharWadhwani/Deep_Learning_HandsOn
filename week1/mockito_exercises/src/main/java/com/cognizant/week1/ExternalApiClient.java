package com.cognizant.week1;

public interface ExternalApiClient {
    String fetchData(String endpoint);
    boolean postData(String endpoint, String payload);
}
