package fr.fms.SpringStockMvc.web;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;

import fr.fms.SpringStockMvc.business.ArticleService;
import fr.fms.SpringStockMvc.business.CategoryService;
import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
public class ArticleController {

    private final ArticleService articleService;
    private final CategoryService categoryService;

    public ArticleController(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    @GetMapping("/index")
    public String index(
            Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(name = "categoryId", required = false) Long categoryId) {

        Page<Article> articles;

        if (categoryId == null) {
            articles = articleService.searchArticles(keyword, page, 5);
        } else {
            System.out.println("Category ID : " + categoryId);
            articles = articleService.searchArticlesByCategory(
                keyword, categoryId, page, 5);
        }

        model.addAttribute("listArticle", articles);
        model.addAttribute("listCategory", categoryService.getAllCategories());
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);

        return "articles";
    }
    @PostMapping("/delete")
    public String deleteArticle(
            @RequestParam("id") Long id,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "keyword", defaultValue = "") String keyword,
            RedirectAttributes redirectAttributes) {

        articleService.deleteIfExists(id);

        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);

        return "redirect:/index";
    }

    @GetMapping("/article")
    public String article(Model model) {

        model.addAttribute("article", new Article());

        return "article";
    }

    @PostMapping("/save")
    public String saveArticle(
            @ModelAttribute("article") @Valid Article article,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "article";
        }

        articleService.saveArticle(article);

        return "redirect:/index";
    }

    @GetMapping("/edit")
    public String editArticle(
            @RequestParam(name = "id") Long id,
            Model model) {

        Article article = articleService.getArticleById(id);

        model.addAttribute("article", article);
        model.addAttribute("listCategory",
                        categoryService.getAllCategories());

        return "article";
    }
    @PostMapping("/add")
    public String addArticle(@RequestParam(name = "id") Long id) {

        Article article = articleService.getArticleById(id);

        articleService.addArticleToBasket(article);

        return "redirect:/basket";
    }

    @GetMapping("/basket")
    public String basket(Model model) {

        List<Article> basketArticles = articleService.getBasketArticles();

        model.addAttribute("basketArticles", basketArticles);
        model.addAttribute("total", articleService.getBasketTotal());

        return "basket";
    }
}
