package com.example.weather.repository;

import com.example.weather.entity.Location;
import com.example.weather.entity.WeatherData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.time.LocalDateTime;

@RepositoryRestResource(path = "weather")
public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {
    Page<WeatherData> findByTimestampGreaterThanEqualAndLocation(
            LocalDateTime timestamp,
            Location location,
            Pageable pageable
    );
}
