@import com.swe.cos.web.config.CosSecurityUser
@import com.swe.cos.domain.entities.Location
@import com.swe.cos.web.viewmodels.MealOrderVM
@import java.util.List

@param CosSecurityUser authUser = null
@param String activePage = "orders"
@param MealOrderVM order
@param boolean create = true
@param List<Location> locations
@param org.springframework.security.web.csrf.CsrfToken _csrf
@param String error = null
@param String message = null

@template.Layout(
pageTitle = "Orders",
activePage = activePage,
authUser = authUser,
error = error,
message = message,
content = @`
    <h5>Add/Edit Order</h5>

    <form action="/orders/${create ? "create" : "edit/" + order.getId() }" method="post">
        <input type="hidden" name="id" value="${order.getId()}"/>
        <input type="hidden" name="${_csrf.getParameterName()}" value="${_csrf.getToken()}">
        <div class="form-group">
            <label>Order Time</label>
            <input type="datetime-local" name="orderTime" value="${order.getOrderTime()}" class="form-control" readonly/>
        </div>

        <div class="form-group">
            <label>Required Delivery Time</label>
            <input type="datetime-local" name="requiredDeliveryTime" value="${order.getRequiredDeliveryTime()}" class="form-control"/>
        </div>

        <div class="form-group">
            <label>Delivered Time</label>
            <input type="datetime-local" name="deliveredTime" value="${order.getDeliveredTime()}" class="form-control"/>
        </div>

        <div class="form-group">
            <label>Status</label>
            <label>${order.getStatus().name()}</label>
        </div>

        <div class="form-group">
            <label>Delivery Location Id</label>
            <select name="locationId" class="form-control">
                @for (var location : locations)
                    <option value="${location.getId()}">${location.getName()}</option>
                @endfor
            </select>
        </div>

        <div class="form-group">
            <label>Patron</label>
            <input type="hidden" name="patronId" value="${order.getPatronId()}" readonly/>
            <input type="text" name="patronName"
                   placeholder="User Name"
                   value="${order.getPatronName()}"
                   class="form-control" readonly/>
        </div>

        <div class="form-group">
            <label>Total Price</label>
            <input type="text" name="totalPrice" value="${order.getTotalPrice()}" class="form-control" readonly/>
        </div>
        <div class="form-group d-flex justify-content-end my-2">
            <input type="submit" value="${create ? "Save" : "Update"}" class="btn btn-primary mx-2"/>
            <a href="/orders" class="btn btn-secondary">Cancel</a>
        </div>
    </form>

`)