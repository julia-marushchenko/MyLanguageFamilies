package com.mylanguages;

/**
 *  SinoTibetan class.
 */
public class SinoTibetan extends Language{

    // Fields of SinoTibetan class.
    String name;
    int numSpeaker;
    String regionsSpoken;
    String wordOrder;

    // Constructor of SinoTibetan class.
    public SinoTibetan(String name, int numSpeaker) {
        super(name, numSpeaker);
        this.name = name;
        this.numSpeaker = numSpeaker;
        super.regionsSpoken = "Asia";
        this.regionsSpoken = "Asia";
        if(name.equals("Chinese")) {
            super.wordOrder = "subject-verb-object";
            this.wordOrder = "subject-verb-object";
        } else {
            super.wordOrder = "subject-object-verb";
            this.wordOrder = "subject-object-verb";
        }
    }
}
