package com.cartrawler.assessment;

import com.cartrawler.assessment.app.AssessmentRunner;
import com.cartrawler.assessment.car.CarResult;
import com.cartrawler.assessment.car.CarResult.FuelPolicy;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SortingTest {

    @Test
    void corporateCarsAppearBeforeNonCorporate() {

        CarResult nonCorporate = new CarResult("Volkswagen Polo", "NIZA",  "EDMR", 5.00d,  FuelPolicy.FULLEMPTY);
        CarResult corporate    = new CarResult("Volkswagen Polo", "HERTZ", "EDMR", 99.00d, FuelPolicy.FULLFULL);

        List<CarResult> sorted = AssessmentRunner.sortedCars(Arrays.asList(nonCorporate, corporate));

        assertEquals("HERTZ", sorted.get(0).getSupplierName(), "Corporate car should be first");
        assertEquals("NIZA",  sorted.get(1).getSupplierName(), "Non-corporate car should be second");
    }

    @Test
    void withinCorporateSippCategoryOrderIsRespected() {

        CarResult compact = new CarResult("VW Golf",     "SIXT", "CDMR", 50.00d, FuelPolicy.FULLFULL);
        CarResult economy = new CarResult("VW Polo",     "SIXT", "EDMR", 40.00d, FuelPolicy.FULLFULL);
        CarResult mini    = new CarResult("Peugeot 107", "SIXT", "MCMR", 60.00d, FuelPolicy.FULLFULL);

        List<CarResult> sorted = AssessmentRunner.sortedCars(Arrays.asList(compact, economy, mini));

        assertEquals("MCMR", sorted.get(0).getSippCode(), "Mini (M) should be first");
        assertEquals("EDMR", sorted.get(1).getSippCode(), "Economy (E) should be second");
        assertEquals("CDMR", sorted.get(2).getSippCode(), "Compact (C) should be third");
    }
}
