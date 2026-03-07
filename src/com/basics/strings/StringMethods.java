package com.basics.strings;

public class StringMethods {
    public static void main(String[] args) {
        String str= "Tripillar Solutions";
        System.out.println("Length: " + str.length());
        System.out.println("Char at index 2: " + str.charAt(2));
        System.out.println("Char at last index : " + str.charAt(str.length() - 1));
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Uppercase: " + str.toLowerCase());
        System.out.println("Substring(0:9): " + str.substring(0,3));
        System.out.println("Equals (Case Doesn't Matter): " + str.equalsIgnoreCase("tripillar solutions"));
        String jumbled = "Siri1Is1From1EEE1Sec1B";
        //Siri,is,from,EEE,sec,B
        String[] words = jumbled.split("1");
        System.out.println(words[0]);
        String name = "     Leo     ";
        System.out.println(name.trim()); // Remove spaces from starting and ending
        char[] letters = {'T','e','j','a','g','o','w','d','a'};
        //Tejagowda
        // String words =  letters.toString(); // Not correct ->works for only wrapper classes
        String word = new String(letters);
        System.out.println(word);
    }
}
