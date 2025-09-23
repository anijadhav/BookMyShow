package com.scaler.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
public class Payment extends BaseModel{

    @ElementCollection
    @Enumerated(EnumType.ORDINAL)
    private PaymentMethod paymentMethod;
    private Date dateOfPayment;
    private double amount;
    private String referenceId;
    @ElementCollection
    @Enumerated(EnumType.ORDINAL)
    private PaymentStatus paymentStatus;
    private Ticket ticket;


}

/*
M--1
1--1
* */