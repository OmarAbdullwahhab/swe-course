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

import com.swe.cos.domain.entities.Location;
import com.swe.cos.domain.entities.MealOrder;
import com.swe.cos.domain.entities.PaymentRequest;
import com.swe.cos.domain.entities.User;
import com.swe.cos.domain.enums.OrderStatus;
import com.swe.cos.domain.enums.RequestStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;

import static com.swe.cos.web.utils.LocalDateTimeUtils.fromDatetimeLocal;
import static com.swe.cos.web.utils.LocalDateTimeUtils.toDatetimeLocal;

@Getter
@Setter
@NoArgsConstructor
public class MealOrderVM extends AbstractVM<MealOrder> {

    private String patronId;
    private String patronName;
    private String locationId;
    private String locationName;
    private OrderStatus status;
    private String orderTime;
    private String requiredDeliveryTime;
    private String deliveredTime;
    private String paymentRequestId;
    private RequestStatus paymentRequestStatus;
    private BigDecimal totalPrice;
    private Set<MenuItemVM> menuItems = new HashSet<>();

    public MealOrderVM(MealOrder entity){
        this.mapFrom(entity);
    }

    @Override
    public void mapTo(MealOrder entity) {
        entity.setRequiredDeliveryTime(fromDatetimeLocal(this.requiredDeliveryTime));
        entity.setOrderTime(fromDatetimeLocal(this.orderTime));
        entity.setDeliveredTime(fromDatetimeLocal(this.deliveredTime));
        entity.setPatron(new User(this.patronId,this.patronName));
        entity.setStatus(this.status);

        entity.setDeliveryLocation(new Location(this.locationId,this.locationName));
        if(this.paymentRequestId != null){
            entity.setPaymentRequest(new PaymentRequest(this.paymentRequestId));
        }
        entity.setTotalPrice(this.totalPrice);
    }

    @Override
    public void mapFrom(MealOrder entity) {
        this.id = entity.getId();
        this.patronId = entity.getPatronId();
        if(entity.getPatron() != null) {
            this.patronName = entity.getPatron().getName();
        }
        if(entity.getDeliveryLocation() != null) {
            this.locationId = entity.getDeliveryLocation().getId();
            this.locationName = entity.getDeliveryLocation().getName();
        }
        this.status = entity.getStatus();
        if(entity.getOrderTime() != null)
            this.orderTime = toDatetimeLocal(entity.getOrderTime());
        if(entity.getRequiredDeliveryTime() != null)
            this.requiredDeliveryTime = toDatetimeLocal(entity.getRequiredDeliveryTime());
        if(entity.getDeliveredTime() != null)
            this.deliveredTime = toDatetimeLocal(entity.getDeliveredTime());
        if(entity.getPaymentRequest() != null) {
            this.paymentRequestId = entity.getPaymentRequest().getId();
            this.paymentRequestStatus = entity.getPaymentRequest().getStatus();
        }
        if(entity.getMenuItems() != null){
            for(var item : entity.getMenuItems()){
                this.addItem(new MenuItemVM(item));
            }
        }
        this.totalPrice = entity.getTotalPrice();
    }

    public void addItem(MenuItemVM item){
        this.menuItems.add(item);
    }


    public boolean isEmpty(){
        return this.menuItems.isEmpty();
    }

    public Set<MenuItemVM> getItems(){
        return this.menuItems;
    }

    public void setItems(Set<MenuItemVM> items){
        this.menuItems = items;
    }

    public void setLocation(Location location){
        this.locationId = location.getId();
        this.locationName = location.getName();
    }
    public void setPaymentRequest(PaymentRequest request){
        this.paymentRequestId = request.getId();
    }
}
