package com.devpulse.demo.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ServiceHealt {
    private String serviceName;
    private String status;
    private int latencyMs;
}
