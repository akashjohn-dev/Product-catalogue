package com.example.demo;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CatalogueController {
	
	@GetMapping("/")
	public String show_Catalogue(Model model)
	{
		 Products p1 = new Products(
	                "Dell XPS 13",
	                "High performance ultrabook",
	                "/images/dell.jpg",
	                1200
	        );

	        Products p2 = new Products(
	                "MacBook Pro",
	                "Apple professional laptop",
	                "/images/mac.jpg",
	                2000
	        );

	        Products p3 = new Products(
	                "HP Spectre x360",
	                "Convertible premium laptop",
	                "/images/hp.jpg",
	                1500
	        );


	        List<Products> productList = List.of(p1, p2, p3);

	        model.addAttribute("products", productList);
		
        return "catalogue";
	}
}
