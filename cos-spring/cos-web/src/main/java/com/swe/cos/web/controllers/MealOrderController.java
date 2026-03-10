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
import com.swe.cos.domain.enums.UserType;
import com.swe.cos.domain.repository.LocationRepository;
import com.swe.cos.domain.services.MealOrderService;
import com.swe.cos.web.viewmodels.MealOrderVM;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;



@Controller
@RequestMapping("/orders")
public class MealOrderController extends ControllerBase {

    private final MealOrderService mealOrderService;
    private final LocationRepository locationRepository;
    public MealOrderController(MealOrderService mealOrderService, LocationRepository locationRepository) {
        this.mealOrderService = mealOrderService;
        this.locationRepository = locationRepository;
    }

    @GetMapping
    public String list(Model model) {
        var orders =  mealOrderService.findAll(this.loggedInUser().getUserId(), UserType.valueOf(this.loggedInUser().getRole()));
        model.addAttribute("orders", orders.stream().map(MealOrderVM::new).toList());
        return "orders/List";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("order", new MealOrderVM());
        model.addAttribute("create", true);
        model.addAttribute("locations", locationRepository.findAll());
        return "orders/Edit";
    }

    @PostMapping("/create")
    public String save(MealOrderVM order,
                       Model model,
                       RedirectAttributes redirectAttributes,
                       BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Please fill all the fields");
            return "orders/Edit";
        }

        var entity = new MealOrder();
        order.mapTo(entity);
        mealOrderService.save(entity);
        redirectAttributes.addFlashAttribute("message", "Order created successfully");
        return "redirect:/orders";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable String id, Model model) {
        var order = mealOrderService.findById(id);
        model.addAttribute("order", new MealOrderVM(order));
        model.addAttribute("create", false);
        model.addAttribute("locations", locationRepository.findAll());
        return "orders/Edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable String id,
                         MealOrderVM order,
                         Model model,
                         RedirectAttributes redirectAttributes,
                         BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("", bindingResult);
            return "orders/Edit";
        }

        var entity = new MealOrder();
        order.mapTo(entity);
        mealOrderService.save(entity);
        redirectAttributes.addFlashAttribute("message", "Order updated successfully");
        return "redirect:/orders";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes) {
        mealOrderService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Order deleted successfully");
        return "redirect:/orders";
    }
}