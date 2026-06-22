package com.vacation.vacationCheckout.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "carts")
@Getter
@Setter
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_id")         //Validation here
    private Long id;

    @Column(name = "package_price")         //Validation here
    private BigDecimal package_price;

    @Column(name = "party_size")         //Validation here
    private int party_size;

    @Column(name = "status")         //Validation here
    @Enumerated(EnumType.STRING)
    private StatusType.CartStatus status = StatusType.CartStatus.pending;

    @Column(name = "order_tracking_number")         //Validation here
    private String orderTrackingNumber;

    @Column(name = "create_date")         //Validation here
    @CreationTimestamp
    private Date create_date;

    @Column(name = "last_update")         //Validation here
    @UpdateTimestamp
    private Date last_update;

    @ManyToOne
    @JoinColumn(name = "customer_id")         //Validation here
    private Customer customer;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    private Set<CartItem> cartItems = new HashSet<>();

    public void add(CartItem item) {
        if (item != null) {
            if (cartItems == null) {
                cartItems = new HashSet<>();
            }
            cartItems.add(item);
            item.setCart(this);
        }
    }



}