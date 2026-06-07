package btvn.it211_ss20_ex3.controller;

import btvn.it211_ss20_ex3.dto.OrderSummaryDTO;
import btvn.it211_ss20_ex3.service.OrderSummaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderSummaryService orderSummaryService;

    @GetMapping("/my-summary")
    public ResponseEntity<OrderSummaryDTO> getMySummary() {
        return ResponseEntity.ok(orderSummaryService.getMySummary());
    }
}