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

import com.swe.cos.domain.entities.Location;
import com.swe.cos.domain.repository.LocationRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/locations")
public class LocationController extends ControllerBase{

    private final LocationRepository locationRepository;

    public LocationController(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    @GetMapping
    public String list(Model model){
        var locations = locationRepository.findAll();
        model.addAttribute("locations", locations);
        return "locations/List";
    }

    @GetMapping("/create")
    public String create(Model model){
        model.addAttribute("location", new Location());
        return "locations/Edit";
    }

    @PostMapping("/create")
    public String save(Location location, Model model, RedirectAttributes redirectAttributes, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            redirectAttributes.addFlashAttribute("", bindingResult);
            return "locations/Edit";
        }
        locationRepository.save(location);
        redirectAttributes.addFlashAttribute("message", "Location created successfully");
        return "redirect:/locations";

    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable String id, Model model){
        var location = locationRepository.findById(id).orElse(null);
        model.addAttribute("location", location);
        model.addAttribute("create",false);
        return "locations/Edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable String id, Location location, Model model,
                         RedirectAttributes redirectAttributes, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            redirectAttributes.addFlashAttribute("", bindingResult);
        }
        locationRepository.save(location);
        redirectAttributes.addFlashAttribute("message", "Location updated successfully");
        return "redirect:/locations";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes){
        locationRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Location deleted successfully");
        return "redirect:/locations";
    }
}
