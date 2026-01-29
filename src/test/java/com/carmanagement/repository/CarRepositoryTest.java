package com.carmanagement.repository;

import com.carmanagement.entity.Car;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@TestPropertySource(properties = {
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.jpa.defer-datasource-initialization=false"
})
class CarRepositoryTest {

    @Autowired
    private CarRepository carRepository;

    private Car car;

    @BeforeEach
    void setUp() {
        carRepository.deleteAll();
        car = new Car();
        car.setMarque("Toyota");
        car.setModele("Corolla");
        car.setPrix(25000.0);
        car.setCarburant("Essence");
        car.setImageUrl("https://example.com/car.jpg");
        car.setDisponible(true);
        car.setDateMiseEnVente(LocalDate.now());
    }

    @Test
    @DisplayName("Should save car successfully")
    void shouldSaveCar() {
        Car savedCar = carRepository.save(car);
        
        assertThat(savedCar).isNotNull();
        assertThat(savedCar.getId()).isNotNull();
        assertThat(savedCar.getMarque()).isEqualTo("Toyota");
    }

    @Test
    @DisplayName("Should find car by id")
    void shouldFindCarById() {
        Car savedCar = carRepository.save(car);
        
        Optional<Car> foundCar = carRepository.findById(savedCar.getId());
        
        assertThat(foundCar).isPresent();
        assertThat(foundCar.get().getMarque()).isEqualTo("Toyota");
    }

    @Test
    @DisplayName("Should find cars by marque")
    void shouldFindCarsByMarque() {
        carRepository.save(car);
        
        List<Car> cars = carRepository.findByMarque("Toyota");
        
        assertThat(cars).hasSize(1);
        assertThat(cars.get(0).getMarque()).isEqualTo("Toyota");
    }

    @Test
    @DisplayName("Should find cars by disponible")
    void shouldFindCarsByDisponible() {
        carRepository.save(car);
        
        List<Car> cars = carRepository.findByDisponible(true);
        
        assertThat(cars).hasSize(1);
        assertThat(cars.get(0).getDisponible()).isTrue();
    }

    @Test
    @DisplayName("Should delete car successfully")
    void shouldDeleteCar() {
        Car savedCar = carRepository.save(car);
        
        carRepository.deleteById(savedCar.getId());
        
        Optional<Car> deletedCar = carRepository.findById(savedCar.getId());
        assertThat(deletedCar).isEmpty();
    }

    @Test
    @DisplayName("Should find cars by marque containing ignore case")
    void shouldFindCarsByMarqueContainingIgnoreCase() {
        carRepository.save(car);
        
        List<Car> cars = carRepository.findByMarqueContainingIgnoreCase("toy");
        
        assertThat(cars).hasSize(1);
        assertThat(cars.get(0).getMarque()).isEqualTo("Toyota");
    }
}
