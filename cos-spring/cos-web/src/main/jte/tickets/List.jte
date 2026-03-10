@import com.swe.cos.web.config.CosSecurityUser
@import com.swe.cos.web.viewmodels.MealOrderVM
@import java.util.List

@param CosSecurityUser authUser = null
@param String activePage = "tickets"
@param List<MealOrderVM> tickets
@param String error = null
@param String message = null

@template.Layout(
pageTitle = "Tickets",
activePage = activePage,
authUser = authUser,
error = error,
message = message,
content = @`
    <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
        <h5>Tickets List</h5>
        <a href="/tickets/create" class="btn btn-success">New Order</a>
    </div>

    <table class="table table-striped table-hover table-bordered table-sm">
        <thead>
        <tr>
            <th>Order Time</th>
            <th>Required Delivery</th>
            <th>Status</th>
            <th>Patron</th>
            <th>Location</th>
            <th>Total</th>
            <th class="actions-col">Actions</th>
        </tr>
        </thead>
        <tbody>
        @for(var o : tickets)
            <tr>
                <td>${o.getOrderTime()}</td>
                <td>${o.getRequiredDeliveryTime()}</td>
                <td>${o.getStatus()}</td>
                <td>${o.getPatronName()}</td>
                <td>${o.getLocationName()}</td>
                <td>${o.getTotalPrice()}</td>
                <td class="actions-col">
                    <a href="/tickets/edit/${o.getId()}" class="btn btn-sm btn-warning">View Details</a>
                </td>
            </tr>
        @endfor
        </tbody>
    </table>
`)