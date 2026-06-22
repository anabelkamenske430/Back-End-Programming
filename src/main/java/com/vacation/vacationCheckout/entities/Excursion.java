package com.vacation.vacationCheckout.entities;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "excursions")
@Getter
@Setter
public class Excursion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "excursion_id")         //Validation here
    private Long id;

    @ManyToMany(mappedBy = "excursions")
    private Set<CartItem> cart_item;

    @ManyToOne
    @JoinColumn(name = "vacation_id")         //Validation here
    private Vacation vacation;

    @Column(name = "create_date")         //Validation here
    @CreationTimestamp
    private Date create_date;

    @Column(name = "excursion_price")         //Validation here
    private BigDecimal excursion_price;

    @Column(name = "excursion_title")         //Validation here
    private String excursion_title;

    @Column(name = "image_url")         //Validation here
    private String image_URL;

    @Column(name = "last_update")         //Validation here
    @UpdateTimestamp
    private Date last_update;

}