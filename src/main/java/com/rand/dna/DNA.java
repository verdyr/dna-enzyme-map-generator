package com.rand.dna;

public class DNA {
    public static String complement(String seq) {
        StringBuilder sb = new StringBuilder();
        for (char b : seq.toCharArray()) {
            switch (b) {
                case 'A': sb.append('T'); break;
                case 'T': sb.append('A'); break;
                case 'G': sb.append('C'); break;
                case 'C': sb.append('G'); break;
                default: sb.append('N');
            }
        }
        return sb.toString();
    }
}
