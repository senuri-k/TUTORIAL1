package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.model.DigitalProduct;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {
    private DigitalProduct ebook;

    @BeforeEach
    void setUp() {
        ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
    }
    @Test
    void shouldUpdatePriceWhenValid(){
        DigitalProduct ebook = new DigitalProduct(1L,"E-book",9.99,"/d1/1",4.2);
        ebook.setPrice(7.49);
        assertEquals(7.49,ebook.getPrice(),0.001);
    }


    @Test
    void shouldApplyTenPercentDiscount() {

        ebook.applyDiscount(0.10);

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptZeroDiscount() {

        ebook.applyDiscount(0.0);

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptTwentyPercentDiscount() {

        ebook.applyDiscount(0.20);

        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativeDiscount() {

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void shouldRejectDiscountAboveTwentyPercent() {

        assertThrows(IllegalArgumentException.class, () -> {
            ebook.applyDiscount(0.21);
        });
    }

    @Test
    void shouldNotChangePriceWhenDiscountIsRejected() {

        assertThrows(IllegalArgumentException.class, () -> {
            ebook.applyDiscount(0.21);
        });

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

}