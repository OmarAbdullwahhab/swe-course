@import com.swe.cos.web.config.CosSecurityUser
@import com.swe.cos.web.utils.ViewSecurityUtils
@import gg.jte.Content
@import java.time.Year

@param String pageTitle = "COS-Web"
@param String activePage = ""
@param Content content
@param CosSecurityUser authUser
@param String error = null
@param String message = null

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle}</title>

    <!-- Google Fonts -->
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&family=Roboto+Mono:wght@400;500&display=swap" rel="stylesheet">

    <link rel="stylesheet" href="/css/bootstrap.min.css">
    <!-- Custom CSS -->
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<!-- Header / Top Navigation -->
<header class="top-nav">
    <div class="d-flex justify-content-between align-items-center py-1 px-3">
        <div class="logo">
            <a href="/dashboard" class="logo-link">COS</a>
        </div>

        <div>
            <span class="text-bg-success p-1">${authUser != null  ? "Welcome, " + authUser.getUserName() : "Guest"}</span>
            <a href="/logout" class="text-bg-danger mx-1 p-1">Logout</a>
        </div>
    </div>
</header>

<!-- Main Wrapper (Sidebar + Content) -->
<div class="page-wrapper">
    <!-- Sidebar -->
    <aside class="sidebar">
        <nav class="sidebar-nav">
            <ul>
                <li>
                    <a href="/dashboard" class="${activePage == "dashboard" ? "active" : ""}">
                        <i class="icon">&#128204;</i> Dashboard
                    </a>
                </li>
                <li>
                    <a href="/tickets" class="${activePage == "tickets" ? "active" : ""}">
                        <i class="icon">📦</i> Tickets
                    </a>
                </li>
                @if(ViewSecurityUtils.isInRole(authUser,"SYSTEM,PAYROLL_STAFF"))
                <li>
                    <a href="/payments" class="${activePage == "payments" ? "active" : ""}">
                        <i class="icon">💳</i> Payments
                    </a>
                </li>
                @endif
                @if(ViewSecurityUtils.isAdmin(authUser))
                <li>
                    <a href="/locations" class="${activePage == "locations" ? "active" : ""}">
                        <i class="icon">🏬</i> Locations
                    </a>
                </li>
                <li>
                    <a href="/orders" class="${activePage == "orders" ? "active" : ""}">
                        <i class="icon">📦</i> Orders
                    </a>
                </li>

                <li>
                    <a href="/users" class="${activePage == "users" ? "active" : ""}">
                        <i class="icon">→</i>Users
                    </a>
                </li>
                @endif
                @if(ViewSecurityUtils.isInRole(authUser,"SYSTEM,MENU_MANAGER"))
                <li>
                    <a href="/menu-items" class="${activePage == "menu-items" ? "active" : ""}">
                        <i class="icon">🍔</i> Menu Items
                    </a>
                </li>
                @endif
            </ul>
        </nav>
    </aside>

    <!-- Main Content Area -->
    <main class="main-content">
        @if(error != null)
            <div class="alert alert-danger">${error}</div>
        @endif
        @if(message != null)
            <div class="alert alert-success">${message}</div>
        @endif
        ${content}
    </main>
</div>

<!-- Footer -->
<footer class="site-footer d-flex justify-content-center align-items-center">
        <p>© ${Year.now().getValue()} COS • Built for learning</p>
</footer>
<script src="/js/bootstrap.bundle.min.js"></script>
<script src="/js/scripts.js"></script>
</body>
</html>