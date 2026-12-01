package com.weatherforecast;

import com.weatherforecast.dto.WFRequest;
import com.weatherforecast.dto.WFResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/get-weather")
@CrossOrigin(origins = "http://localhost:3000") // Allow frontend access
public class WFController {

    private final WFService WFService;

    public WFController(WFService WFService) {
        this.WFService = WFService;
    }

    @PostMapping("/get")
    public WFResponse get(@RequestBody WFRequest request) throws Exception {
        return WFService.getWeather(request);
    }

}
