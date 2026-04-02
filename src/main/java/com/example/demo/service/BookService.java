package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;
import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public Book saveBook(Book book) {
        return repo.save(book);
    }

    public Book getBookById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteBook(int id) {
        repo.deleteById(id);
    }
    
    public List<Book> searchBooks(String keyword) {
        return repo.findByTitleContainingIgnoreCase(keyword);
    }
    
    public Page<Book> getPaginatedBooks(int page) {
        return repo.findAll(PageRequest.of(page, 5));
    }
    public List<Book> sortBooks(String field) {
        return repo.findAll(Sort.by(field));
    }
    
    public List<Book> filterByPrice(double min, double max) {
        return repo.findByPriceBetween(min, max);
    }
    
    public long countBooks() {
        return repo.count();
    }
    
    
}