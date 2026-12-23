public class StudentController
{
  public static void main (String[] args)
  {

    LibraryService ls = new LibraryService();
    ls.Books();

   StudentService ss=new StudentService(ls);
   Student s= new Student(1, "Raksha" , 1);
   ss.addStudent(s);
   ss.returnBook(1);
   
   
  } 
}