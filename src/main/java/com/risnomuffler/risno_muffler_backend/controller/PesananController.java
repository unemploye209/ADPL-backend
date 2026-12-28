
package com.risnomuffler.risno_muffler_backend.controller;

import dto.CheckoutRequest;
import com.risnomuffler.risno_muffler_backend.dto.CheckoutResponse;
import com.risnomuffler.risno_muffler_backend.service.PesananService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/pesanan")
public class PesananController {

    private final PesananService pesananService;

    public PesananController(PesananService pesananService) {
        this.pesananService = pesananService;
    }

    @PostMapping("/checkout")
    public ResponseEntity<?> checkout(
            @RequestBody CheckoutRequest request) {

        try {
            CheckoutResponse response =
                    pesananService.checkout(request);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(response);

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }
}
