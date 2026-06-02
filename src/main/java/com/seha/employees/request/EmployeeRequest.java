package com.seha.employees.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EmployeeRequest {

    @NotBlank(message = "first name is mandatory")
    @Size(min = 2, max = 50, message = "first name must be between 2 and 50 characters")
    private String firstName;


    @NotBlank(message = "last name is mandatory")
    @Size(min = 2, max = 50, message = "last name must be between 2 and 50 characters")
    private String lastName;

    @NotBlank(message = "email name is mandatory")
    @Email(message = "please provide a valid email address")
    private String email;


    public EmployeeRequest(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
