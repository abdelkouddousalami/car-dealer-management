package com.carmanagement.repository;

import com.carmanagement.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    
    List<Car> findByMarque(String marque);
    
    List<Car> findByDisponible(Boolean disponible);
    
    List<Car> findByMarqueAndDisponible(String marque, Boolean disponible);
    
    List<Car> findByMarqueContainingIgnoreCase(String marque);
}
