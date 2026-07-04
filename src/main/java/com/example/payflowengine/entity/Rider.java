package com.example.payflowengine.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="riders")
public class Rider {
   @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
   @Column(nullable=false,length=100)
    private String name;
   @Column(nullable = false,unique = true,length = 100)
   private String email;
   @Column(name="wallet_balance",nullable=false)
    private Double walletbalance=0.0;
   @Column(name="created_at",updatable = false)
   private LocalDateTime createdAt;
   @Column(name="updated_at")
    private LocalDateTime updatedAt;
   public Rider(){}
    public Rider(String name,String email){
       this.name=name;
       this.email=email;
    }
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}

    public String getName(){return name;}
    public void setName(String name){this.name=name;}

    public String getEmail(){return email;}
    public void setEmail(String email){this.email=email;}

    public Double getWalletbalance(){return walletbalance;}
    public void setWalletbalance(Double walletbalance){this.walletbalance=walletbalance;}

    public LocalDateTime getCreatedAt(){return createdAt;}
    public void setCreatedAt(LocalDateTime createdAt){this.createdAt=createdAt;}

    public LocalDateTime getUpdatedAt(){return updatedAt;}
    public void setUpdatedAt(LocalDateTime updatedAt){this.updatedAt=updatedAt;}
    @PrePersist
    protected void onCreate(){
       createdAt=LocalDateTime.now();
       updatedAt=LocalDateTime.now();
    }
    @PreUpdate
    protected void onUpdate(){
       updatedAt=LocalDateTime.now();
    }

}
