import java.util.ArrayList;


class StudentService
{






  ArrayList<Student> alist=new ArrayList<Student>();

  LibraryService l;

  StudentService(LibraryService l)
  {
    this.l = l;
  }



 public void returnBook(int student_id)
 {
  
   for(Student s:alist)
   {
      if(s.getId() == student_id)
        {
             book.setCopies(book.getCopies()+1);
             System.out.println("Book Returned from Student no:"+student_id);
             System.out.println(s);
             alist.remove(s);


        }
   }
    
 }

 public void addStudent(Student obj)
 {
   boolean isadded=false;
   
   ArrayList<LibraryManagement> a=l.getBooks();
   for(LibraryManagement book : a)
   {
   if(book.getId() == obj.getBookId() && book.getCopies()>0)
   {
   boolean isborrow=false;
   for(Student student : alist)
   {
     if(student.getId() == obj.getId() && student.getBookId()== obj.getBookId())
     {
         
         isborrow=true;
         break;
    }
   }

   if(!isborrow)
   {

     isadded=true;
     alist.add(obj);
     book.setCopies(book.getCopies()-1);
     System.out.println("Book Added");
     System.out.println(obj);
   }
}
}

   if(!isadded)
    {
        System.out.println("Book not added , check the id and name");
    }
 
 }
}