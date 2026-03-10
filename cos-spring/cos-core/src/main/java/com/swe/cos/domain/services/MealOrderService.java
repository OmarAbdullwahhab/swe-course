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
package com.swe.cos.domain.services;

import com.swe.cos.domain.entities.MealOrder;
import com.swe.cos.domain.entities.User;
import com.swe.cos.domain.enums.OrderStatus;
import com.swe.cos.domain.enums.UserType;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MealOrderService extends  AbstractService<MealOrder, String> {

    /**
     * Make delivery time at the first quarter of every hour.
     * @param order
     */
    public void initDeliveryTime(MealOrder order);

    public List<MealOrder> findAll(String loggedInUserId, UserType userType);

    public int updateStatus(String orderId, OrderStatus status);
    public void deliverOrder(String orderId);

    public void requestPayment(String orderId);

}
