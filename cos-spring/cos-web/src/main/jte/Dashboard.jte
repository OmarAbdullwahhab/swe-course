@import com.swe.cos.web.config.CosSecurityUser

@param CosSecurityUser authUser = null
@param String activePage = "dashboard"
@param String error = null
@param String message = null

@template.Layout(
pageTitle = "Dashboard | COS",
activePage = activePage,
authUser = authUser,
error = error,
message = message,
content = @`
        <div class="container py-2">
            <div class="row mb-5">
                <div class="col-12 text-center">
                    <h3 class="text-muted"> Cafeteria Ordering System (COS)</h3>
                    <p class="lead text-muted">
                        A comprehensive educational platform designed to demonstrate the <strong>Software Development Lifecycle (SDLC)</strong>
                        through a real-world enterprise application.
                    </p>
                    <hr class="w-25 mx-auto">
                </div>
            </div>

            <div class="row g-4 mb-5">
                <div class="col-12">
                    <h3 class="h4 mb-4 border-start border-4 border-primary ps-3">User Roles & Permissions</h3>
                </div>

                <div class="col-md-4">
                    <div class="card h-100 shadow-sm border-0 bg-light">
                        <div class="card-body">
                            <h5 class="card-title text-primary"><i class="bi bi-person"></i> Patron</h5>
                            <p class="card-text small">The primary consumer. Can browse menus, place orders, and track meal history.</p>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="card h-100 shadow-sm border-0 bg-light">
                        <div class="card-body">
                            <h5 class="card-title text-success"><i class="bi bi-egg-fried"></i> Cafeteria Staff</h5>
                            <p class="card-text small">Manages the kitchen workflow, fulfilling orders and updating real-time statuses.</p>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="card h-100 shadow-sm border-0 bg-light">
                        <div class="card-body">
                            <h5 class="card-title text-info"><i class="bi bi-journal-text"></i> Menu Manager</h5>
                            <p class="card-text small">Curates items, manages pricing, and handles daily food availability.</p>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="card h-100 shadow-sm border-0 bg-light">
                        <div class="card-body">
                            <h5 class="card-title text-warning"><i class="bi bi-truck"></i> Deliverer</h5>
                            <p class="card-text small">Handles the logistics of bringing meals from the kitchen to the Patron's location.</p>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="card h-100 shadow-sm border-0 bg-light">
                        <div class="card-body">
                            <h5 class="card-title text-danger"><i class="bi bi-cash-stack"></i> Payroll Staff</h5>
                            <p class="card-text small">Manages employee salary deductions and financial reporting for meal costs.</p>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="card h-100 shadow-sm border-0 bg-dark text-white">
                        <div class="card-body">
                            <h5 class="card-title text-light"><i class="bi bi-shield-lock"></i> Admin</h5>
                            <p class="card-text small">The system architect. Manages users, and every thing in the system</p>
                        </div>
                    </div>
                </div>
            </div>

            <div class="row">
                <div class="col-12">
                    <h3 class="h4 mb-4 border-start border-4 border-primary ps-3">Feature</h3>
                    <div class="table-responsive">
                        <table class="table table-hover align-middle border">
                            <thead class="table-primary">
                            <tr>
                                <th>Feature</th>
                                <th>Description</th>
                            </tr>
                            </thead>
                            <tbody>
                            <tr>
                                <td><strong>Office Location</strong></td>
                                <td>office location management.</td>

                            </tr>
                            <tr>
                                <td><strong>Ordering</strong></td>
                                <td>meal selection and delivery logic.</td>

                            </tr>
                            <tr>
                                <td><strong>Inventory </strong></td>
                                <td>Managing menu items, and pricing.</td>

                            </tr>
                            <tr>
                                <td><strong>Payroll Integration</strong></td>
                                <td><ul>
                                        <li>Simulating Integration with an external system.</li>
                                        <li>Payment Request Tracking</li>
                                    </ul></td>
                            </tr>
                            <tr>
                                <td><strong>Order Status</strong></td>
                                <td>Tracking orders from 'Pending' to 'Delivered.'</td>
                            </tr>
                            <tr>
                                <td><strong>User Management</strong></td>
                                <td>User login, and role management.</td>
                            </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>

            <div class="alert alert-info mt-4 text-center border-0 shadow-sm">
                <strong>Note:</strong> This system is a sandbox for applying software engineering principles, from requirements gathering to final deployment.
            </div>
        </div>
`)