import java.util.Objects;

public class Book {
    private String Name;
    private int ISBN;

    public Book(String name, int ISBN) {
        Name = name;
        this.ISBN = ISBN;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getISBN() {
        return ISBN;
    }

    public void setISBN(int ISBN) {
        this.ISBN = ISBN;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return getISBN() == book.getISBN();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getISBN());
    }

    @Override
    public String toString() {
        return "Book{" +
                "Name='" + Name + '\'' +
                ", ISBN=" + ISBN +
                '}';
    }
}
