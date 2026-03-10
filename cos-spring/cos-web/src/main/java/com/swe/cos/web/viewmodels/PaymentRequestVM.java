/*
MIT License

Copyright (c) 2026 Omar Abdullwahhab

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
 */
package com.swe.cos.web.viewmodels;

import com.swe.cos.domain.entities.PaymentRequest;
import com.swe.cos.domain.entities.User;
import com.swe.cos.domain.enums.RequestStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
@NoArgsConstructor
public class PaymentRequestVM extends AbstractVM<PaymentRequest>{

    private String requestTime;
    private RequestStatus status;
    private BigDecimal amount;
    private String patronId;
    private String patronName;
    private String rejectReason;

    public PaymentRequestVM(PaymentRequest entity){
        this.mapFrom(entity);
    }

    @Override
    public void mapTo(PaymentRequest entity) {
        entity.setId(this.id);
        entity.setRequestTime(LocalDateTime.parse(this.requestTime, DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        entity.setStatus(this.status);
        entity.setAmount(this.amount);
        entity.setPatron(new User(this.patronId,this.patronName));
        entity.setRejectReason(this.rejectReason);
    }

    @Override
    public void mapFrom(PaymentRequest entity) {
        this.id = entity.getId();
        this.requestTime = entity.getRequestTime().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        this.status = entity.getStatus();
        this.amount = entity.getAmount();
        this.patronId = entity.getPatron().getId();
        this.patronName = entity.getPatron().getName();

    }
}
