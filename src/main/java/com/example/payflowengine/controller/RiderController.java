package com.example.payflowengine.controller;
import com.example.payflowengine.entity.Rider;
import com.example.payflowengine.repository.RiderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/riders")
public class RiderController {
    @Autowired
    private RiderRepository riderRepository;
    @PostMapping
    public ResponseEntity<Rider> createRider(@RequestBody Rider rider){
        Rider savedRider=riderRepository.save(rider);
        return ResponseEntity.status(201).body(savedRider);
    }
    @GetMapping
    public ResponseEntity<List<Rider>> getAllRiders(){
        return ResponseEntity.ok(riderRepository.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Rider> getRiderById(@PathVariable Long id){
        return riderRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    
}
