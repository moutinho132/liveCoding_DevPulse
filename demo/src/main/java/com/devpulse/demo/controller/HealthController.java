package com.devpulse.demo.controller;

import com.devpulse.demo.dto.HealtRequest;
import com.devpulse.demo.model.ServiceHealt;
import org.springframework.web.bind.annotation.*;

import java.util.Random;

@RestController
@RequestMapping("/api")//localhost:8080/api
@CrossOrigin(origins = "http://localhost:60275")//Puerto de Angular
public class HealthController {

    public static final String OPERATIONAL = "OPERATIONAL";

    @PostMapping("/health")//localhost:8080/api/health
    public ServiceHealt checkHealth(@RequestBody HealtRequest request) throws InterruptedException {
        Thread.sleep(600);//simulamos

        int latency = new  Random().nextInt(80)*20; // Latencia entre 20ms y 100ms ;
        return ServiceHealt.builder()
                .serviceName(request.getServiceName())
                .status(OPERATIONAL)
                .latencyMs(latency)
                .build();
    }

}
