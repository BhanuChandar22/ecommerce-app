package app.rodistaa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import app.rodistaa.entity.ProductEntity;
import app.rodistaa.repo.ProductRepository;

@CrossOrigin(methods = {RequestMethod.GET,RequestMethod.POST,RequestMethod.DELETE})
@RestController
@RequestMapping("/api/products")
public class ProductController {
	@Autowired
    private ProductRepository productRepo;

    @GetMapping("/")
    public List<ProductEntity> getProducts() {
    	List<ProductEntity> products = productRepo.findAll();
    	System.out.println(products);
        return products;
    }
}
