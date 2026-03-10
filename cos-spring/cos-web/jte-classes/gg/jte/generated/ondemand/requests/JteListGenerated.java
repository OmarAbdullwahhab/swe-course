package gg.jte.generated.ondemand.requests;
import com.swe.cos.domain.enums.RequestStatus;
import com.swe.cos.web.config.CosSecurityUser;
import com.swe.cos.domain.entities.PaymentRequest;
import java.time.format.DateTimeFormatter;
import java.util.List;
@SuppressWarnings("unchecked")
public final class JteListGenerated {
	public static final String JTE_NAME = "requests/List.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,2,3,4,6,6,6,6,12,12,12,19,19,35,35,37,37,37,38,38,38,39,39,39,40,40,40,42,42,43,43,43,43,44,44,44,44,45,45,46,46,46,46,47,47,51,51,54,54,54,54,54,6,7,8,9,10,10,10,10};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, CosSecurityUser authUser, String activePage, List<PaymentRequest> requests, String error, String message) {
		jteOutput.writeContent("\n");
		var df = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");
		gg.jte.generated.ondemand.JteLayoutGenerated.render(jteOutput, jteHtmlInterceptor, "Payment Requests", activePage, new gg.jte.html.HtmlContent() {
			public void writeTo(gg.jte.html.HtmlTemplateOutput jteOutput) {
				jteOutput.writeContent("\n    <div class=\"d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom\">\n        <h5>Payment Requests List</h5>\n    </div>\n\n    <table class=\"table table-striped table-hover table-bordered table-sm\">\n        <thead>\n        <tr>\n            <th>Request Time</th>\n            <th>Patron</th>\n            <th>Status</th>\n            <th>Amount</th>\n            <th class=\"actions-col\">Actions</th>\n        </tr>\n        </thead>\n        <tbody>\n");
				for (var r : requests) {
					jteOutput.writeContent("        <tr>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(df.format(r.getRequestTime()));
					jteOutput.writeContent("</td>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(r.getPatron() != null ? r.getPatron().getName() : "");
					jteOutput.writeContent("</td>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(r.getStatus());
					jteOutput.writeContent("</td>\n            <td>");
					jteOutput.setContext("td", null);
					jteOutput.writeUserContent(r.getAmount());
					jteOutput.writeContent("</td>\n            <td class=\"actions-col\">\n");
					if (r.getStatus() == RequestStatus.PENDING) {
						jteOutput.writeContent("                <a href=\"/payments/approve/");
						jteOutput.setContext("a", "href");
						jteOutput.writeUserContent(r.getId());
						jteOutput.setContext("a", null);
						jteOutput.writeContent("\" class=\"btn btn-sm btn-success\">Approve</a>\n                    <a href=\"/payments/reject/");
						jteOutput.setContext("a", "href");
						jteOutput.writeUserContent(r.getId());
						jteOutput.setContext("a", null);
						jteOutput.writeContent("\" class=\"btn btn-sm btn-danger\">Reject</a>\n");
					} else if (r.getStatus() == RequestStatus.APPROVED) {
						jteOutput.writeContent("                    <a href=\"/payments/pay/");
						jteOutput.setContext("a", "href");
						jteOutput.writeUserContent(r.getId());
						jteOutput.setContext("a", null);
						jteOutput.writeContent("\" class=\"btn btn-sm btn-primary\">Pay</a>\n");
					}
					jteOutput.writeContent("            </td>\n        </tr>\n");
				}
				jteOutput.writeContent("        </tbody>\n    </table>\n");
			}
		}, authUser, error, message);
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		CosSecurityUser authUser = (CosSecurityUser)params.getOrDefault("authUser", null);
		String activePage = (String)params.getOrDefault("activePage", "payments");
		List<PaymentRequest> requests = (List<PaymentRequest>)params.get("requests");
		String error = (String)params.getOrDefault("error", null);
		String message = (String)params.getOrDefault("message", null);
		render(jteOutput, jteHtmlInterceptor, authUser, activePage, requests, error, message);
	}
}
