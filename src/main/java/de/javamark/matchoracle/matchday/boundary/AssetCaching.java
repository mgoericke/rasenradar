package de.javamark.matchoracle.matchday.boundary;

import io.vertx.ext.web.Router;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

import java.util.List;

/**
 * Style sheet and scripts loaded with {@code ?v={assetVersion}} ({@link AssetVersion}) change their
 * address with every change of their content, so browser and CDN may keep them for a year instead of
 * the static handler's one day. Stale or ambiguous versions of those assets must revalidate;
 * unversioned resources keep the static handler's own header.
 */
@ApplicationScoped
public class AssetCaching {

    static final String VERSIONED = "public, max-age=31536000, immutable";

    static final String REVALIDATE = "no-cache";

    static String cacheControl(String path, List<String> versions, String currentVersion) {
        if (!path.startsWith("/") || !AssetVersion.VERSIONED.contains(path.substring(1)) || versions.isEmpty()) {
            return null;
        }
        // Old URLs may now serve different bytes. Never cache those as immutable.
        return versions.size() == 1 && currentVersion.equals(versions.getFirst()) ? VERSIONED : REVALIDATE;
    }

    void install(@Observes Router router) {
        router.route().order(-100).handler(rc -> {
            String path = rc.normalizedPath();
            String cacheControl = cacheControl(path, rc.queryParam("v"), SiteGlobals.assetVersion());
            if (cacheControl != null) {
                // set just before the headers go out, after the static handler has written its own
                rc.addHeadersEndHandler(v -> {
                    if (rc.response().getStatusCode() == 200 || rc.response().getStatusCode() == 304) {
                        rc.response().headers().set("Cache-Control", cacheControl);
                    }
                });
            }
            rc.next();
        });
    }
}
