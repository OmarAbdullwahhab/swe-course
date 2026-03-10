@import com.swe.cos.web.config.CosSecurityUser
@import com.swe.cos.domain.entities.Location
@import com.swe.cos.domain.entities.MenuItem
@import com.swe.cos.domain.enums.OrderStatus
@import com.swe.cos.web.utils.ViewSecurityUtils
@import com.swe.cos.web.viewmodels.MealOrderVM
@import java.util.List

@param CosSecurityUser authUser = null
@param String activePage = "tickets"
@param List<MenuItem> menuItems
@param List<Location> locations
@param boolean create = true
@param MealOrderVM ticket
@param String error = null
@param String message = null

@template.Layout(
pageTitle = "Ticket",
activePage = activePage,
authUser = authUser,
    error = error,
    message = message,
content = @`
    <h5>Ticket: <span class="text-black-50">${ticket.getId()}</span> - <span class="text-body-emphasis">${ticket.getOrderTime()}</span> -
        <span class="text-info-emphasis">${ticket.getStatus()}</span> </h5>

        <div class="row w-100 bg-light border border-1 border-dark p-2">
            <div class="col-3 border border-1 border-dark">
                <label>Select location</label>
                <select id="locationId" name="locationId" class="form-select" disabled="${ticket.getStatus() != OrderStatus.PENDING}">
                    <option value="">Select location</option>
                    @for(var location : locations)
                        <option value="${location.getId()}"
                                selected="${location.getId().equalsIgnoreCase(ticket.getLocationId())}">${location.getName()}</option>
                    @endfor
                </select>
                <ul class="list-unstyled mt-3">
                    <li class="bg-primary-subtle fw-bold text-center py-2">Items</li>
                    @for(var item : ticket.getItems())
                        <li class="d-flex justify-content-between border border-1 py-1 px-1"><span
                                    class="flex-grow-1">${item.getName()}</span> <span>${item.getPrice()}</span></li>
                    @endfor
                    <li class="d-flex bg-primary-subtle justify-content-end fw-bold py-2 px-1">
                        Total: ${ticket.getTotalPrice()}</li>
                </ul>
            </div>
            <div class="col-9 p-2">
                @for(var item : menuItems)
                    <a href="${ticket.getStatus() == OrderStatus.PENDING ? ("/tickets/edit/" + ticket.getId() + "/" + item.getId()) : "#"}"
                       class="btn p-5 fw-bold ${ticket.getStatus() != OrderStatus.PENDING ? "bg-secondary pe-none" : "bg-success-subtle"}">${item.getName()} - ${item.getPrice()}</a>
                @endfor
            </div>
        </div>
        <div class="w-100 bg-light border border-1 border-light p-2 d-flex justify-content-center">
            @if( ticket.getStatus() == OrderStatus.PENDING && (authUser.getId().equalsIgnoreCase(ticket.getPatronId()) || ViewSecurityUtils.isAdmin(authUser)) )
                <a href="/tickets/confirm/${ticket.getId()}" class="btn btn-success p-2 mx-1 js-confirm-btn">
                    Confirm Order
                </a>
                <a href="/tickets/cancel/${ticket.getId()}" class="btn btn-danger p-2 mx-1">Cancel Order</a>
            @endif
            @if( ticket.getStatus() == OrderStatus.APPROVED && ViewSecurityUtils.isInRole(authUser,"CAFETERIA_STAFF,SYSTEM"))
                <a href="/tickets/ready/${ticket.getId()}" class="btn btn-warning p-2 mx-1">Prepare Order</a>
            @endif
            @if(ticket.getStatus() == OrderStatus.PREPARED && ViewSecurityUtils.isInRole(authUser,"MEAL_DELIVERER,SYSTEM"))
                <a href="/tickets/deliver/${ticket.getId()}" class="btn btn-info p-2 mx-1">Deliver Order</a>
            @endif
            @if(ticket.getStatus() == OrderStatus.ON_THE_WAY && authUser.getId().equalsIgnoreCase(ticket.getPatronId()))
                <a href="/tickets/receive/${ticket.getId()}" class="btn btn-primary p-2 mx-1">Receive Order</a>
            @endif
            @if(ticket.getStatus() == OrderStatus.DELIVERED && ViewSecurityUtils.isInRole(authUser,"CAFETERIA_STAFF,SYSTEM") )
                <a href="/tickets/request/${ticket.getId()}" class="btn btn-primary p-2 mx-1">Request Payment</a>
            @endif
            @if(ticket.getStatus() == OrderStatus.PAYROLL_PENDING)
                <h6 class="text-info-emphasis fw-bold">Payroll Status : ${ticket.getPaymentRequestStatus()}</h6>
            @endif
        </div>
    <script>
        document.addEventListener('DOMContentLoaded', () => {
            // Select the button by our hook class
            const confirmBtn = document.querySelector('.js-confirm-btn');

            if (confirmBtn) {
                confirmBtn.addEventListener('click', function(e) {
                    e.preventDefault();
                    const select = document.getElementById('locationId');
                    const locationId = select?.value;
                    if (!locationId) {
                        // Using a more modern UI hint than a blocking alert is usually better,
                        // but for logic consistency:
                        alert('Please select a delivery location');
                        return;
                    }
                    // 'this' refers to the clicked element (the anchor)
                    const url = new URL(this.href, window.location.origin);
                    url.searchParams.set('locationId', locationId);

                    // Navigate to the new URL
                    window.location.href = url.toString();
                });
            }
        });
    </script>

`)