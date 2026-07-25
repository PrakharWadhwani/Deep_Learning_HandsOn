package com.cognizant.week1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExternalApiClientTest {

    @Mock
    private ExternalApiClient externalApiClient;

    @Test
    void testFetchData_MockingAndStubbing() {
        // Arrange
        when(externalApiClient.fetchData("/api/users")).thenReturn("{\"status\":\"success\",\"count\":5}");

        // Act
        String response = externalApiClient.fetchData("/api/users");

        // Assert
        assertNotNull(response);
        assertTrue(response.contains("success"));
        verify(externalApiClient, times(1)).fetchData("/api/users");
    }

    @Test
    void testPostData_Stubbing() {
        when(externalApiClient.postData(eq("/api/data"), anyString())).thenReturn(true);

        boolean result = externalApiClient.postData("/api/data", "{\"key\":\"value\"}");

        assertTrue(result);
        verify(externalApiClient).postData("/api/data", "{\"key\":\"value\"}");
    }
}
