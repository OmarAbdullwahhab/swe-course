@import com.swe.cos.domain.enums.RequestStatus
@import com.swe.cos.web.config.CosSecurityUser
@import com.swe.cos.domain.entities.PaymentRequest
@import java.time.format.DateTimeFormatter
@import java.util.List

@param CosSecurityUser authUser = null
@param String activePage = "payments"
@param List<PaymentRequest> requests
@param String error = null
@param String message = null

!{var df = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");}
@template.Layout(
pageTitle = "Payment Requests",
activePage = activePage,
authUser = authUser,
error = error,
message = message,
content = @`
    <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
        <h5>Payment Requests List</h5>
    </div>

    <table class="table table-striped table-hover table-bordered table-sm">
        <thead>
        <tr>
            <th>Request Time</th>
            <th>Patron</th>
            <th>Status</th>
            <th>Amount</th>
            <th class="actions-col">Actions</th>
        </tr>
        </thead>
        <tbody>
        @for(var r : requests)
            <tr>
                <td>${df.format(r.getRequestTime())}</td>
                <td>${r.getPatron() != null ? r.getPatron().getName() : ""}</td>
                <td>${r.getStatus()}</td>
                <td>${r.getAmount()}</td>
                <td class="actions-col">
                    @if(r.getStatus() == RequestStatus.PENDING)
                    <a href="/payments/approve/${r.getId()}" class="btn btn-sm btn-success">Approve</a>
                        <a href="/payments/reject/${r.getId()}" class="btn btn-sm btn-danger">Reject</a>
                    @elseif(r.getStatus() == RequestStatus.APPROVED)
                        <a href="/payments/pay/${r.getId()}" class="btn btn-sm btn-primary">Pay</a>
                    @endif

                </td>
            </tr>
        @endfor
        </tbody>
    </table>
`)