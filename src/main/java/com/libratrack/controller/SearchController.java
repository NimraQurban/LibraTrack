package com.libratrack.controller;

import java.util.List;

import com.libratrack.model.Book;
import com.libratrack.service.SearchService;

public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    public List<Book> searchByTitle(String title) {
        return searchService.searchByTitle(title);
    }

    public List<Book> searchByAuthor(String author) {
        return searchService.searchByAuthor(author);
    }

    public List<Book> searchByCategory(String category) {
        return searchService.searchByCategory(category);
    }
}