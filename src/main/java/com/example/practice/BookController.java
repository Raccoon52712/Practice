package com.example.practice;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/books")
public class BookController {
	private final BookRepository bookRepository;
	
	public BookController(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}
	// 一覧表示
	@GetMapping
	public String list(Model model) {
		model.addAttribute("books",bookRepository.findAll());
		return "book-list";
	}
	//登録画面
	@GetMapping("/new")
	public String createForm(Model model) {
		model.addAttribute("book",new Book());
		return "book-form";
	}
	
	//登録処理
	@PostMapping
	public String save(@ModelAttribute Book book) {
		bookRepository.save(book);
		return "redirect:/books";
	}
	
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable("id") Long id) {
		bookRepository.deleteById(id);
		return"redirect:/books";
	}
}
