package fr.fms.SpringStockMvc.business;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.dao.CategoryRepository;
import fr.fms.SpringStockMvc.entities.Category;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

   
}
