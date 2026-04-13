package com.example.session7.Bai3va4.controller;



import com.example.session7.Bai3va4.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/food")
public class FoodController {

    private static List<Food> foodList = new ArrayList<>();
    private static int currentId = 1;

    @GetMapping("/add")
    public String showForm() {
        return "food-form";
    }

    @PostMapping("/add")
    public String addFood(
            @RequestParam String name,
            @RequestParam String category,
            @RequestParam double price,
            @RequestParam("image") MultipartFile file,
            RedirectAttributes redirectAttributes
    ) {

        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "chưa chọn file");
            return "redirect:/food/add";
        }

        if (price < 0) {
            redirectAttributes.addFlashAttribute("error", "giá phải >= 0");
            return "redirect:/food/add";
        }

        String originalName = file.getOriginalFilename();

        if (originalName == null ||
                !(originalName.endsWith(".jpg") ||
                        originalName.endsWith(".png") ||
                        originalName.endsWith(".jpeg"))) {
            redirectAttributes.addFlashAttribute("error", "file không hợp lệ");
            return "redirect:/food/add";
        }

        try {
            String newFileName = System.currentTimeMillis() + "_" + originalName;

            String uploadDir = "C:/RikkeiFood_Temp/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            File dest = new File(uploadDir + newFileName);
            file.transferTo(dest);

            Food food = new Food(currentId++, name, category, price, dest.getAbsolutePath());
            foodList.add(food);

            System.out.println("thêm món: " + name);
            System.out.println("tổng món: " + foodList.size());

            redirectAttributes.addFlashAttribute("food", food);
            return "redirect:/food/detail";

        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "lỗi upload");
            return "redirect:/food/add";
        }
    }

    @GetMapping("/detail")
    public String detail(@ModelAttribute("food") Food food, Model model) {
        model.addAttribute("food", food);
        return "food-detail";
    }
}