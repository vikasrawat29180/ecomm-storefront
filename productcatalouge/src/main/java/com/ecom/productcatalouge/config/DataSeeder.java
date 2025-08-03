package com.ecom.productcatalouge.config;

import com.ecom.productcatalouge.model.Category;
import com.ecom.productcatalouge.model.Product;
import com.ecom.productcatalouge.repository.CategoryRepository;
import com.ecom.productcatalouge.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component

public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DataSeeder(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }


    @Override
    public void run(String... args) throws Exception {
        //clear preloaded data

        productRepository.deleteAll();;
        categoryRepository.deleteAll();;

        // Categories create
        Category electronics= new Category();
        electronics.setName("Electronics");

        Category clothing= new Category();
        clothing.setName("Clothing");

        Category home= new Category();
        home.setName("Home and kitchen");

        categoryRepository.saveAll(Arrays.asList(electronics,home,clothing));

        //Create Products

        Product phone= new Product();
        phone.setName("SmartPhone");
        phone.setDescription("Latest model, samrtphone 5g calling enabled");
        phone.setPrice(69999.99);
        phone.setCategory(electronics);
        phone.setImageUrl("https://placehold.co/600x400");



        Product laptop= new Product();
        laptop.setName("Laptop");
        laptop.setDescription("Latest model, High Performance laptop for work and gaming");
        laptop.setPrice(99999.99);
        laptop.setImageUrl("https://placehold.co/600x400");
        laptop.setCategory(electronics);

        Product jacket= new Product();
        jacket.setName("Winter Jacket");
        jacket.setDescription("Warm and cozy jacket for winters");
        jacket.setPrice(999.99);
        jacket.setImageUrl("https://placehold.co/600x400");
        jacket.setCategory(clothing);

        Product blender= new Product();
        blender.setName("Blender");
        blender.setDescription("High speed belnder,with extreme fine blades");
        blender.setPrice(1999.99);
        blender.setCategory(home);
        blender.setImageUrl("https://placehold.co/600x400");

        productRepository.saveAll(Arrays.asList(phone,laptop,jacket,blender));

    }
}
