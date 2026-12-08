package fr.fms.SpringStockMvc.web;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.ui.Model;
import fr.fms.SpringStockMvc.business.ArticleService;
import fr.fms.SpringStockMvc.entities.Article;

@Controller
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/index")
    public String index(Model model) {

        List<Article> articles = articleService.getAllArticles();

        model.addAttribute("listArticle", articles);

        return "articles";
    }
}
