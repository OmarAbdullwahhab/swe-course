package gg.jte.generated.ondemand.locations;
import com.swe.cos.web.config.CosSecurityUser;
import com.swe.cos.domain.entities.Location;
import java.util.List;
@SuppressWarnings("unchecked")
public final class JteListGenerated {
	public static final String JTE_NAME = "locations/List.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,2,4,4,4,4,10,10,16,16,30,30,32,32,32,34,34,34,34,35,35,35,35,38,38,41,41,41,41,41,4,5,6,7,8,8,8,8};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, CosSecurityUser authUser, String activePage, List<Location> locations, String error, String message) {
		jteOutput.writeContent("\n");
		gg.jte.generated.ondemand.JteLayoutGenerated.render(jteOutput, jteHtmlInterceptor, "Locations", activePage, new gg.jte.html.HtmlContent() {
			public void writeTo(gg.jte.html.HtmlTemplateOutput jteOutput) {
				jteOutput.writeContent("\n    <div class=\"d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom\">\n        <h5>Locations List</h5>\n        <a href=\"/locations/create\" class=\"btn btn-success\">Add Location</a>\n    </div>\n\n    <table class=\"table table-striped table-hover table-bordered table-sm\">\n        <thead>\n        <tr>\n            <th>Name</th>\n            <th class=\"actions-col\">Actions</th>\n        </tr>\n        </thead>\n        <tbody>\n");
				for (var loc : locations) {
					jteOutput.writeContent("        <tr>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(loc.getName());
					jteOutput.writeContent("</td>\n            <td class=\"actions-col\">\n                <a href=\"/locations/edit/");
					jteOutput.setContext("a", "href");
					jteOutput.writeUserContent(loc.getId());
					jteOutput.setContext("a", null);
					jteOutput.writeContent("\" class=\"btn btn-sm btn-warning\">Edit</a>\n                <a href=\"/locations/delete/");
					jteOutput.setContext("a", "href");
					jteOutput.writeUserContent(loc.getId());
					jteOutput.setContext("a", null);
					jteOutput.writeContent("\" class=\"btn btn-sm btn-danger delete-btn\">Delete</a>\n            </td>\n        </tr>\n");
				}
				jteOutput.writeContent("        </tbody>\n    </table>\n");
			}
		}, authUser, error, message);
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		CosSecurityUser authUser = (CosSecurityUser)params.getOrDefault("authUser", null);
		String activePage = (String)params.getOrDefault("activePage", "locations");
		List<Location> locations = (List<Location>)params.get("locations");
		String error = (String)params.getOrDefault("error", null);
		String message = (String)params.getOrDefault("message", null);
		render(jteOutput, jteHtmlInterceptor, authUser, activePage, locations, error, message);
	}
}
