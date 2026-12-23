import java.util.Scanner;
public class LibraryController
{
    static Scanner sc = new Scanner (System.in);

    public static void main (String[] args)
    {
       LibraryService l=new LibraryService();
       l.Books();
       

       System.out.println("Welcome to our Library");
       System.out.println();

       System.out.println("Enter 1 to List the Available Books");
       System.out.println("Enter 2 to Add a new Book");
       System.out.println("Enter 3 to search the book by id");
       System.out.println("Enter 4 to search the book by bookname");

       int option=sc.nextInt();
       sc.nextLine();
       switch(option)
       {
         case 1:
             System.out.println("Available Books");
             l.listBook();
             break;

         case 2:
             System.out.println("Enter details of new book");
             int id;
             String name;
             String author_name;
             String category;
             int copies;
             System.out.println("Enter Book id");
             id=sc.nextInt();
             sc.nextLine();
             System.out.println("Enter Book name");
             name=sc.nextLine();
             System.out.println("Enter Author name");
             author_name=sc.nextLine();
             System.out.println("Enter Book Category");
             category=sc.nextLine();
             System.out.println("Enter Copies");
             copies=sc.nextInt();
             LibraryManagement obj= new LibraryManagement(id , name ,author_name , category , copies);
             l.addBook(obj);
             break;


         case 3:
              System.out.println("Enter the id to search");
              int search_id=sc.nextInt();
        
              l.searchById(search_id);
              break;


         case 4:
              System.out.println("Enter the name to search");
              String search_name=sc.nextLine();
              l.searchByName(search_name);
              break;


         default:
              System.out.println("Enter the correct number");
              break;     
       }

     }


}