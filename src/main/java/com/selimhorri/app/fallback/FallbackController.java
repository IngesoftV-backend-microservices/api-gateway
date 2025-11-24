package com.selimhorri.app.fallback;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
public class FallbackController {
    
    @RequestMapping("/fallback/order")
    public ResponseEntity<Map<String, Object>> orderFallback() {
        return buildFallbackResponse("ORDER-SERVICE", "Order service is temporarily unavailable");
    }
    
    @RequestMapping("/fallback/payment")
    public ResponseEntity<Map<String, Object>> paymentFallback() {
        return buildFallbackResponse("PAYMENT-SERVICE", "Payment service is temporarily unavailable");
    }
    
    @RequestMapping("/fallback/product")
    public ResponseEntity<Map<String, Object>> productFallback() {
        return buildFallbackResponse("PRODUCT-SERVICE", "Product service is temporarily unavailable");
    }
    
    @RequestMapping("/fallback/shipping")
    public ResponseEntity<Map<String, Object>> shippingFallback() {
        return buildFallbackResponse("SHIPPING-SERVICE", "Shipping service is temporarily unavailable");
    }
    
    @RequestMapping("/fallback/user")
    public ResponseEntity<Map<String, Object>> userFallback() {
        return buildFallbackResponse("USER-SERVICE", "User service is temporarily unavailable");
    }
    
    @RequestMapping("/fallback/favourite")
    public ResponseEntity<Map<String, Object>> favouriteFallback() {
        return buildFallbackResponse("FAVOURITE-SERVICE", "Favourite service is temporarily unavailable");
    }
    
    @RequestMapping("/fallback/proxy")
    public ResponseEntity<Map<String, Object>> proxyFallback() {
        return buildFallbackResponse("PROXY-CLIENT", "Proxy client is temporarily unavailable");
    }
    
    private ResponseEntity<Map<String, Object>> buildFallbackResponse(String service, String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.SERVICE_UNAVAILABLE.value());
        response.put("error", "Service Unavailable");
        response.put("message", message);
        response.put("service", service);
        response.put("fallback", true);
        
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }
}

