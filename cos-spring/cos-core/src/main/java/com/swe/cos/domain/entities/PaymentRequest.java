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
package com.swe.cos.domain.entities;

import com.swe.cos.domain.enums.RequestStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * A payment request made by cafeteria staff for an order or
 * A group of orders made by a patron.
 */
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "payment_requests")
public class PaymentRequest extends BaseEntity {

    @Column(name = "request_date")
    private LocalDateTime requestTime;

    /***
     * The sum of all orders' amounts in this request.
     */
    @Column(name = "amount")
    private BigDecimal amount = BigDecimal.ZERO;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "patron_id")
    private User patron;

    @NotEmpty
    @OneToMany(mappedBy = "paymentRequest")
    private Set<MealOrder> mealOrders = new HashSet<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "request_status")
    private RequestStatus status;


    /**
     * If the request is rejected, this field contains the reason for rejection.
     */
    @Column(name = "reject_reason", length = 500)
    private String rejectReason;

    public PaymentRequest(String id) {
        this.id = id;
    }

    public void addOrder(MealOrder order){
        this.mealOrders.add(order);
        this.amount = this.amount.add(order.getTotalPrice());
    }

    public void removeOrder(MealOrder order){
        this.mealOrders.remove(order);
        this.amount = this.amount.subtract(order.getTotalPrice());
    }


}
