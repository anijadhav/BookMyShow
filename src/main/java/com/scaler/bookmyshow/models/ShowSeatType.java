package com.scaler.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "show_seattype_mapping")
public class ShowSeatType extends BaseModel{
    @ManyToOne
    private Show show;
    @ElementCollection
    @Enumerated(EnumType.ORDINAL)
    private SeatType seatType;
    private double price;
}
/*
* ShowSeatType-----Show
*       1---------1
*       M---------1
* */