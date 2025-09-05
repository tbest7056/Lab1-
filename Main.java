import java.util.Scanner; 
public class Main{
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);
  System.out.println("Welcome to code!: ");
System.out.println("Enter your name: ");
    String name=scanner.nextLine();
    System.out.println("Please enter your age: ");
    int age=scanner.nextInt();
    System.out.println("Please enter your hobby: ");
    String hobby=scanner.next();
    System.out.println("Please enter your dream career: ");
    String dreamCareer=scanner.next();
    System.out.println("Thank you. You are : "+name+" and you are "+age+" years old. You like "+hobby+" and you want to be a "+dreamCareer);
scanner.close();
  }
}