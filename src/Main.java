import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        // 1. Звичайний Author
        Author author1 = new Author("George", "Orwell", LocalDate.of(1903, 6, 25));
        Book book1 = new Book("1984", BookGenre.FICTION, author1);
        book1.addPublication(new Publication("First Edition", BookGenre.FICTION, LocalDate.of(1949, 6, 8)));

        // 2. InternationalAuthor
        InternationalAuthor author2 = new InternationalAuthor(
                "Haruki", "Murakami", LocalDate.of(1949, 1, 12),
                "Japanese", "Japanese"
        );
        Book book2 = new Book("Kafka on the Shore", BookGenre.FICTION, author2);
        book2.addPublication(new Publication("Original Edition", BookGenre.FICTION, LocalDate.of(2002, 9, 12)));

        // 3. SelfPublishedAuthor
        SelfPublishedAuthor author3 = new SelfPublishedAuthor(
                "Amanda", "Hocking", LocalDate.of(1984, 7, 12),
                "Amazon Kindle", "https://amandahocking.com"
        );
        Book book3 = new Book("Trylle Trilogy", BookGenre.FICTION, author3);
        book3.addPublication(new Publication("Self-Published Edition", BookGenre.FICTION, LocalDate.of(2010, 5, 1)));

        // Вивід повної інформації
        System.out.println("=== Full Info ===");
        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);

        // Вивід скороченої інформації
        System.out.println("\n=== Short Info ===");
        book1.printShortInfo();
        book2.printShortInfo();
        book3.printShortInfo();
    }
}
