import java.util.ArrayList;

public class Book {
    private String title;
    private BookGenre genre;
    private Author author;
    private ArrayList<Publication> publications = new ArrayList<>();

    public Book(String title, BookGenre genre, Author author) {
        this.title = title;
        this.genre = genre;
        this.author = author;
    }

    public void addPublication(Publication publication) {
        publications.add(publication);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Book: ").append(title)
                .append(", Genre: ").append(genre)
                .append(", Author: ").append(author)
                .append("\nPublications:\n");
        for (Publication p : publications) {
            sb.append("  - ").append(p).append("\n");
        }
        return sb.toString();
    }

    // Скорочена інформація
    public void printShortInfo() {
        System.out.println("Book: " + title +
                ", Author: " + author.getName() +
                ", Publications count: " + publications.size());
    }
}
