package com.example.demo.Entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

@Entity
public class ATMCardDetails {

    @Id
    private String cardNumber;
    private String Mpin;
    private LocalDate expireDate;
    private int CVV;

    @ManyToOne
    @JoinColumn(name = "accountNo")
    @JsonIgnoreProperties("ATMCards")
    private User user;

    @ManyToOne
    @JoinColumn(name = "cardNo")
    @JsonIgnoreProperties("ATMCards")
    private ATMIssuerIdentification issuer;


    public ATMCardDetails() {
    }

    public ATMCardDetails(String cardNumber, String mpin, LocalDate expireDate, int CVV, User user, ATMIssuerIdentification issuer) {
        this.cardNumber = cardNumber;
        Mpin = mpin;
        this.expireDate = expireDate;
        this.CVV = CVV;
        this.user = user;
        this.issuer = issuer;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getMpin() {
        return Mpin;
    }

    public void setMpin(String mpin) {
        Mpin = mpin;
    }

    public LocalDate getExpireDate() {
        return expireDate;
    }

    public void setExpireDate(LocalDate expireDate) {
        this.expireDate = expireDate;
    }

    public int getCVV() {
        return CVV;
    }

    public void setCVV(int CVV) {
        this.CVV = CVV;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ATMIssuerIdentification getIssuer() {
        return issuer;
    }

    public void setIssuer(ATMIssuerIdentification issuer) {
        this.issuer = issuer;
    }


    @Override
    public String toString() {
        return "ATMCardDetails{" +
                "cardNumber='" + cardNumber + '\'' +
                ", Mpin='" + Mpin + '\'' +
                ", expireDate=" + expireDate +
                ", CVV=" + CVV +
                ", user=" + user +
                ", issuer=" + issuer +
                '}';
    }
}
