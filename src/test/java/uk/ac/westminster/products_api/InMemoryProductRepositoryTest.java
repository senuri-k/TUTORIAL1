package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.InMemoryProductRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {
    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp(){
        repository = new InMemoryProductRepository();
    }
    @Test
    void shouldAssignWhenSavingNewProduct(){
        Product notes = new DigitalProduct(null,"CourseNotes",4.99,"/d1/1",1.1);
        Product saved = repository.save(notes);

        assertNotNull(saved.getId());
        assertSame(notes,repository.findById(saved.getId()).get());
    }
    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {

        Optional<Product> result = repository.findById(999L);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldDeleteProduct() {

        // Arrange
        Product notes = new DigitalProduct(
                null, "Course Notes", 4.99, "/dl/2", 1.1
        );

        Product saved = repository.save(notes);

        repository.delete(saved.getId());

        assertTrue(repository.findById(saved.getId()).isEmpty());
    }

}