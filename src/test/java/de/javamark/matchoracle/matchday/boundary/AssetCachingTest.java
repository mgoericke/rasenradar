package de.javamark.matchoracle.matchday.boundary;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AssetCachingTest {

    @Test
    void onlyCurrentVersionOfKnownAssetsIsImmutable() {
        for (String asset : AssetVersion.VERSIONED) {
            assertEquals(AssetCaching.VERSIONED, AssetCaching.cacheControl("/" + asset, List.of("current"), "current"));
        }
        assertNull(AssetCaching.cacheControl("/vendor/htmx.js", List.of("current"), "current"));
        assertNull(AssetCaching.cacheControl("/favicon.svg", List.of("current"), "current"));
    }

    @Test
    void invalidOrAmbiguousVersionsMustRevalidate() {
        assertEquals(AssetCaching.REVALIDATE, AssetCaching.cacheControl("/app.css", List.of("old"), "current"));
        assertEquals(AssetCaching.REVALIDATE, AssetCaching.cacheControl("/app.css", List.of(""), "current"));
        assertEquals(AssetCaching.REVALIDATE, AssetCaching.cacheControl("/app.css", List.of("current", "old"), "current"));
        assertNull(AssetCaching.cacheControl("/app.css", List.of(), "current"));
    }
}
