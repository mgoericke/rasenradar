package de.javamark.matchoracle.matchday.boundary;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Story r002: the short letters that stand in for a missing crest read like the ones fans use. */
class CrestMonogramTest {

    @Test
    void shortTokensCountWholeAndNumbersNotAtAll() {
        assertEquals("FCA", CrestMonogram.monogram("FC Augsburg"));
        assertEquals("RBL", CrestMonogram.monogram("RB Leipzig"));
        assertEquals("FCK", CrestMonogram.monogram("1. FC Köln"));
        assertEquals("EF", CrestMonogram.monogram("Eintracht Frankfurt"));
        assertEquals("TSG", CrestMonogram.monogram("TSG Hoffenheim"));
    }

    @Test
    void noNameNoLetters() {
        assertEquals("", CrestMonogram.monogram(null));
        assertEquals("", CrestMonogram.monogram("  "));
    }
}
