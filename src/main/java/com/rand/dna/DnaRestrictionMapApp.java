package com.rand.dna;

import javafx.application.Application;
import javax.swing.*;
import java.util.Arrays;

public class DnaRestrictionMapApp {

    public static void main(String[] args) {
        Config cfg = ConfigUtils.parseArgs(args);

        if (cfg.sequence == null) {
            System.err.println("Error: DNA sequence is required (use --sequence).");
            System.exit(1);
        }

        if (cfg.render3d) {
            // Launch JavaFX 3D viewer
            Dna3DViewer.setSequence(cfg.sequence);
            Application.launch(Dna3DViewer.class, args);
        } else {
            // Default to Swing restriction map viewer
            SwingUtilities.invokeLater(() -> {
                RestrictionMap map = new RestrictionMap(cfg.sequence, cfg.enzymes);
                JFrame frame = new JFrame("DNA Restriction Map");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.add(new RestrictionMapPanel(map));
                frame.setSize(800, 600);
                frame.setVisible(true);
            });
        }
    }

    public static class Config {
        String sequence;
        java.util.List<RestrictionEnzyme> enzymes = Arrays.asList(BuiltinEnzymes.ECORI, BuiltinEnzymes.BAMHI);
        boolean render3d = false;
    }
}
