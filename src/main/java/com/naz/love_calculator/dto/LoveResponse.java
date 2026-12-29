package com.naz.love_calculator.dto;

public class LoveResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private Integer compatibility;
    private String message;

    public LoveResponse(Long id, String firstName, String lastName,
                        Integer compatibility, String message) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.compatibility = compatibility;
        this.message = message;
    }
    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Integer getCompatibility() {
        return compatibility;
    }

    public String getMessage() {
        return message;
    }
}
