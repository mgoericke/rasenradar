package de.javamark.matchoracle.matchday.boundary;

import de.javamark.matchoracle.matchday.boundary.MatchdayPageModels.Nav;
import io.quarkus.qute.CheckedTemplate;
import io.quarkus.qute.TemplateInstance;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

/**
 * Story r005, for every address: a page a browser asks for that is not there ends on a page with
 * the navigation, the search and the way to the current matchday — not on the browser's own empty
 * error. The JSON API and htmx fragments keep a plain 404; they are read by code, not by a fan.
 */
public class NotFoundPages {

    @CheckedTemplate
    static class Templates {
        static native TemplateInstance notFound(Nav nav);
    }

    @ServerExceptionMapper
    public Response notFound(NotFoundException e, HttpHeaders headers) {
        if (!wantsPage(headers)) {
            return Response.status(Response.Status.NOT_FOUND).type(MediaType.TEXT_PLAIN).entity("Not found").build();
        }
        return Response.status(Response.Status.NOT_FOUND)
                .type(MediaType.TEXT_HTML_TYPE.withCharset("UTF-8"))
                .entity(Templates.notFound(Nav.page("not-found")).render())
                .build();
    }

    private static boolean wantsPage(HttpHeaders headers) {
        if (headers.getHeaderString("HX-Request") != null) {
            return false;
        }
        return headers.getAcceptableMediaTypes().stream()
                .anyMatch(t -> "text".equals(t.getType()) && "html".equals(t.getSubtype()));
    }
}
