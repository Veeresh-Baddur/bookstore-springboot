package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {
	
	List<Book> findByTitleContainingIgnoreCase(String keyword);
	List<Book> findByPriceBetween(double min, double max);
}