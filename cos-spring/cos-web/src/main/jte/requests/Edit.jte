@import com.swe.cos.web.config.CosSecurityUser
@import com.swe.cos.domain.entities.PaymentRequest

@param CosSecurityUser authUser = null
@param String activePage = "payments"
@param PaymentRequest paymentRequest
@param boolean create = true
@param org.springframework.security.web.csrf.CsrfToken _csrf
@param String error = null
@param String message = null

@template.Layout(
pageTitle = "Payment Requests",
activePage = activePage,
authUser = authUser,
error = error,
message = message,
content = @`
    <h5>Add/Edit Payment Request</h5>

    <form action="/requests/${create ? "create" : "edit/" + paymentRequest.getId() }" method="post">
        <input type="hidden" name="id" value="${paymentRequest.getId()}"/>
        <input type="hidden" name="${_csrf.getParameterName()}" value="${_csrf.getToken()}">
        <div class="form-group">
            <label>Request Time</label>
            <input type="datetime-local" name="requestTime" value="${String.valueOf(paymentRequest.getRequestTime())}" class="form-control" readonly/>
        </div>

        <div class="form-group">
            <label>Patron Id</label>
            <input type="text" name="patron.id"
                   placeholder="User Id"
                   value="${paymentRequest.getPatron() != null ? paymentRequest.getPatron().getId() : ""}"
                   class="form-control"/>
        </div>

        <div class="form-group">
            <label>Status</label>
            <input type="text" name="status" placeholder="PENDING / ..." value="${paymentRequest.getStatus()}" class="form-control"/>
        </div>

        <div class="form-group">
            <label>Reject Reason</label>
            <textarea name="rejectReason" class="form-control">${paymentRequest.getRejectReason()}</textarea>
        </div>

        <div class="form-group">
            <label>Amount</label>
            <input type="text" name="amount" value="${paymentRequest.getAmount()}" class="form-control" readonly/>
        </div>

        <div class="form-group d-flex justify-content-end my-2">
            <input type="submit" value="${create ? "Save" : "Update"}" class="btn btn-primary mx-2"/>
            <a href="/requests" class="btn btn-secondary">Cancel</a>
        </div>
    </form>

    <small class="text-muted">
        Note: linking Meal Orders into a request (Set&lt;MealOrder&gt;) typically needs a multi-select list + controller logic.
        This form edits the scalar fields and the patron relation by id.
    </small>
`)