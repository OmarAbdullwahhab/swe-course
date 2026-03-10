@import com.swe.cos.web.config.CosSecurityUser
@import com.swe.cos.domain.entities.User

@param CosSecurityUser authUser = null
@param String activePage = "users"
@param User userEntity
@param boolean create = true
@param org.springframework.security.web.csrf.CsrfToken _csrf
@param String error = null
@param String message = null

@template.Layout(
pageTitle = "Users",
activePage = activePage,
authUser = authUser,
error = error,
message = message,
content = @`
    <h5>Add/Edit User</h5>

    <form action="/users/${create ? "create" : "edit/" + userEntity.getId() }" method="post">
        <input type="hidden" name="id" value="${userEntity.getId()}"/>
        <input type="hidden" name="${_csrf.getParameterName()}" value="${_csrf.getToken()}">
        <div class="form-group">
            <label>User Id</label>
            <input type="text" name="userId" placeholder="User Id" value="${userEntity.getUserId()}" class="form-control"/>
        </div>

        <div class="form-group">
            <label>Full Name</label>
            <input type="text" name="name" placeholder="Full Name" value="${userEntity.getName()}" class="form-control"/>
        </div>

        <div class="form-group">
            <label>Email</label>
            <input type="email" name="email" placeholder="Email" value="${userEntity.getEmail()}" class="form-control"/>
        </div>

        <div class="form-group">
            <label>Password</label>
            <input type="password" name="password" placeholder="Password" value="${userEntity.getPassword()}" class="form-control"/>
        </div>


        <div class="form-group">
            <label>User Type</label>
            <select name="userType" class="form-control">
                <option value="CAFETERIA_STAFF">Cafeteria Staff</option>
                <option value="PATRON">Patron</option>
                <option value="MENU_MANAGER">Menu Manager</option>
                <option value="MEAL_DELIVERER">Delivery Man</option>
                <option value="PAYROLL_STAFF">Payroll Staff</option>
            </select>
        </div>

        <div class="form-group d-flex justify-content-end my-2">
            <input type="submit" value="${create ? "Save" : "Update"}" class="btn btn-primary mx-2"/>
            <a href="/users" class="btn btn-secondary">Cancel</a>
        </div>
    </form>

    <small class="text-muted">
        Reminder: don’t store raw passwords. Ideally, accept a plain password here, hash+salt it in the controller/service, and never render it back into the form.
    </small>
`)