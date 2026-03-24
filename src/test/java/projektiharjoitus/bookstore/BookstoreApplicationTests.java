package projektiharjoitus.bookstore;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.Assertions.assertThat;

import projektiharjoitus.bookstore.web.BookController;
import projektiharjoitus.bookstore.web.BookRestController;

@SpringBootTest
class BookstoreApplicationTests {
	private final BookController bookController;
	private final BookRestController bookRestController;

	@Autowired
	public BookstoreApplicationTests(
		BookController bookController,
		BookRestController bookRestController){
			this.bookController = bookController;
        	this.bookRestController = bookRestController;
    }


    @Test
    public void contextLoads() {
        assertThat(bookController).isNotNull();
        assertThat(bookRestController).isNotNull();
    }

}
