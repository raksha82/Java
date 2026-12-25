class Parent {
    Parent(String name) {
        System.out.println("Name: " + name);}}
class Child extends Parent {
    Child() {
    super("Raksha");
   System.out.println("Child Constructor");}}
public class Constructor {
    public static void main(String[] args) {
        Child obj = new Child();
        }
}

