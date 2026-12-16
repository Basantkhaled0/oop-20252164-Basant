class LibraryItem {
    private int itemId;
    private String title;
    private int publicationYear;

    
    public LibraryItem(int itemId, String title,
                       int publicationYear) {
        this.itemId = itemId;
        this.title = title;
        this.publicationYear = publicationYear;
    }
    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public double calculateLateFee(int days) {
        return days * 5;
    }

    // Method Overloading: Apply percentage discount
    public double calculateLateFee(int days, double discount) {
        double total = calculateLateFee(days);
        return total - (total * discount / 100);
    }

    // Display information
    public void displayInfo() {
        System.out.println("Item ID: " + itemId);
        System.out.println("Title: " + title);
        System.out.println("Publication Year: " + publicationYear);
    }

    @Override
    public String toString() {
        return "Item ID: " + itemId +
                ", Title: " + title +
                ", Publication Year: " + publicationYear;
    }
}


class PrintedBook extends LibraryItem {
    private String author;
    private int numberOfPages;

    // Constructor using super()
    public PrintedBook(int itemId, String title,
                       int publicationYear, String author,
                       int numberOfPages) {

        super(itemId, title, publicationYear);
        this.author = author;
        this.numberOfPages = numberOfPages;
    }

    @Override
    public double calculateLateFee(int days) {
        return days * 7;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Author: " + author);
        System.out.println("Number of Pages: " + numberOfPages);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Author: " + author +
                ", Number of Pages: " + numberOfPages;
    }
}

// Child Class: DigitalResource
class DigitalResource extends LibraryItem {
    private String fileFormat;
    private double fileSize;


    public DigitalResource(int itemId, String title,
                           int publicationYear, String fileFormat,
                           double fileSize) {

        super(itemId, title, publicationYear);
        this.fileFormat = fileFormat;
        this.fileSize = fileSize;
    }

    @Override
    public double calculateLateFee(int days) {
        return days * 3;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("File Format: " + fileFormat);
        System.out.println("File Size: " + fileSize + " MB");
    }

    @Override
    public String toString() {
        return super.toString() +
                ", File Format: " + fileFormat +
                ", File Size: " + fileSize + " MB";
    }
}

public class Main {
    public static void main(String[] args) {

        PrintedBook book = new PrintedBook(
                101, "Java Programming", 2024,
                "John Smith", 350);

        DigitalResource resource = new DigitalResource(
                201, "Java Tutorial", 2025,
                "PDF", 25.5);

        // 2. Display information
        System.out.println("--- Printed Book ---");
        book.displayInfo();

        System.out.println("\n--- Digital Resource ---");
        resource.displayInfo();
        System.out.println("\n--- Late Fees ---");

        System.out.println("Book Late Fee: " +
                book.calculateLateFee(5));

        System.out.println("Digital Resource Late Fee: " +
                resource.calculateLateFee(5));
        System.out.println("\n--- Discounted Late Fees ---");

        System.out.println("Book Fee after Discount: " +
                book.calculateLateFee(5, 10));

        System.out.println("Resource Fee after Discount: " +
                resource.calculateLateFee(5, 10));
        System.out.println("\n--- Object Information ---");

        System.out.println(book);
        System.out.println(resource);
        System.out.println("\nRuntime Polymorphism");

        LibraryItem item = new PrintedBook(
                301, "OOP Concepts", 2023,
                "Mark Lee", 400);

        System.out.println("Late Fee: " +
                item.calculateLateFee(5));
    }
}