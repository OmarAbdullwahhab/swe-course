package gg.jte.generated.ondemand;
import java.time.LocalDate;
@SuppressWarnings("unchecked")
public final class JteLoginGenerated {
	public static final String JTE_NAME = "Login.jte";
	public static final int[] JTE_LINE_INFO = {0,0,2,2,2,2,30,30,30,34,34,36,40,40,42,46,46,49,49,49,49,49,49,49,49,49,49,49,49,49,49,49,49,49,85,85,85,110,110,110,2,3,4,5,5,5,5};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, boolean hasError, boolean loggedOut, boolean sessionExpired, org.springframework.security.web.csrf.CsrfToken _csrf) {
		jteOutput.writeContent("\n<!DOCTYPE html>\n<html lang=\"en\">\n<head>\n    <meta charset=\"utf-8\">\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n    <title>Login</title>\n\n    <link rel=\"stylesheet\" href=\"/css/bootstrap.min.css\">\n</head>\n<body class=\"bg-light\">\n\n<div class=\"container\">\n    <div class=\"row justify-content-center align-items-center\" style=\"min-height: 100vh;\">\n        <div class=\"col-12 col-md-6 col-lg-4\">\n\n            <div class=\"card shadow-sm\">\n                <div class=\"card-body p-4\">\n\n                    <div class=\"text-center mb-3\">\n                        <h1 class=\"h4 mb-1\">Sign in</h1>\n                        <div class=\"text-muted small\">Use your user ID and password</div>\n                    </div>\n\n");
		if (hasError) {
			jteOutput.writeContent("                    <div class=\"alert alert-danger\" role=\"alert\">\n                        Invalid credentials. Please try again.\n                    </div>\n");
		}
		if (sessionExpired) {
			jteOutput.writeContent("                    <div class=\"alert alert-warning\" role=\"alert\">\n                        Your session expired. Please sign in again.\n                    </div>\n");
		}
		if (loggedOut) {
			jteOutput.writeContent("                    <div class=\"alert alert-success\" role=\"alert\">\n                        You have been logged out.\n                    </div>\n");
		}
		jteOutput.writeContent("                    <form method=\"post\" action=\"/login\" class=\"needs-validation\" novalidate>\n                        <input type=\"hidden\"");
		var __jte_html_attribute_0 = _csrf.getParameterName();
		if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_0)) {
			jteOutput.writeContent(" name=\"");
			jteOutput.setContext("input", "name");
			jteOutput.writeUserContent(__jte_html_attribute_0);
			jteOutput.setContext("input", null);
			jteOutput.writeContent("\"");
		}
		var __jte_html_attribute_1 = _csrf.getToken();
		if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_1)) {
			jteOutput.writeContent(" value=\"");
			jteOutput.setContext("input", "value");
			jteOutput.writeUserContent(__jte_html_attribute_1);
			jteOutput.setContext("input", null);
			jteOutput.writeContent("\"");
		}
		jteOutput.writeContent(">\n                        <div class=\"mb-3\">\n                            <label for=\"userId\" class=\"form-label\">User ID</label>\n                            <input\n                                    id=\"userId\"\n                                    name=\"userId\"\n                                    type=\"text\"\n                                    class=\"form-control\"\n                                    autocomplete=\"username\"\n                                    required\n                            >\n                            <div class=\"invalid-feedback\">User ID is required.</div>\n                        </div>\n\n                        <div class=\"mb-3\">\n                            <label for=\"password\" class=\"form-label\">Password</label>\n                            <input\n                                    id=\"password\"\n                                    name=\"password\"\n                                    type=\"password\"\n                                    class=\"form-control\"\n                                    autocomplete=\"current-password\"\n                                    required\n                            >\n                            <div class=\"invalid-feedback\">Password is required.</div>\n                        </div>\n\n                        <div class=\"d-grid gap-2\">\n                            <button type=\"submit\" class=\"btn btn-primary\">Sign in</button>\n                        </div>\n                    </form>\n\n                </div>\n            </div>\n\n            <div class=\"text-center mt-3 text-muted small\">\n                © ");
		jteOutput.setContext("div", null);
		jteOutput.writeUserContent(LocalDate.now().getYear());
		jteOutput.writeContent("\n            </div>\n\n        </div>\n    </div>\n</div>\n\n<script src=\"/js/bootstrap.bundle.min.js\"></script>\n<script>\n    (() => {\n      'use strict';\n      const forms = document.querySelectorAll('.needs-validation');\n      Array.from(forms).forEach(form => {\n        form.addEventListener('submit', event => {\n          if (!form.checkValidity()) {\n            event.preventDefault();\n            event.stopPropagation();\n          }\n          form.classList.add('was-validated');\n        }, false);\n      });\n    })();\n</script>\n\n</body>\n</html>>");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		boolean hasError = (boolean)params.getOrDefault("hasError", false);
		boolean loggedOut = (boolean)params.getOrDefault("loggedOut", false);
		boolean sessionExpired = (boolean)params.getOrDefault("sessionExpired", false);
		org.springframework.security.web.csrf.CsrfToken _csrf = (org.springframework.security.web.csrf.CsrfToken)params.get("_csrf");
		render(jteOutput, jteHtmlInterceptor, hasError, loggedOut, sessionExpired, _csrf);
	}
}
