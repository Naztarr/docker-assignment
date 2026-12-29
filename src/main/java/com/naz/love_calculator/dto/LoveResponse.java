package com.naz.love_calculator.dto;

public class LoveResponse {
    private Long id;
    private String firstName;
    private String secondName;
    private Integer compatibility;
    private String message;

    public LoveResponse(Long id, String firstName, String secondName,
                        Integer compatibility, String message) {
        this.id = id;
        this.firstName = firstName;
        this.secondName = secondName;
        this.compatibility = compatibility;
        this.message = message;
    }
    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    public Integer getCompatibility() {
        return compatibility;
    }

    public String getMessage() {
        return message;
    }
}
