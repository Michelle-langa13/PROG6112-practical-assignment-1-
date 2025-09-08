/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package com.streamingapp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SeriesTest {
    private Series series;


    // Test 1: Search for existing series
    @Test
    void TestSearchSeries() {
        SeriesModel result = series.searchSeries("101");
        assertNotNull(result, "Series should be found");
        assertEquals("101", result.seriesId);
        assertEquals("Test Series 1", result.seriesName);
        assertEquals("12", result.seriesAge);
        assertEquals("10", result.seriesNumberOfEpisodes);
    }

    // Test 2: Search for non-existing series
    @Test
    void TestSearchSeries_SeriesNotFound() {
        SeriesModel result = series.searchSeries("999");
        assertNull(result, "Series should not be found");
    }

    // Test 3: Update existing series
    @Test
    void TestUpdateSeries() {
        String result = series.updateSeries("101", "16");
        assertEquals("SUCCESS", result, "Series should be updated successfully");
        
        SeriesModel updatedSeries = series.searchSeries("101");
        assertEquals("16", updatedSeries.seriesAge, "Age should be updated to 16");
    }

    // Test 4: Delete existing series
    @Test
    void TestDeleteSeries() {
        String result = series.deleteSeries("101");
        assertEquals("SUCCESS", result, "Series should be deleted successfully");
        
        SeriesModel deletedSeries = series.searchSeries("101");
        assertNull(deletedSeries, "Series should no longer exist after deletion");
    }

    // Test 5: Delete non-existing series
    @Test
    void TestDeleteSeries_SeriesNotFound() {
        String result = series.deleteSeries("999");
        assertEquals("NOT_FOUND", result, "Should return NOT_FOUND for non-existing series");
        
        // Verify the original series are still there
        assertEquals(2, series.getSeriesList(), "No series should be deleted");
    }

    // Test 6: Valid age restriction
    @Test
    void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(series.validateAgeRestriction("12"), "Age 12 should be valid");
        assertTrue(series.validateAgeRestriction("2"), "Age 2 should be valid");
        assertTrue(series.validateAgeRestriction("18"), "Age 18 should be valid");
        assertTrue(series.validateAgeRestriction("9"), "Age 9 should be valid");
    }

    // Test 7: Invalid age restriction
    @Test
    void TestSeriesAgeRestriction_SeriesAgeInvalid() {
        assertFalse(series.validateAgeRestriction("1"), "Age 1 should be invalid");
        assertFalse(series.validateAgeRestriction("19"), "Age 19 should be invalid");
        assertFalse(series.validateAgeRestriction("0"), "Age 0 should be invalid");
        assertFalse(series.validateAgeRestriction("100"), "Age 100 should be invalid");
        assertFalse(series.validateAgeRestriction("ten"), "Non-numeric age should be invalid");
        assertFalse(series.validateAgeRestriction(""), "Empty age should be invalid");
    }
}
