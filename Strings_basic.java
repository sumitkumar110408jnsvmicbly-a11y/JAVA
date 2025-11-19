package Strings;
import java.util.*;
public class Strings_basic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = "sumit kumar";
        String str2 = "k";
        System.out.println(str.length()); // gives the length of a string;
        char ch = str.charAt(5);  // gives the character at the given index;
        System.out.println(ch);
        int index = str.indexOf('k');
        System.out.println(index); // gives the index of a character of 1st occurance;
        System.out.println(str.compareTo(str2)); // compaeres two string if str1 is equal to str2 gives zero if str1>str2 gives +ve number else -ve number
        System.out.println(str.contains("u")); // gives true if that substring is present in main string
        System.out.println(str.startsWith("um")); // check if the main string with a given substring or not
        System.out.println(str.endsWith("ar")); // check if the main string ends with the given substring or not
        System.out.println(str.toLowerCase()); // convert string to lowercase
        System.out.println(str.toUpperCase()); // convert string to uppercase
        System.out.println(str.concat(str2)); // concatinate string1 to string2
    }
}
