package main.java.com.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class PhoneBook {

    // TreeMap автоматически хранит ключи (имена) в алфавитном порядке
    private final Map<String, String> contacts = new TreeMap<>();
    // Обратная карта для быстрого поиска имени по номеру без полного перебора
    private final Map<String, String> numberToName = new HashMap<>();

    /**
     * Добавляет контакт в книгу.
     * @param name Имя контакта
     * @param number Номер телефона
     * @return Общее количество контактов после добавления
     */
    public int add(String name, String number) {
        // Условие: не добавляем повторяющиеся имена
        if (!contacts.containsKey(name)) {
            contacts.put(name, number);
            numberToName.put(number, name);
        }
        return contacts.size();
    }

    /**
     * Ищет имя по номеру телефона.
     * @param number Номер телефона
     * @return Имя владельца или null, если номер не найден
     */
    public String findByNumber(String number) {
        return numberToName.get(number);
    }

    /**
     * Ищет номер телефона по имени.
     * @param name Имя контакта
     * @return Номер телефона или null, если имя не найдено
     */
    public String findByName(String name) {
        return contacts.get(name);
    }

    /**
     * Возвращает список всех имен в алфавитном порядке.
     * @return Список имен
     */
    public List<String> printAllNames() {
        // TreeMap.keySet() уже возвращает имена в отсортированном виде
        return new ArrayList<>(contacts.keySet());
    }
}