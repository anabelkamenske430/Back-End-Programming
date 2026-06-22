package com.vacation.vacationCheckout.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Date;
import java.util.Set;

@Entity
@Table(name = "divisions")
@Getter
@Setter
public class Division {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "division_id")         //Validation here
    private Long id;

    @Column(name = "division")         //Validation here
    private String division_name;

    @Column(name = "create_date")         //Validation here
    @CreationTimestamp
    private Date create_date;

    @Column(name = "last_update")         //Validation here
    @UpdateTimestamp
    private Date last_update;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id", nullable = false, insertable = false, updatable = false)         //Validation here
    private Country country;

    @OneToMany(cascade = CascadeType.ALL)
    private Set<Customer> customers;

    @Column(name = "country_id")
    private long country_id ;
    public void setCountry(Country country) {
        setCountry_id(country.getId());
        this.country = country;
    }

}