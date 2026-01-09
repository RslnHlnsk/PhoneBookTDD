import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PhoneBookTest {

    @Test
    public void testAdd() {
        PhoneBook phoneBook = new PhoneBook();
        assertEquals(1, phoneBook.add("Stepan", "123456789"));
    }

    @Test
    public void testFindByNumber() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Ivan", "12345");
        String name = phoneBook.findByNumber("12345");
        assertEquals("Ivan", name);
    }

    @Test
    public void testFindByName() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Ivanko", "1234567");
        String number = phoneBook.findByName("Ivanko");
        assertEquals("1234567", number);
    }

    @Test
    public void testPrintAllNames() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Ivan", "12345");
        phoneBook.add("Alex", "54321");
        phoneBook.add("Oleg", "67890");
        String names = phoneBook.printAllNames();
        assertEquals("Alex, Ivan, Oleg", names);
    }
}