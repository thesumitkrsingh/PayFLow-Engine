package com.example.payflowengine.service;
import  com.example.payflowengine.entity.Driver;
import com.example.payflowengine.entity.Rider;
import com.example.payflowengine.entity.Transaction;
import com.example.payflowengine.repository.DriverRepository;
import com.example.payflowengine.repository.RiderRepository;
import com.example.payflowengine.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class TransferService {
    @Autowired
    private RiderRepository riderRepository;
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private TransactionRepository transactionRepository;
    @Transactional(rollbackFor = Exception.class)
    public Transaction transferMoney(Long riderId,Long driverId,Double amount,String idempotencyKey){
        if(transactionRepository.findByIdempotencyKey(idempotencyKey).isPresent()){
            throw new RuntimeException("Duplicate request.Transaction already processed.");

        }
        Rider rider=riderRepository.findById(riderId)
                .orElseThrow(()->new RuntimeException("Rider Not Found"));
        Driver driver=driverRepository.findById(driverId)
                .orElseThrow(()->new RuntimeException("Driver not found"));
        if(rider.getWalletbalance()<amount){
            throw new RuntimeException("Insufficient balance");

        }
        rider.setWalletbalance(rider.getWalletbalance()-amount);
        riderRepository.save(rider);
        driverRepository.save(driver);
        Transaction transaction=new Transaction(
                rider,
                driver,
                amount,
                "DEBIT",
                "SUCCESS",
                idempotencyKey
        );
        return transactionRepository.save(transaction);
    }
}
