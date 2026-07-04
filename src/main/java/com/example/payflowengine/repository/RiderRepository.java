package com.example.payflowengine.repository;
import com.example.payflowengine.entity.Rider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RiderRepository extends JpaRepository<Rider,Long> {

    List<Rider> id(Long id);
}
