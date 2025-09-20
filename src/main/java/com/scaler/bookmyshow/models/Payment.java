package com.scaler.bookmyshow.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
public class Payment extends BaseModel{

    @ManyToOne
    private PaymentMethod paymentMethod;
    private Date dateOfPayment;
    private double amount;
    private String referenceId;
    @ManyToOne
    private PaymentStatus paymentStatus;
    private Ticket ticket;


}

/*
M--1
1--1
* */