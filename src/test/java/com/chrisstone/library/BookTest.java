package com.chrisstone.library;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BookTest {
    @Test
    void canCreateBook() {
        new Book();
    }

    @Test
    void bookStoresTitle() {
        Book book = new Book("Dune");
        assertEquals("Dune", book.getTitle());
    }
}