package com.example.demo.Service;

import com.example.demo.Model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private Long nextId = 1L;

    // Lấy tất cả sách
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    // Thêm sách mới
    public void addBook(Book book) {
        book.setId(nextId++);
        books.add(book);
    }

    // Tìm sách theo ID
    public Optional<Book> getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    // Cập nhật thông tin sách
    public void updateBook(Book updatedBook) {
        books.stream()
                .filter(book -> book.getId().equals(updatedBook.getId()))
                .findFirst()
                .ifPresent(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setAuthor(updatedBook.getAuthor());
                });
    }

    // Xóa sách theo ID
    public void deleteBook(Long id) {
        books.removeIf(book -> book.getId().equals(id));
    }
}