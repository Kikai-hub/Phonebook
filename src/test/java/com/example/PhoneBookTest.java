package test.java.com.example;

import main.java.com.example.PhoneBook;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PhoneBookTest {

    @Test
    void shouldAddContactAndIncreaseCount() {
        // Подготовка (Arrange)
        PhoneBook pb = new PhoneBook();

        // Действие (Act) и Проверка (Assert)
        assertEquals(1, pb.add("Иван", "1234567"));
        assertEquals(2, pb.add("Петр", "7654321"));
        // Попытка добавить дубликат
        assertEquals(2, pb.add("Иван", "9999999"));
    }

    @Test
    void shouldFindNameByNumber() {
        // Подготовка
        PhoneBook pb = new PhoneBook();
        pb.add("Иван", "123");
        pb.add("Петр", "456");

        // Действие и Проверка
        assertEquals("Иван", pb.findByNumber("123"));
        assertEquals("Петр", pb.findByNumber("456"));
        assertNull(pb.findByNumber("999"));
    }

    @Test
    void shouldFindNumberByName() {
        // Подготовка
        PhoneBook pb = new PhoneBook();
        pb.add("Иван", "123");
        pb.add("Петр", "456");

        // Действие и Проверка
        assertEquals("123", pb.findByName("Иван"));
        assertEquals("456", pb.findByName("Петр"));
        assertNull(pb.findByName("Сергей"));
    }

    @Test
    void shouldReturnAllNamesSorted() {
        // Подготовка
        PhoneBook pb = new PhoneBook();
        pb.add("Сергей", "789");
        pb.add("Иван", "123");
        pb.add("Петр", "456");

        // Действие
        List<String> sortedNames = pb.printAllNames();

        // Проверка (буквы автоматически будут по алфавиту: Иван, Петр, Сергей)
        assertEquals(Arrays.asList("Иван", "Петр", "Сергей"), sortedNames);
    }
}