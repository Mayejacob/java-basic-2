class Book {
    int id;
    String title;
    String author;
    double price;
    boolean isBestSeller;

    //constructor
    Book (){

    }
    Book(int id, String title, String author, double price,  boolean isBestSeller) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
        this.isBestSeller = isBestSeller;
    }
}
public class BookLibrary {
    static void main() {
        Book dune = new Book(1, "dune", "jayboss", 45.5, false);
        System.out.println((dune));
        System.out.println(dune.id);
        System.out.println(dune.title);
        System.out.println(dune.author);
        System.out.println(dune.price);
        System.out.println(dune.isBestSeller);

        Book alchemist = new Book(2, "alchemist", "jayboss", 4.5, false);
        System.out.println((alchemist));
        System.out.println(alchemist.id);
        System.out.println(alchemist.title);
        System.out.println(alchemist.author);
        System.out.println(alchemist.price);
    }
}
