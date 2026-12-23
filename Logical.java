class Logical
{

public static void main (String[] args)
{

int a=10;
int b=30;

System.out.println("AND:"+((a > b) && (a != 20)));
System.out.println("OR:"+((a == 20) || (b>a)));
System.out.println("NOT:"+(a != b));
}

}