package com.cartrawler.assessment;

import com.cartrawler.assessment.car.CarResult;
import com.cartrawler.assessment.car.CarResult.FuelPolicy;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeduplicationTest {

    @Test
    void identicalCarsAreDeduplicatedInSet() {

        Set<CarResult> cars = new HashSet<>();
        cars.add(new CarResult("Volkswagen Polo", "NIZA", "EDMR", 12.81d, FuelPolicy.FULLEMPTY));
        cars.add(new CarResult("Volkswagen Polo", "NIZA", "EDMR", 12.81d, FuelPolicy.FULLEMPTY));

        assertEquals(1, cars.size(), "Identical cars should be stored only once");
    }

    @Test
    void sameCarDifferentPriceIsTreatedAsDuplicate() {
        
        Set<CarResult> cars = new HashSet<>();
        cars.add(new CarResult("Toyota Avensis", "AVIS", "IDMR", 373.69d, FuelPolicy.FULLFULL));
        cars.add(new CarResult("Toyota Avensis", "AVIS", "IDMR", 999.00d, FuelPolicy.FULLFULL));

        assertEquals(1, cars.size(), "Same car at a different price should still be a duplicate");
    }
}
