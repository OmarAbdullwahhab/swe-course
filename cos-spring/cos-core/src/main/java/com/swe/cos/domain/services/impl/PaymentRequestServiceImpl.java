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

import com.swe.cos.domain.entities.PaymentRequest;
import com.swe.cos.domain.enums.OrderStatus;
import com.swe.cos.domain.enums.RequestStatus;
import com.swe.cos.domain.exceptions.DomainEntityNotFoundException;
import com.swe.cos.domain.exceptions.InvalidStatusException;
import com.swe.cos.domain.repository.MealOrderRepository;
import com.swe.cos.domain.repository.PaymentRequestRepository;
import com.swe.cos.domain.repository.UserRepository;
import com.swe.cos.domain.services.PaymentRequestService;
import com.swe.cos.domain.services.PayrollService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PaymentRequestServiceImpl extends
        AbstractServiceImpl<PaymentRequest,String, PaymentRequestRepository> implements PaymentRequestService {

    private final MealOrderRepository orderRepository;
    private final UserRepository userRepository;
    private final PayrollService payrollService;

    public PaymentRequestServiceImpl(PaymentRequestRepository repository,
                                     MealOrderRepository orderRepository, UserRepository userRepository, PayrollService payrollService) {
        super(repository);
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.payrollService = payrollService;
    }

    @Override
    public PaymentRequest save(PaymentRequest request) {
       //calculate total amount.
        this.calculateTotalAmount(request);
        return this.repository.save(request);
    }

    private void calculateTotalAmount(PaymentRequest request) {
        var orders = request.getMealOrders();
        var total = BigDecimal.ZERO;
        for(var order : orders) {
            total = total.add(order.getTotalPrice());
        }
        request.setAmount(total);
    }


    @Override
    public PaymentRequest approveRequest(String requestId) throws DomainEntityNotFoundException {
        var found = this.repository.findById(requestId).orElse(null);
        if(found == null) {
            throw  new DomainEntityNotFoundException("Payment request is not found id: " + requestId);
        }

        found.setStatus(RequestStatus.APPROVED);
        return this.repository.save(found);
    }

    @Override
    public PaymentRequest rejectRequest(String requestId)  throws DomainEntityNotFoundException{
        var found = this.repository.findById(requestId).orElse(null);
        if(found == null) {
            throw  new DomainEntityNotFoundException("Payment request is not found id: " + requestId);
        }

        found.setStatus(RequestStatus.REJECTED);
        return this.repository.save(found);
    }

    @Override
    public PaymentRequest pay(String requestId) throws DomainEntityNotFoundException, InvalidStatusException {
        var found = this.repository.findById(requestId).orElse(null);
        if(found == null) {
            throw  new DomainEntityNotFoundException("Payment request is not found id: " + requestId);
        }
        if(found.getStatus() != RequestStatus.APPROVED) {
            throw new InvalidStatusException("Payment request is not approved");
        }
        found.setStatus(RequestStatus.PAID);
        var patron = found.getPatron().getId();
        this.repository.save(found);
        this.payrollService.deductFromSalary(patron, found.getAmount());
        for(var order : found.getMealOrders()) {
            this.orderRepository.updateStatus(order.getId(), OrderStatus.PAID);
        }
        return found;
    }
}
