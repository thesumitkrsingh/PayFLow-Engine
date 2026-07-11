package com.example.payflowengine.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
public class DriverDTO {
    private Long id;
    @NotBlank(message="Name is Required")
    private String name;
    @NotBlank(message="Email is required")
    @Email(message="invalid email format")
    private String email;
    private Double walletbalance;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    public DriverDTO(){}
    public DriverDTO(Long id, String name, String email, Double walletbalance, LocalDateTime createdAt, LocalDateTime updatedAt){
        this.id=id;
        this.name=name;
        this.email=email;
        this.walletbalance=walletbalance;
        this.createdAt=createdAt;
        this.updatedAt=updatedAt;

    }
    public Long getId(){
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public  String getEmail(){
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getWalletbalance(){
        return walletbalance;
    }
    public void setWalletbalance(Double walletbalance){
        this.walletbalance=walletbalance;

    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
