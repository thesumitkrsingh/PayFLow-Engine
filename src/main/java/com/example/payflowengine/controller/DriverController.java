package com.example.payflowengine.controller;
import com.example.payflowengine.entity.Driver;
import com.example.payflowengine.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/drivers")
public class DriverController {
    private final DriverRepository driverRepository;

    public DriverController(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    @PostMapping
    public ResponseEntity<Driver> createDriver(@RequestBody Driver driver){
        Driver savedDriver=driverRepository.save(driver);
        return ResponseEntity.status(201).body(savedDriver);
    }
    @GetMapping
    public ResponseEntity<List<Driver>> getAllDrivers(){
        return ResponseEntity.ok(driverRepository.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Driver> getDriverById(@PathVariable Long id){
        return driverRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound()
                        .build());
    }

}
