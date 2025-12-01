package com.example.weather.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "locations")
public class Location {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "city_name", nullable = false)
    private String cityName;
    
    @Column(name = "country_code", nullable = false)
    private String countryCode;
    
    @Column(name = "latitude")
    private Double latitude;
    
    @Column(name = "longitude")
    private Double longitude;
    
    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<WeatherData> weatherDataList = new ArrayList<>();
    
    public Location() {}
    
    public Location(String cityName, String countryCode, Double latitude, Double longitude) {
        this.cityName = cityName;
        this.countryCode = countryCode;
        this.latitude = latitude;
        this.longitude = longitude;
    }
    
    public void addWeatherData(WeatherData weatherData) {
        weatherDataList.add(weatherData);
        weatherData.setLocation(this);
    }
    
    public void removeWeatherData(WeatherData weatherData) {
        weatherDataList.remove(weatherData);
        weatherData.setLocation(null);
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCityName() { return cityName; }
    public void setCityName(String cityName) { this.cityName = cityName; }
    
    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String countryCode) { this.countryCode = countryCode; }
    
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    
    public List<WeatherData> getWeatherDataList() { return weatherDataList; }
    public void setWeatherDataList(List<WeatherData> weatherDataList) { 
        this.weatherDataList = weatherDataList; 
    }
    
    @Override
    public String toString() {
        return "Location{" +
                "id=" + id +
                ", cityName='" + cityName + '\'' +
                ", countryCode='" + countryCode + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }
}