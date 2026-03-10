package gg.jte.generated.ondemand.tickets;
import com.swe.cos.web.config.CosSecurityUser;
import com.swe.cos.domain.entities.Location;
import com.swe.cos.domain.entities.MenuItem;
import com.swe.cos.domain.enums.OrderStatus;
import com.swe.cos.web.utils.ViewSecurityUtils;
import com.swe.cos.web.viewmodels.MealOrderVM;
import java.util.List;
@SuppressWarnings("unchecked")
public final class JteEditGenerated {
	public static final String JTE_NAME = "tickets/Edit.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,2,3,4,5,6,8,8,8,8,17,17,23,23,24,24,24,24,24,24,25,25,25,30,30,30,30,30,32,32,33,33,33,33,33,33,33,33,33,34,34,34,34,34,34,34,34,35,35,39,39,41,41,41,41,41,41,42,42,44,44,44,48,48,49,49,49,49,49,49,49,49,49,50,50,50,50,50,50,50,50,50,50,51,51,55,55,56,56,56,56,59,59,59,59,60,60,61,62,62,62,62,63,63,64,65,65,65,65,66,66,67,68,68,68,68,69,69,70,71,71,71,71,72,72,73,74,74,74,75,75,79,88,89,93,97,104,104,104,104,104,8,9,10,11,12,13,14,15,15,15,15};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, CosSecurityUser authUser, String activePage, List<MenuItem> menuItems, List<Location> locations, boolean create, MealOrderVM ticket, String error, String message) {
		jteOutput.writeContent("\n");
		gg.jte.generated.ondemand.JteLayoutGenerated.render(jteOutput, jteHtmlInterceptor, "Ticket", activePage, new gg.jte.html.HtmlContent() {
			public void writeTo(gg.jte.html.HtmlTemplateOutput jteOutput) {
				jteOutput.writeContent("\n    <h5>Ticket: <span class=\"text-black-50\">");
				jteOutput.setContext("span", null);
				jteOutput.writeUserContent(ticket.getId());
				jteOutput.writeContent("</span> - <span class=\"text-body-emphasis\">");
				jteOutput.setContext("span", null);
				jteOutput.writeUserContent(ticket.getOrderTime());
				jteOutput.writeContent("</span> -\n        <span class=\"text-info-emphasis\">");
				jteOutput.setContext("span", null);
				jteOutput.writeUserContent(ticket.getStatus());
				jteOutput.writeContent("</span> </h5>\n\n        <div class=\"row w-100 bg-light border border-1 border-dark p-2\">\n            <div class=\"col-3 border border-1 border-dark\">\n                <label>Select location</label>\n                <select id=\"locationId\" name=\"locationId\" class=\"form-select\"");
				var __jte_html_attribute_0 = ticket.getStatus() != OrderStatus.PENDING;
				if (__jte_html_attribute_0) {
				jteOutput.writeContent(" disabled");
				}
				jteOutput.writeContent(">\n                    <option value=\"\">Select location</option>\n");
				for (var location : locations) {
					jteOutput.writeContent("                    <option");
					var __jte_html_attribute_1 = location.getId();
					if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_1)) {
						jteOutput.writeContent(" value=\"");
						jteOutput.setContext("option", "value");
						jteOutput.writeUserContent(__jte_html_attribute_1);
						jteOutput.setContext("option", null);
						jteOutput.writeContent("\"");
					}
					jteOutput.writeContent("\n                           ");
					var __jte_html_attribute_2 = location.getId().equalsIgnoreCase(ticket.getLocationId());
					if (__jte_html_attribute_2) {
					jteOutput.writeContent(" selected");
					}
					jteOutput.writeContent(">");
					jteOutput.setContext("option", null);
					jteOutput.writeUserContent(location.getName());
					jteOutput.writeContent("</option>\n");
				}
				jteOutput.writeContent("                </select>\n                <ul class=\"list-unstyled mt-3\">\n                    <li class=\"bg-primary-subtle fw-bold text-center py-2\">Items</li>\n");
				for (var item : ticket.getItems()) {
					jteOutput.writeContent("                    <li class=\"d-flex justify-content-between border border-1 py-1 px-1\"><span\n                                class=\"flex-grow-1\">");
					jteOutput.setContext("span", null);
					jteOutput.writeUserContent(item.getName());
					jteOutput.writeContent("</span> <span>");
					jteOutput.setContext("span", null);
					jteOutput.writeUserContent(item.getPrice());
					jteOutput.writeContent("</span></li>\n");
				}
				jteOutput.writeContent("                    <li class=\"d-flex bg-primary-subtle justify-content-end fw-bold py-2 px-1\">\n                        Total: ");
				jteOutput.setContext("li", null);
				jteOutput.writeUserContent(ticket.getTotalPrice());
				jteOutput.writeContent("</li>\n                </ul>\n            </div>\n            <div class=\"col-9 p-2\">\n");
				for (var item : menuItems) {
					jteOutput.writeContent("                <a");
					var __jte_html_attribute_3 = ticket.getStatus() == OrderStatus.PENDING ? ("/tickets/edit/" + ticket.getId() + "/" + item.getId()) : "#";
					if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_3)) {
						jteOutput.writeContent(" href=\"");
						jteOutput.setContext("a", "href");
						jteOutput.writeUserContent(__jte_html_attribute_3);
						jteOutput.setContext("a", null);
						jteOutput.writeContent("\"");
					}
					jteOutput.writeContent("\n                   class=\"btn p-5 fw-bold ");
					jteOutput.setContext("a", "class");
					jteOutput.writeUserContent(ticket.getStatus() != OrderStatus.PENDING ? "bg-secondary pe-none" : "bg-success-subtle");
					jteOutput.setContext("a", null);
					jteOutput.writeContent("\">");
					jteOutput.setContext("a", null);
					jteOutput.writeUserContent(item.getName());
					jteOutput.writeContent(" - ");
					jteOutput.setContext("a", null);
					jteOutput.writeUserContent(item.getPrice());
					jteOutput.writeContent("</a>\n");
				}
				jteOutput.writeContent("            </div>\n        </div>\n        <div class=\"w-100 bg-light border border-1 border-light p-2 d-flex justify-content-center\">\n");
				if ( ticket.getStatus() == OrderStatus.PENDING && (authUser.getId().equalsIgnoreCase(ticket.getPatronId()) || ViewSecurityUtils.isAdmin(authUser)) ) {
					jteOutput.writeContent("            <a href=\"/tickets/confirm/");
					jteOutput.setContext("a", "href");
					jteOutput.writeUserContent(ticket.getId());
					jteOutput.setContext("a", null);
					jteOutput.writeContent("\" class=\"btn btn-success p-2 mx-1 js-confirm-btn\">\n                Confirm Order\n            </a>\n            <a href=\"/tickets/cancel/");
					jteOutput.setContext("a", "href");
					jteOutput.writeUserContent(ticket.getId());
					jteOutput.setContext("a", null);
					jteOutput.writeContent("\" class=\"btn btn-danger p-2 mx-1\">Cancel Order</a>\n");
				}
				if ( ticket.getStatus() == OrderStatus.APPROVED && ViewSecurityUtils.isInRole(authUser,"CAFETERIA_STAFF,SYSTEM")) {
					jteOutput.writeContent("            <a href=\"/tickets/ready/");
					jteOutput.setContext("a", "href");
					jteOutput.writeUserContent(ticket.getId());
					jteOutput.setContext("a", null);
					jteOutput.writeContent("\" class=\"btn btn-warning p-2 mx-1\">Prepare Order</a>\n");
				}
				if (ticket.getStatus() == OrderStatus.PREPARED && ViewSecurityUtils.isInRole(authUser,"MEAL_DELIVERER,SYSTEM")) {
					jteOutput.writeContent("            <a href=\"/tickets/deliver/");
					jteOutput.setContext("a", "href");
					jteOutput.writeUserContent(ticket.getId());
					jteOutput.setContext("a", null);
					jteOutput.writeContent("\" class=\"btn btn-info p-2 mx-1\">Deliver Order</a>\n");
				}
				if (ticket.getStatus() == OrderStatus.ON_THE_WAY && authUser.getId().equalsIgnoreCase(ticket.getPatronId())) {
					jteOutput.writeContent("            <a href=\"/tickets/receive/");
					jteOutput.setContext("a", "href");
					jteOutput.writeUserContent(ticket.getId());
					jteOutput.setContext("a", null);
					jteOutput.writeContent("\" class=\"btn btn-primary p-2 mx-1\">Receive Order</a>\n");
				}
				if (ticket.getStatus() == OrderStatus.DELIVERED && ViewSecurityUtils.isInRole(authUser,"CAFETERIA_STAFF,SYSTEM") ) {
					jteOutput.writeContent("            <a href=\"/tickets/request/");
					jteOutput.setContext("a", "href");
					jteOutput.writeUserContent(ticket.getId());
					jteOutput.setContext("a", null);
					jteOutput.writeContent("\" class=\"btn btn-primary p-2 mx-1\">Request Payment</a>\n");
				}
				if (ticket.getStatus() == OrderStatus.PAYROLL_PENDING) {
					jteOutput.writeContent("            <h6 class=\"text-info-emphasis fw-bold\">Payroll Status : ");
					jteOutput.setContext("h6", null);
					jteOutput.writeUserContent(ticket.getPaymentRequestStatus());
					jteOutput.writeContent("</h6>\n");
				}
				jteOutput.writeContent("        </div>\n    <script>\n        document.addEventListener('DOMContentLoaded', () => {\n            ");
				jteOutput.writeContent("\n            const confirmBtn = document.querySelector('.js-confirm-btn');\n\n            if (confirmBtn) {\n                confirmBtn.addEventListener('click', function(e) {\n                    e.preventDefault();\n                    const select = document.getElementById('locationId');\n                    const locationId = select?.value;\n                    if (!locationId) {\n                        ");
				jteOutput.writeContent("\n                        ");
				jteOutput.writeContent("\n                        alert('Please select a delivery location');\n                        return;\n                    }\n                    ");
				jteOutput.writeContent("\n                    const url = new URL(this.href, window.location.origin);\n                    url.searchParams.set('locationId', locationId);\n\n                    ");
				jteOutput.writeContent("\n                    window.location.href = url.toString();\n                });\n            }\n        });\n    </script>\n\n");
			}
		}, authUser, error, message);
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		CosSecurityUser authUser = (CosSecurityUser)params.getOrDefault("authUser", null);
		String activePage = (String)params.getOrDefault("activePage", "tickets");
		List<MenuItem> menuItems = (List<MenuItem>)params.get("menuItems");
		List<Location> locations = (List<Location>)params.get("locations");
		boolean create = (boolean)params.getOrDefault("create", true);
		MealOrderVM ticket = (MealOrderVM)params.get("ticket");
		String error = (String)params.getOrDefault("error", null);
		String message = (String)params.getOrDefault("message", null);
		render(jteOutput, jteHtmlInterceptor, authUser, activePage, menuItems, locations, create, ticket, error, message);
	}
}
