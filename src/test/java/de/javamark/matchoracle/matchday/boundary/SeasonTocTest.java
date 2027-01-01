package de.javamark.matchoracle.matchday.boundary;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Story r085 "Wegweiser": the topic navigation lists every section in page order,
 * each link jumps to an existing section and its text equals the section heading — so a section that
 * is added, renamed or moved without the navigation leaves neither a dead nor a wrong link.
 */
class SeasonTocTest {

    private static final Pattern TOC = Pattern.compile("<nav class=\"season-section-links\".*?</nav>", Pattern.DOTALL);
    private static final Pattern LINK = Pattern.compile("<a href=\"#([^\"]+)\">([^<]+)</a>");
    private static final Pattern SECTION = Pattern.compile(
            "<section class=\"season-block\" id=\"([^\"]+)\"[^>]*>\\s*<h2 id=\"[^\"]+\">([^<]+)</h2>");

    @Test
    void rowMatchesTheSectionsOfThePage() throws IOException {
        String page = template();
        Matcher toc = TOC.matcher(page);
        List<String> links = new ArrayList<>();
        int groups = 0;
        while (toc.find()) {
            groups++;
            links.addAll(pairs(LINK.matcher(toc.group())));
        }
        assertEquals(4, groups, "season page should have four topic groups");
        List<String> sections = pairs(SECTION.matcher(page));

        assertTrue(sections.size() > 6, "the row is only meant for pages with more than six sections");
        assertEquals(sections, links);
    }

    @Test
    void categoryLinksMatchPanels() throws IOException {
        String page = template();
        Matcher nav = Pattern.compile("<nav class=\"season-category-nav\".*?</nav>", Pattern.DOTALL).matcher(page);
        assertTrue(nav.find());
        List<String> links = new ArrayList<>();
        Matcher link = LINK.matcher(nav.group());
        while (link.find()) links.add(link.group(1));
        List<String> panels = new ArrayList<>();
        Matcher panel = Pattern.compile("<div class=\"season-category-panel\" id=\"([^\"]+)\"").matcher(page);
        while (panel.find()) panels.add(panel.group(1));
        assertEquals(4, panels.size());
        assertEquals(panels, links);
    }

    private static List<String> pairs(Matcher m) {
        List<String> out = new ArrayList<>();
        while (m.find()) out.add(m.group(1) + " → " + m.group(2));
        return out;
    }

    private static String template() throws IOException {
        try (InputStream in = SeasonTocTest.class.getResourceAsStream("/templates/MatchdayPages/season.html")) {
            assertNotNull(in, "season template not on the classpath");
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
