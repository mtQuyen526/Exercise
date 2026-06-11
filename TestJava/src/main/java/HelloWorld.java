import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");

        String name;
        int age;
        String address;
        Scanner sc = new Scanner(System.in);
        //Input
        System.out.print("Enter your name:");
        name = sc.nextLine();

        System.out.print("Enter your age:");
        age = new Scanner(System.in).nextInt();

        System.out.print("Enter your address: ");
        address = sc.nextLine();

        //Output

        System.out.println("name: "+name);
        System.out.println("age: "+age);
        System.out.println("address: "+address);
    }
}
