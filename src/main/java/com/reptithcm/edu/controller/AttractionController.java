package com.reptithcm.edu.controller;

import com.reptithcm.edu.dto.Attraction;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/attractions")
public class AttractionController {

    public static List<Attraction> attractions = new ArrayList<>();

    static {
        attractions.add(new Attraction(1, "name 1", "location1", "description1", 3.5, ""));
        attractions.add(new Attraction(2, "name 2", "location2", "description2", 3.5, ""));
        attractions.add(new Attraction(3, "name 3", "location3", "description3", 3.5, ""));
    }

    // === HIEN THI ====
    @GetMapping
    public String getAttraction(@RequestParam(value = "name", required = false) String name,Model model){
        if (name == null)
            model.addAttribute("attractions", attractions);
        else
            model.addAttribute("attractions", attractions.stream().filter(s -> s.getName().contains(name)).toList());
        return "attraction-list";
    }


    // === ADD
    @GetMapping("/add")
    public String getFormAdd(Model model){
        model.addAttribute("attraction", new Attraction());
        return "form-add";
    }

    @PostMapping("/add")
    public String createAttract(@Valid @ModelAttribute("attraction") Attraction attraction,
                                BindingResult result){
        if(result.hasErrors()){
            return "form-add";
        }

        attractions.add(attraction);
        System.out.println(attractions);
        return "redirect:/attractions";
    }

    // === UPDATE
    @GetMapping("/edit/{id}")
    public String getFormEdit(@PathVariable("id") int aId,
                              Model model){
        Attraction attraction = attractions.stream().filter(i -> i.getId() == aId).findFirst().orElseThrow(() -> new RuntimeException("khong tim thay id"));
        model.addAttribute("attraction", attraction);
        return "form-edit";
    }
    @PostMapping("/edit/{id}")
    public String update(@PathVariable("id") int aId,@Valid @ModelAttribute("attraction") Attraction attraction,
                         BindingResult result){
    if(result.hasErrors()){
        return "form-edit";
    }
        Attraction attractionUD = attractions.stream().filter(i -> i.getId() == aId).findFirst().orElseThrow(() -> new RuntimeException("khong tim thay id"));
        attractionUD.setName(attraction.getName());
        attractionUD.setLocation(attraction.getLocation());
        attractionUD.setDescription(attraction.getDescription());
        attractionUD.setRating(attraction.getRating());
        return "redirect:/attractions";
    }

    // === DELETE
    @GetMapping("/delete/{id}")
    public String deleteAttraction(@PathVariable("id") int aId){
        attractions.removeIf(i -> i.getId() == aId);
        return "redirect:/attractions";
    }


}
