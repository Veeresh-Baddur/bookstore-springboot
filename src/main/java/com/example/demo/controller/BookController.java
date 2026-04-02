package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Book;
import com.example.demo.service.BookService;

@Controller
public class BookController {

    @Autowired
    private BookService service;

//    @GetMapping("/")
//    public String viewHomePage(Model model) {
//        model.addAttribute("books", service.getAllBooks());
//        
//        model.addAttribute("totalBooks", service.countBooks());
//        return "index";
//    }
//    
    @GetMapping("/")
    public String viewHomePage(Model model,
                              @RequestParam(defaultValue = "0") int page) {

        Page<Book> bookPage = service.getPaginatedBooks(page);

        model.addAttribute("books", bookPage.getContent());
        model.addAttribute("currentPage", page);        // ✅ required
        model.addAttribute("totalPages", bookPage.getTotalPages()); // ✅ required
        model.addAttribute("totalBooks", service.countBooks());

        return "index";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("book", new Book());
        return "form";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute Book book) {
        service.saveBook(book);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editBook(@PathVariable int id, Model model) {
        model.addAttribute("book", service.getBookById(id));
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        service.deleteBook(id);
        return "redirect:/";
    }
    
    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, Model model) {
        model.addAttribute("books", service.searchBooks(keyword));
        return "index";
    }
    
    @GetMapping("/sort")
    public String sortBooks(@RequestParam String field, Model model) {
        model.addAttribute("books", service.sortBooks(field));
        return "index";
    }
    
    @GetMapping("/filter")
    public String filterBooks(@RequestParam(required=false) String min,
                              @RequestParam(required=false)String max,
                              Model model) {
    	Double minPrice = (min != null && !min.isEmpty()) ? Double.parseDouble(min) : null;
        Double maxPrice = (max != null && !max.isEmpty()) ? Double.parseDouble(max) : null;

        // your logic
        if (minPrice != null && maxPrice == null) {
            maxPrice = minPrice;
        }

        model.addAttribute("books", service.filterByPrice(minPrice, maxPrice));
        return "index";
    }
    
    
}