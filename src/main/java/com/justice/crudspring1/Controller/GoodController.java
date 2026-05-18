package com.justice.crudspring1.Controller;

import com.justice.crudspring1.Model.Good;
import com.justice.crudspring1.Services.GoodServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.util.List;

@Controller
@RequestMapping("/goods")
public class GoodController {

    @Autowired
    private GoodServices goodServices;

    @GetMapping({"", "/"})
    public String getAllGoods(Model model, @RequestParam(name = "keyword", required = false) String keyword) {
        List<Good> goods = (keyword != null) ? goodServices.search(keyword) : goodServices.viewAllGoods();
        model.addAttribute("goods", goods);
        model.addAttribute("keyword", keyword); 
        return "goods";
}

    @GetMapping("/new")
    public String showGoodForm(Model model) {
        model.addAttribute("good", new Good());
        return "add-good";
    }

    

    @PostMapping("/save")
    public String saveGood(@Valid @ModelAttribute("good") Good good, BindingResult result) {
        if (result.hasErrors()) {
            return "add-good";
        }
        goodServices.saveGood(good);
        return "redirect:/goods";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Good good = goodServices.viewGoodById(id);
        model.addAttribute("good", good);
        return "add-good";
    }

    @GetMapping("/delete/{id}")
    public String deleteGood(@PathVariable Integer id) {
        goodServices.delGood(id);
        return "redirect:/goods";
    }
}