package com.shovelwere.hangman.model;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Wordlist {
    private Wordlist(){}
    private static final List<String> words = Arrays.asList(
            "reptile",
            "parenting",
            "writing",
            "doom",
            "circling",
            "gargoyle",
            "meter",
            "adequate",
            "velvet",
            "amnesty",
            "acidic",
            "wildlife",
            "spit",
            "affidavit",
            "compelling",
            "proposition",
            "petroleum",
            "jiffy",
            "answer",
            "pension",
            "comment",
            "capitalism",
            "schedule",
            "badge",
            "beginning",
            "tomorrow",
            "stench",
            "couple",
            "wholesaler",
            "lack",
            "cobbler",
            "heavy",
            "asparagus",
            "acknowledgment",
            "flavor",
            "willow",
            "seep",
            "identify",
            "overnighter",
            "eyeglasses",
            "internet",
            "beak",
            "budget",
            "assist",
            "apparel",
            "pollution",
            "lace",
            "airforce"
    );

    public static String getRandomWord(){
        return words.get(ThreadLocalRandom.current().nextInt(words.size()));
    }
}
