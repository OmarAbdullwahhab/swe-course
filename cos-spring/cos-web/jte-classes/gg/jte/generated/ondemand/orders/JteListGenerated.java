package gg.jte.generated.ondemand.orders;
import com.swe.cos.web.config.CosSecurityUser;
import com.swe.cos.web.viewmodels.MealOrderVM;
import java.util.List;
@SuppressWarnings("unchecked")
public final class JteListGenerated {
	public static final String JTE_NAME = "orders/List.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,2,4,4,4,4,10,10,16,16,34,34,36,36,36,37,37,37,38,38,38,39,39,39,40,40,40,41,41,41,43,43,43,43,44,44,44,44,47,47,50,50,50,50,50,4,5,6,7,8,8,8,8};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, CosSecurityUser authUser, String activePage, List<MealOrderVM> orders, String error, String message) {
		jteOutput.writeContent("\n");
		gg.jte.generated.ondemand.JteLayoutGenerated.render(jteOutput, jteHtmlInterceptor, "Orders", activePage, new gg.jte.html.HtmlContent() {
			public void writeTo(gg.jte.html.HtmlTemplateOutput jteOutput) {
				jteOutput.writeContent("\n    <div class=\"d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom\">\n        <h5>Orders List</h5>\n    </div>\n\n    <table class=\"table table-striped table-hover table-bordered table-sm\">\n        <thead>\n        <tr>\n            <th>Order Time</th>\n            <th>Required Delivery</th>\n            <th>Status</th>\n            <th>Patron</th>\n            <th>Location</th>\n            <th>Total</th>\n            <th class=\"actions-col\">Actions</th>\n        </tr>\n        </thead>\n        <tbody>\n");
				for (var o : orders) {
					jteOutput.writeContent("        <tr>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(o.getOrderTime());
					jteOutput.writeContent("</td>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(o.getRequiredDeliveryTime());
					jteOutput.writeContent("</td>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(o.getStatus());
					jteOutput.writeContent("</td>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(o.getPatronName());
					jteOutput.writeContent("</td>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(o.getLocationName());
					jteOutput.writeContent("</td>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(o.getTotalPrice());
					jteOutput.writeContent("</td>\n            <td class=\"actions-col\">\n                <a href=\"/orders/edit/");
					jteOutput.setContext("a", "href");
					jteOutput.writeUserContent(o.getId());
					jteOutput.setContext("a", null);
					jteOutput.writeContent("\" class=\"btn btn-sm btn-warning\">Edit</a>\n                <a href=\"/orders/delete/");
					jteOutput.setContext("a", "href");
					jteOutput.writeUserContent(o.getId());
					jteOutput.setContext("a", null);
					jteOutput.writeContent("\" class=\"btn btn-sm btn-danger delete-btn\">Delete</a>\n            </td>\n        </tr>\n");
				}
				jteOutput.writeContent("        </tbody>\n    </table>\n");
			}
		}, authUser, error, message);
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		CosSecurityUser authUser = (CosSecurityUser)params.getOrDefault("authUser", null);
		String activePage = (String)params.getOrDefault("activePage", "orders");
		List<MealOrderVM> orders = (List<MealOrderVM>)params.get("orders");
		String error = (String)params.getOrDefault("error", null);
		String message = (String)params.getOrDefault("message", null);
		render(jteOutput, jteHtmlInterceptor, authUser, activePage, orders, error, message);
	}
}
