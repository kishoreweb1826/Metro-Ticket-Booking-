package com.trialProject.MetroPassengers.MetroEntity;


import jakarta.persistence.*;

@Entity
@Table(name = "Passengers")
public class PassengerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String passengerName;
    private String travelTicketNo;
    private String bookingEmail;

    public PassengerEntity(Long id, String passengerName, String travelTicketNo, String bookingEmail) {
        this.id = id;
        this.passengerName = passengerName;
        this.travelTicketNo = travelTicketNo;
        this.bookingEmail = bookingEmail;
    }

    public PassengerEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getTravelTicketNo() {
        return travelTicketNo;
    }

    public void setTravelTicketNo(String travelTicketNo) {
        this.travelTicketNo = travelTicketNo;
    }

    public String getBookingEmail() {
        return bookingEmail;
    }

    public void setBookingEmail(String bookingEmail) {
        this.bookingEmail = bookingEmail;
    }
}
