@import com.swe.cos.web.config.CosSecurityUser
@import com.swe.cos.domain.entities.MenuItem

@param CosSecurityUser authUser = null
@param String activePage = "menu-items"
@param MenuItem menuItem
@param boolean create = true
@param org.springframework.security.web.csrf.CsrfToken _csrf
@param String error = null
@param String message = null

@template.Layout(
pageTitle = "Menu-Items",
activePage = activePage,
authUser = authUser,
error = error,
message = message,
content = @`
    <h5>Add/Edit Menu-Item</h5>
    <form action="/menu-items/${create ? "create" : "edit/" + menuItem.getId() }" method="post">
        <input type="hidden" name="id" value="${menuItem.getId()}"/>
        <input type="hidden" name="${_csrf.getParameterName()}" value="${_csrf.getToken()}">
        <div class="form-group">
            <label for="name">Item Name</label>
            <input type="text" name="name" placeholder="Item Name" value="${menuItem.getName()}" class="form-control"/>
        </div>
        <div class="form-group">
            <label for="name">Item Price</label>
            <input type="number" name="price" placeholder="Item Price" value="${menuItem.getPrice()}" class="form-control"/>
        </div>
        <div class="form-group form-check form-switch">
            <label for="name">Is Available</label>
            <input type="checkbox" role="switch" name="available"
                    checked="${menuItem.getAvailable() != null && menuItem.getAvailable()}" class="form-check-input"/>

        </div>
        <div class="form-group">
            <label for="name">Description</label>
            <textarea name="description" class="form-control">${menuItem.getDescription()}</textarea>
        </div>
        <div class="form-group d-flex justify-content-end my-2">
            <input type="submit" value="${create ? "Save": "Update"}" class="btn btn-primary mx-2"/>
            <a href="/menu-items" class="btn btn-secondary">Cancel</a>
        </div>
    </form>
`)