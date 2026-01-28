package com.carmanagement.service;

import com.carmanagement.dto.CarDTO;
import com.carmanagement.entity.Car;
import com.carmanagement.exception.ResourceNotFoundException;
import com.carmanagement.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CarService {

    private final CarRepository carRepository;

    public List<CarDTO> getAllCars() {
        log.info("Fetching all cars");
        return carRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public CarDTO getCarById(Long id) {
        log.info("Fetching car with id: {}", id);
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Voiture non trouvée avec l'id: " + id));
        return convertToDTO(car);
    }

    public List<CarDTO> getCarsByMarque(String marque) {
        log.info("Fetching cars by marque: {}", marque);
        return carRepository.findByMarqueContainingIgnoreCase(marque).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<CarDTO> getCarsByDisponibilite(Boolean disponible) {
        log.info("Fetching cars by disponibilite: {}", disponible);
        return carRepository.findByDisponible(disponible).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<CarDTO> searchCars(String marque, Boolean disponible) {
        log.info("Searching cars with marque: {} and disponible: {}", marque, disponible);
        
        if (marque != null && disponible != null) {
            return carRepository.findByMarqueAndDisponible(marque, disponible).stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        } else if (marque != null) {
            return getCarsByMarque(marque);
        } else if (disponible != null) {
            return getCarsByDisponibilite(disponible);
        } else {
            return getAllCars();
        }
    }

    @Transactional
    public CarDTO createCar(CarDTO carDTO) {
        log.info("Creating new car: {}", carDTO);
        Car car = convertToEntity(carDTO);
        Car savedCar = carRepository.save(car);
        log.info("Car created successfully with id: {}", savedCar.getId());
        return convertToDTO(savedCar);
    }

    @Transactional
    public CarDTO updateCar(Long id, CarDTO carDTO) {
        log.info("Updating car with id: {}", id);
        Car existingCar = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Voiture non trouvée avec l'id: " + id));

        existingCar.setMarque(carDTO.getMarque());
        existingCar.setModele(carDTO.getModele());
        existingCar.setPrix(carDTO.getPrix());
        existingCar.setCarburant(carDTO.getCarburant());
        existingCar.setImageUrl(carDTO.getImageUrl());
        existingCar.setDisponible(carDTO.getDisponible());
        existingCar.setDateMiseEnVente(carDTO.getDateMiseEnVente());

        Car updatedCar = carRepository.save(existingCar);
        log.info("Car updated successfully with id: {}", updatedCar.getId());
        return convertToDTO(updatedCar);
    }

    @Transactional
    public void deleteCar(Long id) {
        log.info("Deleting car with id: {}", id);
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Voiture non trouvée avec l'id: " + id));
        carRepository.delete(car);
        log.info("Car deleted successfully with id: {}", id);
    }

    private CarDTO convertToDTO(Car car) {
        CarDTO dto = new CarDTO();
        dto.setId(car.getId());
        dto.setMarque(car.getMarque());
        dto.setModele(car.getModele());
        dto.setPrix(car.getPrix());
        dto.setCarburant(car.getCarburant());
        dto.setImageUrl(car.getImageUrl());
        dto.setDisponible(car.getDisponible());
        dto.setDateMiseEnVente(car.getDateMiseEnVente());
        return dto;
    }

    private Car convertToEntity(CarDTO dto) {
        Car car = new Car();
        car.setMarque(dto.getMarque());
        car.setModele(dto.getModele());
        car.setPrix(dto.getPrix());
        car.setCarburant(dto.getCarburant());
        car.setImageUrl(dto.getImageUrl());
        car.setDisponible(dto.getDisponible());
        car.setDateMiseEnVente(dto.getDateMiseEnVente());
        return car;
    }
}
