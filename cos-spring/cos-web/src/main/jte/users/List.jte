@import com.swe.cos.web.config.CosSecurityUser
@import com.swe.cos.domain.entities.User
@import java.util.List

@param CosSecurityUser authUser = null
@param String activePage = "users"
@param List<User> users
@param String error = null
@param String message = null

@template.Layout(
pageTitle = "Users",
activePage = activePage,
authUser = authUser,
error = error,
message = message,
content = @`
    <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
        <h5>Users List</h5>
        <a href="/users/create" class="btn btn-success">Add User</a>
    </div>

    <table class="table table-striped table-hover table-bordered table-sm">
        <thead>
        <tr>
            <th>User Id</th>
            <th>Name</th>
            <th>Email</th>
            <th>User Type</th>
            <th class="actions-col">Actions</th>
        </tr>
        </thead>
        <tbody>
        @for(var u : users)
            <tr>
                <td>${u.getUserId()}</td>
                <td>${u.getName()}</td>
                <td>${u.getEmail()}</td>
                <td>${u.getUserType()}</td>
                <td class="actions-col">
                    <a href="/users/edit/${u.getId()}" class="btn btn-sm btn-warning">Edit</a>
                    <a href="/users/delete/${u.getId()}" class="btn btn-sm btn-danger delete-btn">Delete</a>
                </td>
            </tr>
        @endfor
        </tbody>
    </table>
`)