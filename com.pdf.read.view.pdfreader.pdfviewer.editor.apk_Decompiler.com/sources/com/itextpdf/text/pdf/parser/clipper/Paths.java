package com.itextpdf.text.pdf.parser.clipper;

import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o0ooo000.C6823HISPj7KHQ7;
import oOOO0O0O.o0ooo000.C6824R7N8DF4OVS;
import oOOO0O0O.o0ooo000.C6826cWbN6pumKk;
import oOOO0O0O.o0ooo000.C6827eyd3OXAZgV;

public class Paths extends ArrayList<Path> {
    private static final long serialVersionUID = 1910552127810480852L;

    public Paths() {
    }

    public static Paths closedPathsFromPolyTree(C6826cWbN6pumKk cwbn6pumkk) {
        Paths paths = new Paths();
        paths.addPolyNode(cwbn6pumkk, PolyNode$NodeType.CLOSED);
        return paths;
    }

    public static Paths makePolyTreeToPaths(C6826cWbN6pumKk cwbn6pumkk) {
        Paths paths = new Paths();
        paths.addPolyNode(cwbn6pumkk, PolyNode$NodeType.ANY);
        return paths;
    }

    public static Paths openPathsFromPolyTree(C6826cWbN6pumKk cwbn6pumkk) {
        new Paths();
        throw null;
    }

    public void addPolyNode(C6824R7N8DF4OVS r7n8df4ovs, PolyNode$NodeType polyNode$NodeType) {
        int i = HISPj7KHQ7.HISPj7KHQ7[polyNode$NodeType.ordinal()];
        if (i == 1) {
            return;
        }
        if (i != 2) {
            throw null;
        }
        throw null;
    }

    public Paths cleanPolygons() {
        return cleanPolygons(1.415d);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0ooo000.HISPj7KHQ7] */
    public C6823HISPj7KHQ7 getBounds() {
        int size = size();
        ? obj = new Object();
        int i = 0;
        while (i < size && ((Path) get(i)).isEmpty()) {
            i++;
        }
        if (i == size) {
            return obj;
        }
        long eyd3OXAZgV = ((C6827eyd3OXAZgV) ((Path) get(i)).get(0)).eyd3OXAZgV();
        obj.HISPj7KHQ7 = eyd3OXAZgV;
        obj.eyd3OXAZgV = eyd3OXAZgV;
        long DxDJysLV5r = ((C6827eyd3OXAZgV) ((Path) get(i)).get(0)).DxDJysLV5r();
        obj.Wja3o2vx62 = DxDJysLV5r;
        obj.DxDJysLV5r = DxDJysLV5r;
        while (i < size) {
            for (int i2 = 0; i2 < ((Path) get(i)).size(); i2++) {
                if (((C6827eyd3OXAZgV) ((Path) get(i)).get(i2)).eyd3OXAZgV() < obj.HISPj7KHQ7) {
                    obj.HISPj7KHQ7 = ((C6827eyd3OXAZgV) ((Path) get(i)).get(i2)).eyd3OXAZgV();
                } else if (((C6827eyd3OXAZgV) ((Path) get(i)).get(i2)).eyd3OXAZgV() > obj.eyd3OXAZgV) {
                    obj.eyd3OXAZgV = ((C6827eyd3OXAZgV) ((Path) get(i)).get(i2)).eyd3OXAZgV();
                }
                if (((C6827eyd3OXAZgV) ((Path) get(i)).get(i2)).DxDJysLV5r() < obj.Wja3o2vx62) {
                    obj.Wja3o2vx62 = ((C6827eyd3OXAZgV) ((Path) get(i)).get(i2)).DxDJysLV5r();
                } else if (((C6827eyd3OXAZgV) ((Path) get(i)).get(i2)).DxDJysLV5r() > obj.DxDJysLV5r) {
                    obj.DxDJysLV5r = ((C6827eyd3OXAZgV) ((Path) get(i)).get(i2)).DxDJysLV5r();
                }
            }
            i++;
        }
        return obj;
    }

    public void reversePaths() {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Path) it2.next()).reverse();
        }
    }

    public Paths(int i) {
        super(i);
    }

    public Paths cleanPolygons(double d) {
        Paths paths = new Paths(size());
        for (int i = 0; i < size(); i++) {
            paths.add(((Path) get(i)).cleanPolygon(d));
        }
        return paths;
    }
}
