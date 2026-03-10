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
package com.swe.cos.web.controllers;

import com.swe.cos.domain.entities.MealOrder;
import com.swe.cos.domain.enums.OrderStatus;
import com.swe.cos.domain.enums.UserType;
import com.swe.cos.domain.repository.LocationRepository;
import com.swe.cos.domain.repository.MenuItemRepository;
import com.swe.cos.domain.services.MealOrderService;
import com.swe.cos.web.viewmodels.MealOrderVM;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/tickets")
public class TicketController extends ControllerBase {


    private final MenuItemRepository menuItemRepository;
    private final LocationRepository locationRepository;
    private final MealOrderService orderService;
    //cache holding not confirmed orders
    private Map<String,MealOrder> orders = new HashMap<>();

    public TicketController(MenuItemRepository menuItemRepository, LocationRepository locationRepository,
                            MealOrderService orderService) {
        this.menuItemRepository = menuItemRepository;
        this.locationRepository = locationRepository;
        this.orderService = orderService;
    }

    @GetMapping
    public String index(Model model){
        var orders = this.orderService.findAll(this.loggedInUser().getUserId(), UserType.valueOf(this.loggedInUser().getRole()));
        model.addAttribute("tickets", orders.stream().map(MealOrderVM::new).toList());
        return "tickets/List";
    }

    @GetMapping("/create")
    public String create(Model model){
        var order = new MealOrder(loggedInUser().getId());
        order.setStatus(OrderStatus.PENDING);
        order.setPatronId(loggedInUser().getId());
        orders.put(order.getId(),order);
        var ticket = new MealOrderVM(order);
        model.addAttribute("ticket", ticket);
        model.addAttribute("locations", locationRepository.findAll());
        model.addAttribute("menuItems", menuItemRepository.findAll());
        return "tickets/Edit";
    }

    @GetMapping("/edit/{ticketId}/{itemId}")
    public String addItem(@PathVariable String ticketId,@PathVariable String itemId, Model model){
        var order = orders.get(ticketId);
        order.addItem(this.menuItemRepository.findById(itemId).orElse(null));
        orders.put(ticketId,order);
        var ticket = new MealOrderVM(order);
        model.addAttribute("ticket", ticket);
        model.addAttribute("locations", locationRepository.findAll());
        model.addAttribute("menuItems", menuItemRepository.findAll());
        return "tickets/Edit";
    }

    @GetMapping("/edit/{ticketId}")
    public String edit(@PathVariable String ticketId, Model model,RedirectAttributes redirectAttributes){
        var order = orderService.findById(ticketId);
        if(order == null) {
            redirectAttributes.addFlashAttribute("error", "Order not found");
            return "redirect:/tickets";
        }
        var ticket = new MealOrderVM(order);
        model.addAttribute("ticket", ticket);
        model.addAttribute("locations", locationRepository.findAll());
        model.addAttribute("menuItems", menuItemRepository.findAll());
        return "tickets/Edit";
    }

    /**
     * action done by patron to confirm the order so that it can be prepared.
     * @param ticketId
     * @param model
     * @return
     */
    @GetMapping("/confirm/{ticketId}")
    public String confirm(@PathVariable String ticketId, @RequestParam(value = "locationId", required = true)String locationId, Model model
    , RedirectAttributes redirectAttributes){
        var order = orders.get(ticketId);
        if(order == null) {
            return this.create(model);
        }
        if(order.getMenuItems() == null || order.getMenuItems().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Please add items to the order");
            return "redirect:/tickets/edit/"+ticketId;
        }
        var location = locationRepository.findById(locationId).orElse(null);
        if(location == null){
            redirectAttributes.addFlashAttribute("error", "Please select a delivery location");
            return "redirect:/tickets/edit/"+ticketId;
        }
        order.setDeliveryLocation(location);
        order.setPatronId(this.loggedInUser().getId());
        order.setStatus(OrderStatus.APPROVED);
        orderService.save(order);
        orders.remove(ticketId);
        return "redirect:/tickets/edit/"+ticketId;
    }

    /**
     * action done by patron to cancel the order.
     * @param ticketId
     * @param model
     * @return
     */
    @GetMapping("/cancel/{ticketId}")
    public String cancel(@PathVariable String ticketId, Model model){
        orders.remove(ticketId);
        return "redirect:/tickets";
    }

    @GetMapping("/ready/{ticketId}")
    public String ready(@PathVariable String ticketId, Model model){
        this.orderService.updateStatus(ticketId,OrderStatus.PREPARED);
        return "redirect:/tickets/edit/"+ticketId;
    }

    @GetMapping("/deliver/{ticketId}")
    public String deliver(@PathVariable String ticketId, Model model){
        this.orderService.updateStatus(ticketId,OrderStatus.ON_THE_WAY);
        return "redirect:/tickets/edit/"+ticketId;
    }

    @GetMapping("/receive/{ticketId}")
    public String receive(@PathVariable String ticketId, Model model){
        orderService.deliverOrder(ticketId);

        return "redirect:/tickets";
    }
    @GetMapping("/request/{ticketId}")
    public String requestPayment(@PathVariable String ticketId, Model model){
        this.orderService.requestPayment(ticketId);
        return "redirect:/tickets";
    }

}
