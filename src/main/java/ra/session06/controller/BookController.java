package ra.session06.controller;

import ra.session06.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private List<Book> books = new ArrayList<>();
    public BookController() {
        books.add(new Book(1, "Mot bua no", "Nguyen Van A", 250000));
        books.add(new Book(2, "Lượm", "Tran Van B", 350000));
        books.add(new Book(3, "Về", "Le Van C", 400000));
        books.add(new Book(4, "Hoa xanh tren co vang", "Pham Van D", 200000));
    }

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", books);
        return "books";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable ("id") int id, Model model) {
        Book book = books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);

        model.addAttribute("book", book);
        return "detail";
    }
}