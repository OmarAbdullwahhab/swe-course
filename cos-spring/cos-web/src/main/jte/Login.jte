@import java.time.LocalDate

@param boolean hasError = false
@param boolean loggedOut = false
@param boolean sessionExpired = false
@param org.springframework.security.web.csrf.CsrfToken _csrf

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Login</title>

    <link rel="stylesheet" href="/css/bootstrap.min.css">
</head>
<body class="bg-light">

<div class="container">
    <div class="row justify-content-center align-items-center" style="min-height: 100vh;">
        <div class="col-12 col-md-6 col-lg-4">

            <div class="card shadow-sm">
                <div class="card-body p-4">

                    <div class="text-center mb-3">
                        <h1 class="h4 mb-1">Sign in</h1>
                        <div class="text-muted small">Use your user ID and password</div>
                    </div>

                    @if(hasError)
                        <div class="alert alert-danger" role="alert">
                            Invalid credentials. Please try again.
                        </div>
                    @endif

                    @if(sessionExpired)
                        <div class="alert alert-warning" role="alert">
                            Your session expired. Please sign in again.
                        </div>
                    @endif

                    @if(loggedOut)
                        <div class="alert alert-success" role="alert">
                            You have been logged out.
                        </div>
                    @endif

                    <form method="post" action="/login" class="needs-validation" novalidate>
                        <input type="hidden" name="${_csrf.getParameterName()}" value="${_csrf.getToken()}">
                        <div class="mb-3">
                            <label for="userId" class="form-label">User ID</label>
                            <input
                                    id="userId"
                                    name="userId"
                                    type="text"
                                    class="form-control"
                                    autocomplete="username"
                                    required
                            >
                            <div class="invalid-feedback">User ID is required.</div>
                        </div>

                        <div class="mb-3">
                            <label for="password" class="form-label">Password</label>
                            <input
                                    id="password"
                                    name="password"
                                    type="password"
                                    class="form-control"
                                    autocomplete="current-password"
                                    required
                            >
                            <div class="invalid-feedback">Password is required.</div>
                        </div>

                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-primary">Sign in</button>
                        </div>
                    </form>

                </div>
            </div>

            <div class="text-center mt-3 text-muted small">
                © ${LocalDate.now().getYear()}
            </div>

        </div>
    </div>
</div>

<script src="/js/bootstrap.bundle.min.js"></script>
<script>
    (() => {
      'use strict';
      const forms = document.querySelectorAll('.needs-validation');
      Array.from(forms).forEach(form => {
        form.addEventListener('submit', event => {
          if (!form.checkValidity()) {
            event.preventDefault();
            event.stopPropagation();
          }
          form.classList.add('was-validated');
        }, false);
      });
    })();
</script>

</body>
</html>>