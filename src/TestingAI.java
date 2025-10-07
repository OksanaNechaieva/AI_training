import java.util.Scanner;




public class TestingAI {
// Method to read two integers from console and print their sum

    public void sumFromConsole() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter second number: ");
        int b = scanner.nextInt();
        int sum = a + b;
        System.out.println("The sum of " + a + " and " + b + " is: " + sum);
    }
}
 class PrintTXT {
     public void printWordsFromConsole() {
         Scanner scanner = new Scanner(System.in);
         System.out.print("Enter first word: ");
         String firstWord = scanner.next();
         System.out.print("Enter second word: ");
         String secondWord = scanner.next();
         System.out.println("your first word is " + firstWord + "; you second word is - " + secondWord);
     }

 }

