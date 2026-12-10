package fr.fms.SpringStockMvc.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.dao.CategoryRepository;
import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;

@Configuration
public class InitData {

    @Bean
    public CommandLineRunner initDatabase(
            ArticleRepository articleRepository,
            CategoryRepository categoryRepository) {

        return args -> {

            // Initialisation des catégories

            Category smartphones = categoryRepository.save(
                new Category(null, "Smartphones"));

            Category tablets = categoryRepository.save(
                new Category(null, "Tablets"));

            Category computers = categoryRepository.save(
                new Category(null, "Computers"));

            Category accessories = categoryRepository.save(
                new Category(null, "Accessories"));

            Category televisions = categoryRepository.save(
                new Category(null, "Televisions"));

            Category smartwatches = categoryRepository.save(
                new Category(null, "Smartwatches"));

            Category headphones = categoryRepository.save(
                new Category(null, "Headphones"));


            // Smartphones

            articleRepository.save(new Article(
                null, "Samsung S50", "Samsung",
                "High-end smartphone", 300, smartphones));

            articleRepository.save(new Article(
                null, "iPhone 51", "Apple",
                "Latest iPhone model", 400, smartphones));

            articleRepository.save(new Article(
                null, "Huawei P33", "Huawei",
                "Affordable Android device", 200, smartphones));

            articleRepository.save(new Article(
                null, "Xiaomi MachinTruc63", "Xiaomi",
                "Budget-friendly option", 500, smartphones));


            // Tablets

            articleRepository.save(new Article(
                null, "iPad Air", "Apple",
                "Lightweight tablet", 699, tablets));

            articleRepository.save(new Article(
                null, "Galaxy Tab S9", "Samsung",
                "Android tablet", 599, tablets));

            articleRepository.save(new Article(
                null, "MatePad 11", "Huawei",
                "Multimedia tablet", 349, tablets));

            articleRepository.save(new Article(
                null, "Redmi Pad", "Xiaomi",
                "Affordable tablet", 199, tablets));


            // Computers

            articleRepository.save(new Article(
                null, "MacBook Air", "Apple",
                "Lightweight laptop", 1199, computers));

            articleRepository.save(new Article(
                null, "ThinkPad", "Lenovo",
                "Professional laptop", 899, computers));

            articleRepository.save(new Article(
                null, "Inspiron 15", "Dell",
                "Everyday laptop", 649, computers));

            articleRepository.save(new Article(
                null, "VivoBook", "Asus",
                "Multimedia laptop", 749, computers));


            // Accessories

            articleRepository.save(new Article(
                null, "MX Master 3S", "Logitech",
                "Wireless mouse", 99, accessories));

            articleRepository.save(new Article(
                null, "Magic Keyboard", "Apple",
                "Wireless keyboard", 119, accessories));

            articleRepository.save(new Article(
                null, "USB-C Hub", "Anker",
                "Multiport adapter", 49, accessories));

            articleRepository.save(new Article(
                null, "Portable SSD", "Samsung",
                "External storage 1TB", 109, accessories));


            // Televisions

            articleRepository.save(new Article(
                null, "Neo QLED", "Samsung",
                "4K smart television", 999, televisions));

            articleRepository.save(new Article(
                null, "OLED C4", "LG",
                "OLED smart television", 1299, televisions));

            articleRepository.save(new Article(
                null, "Bravia", "Sony",
                "4K television", 899, televisions));

            articleRepository.save(new Article(
                null, "Ambilight", "Philips",
                "Ambilight smart television", 699, televisions));


            // Smartwatches

            articleRepository.save(new Article(
                null, "Apple Watch", "Apple",
                "Connected watch", 449, smartwatches));

            articleRepository.save(new Article(
                null, "Galaxy Watch", "Samsung",
                "Android smartwatch", 299, smartwatches));

            articleRepository.save(new Article(
                null, "Venu 3", "Garmin",
                "Fitness smartwatch", 399, smartwatches));

            articleRepository.save(new Article(
                null, "Redmi Watch", "Xiaomi",
                "Affordable smartwatch", 79, smartwatches));


            // Headphones

            articleRepository.save(new Article(
                null, "AirPods Pro", "Apple",
                "Wireless earbuds", 249, headphones));

            articleRepository.save(new Article(
                null, "WH-1000XM5", "Sony",
                "Noise cancelling headphones", 349, headphones));

            articleRepository.save(new Article(
                null, "QuietComfort", "Bose",
                "Wireless headphones", 299, headphones));

            articleRepository.save(new Article(
                null, "Tune 770NC", "JBL",
                "Bluetooth headphones", 99, headphones));


            // Affichage dans la console

            categoryRepository.findAll()
                .forEach(System.out::println);

            articleRepository.findAll()
                .forEach(System.out::println);
        };
    }
}
