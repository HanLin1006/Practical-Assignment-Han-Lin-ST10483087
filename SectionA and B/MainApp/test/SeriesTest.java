/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */
import org.junit.jupiter.api.BeforeEach;
import java.util.ArrayList;
import mainapp.Series;
import mainapp.SeriesModel;



public class SeriesTest {
    private Series series;

    @BeforeEach
    public void setUp() {
        series = new Series();
    }

    @Test
    public void TestCaptureAndSearchSeries() {
        // Simulate adding a series directly
        SeriesModel s = new SeriesModel();
        s.SeriesId = "101";
        s.SeriesName = "Extreme Sports";
        s.SeriesAge = 12;
        s.SeriesNumberOfEpisodes = 10;

        // Add manually to list
        series.addSeriesForTest(s);

        // Search it
        SeriesModel result = series.findSeriesById("101");
        assertNotNull(result);
        assertEquals("Extreme Sports", result.SeriesName);
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        SeriesModel result = series.findSeriesById("999");
        assertNull(result);
    }

    @Test
    public void TestUpdateSeries() {
        SeriesModel s = new SeriesModel();
        s.SeriesId = "102";
        s.SeriesName = "Bargain Hunters";
        s.SeriesAge = 10;
        s.SeriesNumberOfEpisodes = 12;
        series.addSeriesForTest(s);

        series.updateSeriesForTest("102", "Bargain Hunters 2025", 15, 20);
        SeriesModel updated = series.findSeriesById("102");

        assertEquals("Bargain Hunters 2025", updated.SeriesName);
        assertEquals(15, updated.SeriesAge);
        assertEquals(20, updated.SeriesNumberOfEpisodes);
    }

    @Test
    public void TestDeleteSeries() {
        SeriesModel s = new SeriesModel();
        s.SeriesId = "103";
        s.SeriesName = "Cooking Show";
        s.SeriesAge = 8;
        s.SeriesNumberOfEpisodes = 5;
        series.addSeriesForTest(s);

        boolean deleted = series.deleteSeriesForTest("103");
        assertTrue(deleted);
        assertNull(series.findSeriesById("103"));
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        boolean deleted = series.deleteSeriesForTest("999");
        assertFalse(deleted);
    }

    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(series.isValidAge(12));
    }

    @Test
    public void TestSeriesAgeRestriction_AgeInvalid() {
        assertFalse(series.isValidAge(25)); // too high
        assertFalse(series.isValidAge(0));  // too low
    }
}

