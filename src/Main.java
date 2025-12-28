import com.task.Trie;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Trie trie = new Trie();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Trie demo (использование JAR библиотеки)");

        while (true) {
            System.out.println("""
                    
                    1 - Добавить слово
                    2 - Найти слово
                    3 - Найти слова по префиксу
                    4 - Удалить слово
                    0 - Выход
                    """);

            System.out.print("> ");
            String command = scanner.nextLine();

            switch (command) {
                case "1" -> {
                    System.out.print("Введите слово: ");
                    String word = scanner.nextLine();
                    trie.insert(word);
                    System.out.println("OK: слово добавлено");
                }

                case "2" -> {
                    System.out.print("Введите слово: ");
                    String word = scanner.nextLine();
                    System.out.println(
                            trie.search(word)
                                    ? "OK: слово найдено"
                                    : "FAIL: слово не найдено"
                    );
                }

                case "3" -> {
                    System.out.print("Введите префикс: ");
                    String prefix = scanner.nextLine();

                    List<String> words = trie.getWordsWithPrefix(prefix);
                    if (words.isEmpty()) {
                        System.out.println("Нет совпадений");
                    } else {
                        words.forEach(System.out::println);
                    }
                }

                case "4" -> {
                    System.out.print("Введите слово: ");
                    String word = scanner.nextLine();
                    System.out.println(
                            trie.delete(word)
                                    ? "OK: слово удалено"
                                    : "FAIL: слово не найдено"
                    );
                }

                case "0" -> {
                    System.out.println("Выход");
                    return;
                }

                default -> System.out.println("Неизвестная команда");
            }
        }
    }
}
