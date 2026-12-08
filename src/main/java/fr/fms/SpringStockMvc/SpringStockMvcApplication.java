package fr.fms.SpringStockMvc;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.entities.Article;

@SpringBootApplication
public class SpringStockMvcApplication implements CommandLineRunner {

    ArticleRepository articleRepository;

    public SpringStockMvcApplication(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringStockMvcApplication.class, args);
    }

    @Override
    public void run(String... args) {
        articleRepository.save(new Article(null, "Samsung S50", "Samsung", "High-end smartphone", 300, null));
        articleRepository.save(new Article(null, "iPhone 51", "Apple", "Latest iPhone model", 400, null));
        articleRepository.save(new Article(null, "Huawei P33", "Huawei", "Affordable Android device", 200, null));
        articleRepository.save(new Article(null, "Xiaomi MachinTruc63", "Xiaomi", "Budget-friendly option", 500, null));

        articleRepository.findAll().forEach(System.out::println);
    }
}
