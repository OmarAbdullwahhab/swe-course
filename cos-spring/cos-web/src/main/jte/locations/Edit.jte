@import com.swe.cos.web.config.CosSecurityUser
@import com.swe.cos.domain.entities.Location

@param CosSecurityUser authUser = null
@param String activePage = "locations"
@param Location location
@param boolean create = true
@param org.springframework.security.web.csrf.CsrfToken _csrf
@param String error = null
@param String message = null

@template.Layout(
pageTitle = "Locations",
activePage = activePage,
authUser = authUser,
error = error,
message = message,
content = @`
    <h5>Add/Edit Location</h5>
    <form action="/locations/${create ? "create" : "edit/" + location.getId() }" method="post">
        <input type="hidden" name="id" value="${location.getId()}"/>
        <input type="hidden" name="${_csrf.getParameterName()}" value="${_csrf.getToken()}">
        <div class="form-group">
            <label for="name">Location Name</label>
            <input type="text" name="name" placeholder="Location Name" value="${location.getName()}" class="form-control"/>
        </div>
        <div class="form-group d-flex justify-content-end my-2">
        <input type="submit" value="${create ? "Save": "Update"}" class="btn btn-primary mx-2"/>
        <a href="/locations" class="btn btn-secondary">Cancel</a>
        </div>
    </form>
`)