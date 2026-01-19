/**
 *  Java program to print parent and child objects using polymorphism.
  */


package com.mylanguages;

/**
 *  Language class.
 */
public class Language {

    // Fields of Language class.
    String name;
    int numSpeaker;
    String regionsSpoken;
    String wordOrder;

    // Constructor of Language class.
    public Language(String name, int numSpeaker) {
        this.name = name;
        this.numSpeaker = numSpeaker;
    }

    // Constructor of Language class.
    public Language(String name, int numSpeaker, String regionsSpoken, String wordOrder) {
        this.name = name;
        this.numSpeaker = numSpeaker;
        this.regionsSpoken = regionsSpoken;
        this.wordOrder = wordOrder;
    }

    // Accessor method.
    public void getInfo() {

        System.out.println(name + " is spoken by " + numSpeaker + " people mainly in " + regionsSpoken +
                ". The language follows the world order: " + wordOrder + ".");

    }

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating instances of classes and accessing to their fields.
        Language lan = new Language("English", 1500000000, "Great Britain",
                "subject-verb-object");
        lan.getInfo();

        German lan1 = new German("German", 130000000);
        lan1.getInfo();

        Language lan2 = new SinoTibetan("Chinese", 1300000000);
        lan2.getInfo();

        SinoTibetan lan3 = new SinoTibetan("Burmese", 34000000);
        lan3.getInfo();

    }
}