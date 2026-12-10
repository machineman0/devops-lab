package com.devopslab.backend;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public Map<String, String> hello() throws UnknownHostException {
        return Map.of(
                "message", "Hello from devops-lab",
                "host", InetAddress.getLocalHost().getHostName()
        );
    }
}
