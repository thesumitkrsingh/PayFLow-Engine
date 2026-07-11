package com.example.payflowengine.controller;
import com.example.payflowengine.entity.Transaction;
import com.example.payflowengine.service.TransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
@RequestMapping("/api/transfers")
public class TransferController {
       @Autowired
    private TransferService transferService;
       @PostMapping
    public ResponseEntity<Transaction> transfer(@RequestBody Map<String,Object>request){
           Long riderId=Long.valueOf(request.get("riderId").toString());
           Long driverId=Long.valueOf(request.get("driverId").toString());
           Double amount=Double.valueOf(request.get("amount").toString());
           String idempotencyKey=request.get("idempotencyKey").toString();
           Transaction transaction=transferService.transferMoney(riderId,driverId,amount,idempotencyKey);
           return ResponseEntity.status(201).body(transaction);
       }
}
