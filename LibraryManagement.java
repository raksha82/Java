public class LibraryManagement
{
   private int id;
   private String name;
   private String author_name;
   private String category;
   private int copies;
   private boolean availability;

public LibraryManagement(int id , String name , String author_name , String category , int copies )
{
  this.id=id;
  this.name=name;
  this.author_name=author_name;
  this.category=category;
  this.copies=copies;
}

public void setId(int id)
{
  this.id=id;
}

public int getId()
{
  return this.id;
}

public void setName(String name)
{
this.name=name;
}

public String getName()
{
 return this.name;
}

public void setAuthor(String author_name)
{
 this.author_name=author_name;
}

public String getAuthor()
{
  return this.author_name;
}

public void setCopies(int copies)
{
 this.copies=copies;
}

public int getCopies()
{
 return this.copies;
}

public boolean getAvailability()
{ 
   if (copies>0)

   {
       return true;
    }

  return false;
}

public String toString()
{
  return 
  "Book id:"+id+
  "\nBook Name:"+name+
  "\nAuthor Name:"+author_name+
  "\nNo of Copies:"+copies+
   "\nAvailability:"+getAvailability();
}

}