class Student
{
   private int id;
   private String name;
   private int book_id;



public Student(int id , String name ,  int book_id )
{
  this.id=id;
  this.name=name;
  this.book_id=book_id;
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


public void setBookId(int book_id)
{
  this.book_id=book_id;
}

public int getBookId()
{
  return this.book_id;

}


public String toString()
{
   return "Student id:"+id+
  "\nStudent Name:"+name+
   "\nBook id:"+book_id;

}
 

}