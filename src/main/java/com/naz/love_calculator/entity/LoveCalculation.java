package com.naz.love_calculator.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "love_calculations")
public class LoveCalculation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    @Column(name = "second_name")
    private String secondName;

    private Integer compatibility;

    private String message;

    public LoveCalculation(String firstName, String secondName,
                           Integer compatibility, String message) {
        this.firstName = firstName;
        this.secondName = secondName;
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

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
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
