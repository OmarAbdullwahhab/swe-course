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

import com.swe.cos.domain.entities.PaymentRequest;
import com.swe.cos.domain.exceptions.DomainEntityNotFoundException;
import com.swe.cos.domain.exceptions.InvalidStatusException;
import com.swe.cos.domain.services.PaymentRequestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/payments")
public class PaymentRequestController extends ControllerBase {

    private final PaymentRequestService paymentRequestService;

    public PaymentRequestController(PaymentRequestService paymentRequestService) {
        this.paymentRequestService = paymentRequestService;
    }

    @GetMapping
    public String list(Model model) {
        var requests = paymentRequestService.findAll();
        model.addAttribute("requests", requests);
        return "requests/List";
    }


    @GetMapping("/approve/{id}")
    public String approve(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            paymentRequestService.approveRequest(id);
        } catch (DomainEntityNotFoundException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/payments";
        }
        redirectAttributes.addFlashAttribute("message", "Payment request approved successfully");
        return "redirect:/payments";
    }

    @GetMapping("/reject/{id}")
    public String reject(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            paymentRequestService.rejectRequest(id);
        } catch (DomainEntityNotFoundException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/payments";
        }
        redirectAttributes.addFlashAttribute("message", "Payment request rejected successfully");
        return "redirect:/payments";
    }

    @GetMapping("/pay/{id}")
    public String pay(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            paymentRequestService.pay(id);
        } catch (DomainEntityNotFoundException | InvalidStatusException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/payments";
        }
        redirectAttributes.addFlashAttribute("message", "Payment request paid successfully");
        return "redirect:/payments";
    }


}