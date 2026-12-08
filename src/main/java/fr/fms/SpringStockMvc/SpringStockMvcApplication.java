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
        articleRepository.save(new Article(null, "Samsung S50", 300));
        articleRepository.save(new Article(null, "iPhone 51", 400));
        articleRepository.save(new Article(null, "Huawei P33", 200));
        articleRepository.save(new Article(null, "Xiaomi MachinTruc63", 500));

        articleRepository.findAll().forEach(System.out::println);
    }
}
