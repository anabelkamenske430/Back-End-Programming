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
@Table(name = "vacations")
@Getter
@Setter
public class Vacation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vacation_id")         //Validation here
    private Long id;

    @OneToMany(mappedBy = "vacation", cascade = CascadeType.ALL)
    private Set<Excursion> excursions;

    @Column(name = "create_date")         //Validation here
    @CreationTimestamp
    private Date create_date;

    @Column(name = "description")         //Validation here
    private String description;

    @Column(name = "image_url")         //Validation here
    private String image_URL;

    @Column(name = "last_update")         //Validation here
    @UpdateTimestamp
    private Date last_update;

    @Column(name = "travel_fare_price")         //Validation here
    private BigDecimal travel_price;

    @Column(name = "vacation_title")         //Validation here
    private String vacation_title;



}