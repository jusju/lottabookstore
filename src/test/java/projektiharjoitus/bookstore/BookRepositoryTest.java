package projektiharjoitus.bookstore;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import projektiharjoitus.bookstore.model.Book;
import projektiharjoitus.bookstore.model.BookRepository;
import projektiharjoitus.bookstore.model.CategoryRepository;
import projektiharjoitus.bookstore.model.Category;


@SpringBootTest(classes = BookstoreApplication.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)

//if you are using real db
public class BookRepositoryTest {

    //in test cases field injection can be used
    @Autowired
    private BookRepository brepository;

    @Autowired
    private CategoryRepository crepository;
    
    @Test
    public void findByTitleShouldReturnAuthor() {
        List<Book> books = brepository.findByTitle("Muumien joulu");
        
        assertThat(books).hasSize(1);
        assertThat(books.get(0).getAuthor()).isEqualTo("Tove Jansson");
    }
    
    @Test
    public void createNewBook() {
    	Category category = new Category("tietokirja");
        crepository.save(category);
        
    	Book book = new Book("Tekoälyn perusteet", "Matti Virtanen", 2022, 9789510456789L, 30.00, category);
    	brepository.save(book);
    	assertThat(book.getId()).isNotNull();
    }    
    @Test
    public void deleteNewBook() {
		List<Book> books = brepository.findByTitle("Muumilaakson kesä");
        Book book = books.get(0);
		brepository.delete(book);
		List<Book> deletedBooks = brepository.findByTitle("Muumilaakson kesä");
		assertThat(deletedBooks).isEmpty();
     }

}
