package com.carmanagement.service;

import com.carmanagement.dto.CarDTO;
import com.carmanagement.entity.Car;
import com.carmanagement.exception.ResourceNotFoundException;
import com.carmanagement.repository.CarRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CarServiceTest {

    @Mock
    private CarRepository carRepository;

    @InjectMocks
    private CarService carService;

    private Car car;
    private CarDTO carDTO;

    @BeforeEach
    void setUp() {
        car = new Car();
        car.setId(1L);
        car.setMarque("Toyota");
        car.setModele("Corolla");
        car.setPrix(25000.0);
        car.setCarburant("Essence");
        car.setImageUrl("https://example.com/car.jpg");
        car.setDisponible(true);
        car.setDateMiseEnVente(LocalDate.now());

        carDTO = new CarDTO();
        carDTO.setId(1L);
        carDTO.setMarque("Toyota");
        carDTO.setModele("Corolla");
        carDTO.setPrix(25000.0);
        carDTO.setCarburant("Essence");
        carDTO.setImageUrl("https://example.com/car.jpg");
        carDTO.setDisponible(true);
        carDTO.setDateMiseEnVente(LocalDate.now());
    }

    @Test
    @DisplayName("Should return all cars")
    void shouldReturnAllCars() {
        // Given
        List<Car> cars = Arrays.asList(car);
        when(carRepository.findAll()).thenReturn(cars);

        // When
        List<CarDTO> result = carService.getAllCars();

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getMarque()).isEqualTo("Toyota");
        verify(carRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return car by id")
    void shouldReturnCarById() {
        // Given
        when(carRepository.findById(1L)).thenReturn(Optional.of(car));

        // When
        CarDTO result = carService.getCarById(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getMarque()).isEqualTo("Toyota");
        verify(carRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should throw exception when car not found")
    void shouldThrowExceptionWhenCarNotFound() {
        // Given
        when(carRepository.findById(anyLong())).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> carService.getCarById(1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Voiture non trouvée");
    }

    @Test
    @DisplayName("Should create car successfully")
    void shouldCreateCar() {
        // Given
        when(carRepository.save(any(Car.class))).thenReturn(car);

        // When
        CarDTO result = carService.createCar(carDTO);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getMarque()).isEqualTo("Toyota");
        verify(carRepository, times(1)).save(any(Car.class));
    }

    @Test
    @DisplayName("Should update car successfully")
    void shouldUpdateCar() {
        // Given
        when(carRepository.findById(1L)).thenReturn(Optional.of(car));
        when(carRepository.save(any(Car.class))).thenReturn(car);

        // When
        CarDTO result = carService.updateCar(1L, carDTO);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getMarque()).isEqualTo("Toyota");
        verify(carRepository, times(1)).findById(1L);
        verify(carRepository, times(1)).save(any(Car.class));
    }

    @Test
    @DisplayName("Should delete car successfully")
    void shouldDeleteCar() {
        // Given
        when(carRepository.findById(1L)).thenReturn(Optional.of(car));
        doNothing().when(carRepository).delete(any(Car.class));

        // When
        carService.deleteCar(1L);

        // Then
        verify(carRepository, times(1)).findById(1L);
        verify(carRepository, times(1)).delete(any(Car.class));
    }

    @Test
    @DisplayName("Should return cars by marque")
    void shouldReturnCarsByMarque() {
        // Given
        List<Car> cars = Arrays.asList(car);
        when(carRepository.findByMarqueContainingIgnoreCase("Toyota")).thenReturn(cars);

        // When
        List<CarDTO> result = carService.getCarsByMarque("Toyota");

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getMarque()).isEqualTo("Toyota");
    }

    @Test
    @DisplayName("Should return cars by disponibilite")
    void shouldReturnCarsByDisponibilite() {
        // Given
        List<Car> cars = Arrays.asList(car);
        when(carRepository.findByDisponible(true)).thenReturn(cars);

        // When
        List<CarDTO> result = carService.getCarsByDisponibilite(true);

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getDisponible()).isTrue();
    }
}
