// Copyright (c) 2002 Torvald Riegel. All rights reserved.
// This program is free software; you can redistribute it and/or modify it
// under the terms of the GNU General Public License as published by
// the Free Software Foundation; either version 2, or (at your option)
// any later version.


package cpne;

import org.tigris.gef.base.*;
import org.tigris.gef.presentation.*;
import org.tigris.gef.graph.presentation.*;
import java.io.*;
import java.util.*;
import javax.swing.tree.*;


public class PlaceNode extends NetNode implements Serializable 
{
    protected String id;
    protected static long idCounter = 1;
    public PlacePort p1, p2, p3, p4;

    protected TokenTreeModel tokenModel;

    public PlaceNode()
        {
            super();
            tokenModel = new TokenTreeModel();
        }
    public TokenTreeModel getTokenModel()
        {
            return tokenModel;
        }

    public void initialize(Hashtable args)
        {
            // Ports
            addPort(p1 = new PlacePort(this));
            addPort(p2 = new PlacePort(this));
            addPort(p3 = new PlacePort(this));
            addPort(p4 = new PlacePort(this));
            // ID
            id = "place" + idCounter;
            idCounter++;
        }
    public String getId()
        {
            return id;
        }
    public FigNode makePresentation(Layer lay)
        {
            FigPlaceNode f = new FigPlaceNode();
            f.setOwner(this);
            return f;
        }
}
