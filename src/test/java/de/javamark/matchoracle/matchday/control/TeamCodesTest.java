package de.javamark.matchoracle.matchday.control;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** The disc in place of a missing crest carries a club code (styleguide "Wappen"). */
class TeamCodesTest {

    @Test
    void aMaintainedFanCodeWins() {
        assertEquals("BVB", TeamCodes.of(7, "Borussia Dortmund", "Dortmund"));
        assertEquals("SGE", TeamCodes.of(91, "Eintracht Frankfurt", "Frankfurt"));
    }

    @Test
    void withoutAFanCodeTheClubTypeWordsAndNumbersGo() {
        assertEquals("KÖL", TeamCodes.derived("1. FC Köln", null));
        assertEquals("STP", TeamCodes.derived("FC St. Pauli", "St. Pauli"));
        assertEquals("ULM", TeamCodes.derived("SSV Ulm 1846", "SSV Ulm 1846"));
        assertEquals("SCH", TeamCodes.derived("FC Schalke 04", null));
    }

    @Test
    void aShortNameThatAlreadyIsACodeStays() {
        assertEquals("HSV", TeamCodes.derived("Hamburger SV", "HSV"));
        assertEquals("S04", TeamCodes.derived("FC Schalke 04", "S04"));
    }

    @Test
    void aClubOutsideTheBundesligaFallsBackToItsName() {
        assertEquals("BAR", TeamCodes.of(-1, "FC Barcelona", "Barcelona"));
    }
}
