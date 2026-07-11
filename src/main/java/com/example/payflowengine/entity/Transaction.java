package com.example.payflowengine.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="rider_id")
    private Rider rider;
    @ManyToOne
    @JoinColumn(name="driver_id")
    private Driver driver;
    @Column(nullable = false)
    private Double amount;

    @Column(name="transaction_type",nullable = false)
    private String transactionType;

    @Column(nullable = false)
    private String status;
    @Column(name="idempotency_key",nullable = false,unique = true)
    private String idempotencyKey;
    @Column(name="created_at",updatable = false)
    private LocalDateTime createdAt;

    public Transaction(){}
    public Transaction(Rider rider,Driver driver,Double amount,String transactionType
    ,String status,String idempotencyKey){
        this.rider=rider;
        this.driver=driver;
        this.amount=amount;
        this.transactionType=transactionType;
        this.status=status;
        this.idempotencyKey=idempotencyKey;

    }
    //getter and setter
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Rider getRider(){return rider;}
    public void setRider(Rider rider){
        this.rider=rider;
    }
    public Driver getDriver(){return driver;}
    public void setDriver(Driver driver){
        this.driver=driver;
    }
    public Double getAmount(){
        return amount;
    }
    public void setAmount(Double amount){
        this.amount=amount;
    }
    public String getTransactionType(){
        return transactionType;
    }
    public void setTransactionType(String transactionType){
        this.transactionType=transactionType;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }
    public String getIdempotencyKey(){
        return idempotencyKey;
    }
    public void setIdempotencyKey(String idempotencyKey){
        this.idempotencyKey=idempotencyKey;
    }
    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt=createdAt;
    }
    @PrePersist
    protected void onCreate(){
        createdAt=LocalDateTime.now();
    }
}
