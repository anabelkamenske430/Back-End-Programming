package com.vacation.vacationCheckout.controllers;

import com.vacation.vacationCheckout.services.CheckoutService;
import com.vacation.vacationCheckout.services.Purchase;
import com.vacation.vacationCheckout.services.PurchaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/checkout")
@CrossOrigin("http://localhost:4200") // Adjust for your frontend
public class CheckoutController {

    private CheckoutService checkoutService;

    @Autowired
    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @PostMapping("/purchase")
    public PurchaseResponse placeOrder(@RequestBody Purchase purchase) {
        return checkoutService.checkout(purchase);
    }
}