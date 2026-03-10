@import com.swe.cos.web.config.CosSecurityUser
@import com.swe.cos.domain.entities.MenuItem
@import java.util.List

@param CosSecurityUser authUser = null
@param String activePage = "menu-items"
@param List<MenuItem> menuItems
@param String error = null
@param String message = null

@template.Layout(
pageTitle = "Menu-Items",
activePage = activePage,
authUser = authUser,
error = error,
message = message,
content = @`
    <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
        <h5>MenuItems List</h5>
        <a href="/menu-items/create" class="btn btn-success">Add Item</a>
    </div>

    <table class="table table-striped table-hover table-bordered table-sm">
        <thead>
        <tr>
            <th>Name</th>
            <th>Description</th>
            <th>Price</th>
            <th>Available</th>
            <th class="actions-col">Actions</th>
        </tr>
        </thead>
        <tbody>
        @for(var mi : menuItems)
            <tr>
                <td>${mi.getName()}</td>
                <td>${mi.getDescription()}</td>
                <td>${mi.getPrice()}</td>
                <td>${mi.getAvailable() ? "Y" : "N"}</td>
                <td class="actions-col">
                    <a href="/menu-items/edit/${mi.getId()}" class="btn btn-sm btn-warning">Edit</a>
                    <a href="/menu-items/delete/${mi.getId()}" class="btn btn-sm btn-danger delete-btn">Delete</a>
                </td>
            </tr>
        @endfor
        </tbody>
    </table>
`)