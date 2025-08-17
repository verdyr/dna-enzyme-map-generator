package com.rand.dna;

import java.util.ArrayList;
import java.util.List;

public class RestrictionMap {
    private final String sequence;
    private final List<RestrictionEnzyme> enzymes;

    public RestrictionMap(String sequence, List<RestrictionEnzyme> enzymes) {
        this.sequence = sequence;
        this.enzymes = enzymes;
    }

    public List<CutSite> findCutSites() {
        List<CutSite> sites = new ArrayList<>();
        for (RestrictionEnzyme enzyme : enzymes) {
            int idx = sequence.indexOf(enzyme.getRecognition());
            while (idx >= 0) {
                sites.add(new CutSite(enzyme, idx));
                idx = sequence.indexOf(enzyme.getRecognition(), idx + 1);
            }
        }
        return sites;
    }

    public static class CutSite {
        public final RestrictionEnzyme enzyme;
        public final int position;
        public CutSite(RestrictionEnzyme enzyme, int position) {
            this.enzyme = enzyme;
            this.position = position;
        }
    }
}
