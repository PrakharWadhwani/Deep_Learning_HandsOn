package com.cognizant.week2.repository;

import com.cognizant.week2.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CountryRepository extends JpaRepository<Country, String> {
    
    List<Country> findByNameContainingIgnoreCase(String keyword);

    @Query("SELECT c FROM Country c WHERE c.code = :code")
    Country getCountryByCode(String code);
}
