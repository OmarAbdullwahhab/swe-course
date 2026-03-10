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

import com.swe.cos.domain.enums.OrderStatus;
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
 * This class represents a meal order made by a patron.
 */
@Getter
@Setter
@Entity
@Table(name = "meal_orders")
public class MealOrder extends  BaseEntity {

    /**
     * The time the order was made.
     */
    @NotNull
    @Column(name = "order_date")
    private LocalDateTime orderTime = LocalDateTime.now();

    /**
     * the time the order is required to be delivered.
     */
    @NotNull
    @Column(name = "required_delivery_date")
    private LocalDateTime requiredDeliveryTime;

    /**
     * The time the order was actually delivered.
     */
    @Column(name = "delivered_date",nullable = true)
    private LocalDateTime deliveredTime;

    /**
     * The status of the order.
     */
    @NotNull
    @Column(name = "order_status")
    @Enumerated(EnumType.STRING)
    private OrderStatus status = OrderStatus.PENDING;

    /**
     * the location/office/workshop..etc where the order delivery will be made.
     */
    @NotNull
    @ManyToOne
    @JoinColumn(name = "location_id", nullable = false)
    private Location deliveryLocation;

    /**
     * The employee/patron who made the order.
     */
    @ManyToOne
    @JoinColumn(name = "patron_id", nullable = false, insertable = false, updatable = false)
    private User patron;

    @Column(name = "patron_id")
    private String patronId;

    /**
     * The items ordered
     */
    @NotEmpty
    @ManyToMany(fetch = FetchType.EAGER, cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinTable(name = "meal_order_items", joinColumns = @JoinColumn(name = "order_id"), inverseJoinColumns = @JoinColumn(name = "item_id"))
    private Set<MenuItem> menuItems = new HashSet<>();

    /**
     * The total price of the order.
     */
    @DecimalMin(value = "0.0")
    @Column(name = "total_price")
    private BigDecimal totalPrice = BigDecimal.ZERO;

    /**
     * The payment request associated with this order.
     */
    @ManyToOne
    @JoinColumn(name = "payment_request_id", nullable = true)
    private PaymentRequest paymentRequest;


    public MealOrder(){
        this.orderTime = LocalDateTime.now();
        this.requiredDeliveryTime = LocalDateTime.now().plusDays(1);
        this.status = OrderStatus.PENDING;
    }

    public MealOrder(User patron){
        this();
        this.patron = patron;
    }
    public MealOrder(String patronId){
        this();
        this.patronId = patronId;
    }

    public void calculateTotalPrice() {
        totalPrice = menuItems.stream().map(MenuItem::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void addItem(MenuItem item){
        if(item == null){
            return;
        }
        var found = menuItems.stream().anyMatch(i -> i.getId().equals(item.getId()));
        if(found){
            return;
        }
        totalPrice = totalPrice.add(item.getPrice());
        this.menuItems.add(item);
    }


}
