// Copyright (c) 2002 Torvald Riegel. All rights reserved.
// This program is free software; you can redistribute it and/or modify it
// under the terms of the GNU General Public License as published by
// the Free Software Foundation; either version 2, or (at your option)
// any later version.

package cpne;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;
import org.tigris.gef.presentation.*;

public class FigTransitionNode extends FigNode
{
    private Fig rect, p1, p2, p3, p4;
    private FigText label;
    
    public FigTransitionNode()
        {
            super();
            rect = new FigRect(-20, -20, 40, 40, Color.black, Color.white);
            p1 = new FigRect(-30, -30, 60, 60, Color.red, Color.red);
            //p1 = new FigCircle(15, -5, 10, 10, Color.red, Color.red);
            //p2 = new FigCircle(-5, -25, 10, 10, Color.red, Color.red);
            //p3 = new FigCircle(-25, -5, 10, 10, Color.red, Color.red);
            //p4 = new FigCircle(-5, 15, 10, 10, Color.red, Color.red);
            label = new FigText(-10, -10, 20, 20);
            label.setLineWidth(0);
            label.setJustification(FigText.JUSTIFY_CENTER);
            addFig(p1);
            addFig(rect);
            //addFig(p1);
            //addFig(p2);
            //addFig(p3);
            //addFig(p4);
            //addFig(label);
            setBlinkPorts(true);
        }
    public void setOwner(Object owner)
        {
            super.setOwner(owner);
            TransitionNode pn = (TransitionNode) owner;
            label.setText("t");
            bindPort(pn.p1, p1);
            //bindPort(pn.p2, p2);
            //bindPort(pn.p3, p3);
            //bindPort(pn.p4, p4);
        }
    /** Gets the Fig that represents the outer bounds of this node.
     * This is the surrounding rectangle for transition nodes. */
    public Fig getBoundsFig()
        {
            return rect;
        }
}

