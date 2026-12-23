import java.util.ArrayList;

public class LibraryService
{

ArrayList<LibraryManagement> list=new ArrayList<LibraryManagement>();



public void addBook(LibraryManagement obj)
{

   boolean isadded=false;

   for(LibraryManagement book : list)
   {
     if(book.getId() != obj.getId() && !book.getName().equalsIgnoreCase(obj.getName()))
     {
            
            isadded=true;
            System.out.println("Book Added");
            list.add(obj);
            
            break;
         
    }
   }

   if(!isadded)
    {
        System.out.println("Book not added , check the id and name");
    }
}

public ArrayList<LibraryManagement> getBooks()
{

   return list;
}


public void listBook()
{ 
   for(LibraryManagement book : list)
   {
      if(book.getCopies() >0)
         {
            System.out.println("----------------");
            System.out.println(book);
          }
   }
}


public void searchById(int id)
{
    
   boolean isFound = false;
   System.out.println();
   System.out.println("Details of Book id:"+id);
   for(LibraryManagement book : list)
   {
      if(book.getId() == id)
         {
            System.out.println("----------------");
            System.out.println(book);
            System.out.println("----------------");
            isFound=true;
            break;
          }
   }

   if(!isFound)
     {
         System.out.println();
         System.out.println("No book available with this id :"+id);
     }



}



public void searchByName(String name)
{
   boolean isFound=false; 
   System.out.println();
   System.out.println("Details of Book name :"+name);
   for(LibraryManagement book : list)
   {
      if(book.getName().equalsIgnoreCase(name))
         {  
            System.out.println();
            System.out.println(book);
            isFound=true;
            break;
          }

    }


   if(!isFound)
     {
         System.out.println();
         System.out.println("No book available with that name :"+name);
     }


}





 public void Books()
{

  LibraryManagement obj1= new LibraryManagement(1 , "Three Roses" , "Raksha" , "Love" , 3);

  LibraryManagement obj2= new LibraryManagement(2 , "Tenali Raman" , "Tenali" , "Comedy" , 5);

   list.add(obj1);
   list.add(obj2);
   

}


}