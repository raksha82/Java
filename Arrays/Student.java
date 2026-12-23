class Main{
    private int id;
    private String name;
    private double marks;
    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}
public class Student {
    public static void main(String[] args) {
        Main s1 = new Main();
        s1.display();
    }
}

