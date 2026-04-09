package org.example.hospital.dto;

import jakarta.validation.constraints.*;

public class PatientDTO {

    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    @NotBlank(message = "Name is required")
    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Min(value = 1, message = "Age must be greater than 0")
    private int age;
    public void setAge(int age) {
        this.age = age;
    }
    public int getAge() {
        return age;
    }

    @NotBlank(message = "Disease is required")
    private String disease;
    public void setDisease(String disease){
        this.disease = disease;
    }
    public String getDisease(){
        return disease;
    }


    // getters & setters

}