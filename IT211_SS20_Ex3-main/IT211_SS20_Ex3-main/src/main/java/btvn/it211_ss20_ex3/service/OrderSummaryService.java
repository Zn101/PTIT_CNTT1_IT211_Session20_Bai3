package btvn.it211_ss20_ex3.service;

import btvn.it211_ss20_ex3.dto.OrderSummaryDTO;
import btvn.it211_ss20_ex3.entity.*;
import btvn.it211_ss20_ex3.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderSummaryService {

    private final AppUserRepository appUserRepository;
    private final PurchaseOrderRepository purchaseOrderRepository;

    public OrderSummaryDTO getMySummary() {
        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        AppUser user = appUserRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<PurchaseOrder> completedOrders = purchaseOrderRepository.findAllByUser(user)
                .stream()
                .filter(order -> order.getStatus() == OrderStatus.COMPLETED)
                .toList();

        Double totalSpent = completedOrders
                .stream()
                .flatMap(order -> order.getOrderItems().stream())
                .mapToDouble(item -> item.getQuantity() * item.getUnitPrice())
                .sum();

        List<String> purchasedItems = completedOrders
                .stream()
                .flatMap(order -> order.getOrderItems().stream())
                .map(item -> item.getProduct().getName())
                .distinct()
                .toList();

        return OrderSummaryDTO.builder()
                .totalSpent(totalSpent)
                .purchasedItems(purchasedItems)
                .build();
    }
}