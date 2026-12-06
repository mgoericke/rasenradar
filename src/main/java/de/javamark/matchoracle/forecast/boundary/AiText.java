package de.javamark.matchoracle.forecast.boundary;

import java.util.regex.Pattern;

/**
 * Model output as a fan reads it. Stored forecasts never change (spec 02), so text written
 * before the prompts were tightened is cleaned when shown: markup the model sometimes emits,
 * the outcome constants it echoed from the draft, and the word it used for the confidence.
 */
final class AiText {

    private static final Pattern BREAK = Pattern.compile("(?i)\\s*</?br\\s*/?>\\s*");
    /** Any other tag the model leaks, e.g. a stray {@code </summary>} — Qute escapes it, so it would show as text. */
    private static final Pattern TAG = Pattern.compile("</?[a-zA-Z][a-zA-Z0-9]*\\s*/?>");
    private static final Pattern BULLET = Pattern.compile("^\\s*[-*•]\\s+");

    private AiText() {
    }

    static String forDisplay(String text) {
        if (text == null) {
            return null;
        }
        String t = BREAK.matcher(text).replaceAll(" ");
        t = TAG.matcher(t).replaceAll("");
        t = t.replaceAll("\\bHOME_WIN\\b", "Heimsieg")
                .replaceAll("\\bAWAY_WIN\\b", "Auswärtssieg")
                .replaceAll("\\bDRAW\\b", "Unentschieden")
                .replace("Konfidenz", "Sicherheit")
                // retrospectives stored before the wording changed address the model directly
                .replace("Lies sie als Basisrate", "Sie gelten als Basisrate");
        return withoutDanglingEnd(t.replaceAll("[ \\t]{2,}", " ").strip());
    }

    /**
     * The JSON answer sometimes leaves its own syntax at the end of a field, e.g. {@code …spricht.“}
     * or {@code …Frankfurter.“}} — a closing brace or a quote that nothing opened. Only the end is
     * touched, and a quote stays when the text opened one.
     */
    private static String withoutDanglingEnd(String t) {
        String s = t;
        while (!s.isEmpty()) {
            char last = s.charAt(s.length() - 1);
            boolean dangling = switch (last) {
                case '}', ']' -> true;
                // German „…“: a closing “ needs an opening „
                case '“' -> count(s, '„') < count(s, '“');
                // „…” or English “…”: a closing ” needs one of both openers
                case '”' -> count(s, '„') + count(s, '“') < count(s, '”');
                case '"' -> count(s, '"') % 2 == 1;
                default -> false;
            };
            if (!dangling) {
                return s;
            }
            s = s.substring(0, s.length() - 1).stripTrailing();
        }
        return s;
    }

    private static int count(String s, char c) {
        int n = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) {
                n++;
            }
        }
        return n;
    }

    /** One line of a retrospective list; the template draws its own bullet, so the model's goes. */
    static String listItem(String line) {
        String t = forDisplay(line);
        return t == null ? null : BULLET.matcher(t).replaceFirst("");
    }
}
