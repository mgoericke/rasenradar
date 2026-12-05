package de.javamark.matchoracle.matchday.control;

import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * The club code shown on the disc that stands in for a missing crest (styleguide "Wappen").
 * A fan code maintained in {@code stadiums.jsonl} wins (BVB, SGE, B04); clubs without one —
 * cup, Champions League and Nations League sides — get a code derived from their name.
 */
public final class TeamCodes {

    /** Words that say what kind of club it is, not which one: "1. FC Köln" is Köln. */
    private static final Set<String> CLUB_WORDS = Set.of(
            "FC", "SC", "SV", "SSV", "TSV", "VFB", "VFL", "TSG", "SPVGG", "DSC", "FSV", "RB", "BSC", "SG", "SK", "AC", "AS", "CF", "CD");

    private TeamCodes() {
    }

    /** @param externalId the club's OpenLigaDB team id; {@code shortName} may be null */
    public static String of(int externalId, String name, String shortName) {
        return Stadiums.of(externalId).map(Stadiums.Stadium::code).filter(c -> c != null && !c.isBlank())
                .orElseGet(() -> derived(name, shortName));
    }

    /**
     * A short name that already is a code stays (HSV, S04: at most four characters, no lower case).
     * Otherwise the club-type words and numbers go, and the first three letters of what is left
     * become the code (1. FC Köln → KÖL, FC St. Pauli → STP, SSV Ulm 1846 → ULM).
     */
    static String derived(String name, String shortName) {
        String basis = shortName == null || shortName.isBlank() ? name : shortName.strip();
        if (basis == null || basis.isBlank()) {
            return null;
        }
        if (basis.length() <= 4 && basis.equals(basis.toUpperCase(Locale.GERMAN)) && !basis.contains(" ")) {
            return basis;
        }
        String letters = Arrays.stream(basis.split("[\\s.]+"))
                .filter(w -> !w.isEmpty())
                .filter(w -> !CLUB_WORDS.contains(w.toUpperCase(Locale.GERMAN)))
                .filter(w -> !w.chars().allMatch(Character::isDigit))
                .collect(Collectors.joining())
                .replaceAll("[^\\p{L}]", "");
        if (letters.isEmpty()) {
            letters = basis.replaceAll("[^\\p{L}]", "");
        }
        return letters.substring(0, Math.min(3, letters.length())).toUpperCase(Locale.GERMAN);
    }
}
