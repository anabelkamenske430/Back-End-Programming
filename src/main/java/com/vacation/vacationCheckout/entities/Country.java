package com.vacation.vacationCheckout.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "countries")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "country_id")         //Validation here
    private Long id;

    @OneToMany(cascade = CascadeType.ALL)
    private Set<Division> divisions;

    @Column(name = "country")         //Validation here
    private String country_name;

    @Column(name = "create_date")         //Validation here
    @CreationTimestamp
    private Date create_date;

    @Column(name = "last_update")         //Validation here
    @UpdateTimestamp
    private Date last_update;


}