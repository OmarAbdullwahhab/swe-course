@import com.swe.cos.web.config.CosSecurityUser
@import com.swe.cos.domain.entities.Location
@import java.util.List

@param CosSecurityUser authUser = null
@param String activePage = "locations"
@param List<Location> locations
@param String error = null
@param String message = null

@template.Layout(
pageTitle = "Locations",
activePage = activePage,
authUser = authUser,
error = error,
message = message,
content = @`
    <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
        <h5>Locations List</h5>
        <a href="/locations/create" class="btn btn-success">Add Location</a>
    </div>

    <table class="table table-striped table-hover table-bordered table-sm">
        <thead>
        <tr>
            <th>Name</th>
            <th class="actions-col">Actions</th>
        </tr>
        </thead>
        <tbody>
        @for(var loc : locations)
            <tr>
                <td>${loc.getName()}</td>
                <td class="actions-col">
                    <a href="/locations/edit/${loc.getId()}" class="btn btn-sm btn-warning">Edit</a>
                    <a href="/locations/delete/${loc.getId()}" class="btn btn-sm btn-danger delete-btn">Delete</a>
                </td>
            </tr>
        @endfor
        </tbody>
    </table>
`)