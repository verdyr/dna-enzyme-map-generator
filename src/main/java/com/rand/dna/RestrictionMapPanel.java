package com.rand.dna;

import javax.swing.*;
import java.awt.*;

public class RestrictionMapPanel extends JPanel {
    private final RestrictionMap map;

    public RestrictionMapPanel(RestrictionMap map) {
        this.map = map;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int w = getWidth();
        int h = getHeight();
        g.drawLine(50, h/2, w-50, h/2);
        for (RestrictionMap.CutSite site : map.findCutSites()) {
            int x = 50 + site.position * (w-100) / map.findCutSites().size();
            g.drawLine(x, h/2-20, x, h/2+20);
            g.drawString(site.enzyme.getName(), x-15, h/2-25);
        }
    }
}
