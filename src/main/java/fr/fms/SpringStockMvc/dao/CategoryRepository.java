package fr.fms.SpringStockMvc.dao;

import fr.fms.SpringStockMvc.entities.Category;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findAllByOrderByNameAsc();
    List<Category> findAllByOrderByNameDesc();
}
