package fr.fms.SpringStockMvc.web;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import fr.fms.SpringStockMvc.business.ArticleService;
import fr.fms.SpringStockMvc.entities.Article;
import org.springframework.data.domain.Page;

@Controller
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/index")
    public String index(
            Model model,
            @RequestParam(name = "page", defaultValue = "0") int page) {

        Page<Article> articles = articleService.getArticlesByPage(page, 5);

        model.addAttribute("listArticle", articles);

        return "articles";
    }
}
