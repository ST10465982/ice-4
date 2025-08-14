package com.mycompany.tvseriesgmanager;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class SeriesTest {

    private Series seriesApp;

    @BeforeEach
    public void setUp() {
        seriesApp = new Series();
        seriesApp.addSeries(new SeriesModel("S001", "Breaking Bad", 16, 62));
    }

    @Test
    public void TestSearchSeries() {
        SeriesModel result = seriesApp.searchSeriesById("S001");
        assertNotNull(result, "Series should be found.");
        assertEquals("Breaking Bad", result.SeriesName);
        assertEquals(16, result.SeriesAge);
        assertEquals(62, result.SeriesNumberOfEpisodes);
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        SeriesModel result = seriesApp.searchSeriesById("S999");
        assertNull(result, "Series should not be found.");
    }

    @Test
    public void TestUpdateSeries() {
        boolean updated = seriesApp.updateSeriesById("S001", "Better Call Saul", 15, 50);
        assertTrue(updated, "Series should be updated.");
        SeriesModel updatedSeries = seriesApp.searchSeriesById("S001");
        assertEquals("Better Call Saul", updatedSeries.SeriesName);
        assertEquals(15, updatedSeries.SeriesAge);
        assertEquals(50, updatedSeries.SeriesNumberOfEpisodes);
    }

    @Test
    public void TestDeleteSeries() {
        boolean deleted = seriesApp.deleteSeriesById("S001");
        assertTrue(deleted, "Series should be deleted.");
        assertNull(seriesApp.searchSeriesById("S001"), "Deleted series should not exist.");
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        boolean deleted = seriesApp.deleteSeriesById("S999");
        assertFalse(deleted, "Series should not be deleted because it does not exist.");
    }

    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(seriesApp.isValidAge(15), "Age should be valid.");
        assertTrue(seriesApp.isValidAge(2), "Lower bound age should be valid.");
        assertTrue(seriesApp.isValidAge(18), "Upper bound age should be valid.");
    }

    @Test
    public void TestSeriesAgeRestriction_AgeInvalid() {
        assertFalse(seriesApp.isValidAge(1), "Age below 2 should be invalid.");
        assertFalse(seriesApp.isValidAge(19), "Age above 18 should be invalid.");
    }
}
