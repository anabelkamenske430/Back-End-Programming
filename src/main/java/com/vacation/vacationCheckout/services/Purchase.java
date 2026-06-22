package com.vacation.vacationCheckout.services;

import com.vacation.vacationCheckout.entities.CartItem;
import com.vacation.vacationCheckout.entities.Cart;
import com.vacation.vacationCheckout.entities.Customer;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class Purchase {
    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;
}