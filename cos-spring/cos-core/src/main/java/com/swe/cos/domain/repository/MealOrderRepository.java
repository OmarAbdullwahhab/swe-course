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
package com.swe.cos.domain.repository;

import com.swe.cos.domain.entities.MealOrder;
import com.swe.cos.domain.entities.User;
import com.swe.cos.domain.enums.OrderStatus;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
//Runtime -->
public interface MealOrderRepository extends AbstractRepository<MealOrder,String> {

    @Query("SELECT o FROM MealOrder  o where o.status = :status")
    public List<MealOrder> findAllByStatus(@Param("status") OrderStatus status);

    @Query("SELECT o FROM MealOrder o WHERE o.patron.userId = :patron")
    public List<MealOrder> findAllByPatronUserId(@Param("patron") String patron);


    public List<MealOrder> findAllByStatusAndPatron(OrderStatus status, User patron);

    @Transactional
    @Query("UPDATE MealOrder o SET o.status = :status WHERE o.id = :id")
    @Modifying
    public int updateStatus(@Param("id") String orderId, @Param("status") OrderStatus status);
}
