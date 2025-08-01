package com.example.addressbook;

import com.example.addressbook.model.Contact;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {
    @Test
    void testContactCreation() {
        Contact c = new Contact("John", "123456", "john@example.com", "NY");
        assertEquals("John", c.getName());
        assertEquals("123456", c.getPhone());
        assertEquals("john@example.com", c.getEmail());
        assertEquals("NY", c.getAddress());
    }
}
