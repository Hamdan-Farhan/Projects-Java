
public class Book
{

    String name;
    double price;

    // Class Object
    Author author;

    Book(String name, double price, Author author)
    {
        this.name = name;
        this.price = price;
        this.author = author;
    }

    void printBookDetails()
    {
        System.out.println(name + "\n" + price + " $\n"  + author.name +" / " + author.email + " / "+ author.gender);

    }

}
