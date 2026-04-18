package com.arth.controller.user;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.arth.dto.SubCategoryDto;
import com.arth.repository.SubcategoryRepository;

@Controller
public class UserSubcategoryController {

	@Autowired
	SubcategoryRepository subcategoryRepo;

	@GetMapping("/userlistsubcategory")
	public String userListSubcategory(Model model) {
		List<SubCategoryDto> subcategoryList = subcategoryRepo.getAllSub();
		model.addAttribute("subcategoryList", subcategoryList);
		return "ListSubcategory";
	}
}
