package de.javamark.matchoracle.matchday.boundary;

import io.quarkus.qute.TemplateExtension;

import java.util.Locale;

/**
 * Story r002, without a crest file: where the crest would stand big (match head, stage, club page),
 * the club's short letters stand in instead of an empty disc — "FC Augsburg" is "FCA", "RB Leipzig"
 * "RBL", "1. FC Köln" "FCK". Short tokens (FC, RB, TSG) count whole, every other word with its
 * first letter, numbers not at all; at most three letters.
 */
final class CrestMonogram {

    private static final int MAX = 3;

    private CrestMonogram() {
    }

    @TemplateExtension(namespace = "crest")
    static String monogram(String name) {
        if (name == null || name.isBlank()) {
            return "";
        }
        StringBuilder letters = new StringBuilder();
        for (String token : name.strip().split("\\s+")) {
            if (token.isEmpty() || !Character.isLetter(token.charAt(0))) {
                continue;
            }
            letters.append(token.length() <= 3 && token.chars().allMatch(Character::isLetter) ? token : token.substring(0, 1));
        }
        String m = letters.toString().toUpperCase(Locale.GERMAN);
        return m.length() > MAX ? m.substring(0, MAX) : m;
    }
}
