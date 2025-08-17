package com.rand.dna;

public class RestrictionEnzyme {
    private final String name;
    private final String recognition;

    public RestrictionEnzyme(String name, String recognition) {
        this.name = name;
        this.recognition = recognition;
    }

    public String getName() {
        return name;
    }

    public String getRecognition() {
        return recognition;
    }
}
