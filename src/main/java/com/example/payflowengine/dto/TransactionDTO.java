package com.example.payflowengine.dto;
import java.time.LocalDateTime;
public class TransactionDTO {
    private Long id;
    private Long riderId;
    private Long driverId;
    private Double amount;
    private String transactionType;
    private String status;
    private String idempotencyKey;
    private LocalDateTime createdAt;

    public TransactionDTO(){};
    public TransactionDTO(Long id,Long riderId,Long driverId,Double amount,String transactionType,
                          ,String status,String idempotencyKey,LocalDateTime createdAt){
        this.id=id;
        this.riderId=riderId;
        this.driverId=driverId;
        this.amount=amount;
        this.transactionType=transactionType;
        this.status=status;
        this.idempotencyKey=idempotencyKey;
        this.createdAt=createdAt;

    }
    public Long getId(){return id;}
    public void setId(Long id){
        this.id=id;
    }
    public Long getRiderId(){ return riderId;}
    public void setRiderId(Long riderId){
        this.riderId=riderId;
    }
    public Long getDriverId(){
        return driverId;
    }
    public void setDriverId(Long driverId){
        this.driverId=driverId;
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
    public void setTransactionType(){

    }
}
