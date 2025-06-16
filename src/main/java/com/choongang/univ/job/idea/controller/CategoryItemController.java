package com.choongang.univ.job.idea.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.job.idea.dto.CategoryItemDto;
import com.choongang.univ.job.idea.service.CategoryServiceImpl;
import com.choongang.univ.job.idea.service.IdeaServiceImpl;




@RequestMapping("job/idea/category")
@Controller
public class CategoryItemController {

    @Autowired
    private CategoryServiceImpl categoryService;

    @RequestMapping("select")
    public String categoryItem(Model model) {
        List<CategoryItemDto> categoryList = categoryService.categoryItemDtosList();
        model.addAttribute("categoryList", categoryList);
        return "job/idea/category/categoryPage";
    }





    

}
