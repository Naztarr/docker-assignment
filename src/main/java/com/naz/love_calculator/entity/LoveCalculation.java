package com.naz.love_calculator.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "love_calculations")
public class LoveCalculation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;

    private Integer compatibility;
    private String message;

    public LoveCalculation(String firstName, String lastName, Integer compatibility, String message) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.compatibility = compatibility;
        this.message = message;
    }


    public LoveCalculation() {

    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Integer getCompatibility() {
        return compatibility;
    }

    public void setCompatibility(Integer compatibility) {
        this.compatibility = compatibility;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
