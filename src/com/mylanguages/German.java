package com.mylanguages;

/**
 *  German class.
 */
public class German extends Language {

    // Fields of German class.
    String name;
    int numSpeaker;
    String regionsSpoken;
    String wordOrder;

    // Constructor of German class.
    public German(String name, int numSpeaker) {
        super(name, numSpeaker, "EU", "verb-subject-object");
        this.name = name;
        this.numSpeaker = numSpeaker;
        this.regionsSpoken = "EU";
        this.wordOrder = "verb-subject-object";
    }

    // Accessor method.
    @Override
    public void getInfo() {
        System.out.println(name + " is spoken by " + numSpeaker + " people mainly in " + regionsSpoken + ". " +
                "The language follows the world order: " + wordOrder + "EU language.");
    }
}
