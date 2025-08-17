package com.rand.dna;

import java.util.ArrayList;
import java.util.List;

public class ConfigUtils {
    public static DnaRestrictionMapApp.Config parseArgs(String[] args) {
        DnaRestrictionMapApp.Config cfg = new DnaRestrictionMapApp.Config();
        List<RestrictionEnzyme> enzymes = new ArrayList<>();
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--sequence":
                    cfg.sequence = args[++i];
                    break;
                case "--enzymes":
                    String[] enz = args[++i].split(",");
                    for (String e : enz) {
                        if (e.equalsIgnoreCase("EcoRI")) enzymes.add(BuiltinEnzymes.ECORI);
                        else if (e.equalsIgnoreCase("BamHI")) enzymes.add(BuiltinEnzymes.BAMHI);
                    }
                    cfg.enzymes = enzymes;
                    break;
                case "--3d":
                    cfg.render3d = true;
                    break;
            }
        }
        return cfg;
    }
}
