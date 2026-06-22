package com.vacation.vacationCheckout.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name = "customers")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Customer {

    public Customer(String firstName, String lastName, String address, String postal_code, String phone, Long division_id) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.postal_code = postal_code;
        this.phone = phone;
        this.division = setDivision(division_id);
    }

    public Division setDivision(Long id) {

        Division division = new Division();
        division.setId(id);

        return division;

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id", nullable = false)         //Validation here
    private Long id;

    @ManyToOne
    @JoinColumn(name = "division_id")         //Validation here
    private Division division;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private Set<Cart> carts = new HashSet<>();

    public void add(Cart cart) {

        if (cart != null) {
            if (carts == null) {
                carts = new HashSet<>();
            }
            carts.add(cart);
            cart.setCustomer(this);
        }
    }

    @Column(name = "address", nullable = false)         //Validation here
    private String address;

    @Column(name = "create_date")         //Validation here
    @CreationTimestamp
    private Date create_date;

    @Column(name = "customer_first_name", nullable = false)         //Validation here
    private String firstName;

    @Column(name = "customer_last_name", nullable = false)         //Validation here
    private String lastName;

    @Column(name = "last_update")         //Validation here
    @UpdateTimestamp
    private Date last_update;

    @Column(name = "phone", nullable = false)         //Validation here
    private String phone;

    @Column(name = "postal_code", nullable = false)         //Validation here
    private String postal_code;

}