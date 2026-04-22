package com.restaurant.bai2.controller;

import com.restaurant.bai2.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class DishController {
    private final List<Dish> dishes;

    public DishController() {
        dishes = new ArrayList<>();
        dishes.add(new Dish("1", "abc", 100, "ACTIVE"));
        dishes.add(new Dish("2", "def", 200, "ACTIVE"));
        dishes.add(new Dish("3", "ghi", 150, "ACTIVE"));
    }

    @GetMapping("/dishes")
    public String getDishes(Model model) {
        model.addAttribute("dishes", dishes);
        return "dishes";
    }
}
