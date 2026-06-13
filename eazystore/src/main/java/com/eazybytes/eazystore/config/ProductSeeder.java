package com.eazybytes.eazystore.config;

import com.eazybytes.eazystore.entity.Product;
import com.eazybytes.eazystore.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class ProductSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    @Transactional
    public void run(String... args) {
        if (productRepository.count() > 0) {
            log.info("Product table already contains data. Skipping product seed.");
            return;
        }

        List<Product> products = List.of(
                product("Margherita Pizza", "Classic hand-tossed pizza with tomato sauce, mozzarella, and fresh basil.",
                        "Pizza", "Eazy Kitchen", "Pizza Box", "9.99", 95, 45),
                product("Pepperoni Feast Pizza", "Loaded pepperoni pizza with mozzarella, oregano, and a rich tomato base.",
                        "Pizza", "Eazy Kitchen", "Pizza Box", "12.99", 92, 40),
                product("Classic Cola", "Chilled carbonated cola drink served in a 500 ml bottle.",
                        "Drinks", "FizzUp", "Bottle", "1.99", 90, 120),
                product("Fresh Lemon Iced Tea", "Refreshing lemon iced tea with a light citrus finish.",
                        "Drinks", "Brew Street", "Bottle", "2.49", 84, 90),
                product("Garlic Breadsticks", "Oven-baked breadsticks brushed with garlic butter and herbs.",
                        "Bread", "Eazy Kitchen", "Sleeve", "3.49", 88, 55),
                product("Cheesy Stuffed Bread", "Soft baked bread stuffed with melted cheese and Italian seasoning.",
                        "Bread", "Eazy Kitchen", "Box", "4.99", 86, 50),
                product("Classic Cheeseburger", "Juicy grilled patty with cheddar, lettuce, tomato, onions, and house sauce.",
                        "Burgers", "Grill House", "Burger Box", "7.99", 93, 35),
                product("Spicy Chicken Burger", "Crispy chicken burger with pepper mayo, lettuce, and pickled jalapenos.",
                        "Burgers", "Grill House", "Burger Box", "8.49", 91, 38),
                product("Grilled Veggie Sandwich", "Toasted sandwich filled with grilled vegetables, cheese, and mint mayo.",
                        "Sandwiches", "Deli Corner", "Sandwich Wrap", "5.99", 82, 48),
                product("Chicken Club Sandwich", "Triple-layer sandwich with roasted chicken, lettuce, tomato, cheese, and mayo.",
                        "Sandwiches", "Deli Corner", "Sandwich Box", "6.99", 89, 42)
        );

        productRepository.saveAll(products);
        log.info("Seeded {} products into PRODUCTS table.", products.size());
    }

    private Product product(String name, String description, String category,
                        String brand, String packaging,
                        String price, Integer popularity,
                        Integer availableQuantity) {

        Product product = new Product();

        product.setName(name);
        product.setDescription(description);
        product.setCategory(category);
        product.setBrand(brand);
        product.setPackaging(packaging);
        product.setPrice(new BigDecimal(price));
        product.setPopularity(popularity);
        product.setAvailableQuantity(availableQuantity);

        product.setImageUrl(getImageUrl(name));

        return product;
        }

        private String getImageUrl(String productName) {

    return switch (productName) {

        case "Margherita Pizza" ->
                "https://images.unsplash.com/photo-1513104890138-7c749659a591";

        case "Pepperoni Feast Pizza" ->
                "https://images.unsplash.com/photo-1628840042765-356cda07504e";

        case "Classic Cola" ->
                "https://images.unsplash.com/photo-1629203851122-3726ecdf080e";

        case "Fresh Lemon Iced Tea" ->
                "https://images.unsplash.com/photo-1499638673689-79a0b5115d87";

        case "Garlic Breadsticks" ->
                "https://images.unsplash.com/photo-1573140247632-f8fd74997d5c";

        case "Cheesy Stuffed Bread" ->
                "https://images.unsplash.com/photo-1608198093002-ad4e005484ec";

        case "Classic Cheeseburger" ->
                "https://images.unsplash.com/photo-1568901346375-23c9450c58cd";

        case "Spicy Chicken Burger" ->
                "https://images.unsplash.com/photo-1550547660-d9450f859349";

        case "Grilled Veggie Sandwich" ->
                "https://images.unsplash.com/photo-1528735602780-2552fd46c7af";

        case "Chicken Club Sandwich" ->
                "https://images.unsplash.com/photo-1553909489-cd47e0ef937f";

        default ->
                "https://images.unsplash.com/photo-1546069901-ba9599a7e63c";
    };
}
}
