package com.aju.ajucart.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.aju.ajucart.entity.product;
import com.aju.ajucart.repository.productRepository;


@Component
public class productSeeder implements CommandLineRunner{
    
	@Autowired
	private productRepository productRepository;
	   
	@Override
	public void run(String... args) throws Exception {
		if(productRepository.count()==0) {
			List<product>demoProducts = List.of( 
					new product(null,"iphone",800,"iphone 15 pro max","phones",4.8,"amazon",5,List.of("/products.iphone.webp")),
				    new product(null, "Samsung Galaxy", 750, "Galaxy S24 Ultra","phones", 4.7, "Flipkart", 8, List.of("/products.samsung-galaxy.webp")),
				    new product(null, "MacBook", 1500, "MacBook Air M3","laptops", 4.9, "Amazon", 3, List.of("/products.macbook.webp")),
				    new product(null, "Dell Laptop", 900, "Dell XPS 13", "laptops",4.6, "Dell Store", 6, List.of("/products.delllaptop.webp")),
				    new product(null, "Sony TV", 1200, "Sony Bravia 55 inch", "tv",4.5, "Amazon", 4, List.of("/products.sonytv.webp")),
				    new product(null, "OnePlus", 600, "OnePlus 12", "phones",4.4, "Flipkart", 7, List.of("/products.oneplus.webp")),
				    new product(null, "iPad", 650, "iPad Pro 11 inch","tablets", 4.7, "Amazon", 5, List.of("/products.ipad.webp")),
				    new product(null, "Boat Headphones", 80, "Boat Rockerz 550", "headphones",4.2, "Amazon", 20, List.of("/products.boatheadphones.webp")),
				    new product(null, "HP Printer", 200, "HP LaserJet Pro","printer", 4.3, "HP Store", 9, List.of("/products.hpprinter.webp")),
				    new product(null, "Canon Camera", 1100, "Canon EOS R50", "camaras",4.8, "Amazon", 2, List.of("/products.cannon.webp"))
					);
			
			productRepository.saveAll(demoProducts);
			System.out.println("seeded product demo");
		}
		else {
			System.out.println("product already exist....Skipping seeded");
		}
		
	}

}
