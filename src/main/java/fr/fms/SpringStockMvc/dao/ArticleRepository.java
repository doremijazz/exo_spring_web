package fr.fms.SpringStockMvc.dao;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findByNameContainingAndBrand(String name, String brand);
    void deleteById(Long id);
    List<Article> findByCategoryId(Long categoryId);
    Page<Article> findByNameContains(String keyword, Pageable pageable);
    Page<Article> findByNameContainsAndCategory_Id(
        String keyword,
        Long categoryId,
        Pageable pageable
    );
}
