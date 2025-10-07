import java.util.Scanner;
import java.util.*;

public class Task1 {
    public static void main(String[] args) {
        //task for prime numbers
        Scanner scannerPrime = new Scanner(System.in);
        System.out.print("Enter an integer n: ");
        int n = scannerPrime.nextInt();

        System.out.print("Prime numbers up to " + n + ": ");
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        int sum = sumOfPrimesUpTo(n);
        System.out.println("Sum of all prime numbers up to " + n + " is: " + sum);


        //task for converting string to title case
        Scanner scannerTitle = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scannerTitle.nextLine();
        String result = toTitleCase(input);
        System.out.println("Title case: " + result);

        //task for grouping anagrams
        Scanner scannerAnagrams = new Scanner(System.in);
        System.out.print("Enter words separated by commas: ");
        String line = scannerAnagrams.nextLine();
        String[] words = line.split(",");
        for (int i = 0; i < words.length; i++) {
            words[i] = words[i].trim();
        }
        List<List<String>> grouped = groupAnagrams(words);
        System.out.println("Grouped anagrams: " + grouped);
    }

    public static int sumOfPrimesUpTo(int n) {
        int sum = 0;
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                sum += i;
            }
        }
        return sum;
    }

    private static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static String toTitleCase(String input) {
        if (input == null || input.isEmpty()) return input;
        String[] words = input.split("\\s+");
        StringBuilder titleCase = new StringBuilder();
        for (String word : words) {
            if (word.length() > 0) {
                titleCase.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1).toLowerCase())
                        .append(" ");
            }
        }
        return titleCase.toString().trim();
    }

    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}