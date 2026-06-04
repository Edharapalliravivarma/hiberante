package com.entity;

import javax.persistence.*;

@Entity
@Table(name="ticket")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ticketId;

    private String trainName;
    private String source;
    private String destination;

    @OneToOne(cascade = CascadeType.ALL)
    private Passenger passenger;

    public Ticket() {
    }

    public Ticket(String trainName,
                  String source,
                  String destination,
                  Passenger passenger) {

        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.passenger = passenger;
    }

    public int getTicketId() {
        return ticketId;
    }

    public String getTrainName() {
        return trainName;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public Passenger getPassenger() {
        return passenger;
    }
}