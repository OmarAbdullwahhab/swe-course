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
package com.swe.cos.domain.services.impl;

import com.swe.cos.domain.entities.MealOrder;
import com.swe.cos.domain.entities.PaymentRequest;
import com.swe.cos.domain.entities.User;
import com.swe.cos.domain.enums.OrderStatus;
import com.swe.cos.domain.enums.RequestStatus;
import com.swe.cos.domain.enums.UserType;
import com.swe.cos.domain.repository.MealOrderRepository;
import com.swe.cos.domain.repository.PaymentRequestRepository;
import com.swe.cos.domain.services.MealOrderService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class MealOrderServiceImpl extends AbstractServiceImpl<MealOrder,String, MealOrderRepository> implements MealOrderService {

    private final PaymentRequestRepository paymentRequestRepository;

    public MealOrderServiceImpl(MealOrderRepository repository, PaymentRequestRepository paymentRequestRepository) {
        super(repository);
        this.paymentRequestRepository = paymentRequestRepository;
    }

    @Override
    public void initDeliveryTime(MealOrder order) {
        var rdt = order.getRequiredDeliveryTime();
        var initialized = LocalDateTime.of(rdt.toLocalDate(), LocalTime.of(rdt.getHour(),15,0));
        order.setRequiredDeliveryTime(initialized);
    }

    @Override
    public List<MealOrder> findAll(String loggedInUserId, UserType userType) {
        if(userType == UserType.SYSTEM ){
            //for SYSTEM all orders
            return this.repository.findAll();
        }

        //assuming all users can order from the cafeteria (PATRON, PAYROLL_STAFF, MEAL_DELIVERER, CAFETERIA_STAFF, and MENU_MANAGER).
        List<MealOrder> orders = this.repository.findAllByPatronUserId(loggedInUserId);

        //except for MEAL_DELIVERER and CAFETERIA_STAFF (they have additional orders).
        if(userType == UserType.MEAL_DELIVERER){
            //add the prepared for delivering orders.
            var prepared = this.repository.findAllByStatus(OrderStatus.PREPARED);
            orders.addAll(prepared);
            return orders;
        }
        if(userType == UserType.CAFETERIA_STAFF){
            //for cafeteria staff to (prepare order)
            orders.addAll(this.repository.findAllByStatus(OrderStatus.APPROVED));
            //for cafeteria staff to (request payment)
            orders.addAll(this.repository.findAllByStatus(OrderStatus.DELIVERED));
            return orders;
        }

        return orders;

    }

    @Override
    public int updateStatus(String orderId, OrderStatus status) {
        return  this.repository.updateStatus(orderId, status);
    }

    @Override
    public void deliverOrder(String orderId) {
        var found = this.repository.findById(orderId);
        if(found.isPresent()) {
            var order = found.get();
            order.setStatus(OrderStatus.DELIVERED);
            order.setDeliveredTime(LocalDateTime.now());
            this.repository.save(order);
        }
    }

    @Override
    public void requestPayment(String orderId){
        var found = this.repository.findById(orderId);
        if(found.isPresent()) {
            PaymentRequest paymentRequest = new PaymentRequest();
            paymentRequest.setPatron(found.get().getPatron());
            paymentRequest.addOrder(found.get());
            paymentRequest.setRequestTime(LocalDateTime.now());
            paymentRequest.setStatus(RequestStatus.PENDING);
            paymentRequest = this.paymentRequestRepository.save(paymentRequest);
            var order = found.get();
            order.setStatus(OrderStatus.PAYROLL_PENDING);
            order.setPaymentRequest(paymentRequest);
            this.repository.save(order);
        }
    }
}
