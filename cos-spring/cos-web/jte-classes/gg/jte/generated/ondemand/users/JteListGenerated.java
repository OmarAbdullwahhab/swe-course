package gg.jte.generated.ondemand.users;
import com.swe.cos.web.config.CosSecurityUser;
import com.swe.cos.domain.entities.User;
import java.util.List;
@SuppressWarnings("unchecked")
public final class JteListGenerated {
	public static final String JTE_NAME = "users/List.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,2,4,4,4,4,10,10,16,16,33,33,35,35,35,36,36,36,37,37,37,38,38,38,40,40,40,40,41,41,41,41,44,44,47,47,47,47,47,4,5,6,7,8,8,8,8};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, CosSecurityUser authUser, String activePage, List<User> users, String error, String message) {
		jteOutput.writeContent("\n");
		gg.jte.generated.ondemand.JteLayoutGenerated.render(jteOutput, jteHtmlInterceptor, "Users", activePage, new gg.jte.html.HtmlContent() {
			public void writeTo(gg.jte.html.HtmlTemplateOutput jteOutput) {
				jteOutput.writeContent("\n    <div class=\"d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom\">\n        <h5>Users List</h5>\n        <a href=\"/users/create\" class=\"btn btn-success\">Add User</a>\n    </div>\n\n    <table class=\"table table-striped table-hover table-bordered table-sm\">\n        <thead>\n        <tr>\n            <th>User Id</th>\n            <th>Name</th>\n            <th>Email</th>\n            <th>User Type</th>\n            <th class=\"actions-col\">Actions</th>\n        </tr>\n        </thead>\n        <tbody>\n");
				for (var u : users) {
					jteOutput.writeContent("        <tr>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(u.getUserId());
					jteOutput.writeContent("</td>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(u.getName());
					jteOutput.writeContent("</td>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(u.getEmail());
					jteOutput.writeContent("</td>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(u.getUserType());
					jteOutput.writeContent("</td>\n            <td class=\"actions-col\">\n                <a href=\"/users/edit/");
					jteOutput.setContext("a", "href");
					jteOutput.writeUserContent(u.getId());
					jteOutput.setContext("a", null);
					jteOutput.writeContent("\" class=\"btn btn-sm btn-warning\">Edit</a>\n                <a href=\"/users/delete/");
					jteOutput.setContext("a", "href");
					jteOutput.writeUserContent(u.getId());
					jteOutput.setContext("a", null);
					jteOutput.writeContent("\" class=\"btn btn-sm btn-danger delete-btn\">Delete</a>\n            </td>\n        </tr>\n");
				}
				jteOutput.writeContent("        </tbody>\n    </table>\n");
			}
		}, authUser, error, message);
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		CosSecurityUser authUser = (CosSecurityUser)params.getOrDefault("authUser", null);
		String activePage = (String)params.getOrDefault("activePage", "users");
		List<User> users = (List<User>)params.get("users");
		String error = (String)params.getOrDefault("error", null);
		String message = (String)params.getOrDefault("message", null);
		render(jteOutput, jteHtmlInterceptor, authUser, activePage, users, error, message);
	}
}
