package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@RestController
public class InfoController {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @GetMapping("/info")
    public Map<String, String> getInfo() throws Exception {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        String hostName = InetAddress.getLocalHost().getHostName();

        return Map.of(
                "currentTimestamp", timestamp,
                "hostName", hostName
        );
    }
}
