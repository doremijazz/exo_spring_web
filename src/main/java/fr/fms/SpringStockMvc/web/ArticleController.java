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
import fr.fms.SpringStockMvc.entities.Article;
import jakarta.validation.Valid;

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
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "keyword", defaultValue = "") String keyword) {

        Page<Article> articles = articleService.searchArticles(keyword, page, 5);

        model.addAttribute("listArticle", articles);
        model.addAttribute("keyword", keyword);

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
}
