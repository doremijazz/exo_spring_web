package fr.fms.SpringStockMvc.business;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;
import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public boolean deleteIfExists(Long id) {
        if (articleRepository.existsById(id)) {
            articleRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Article update(Long id, String name, String brand, double price) {

        Article article = articleRepository.findById(id).orElseThrow();

        article.setDescription(name);
        article.setPrice(price);

        return articleRepository.save(article);
    }

    public Article updatePrice(Long id, double price) {
        Article article = articleRepository.findById(id).orElseThrow();
        article.setPrice(price);
        return articleRepository.save(article);
    }

    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    public Page<Article> getArticlesByPage(int page, int size) {
        return articleRepository.findAll(
            PageRequest.of(page, size, Sort.by("id"))
        );
    }

    public Page<Article> searchArticlesByCategory(String keyword, Long categoryId, int page, int size) {
        return articleRepository.findByNameContainsAndCategory_Id(
            keyword, categoryId, PageRequest.of(page, size));
    }
    public Page<Article> searchArticles(String keyword, int page, int size) {
        return articleRepository.findByNameContains(
            keyword, PageRequest.of(page, size));
    }

    public void saveArticle(Article article) {
        articleRepository.save(article);
    }

    public Article getArticleById(Long id) {
        return articleRepository.findById(id).orElseThrow();
    }

    private final List<Article> basketArticles = new ArrayList<>();

    public void addArticleToBasket(Article article) {
        basketArticles.add(article);
    }

    public List<Article> getBasketArticles() {
        return basketArticles;
    }

    public void removeArticleFromBasket(Long id) {
        basketArticles.removeIf(article -> article.getId().equals(id));
    }

    public double getBasketTotal() {
        return basketArticles.stream()
            .mapToDouble(Article::getPrice)
            .sum();
    }
}
