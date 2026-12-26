package com.houseofyameenah.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Customer customer;

    private String serviceName;

    private LocalDateTime appointmentTime;

    /** BOOKED or COMPLETED */
    private String status = "BOOKED";

    @ManyToOne
    private AppUser bookedBy;

    @Column(length = 500)
    private String notes;
}
