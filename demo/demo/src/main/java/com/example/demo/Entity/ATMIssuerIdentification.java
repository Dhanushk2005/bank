package com.example.demo.Entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class ATMIssuerIdentification {

    @Id
    private long IINNumber;
    private String IINName;
    private String country;
    private String cardType;
    private String level;

    @OneToMany(mappedBy = "issuer" , cascade = CascadeType.ALL)
    @JsonIgnoreProperties("issuer")
    private List<ATMCardDetails> ATMCards;

    public ATMIssuerIdentification() {
    }

    public ATMIssuerIdentification(long IINNumber, String IINName, String country, String cardType, String level, List<ATMCardDetails> ATMCards) {
        this.IINNumber = IINNumber;
        this.IINName = IINName;
        this.country = country;
        this.cardType = cardType;
        this.level = level;
        this.ATMCards = ATMCards;
    }

    public List<ATMCardDetails> getATMCards() {
        return ATMCards;
    }

    public void setATMCards(List<ATMCardDetails> ATMCards) {
        this.ATMCards = ATMCards;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getIINName() {
        return IINName;
    }

    public void setIINName(String IINName) {
        this.IINName = IINName;
    }

    public long getIINNumber() {
        return IINNumber;
    }

    public void setIINNumber(long IINNumber) {
        this.IINNumber = IINNumber;
    }

    @Override
    public String toString() {
        return "ATMIssuerIdentification{" +
                "IINNumber=" + IINNumber +
                ", IINName='" + IINName + '\'' +
                ", country='" + country + '\'' +
                ", cardType='" + cardType + '\'' +
                ", level='" + level + '\'' +
                ", ATMCards=" + ATMCards +
                '}';
    }
}
