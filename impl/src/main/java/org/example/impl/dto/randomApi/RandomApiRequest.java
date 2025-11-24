package org.example.impl.dto.randomApi;

import lombok.Data;

@Data
public class RandomApiRequest {
    private final String jsonrpc = "2.0";
    private final String method = "generateIntegers";
    private final String apiKey;
    private final int n = 1;
    private final int min = 1;
    private final int max = 100;
    private final boolean replacement;
    private final String id;
}
