package com.example.weather.repository;

import com.example.weather.entity.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;

@RepositoryRestResource(path = "locations")
public interface LocationRepository extends JpaRepository<Location, Long> {
    Page<Location> findByCountryCode(String countryCode, Pageable pageable);
    Optional<Location> findByCityName(String cityName);
}
