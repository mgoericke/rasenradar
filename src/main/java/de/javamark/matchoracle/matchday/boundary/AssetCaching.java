package de.javamark.matchoracle.matchday.boundary;

import io.vertx.ext.web.Router;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

/**
 * Style sheet and scripts loaded with {@code ?v={assetVersion}} ({@link AssetVersion}) change their
 * address with every change of their content, so browser and CDN may keep them for a year instead of
 * the static handler's one day. Everything else keeps the static handler's own header.
 */
@ApplicationScoped
public class AssetCaching {

    static final String VERSIONED = "public, max-age=31536000, immutable";

    void install(@Observes Router router) {
        router.route().order(-100).handler(rc -> {
            String path = rc.normalizedPath();
            if ((path.endsWith(".css") || path.endsWith(".js")) && rc.request().getParam("v") != null) {
                // set just before the headers go out, after the static handler has written its own
                rc.addHeadersEndHandler(v -> {
                    if (rc.response().getStatusCode() == 200) {
                        rc.response().headers().set("Cache-Control", VERSIONED);
                    }
                });
            }
            rc.next();
        });
    }
}
