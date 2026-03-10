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

import com.swe.cos.domain.entities.MenuItem;
import com.swe.cos.domain.repository.MenuItemRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/menu-items")
public class MenuItemController extends ControllerBase {

    private final MenuItemRepository menuItemRepository;

    public MenuItemController(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    @GetMapping
    public String list(Model model){
        var menuItems = menuItemRepository.findAll();
        model.addAttribute("menuItems", menuItems);
        return "menuitems/List";
    }

    @GetMapping("/create")
    public String create(Model model){
        model.addAttribute("menuItem", new MenuItem());
        return "menuitems/Edit";
    }

    @PostMapping("/create")
    public String save(MenuItem menuItem, Model model, RedirectAttributes redirectAttributes, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            redirectAttributes.addFlashAttribute("", bindingResult);
            return "menuitems/Edit";
        }
        menuItemRepository.save(menuItem);
        redirectAttributes.addFlashAttribute("message", "MenuItem created successfully");
        return "redirect:/menu-items";

    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable String id, Model model){
        var menuItem = menuItemRepository.findById(id).orElse(null);
        model.addAttribute("menuItem", menuItem);
        model.addAttribute("create",false);
        return "menuitems/Edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@RequestParam(value = "available", required = false) Boolean available,
                         @ModelAttribute("menuItem") MenuItem menuItem, Model model,
                         RedirectAttributes redirectAttributes, BindingResult bindingResult){

        if(bindingResult.hasErrors()){
            redirectAttributes.addFlashAttribute("", bindingResult);
        }
        menuItem.setAvailable(available != null && available);
        menuItemRepository.save(menuItem);
        redirectAttributes.addFlashAttribute("message", "MenuItem updated successfully");
        return "redirect:/menu-items";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes){
        menuItemRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "MenuItem deleted successfully");
        return "redirect:/menu-items";
    }
}
