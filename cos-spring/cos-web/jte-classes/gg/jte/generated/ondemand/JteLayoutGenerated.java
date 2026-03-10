package gg.jte.generated.ondemand;
import com.swe.cos.web.config.CosSecurityUser;
import com.swe.cos.web.utils.ViewSecurityUtils;
import gg.jte.Content;
import java.time.Year;
@SuppressWarnings("unchecked")
public final class JteLayoutGenerated {
	public static final String JTE_NAME = "Layout.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,2,3,5,5,5,5,17,17,17,17,19,25,30,38,38,38,44,46,51,51,51,51,51,51,51,51,51,56,56,56,56,56,56,56,56,56,60,60,62,62,62,62,62,62,62,62,62,66,66,67,69,69,69,69,69,69,69,69,69,74,74,74,74,74,74,74,74,74,80,80,80,80,80,80,80,80,80,84,84,85,87,87,87,87,87,87,87,87,87,91,91,96,98,98,99,99,99,100,100,101,102,102,102,103,103,104,104,104,108,110,110,110,115,115,115,5,6,7,8,9,10,10,10,10};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, String pageTitle, String activePage, Content content, CosSecurityUser authUser, String error, String message) {
		jteOutput.writeContent("\n<!DOCTYPE html>\n<html lang=\"en\">\n<head>\n    <meta charset=\"UTF-8\">\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n    <title>");
		jteOutput.setContext("title", null);
		jteOutput.writeUserContent(pageTitle);
		jteOutput.writeContent("</title>\n\n    ");
		jteOutput.writeContent("\n    <link rel=\"preconnect\" href=\"https://fonts.googleapis.com\">\n    <link rel=\"preconnect\" href=\"https://fonts.gstatic.com\" crossorigin>\n    <link href=\"https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&family=Roboto+Mono:wght@400;500&display=swap\" rel=\"stylesheet\">\n\n    <link rel=\"stylesheet\" href=\"/css/bootstrap.min.css\">\n    ");
		jteOutput.writeContent("\n    <link rel=\"stylesheet\" href=\"/css/style.css\">\n</head>\n<body>\n\n");
		jteOutput.writeContent("\n<header class=\"top-nav\">\n    <div class=\"d-flex justify-content-between align-items-center py-1 px-3\">\n        <div class=\"logo\">\n            <a href=\"/dashboard\" class=\"logo-link\">COS</a>\n        </div>\n\n        <div>\n            <span class=\"text-bg-success p-1\">");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(authUser != null  ? "Welcome, " + authUser.getUserName() : "Guest");
		jteOutput.writeContent("</span>\n            <a href=\"/logout\" class=\"text-bg-danger mx-1 p-1\">Logout</a>\n        </div>\n    </div>\n</header>\n\n");
		jteOutput.writeContent("\n<div class=\"page-wrapper\">\n    ");
		jteOutput.writeContent("\n    <aside class=\"sidebar\">\n        <nav class=\"sidebar-nav\">\n            <ul>\n                <li>\n                    <a href=\"/dashboard\"");
		var __jte_html_attribute_0 = activePage == "dashboard" ? "active" : "";
		if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_0)) {
			jteOutput.writeContent(" class=\"");
			jteOutput.setContext("a", "class");
			jteOutput.writeUserContent(__jte_html_attribute_0);
			jteOutput.setContext("a", null);
			jteOutput.writeContent("\"");
		}
		jteOutput.writeContent(">\n                        <i class=\"icon\">&#128204;</i> Dashboard\n                    </a>\n                </li>\n                <li>\n                    <a href=\"/tickets\"");
		var __jte_html_attribute_1 = activePage == "tickets" ? "active" : "";
		if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_1)) {
			jteOutput.writeContent(" class=\"");
			jteOutput.setContext("a", "class");
			jteOutput.writeUserContent(__jte_html_attribute_1);
			jteOutput.setContext("a", null);
			jteOutput.writeContent("\"");
		}
		jteOutput.writeContent(">\n                        <i class=\"icon\">📦</i> Tickets\n                    </a>\n                </li>\n");
		if (ViewSecurityUtils.isInRole(authUser,"SYSTEM,PAYROLL_STAFF")) {
			jteOutput.writeContent("                <li>\n                    <a href=\"/payments\"");
			var __jte_html_attribute_2 = activePage == "payments" ? "active" : "";
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_2)) {
				jteOutput.writeContent(" class=\"");
				jteOutput.setContext("a", "class");
				jteOutput.writeUserContent(__jte_html_attribute_2);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			jteOutput.writeContent(">\n                        <i class=\"icon\">💳</i> Payments\n                    </a>\n                </li>\n");
		}
		if (ViewSecurityUtils.isAdmin(authUser)) {
			jteOutput.writeContent("                <li>\n                    <a href=\"/locations\"");
			var __jte_html_attribute_3 = activePage == "locations" ? "active" : "";
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_3)) {
				jteOutput.writeContent(" class=\"");
				jteOutput.setContext("a", "class");
				jteOutput.writeUserContent(__jte_html_attribute_3);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			jteOutput.writeContent(">\n                        <i class=\"icon\">🏬</i> Locations\n                    </a>\n                </li>\n                <li>\n                    <a href=\"/orders\"");
			var __jte_html_attribute_4 = activePage == "orders" ? "active" : "";
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_4)) {
				jteOutput.writeContent(" class=\"");
				jteOutput.setContext("a", "class");
				jteOutput.writeUserContent(__jte_html_attribute_4);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			jteOutput.writeContent(">\n                        <i class=\"icon\">📦</i> Orders\n                    </a>\n                </li>\n\n                <li>\n                    <a href=\"/users\"");
			var __jte_html_attribute_5 = activePage == "users" ? "active" : "";
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_5)) {
				jteOutput.writeContent(" class=\"");
				jteOutput.setContext("a", "class");
				jteOutput.writeUserContent(__jte_html_attribute_5);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			jteOutput.writeContent(">\n                        <i class=\"icon\">→</i>Users\n                    </a>\n                </li>\n");
		}
		if (ViewSecurityUtils.isInRole(authUser,"SYSTEM,MENU_MANAGER")) {
			jteOutput.writeContent("                <li>\n                    <a href=\"/menu-items\"");
			var __jte_html_attribute_6 = activePage == "menu-items" ? "active" : "";
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_6)) {
				jteOutput.writeContent(" class=\"");
				jteOutput.setContext("a", "class");
				jteOutput.writeUserContent(__jte_html_attribute_6);
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\"");
			}
			jteOutput.writeContent(">\n                        <i class=\"icon\">🍔</i> Menu Items\n                    </a>\n                </li>\n");
		}
		jteOutput.writeContent("            </ul>\n        </nav>\n    </aside>\n\n    ");
		jteOutput.writeContent("\n    <main class=\"main-content\">\n");
		if (error != null) {
			jteOutput.writeContent("        <div class=\"alert alert-danger\">");
			jteOutput.setContext("div", null);
			jteOutput.writeUserContent(error);
			jteOutput.writeContent("</div>\n");
		}
		if (message != null) {
			jteOutput.writeContent("        <div class=\"alert alert-success\">");
			jteOutput.setContext("div", null);
			jteOutput.writeUserContent(message);
			jteOutput.writeContent("</div>\n");
		}
		jteOutput.writeContent("        ");
		jteOutput.setContext("main", null);
		jteOutput.writeUserContent(content);
		jteOutput.writeContent("\n    </main>\n</div>\n\n");
		jteOutput.writeContent("\n<footer class=\"site-footer d-flex justify-content-center align-items-center\">\n        <p>© ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(Year.now().getValue());
		jteOutput.writeContent(" COS • Built for learning</p>\n</footer>\n<script src=\"/js/bootstrap.bundle.min.js\"></script>\n<script src=\"/js/scripts.js\"></script>\n</body>\n</html>");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		String pageTitle = (String)params.getOrDefault("pageTitle", "COS-Web");
		String activePage = (String)params.getOrDefault("activePage", "");
		Content content = (Content)params.get("content");
		CosSecurityUser authUser = (CosSecurityUser)params.get("authUser");
		String error = (String)params.getOrDefault("error", null);
		String message = (String)params.getOrDefault("message", null);
		render(jteOutput, jteHtmlInterceptor, pageTitle, activePage, content, authUser, error, message);
	}
}
