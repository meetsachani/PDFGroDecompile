package com.itextpdf.awt.geom;

import com.ironsource.d9;
import java.io.Serializable;
import oOOO0O0O.o0oo0oo.C6621HISPj7KHQ7;
import oOOO0O0O.o0oo0ooO.C6633HISPj7KHQ7;

public class Dimension extends C6621HISPj7KHQ7 implements Serializable {
    private static final long serialVersionUID = 4723952579491349524L;
    public double height;
    public double width;

    public Dimension(Dimension dimension) {
        this(dimension.width, dimension.height);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Dimension)) {
            return false;
        }
        Dimension dimension = (Dimension) obj;
        return dimension.width == this.width && dimension.height == this.height;
    }

    public double getHeight() {
        return this.height;
    }

    public Dimension getSize() {
        return new Dimension(this.width, this.height);
    }

    public double getWidth() {
        return this.width;
    }

    public int hashCode() {
        C6633HISPj7KHQ7 hISPj7KHQ7 = new C6633HISPj7KHQ7();
        hISPj7KHQ7.HISPj7KHQ7(this.width);
        hISPj7KHQ7.HISPj7KHQ7(this.height);
        return hISPj7KHQ7.hashCode();
    }

    public void setSize(int i, int i2) {
        this.width = (double) i;
        this.height = (double) i2;
    }

    public String toString() {
        return getClass().getName() + "[width=" + this.width + ",height=" + this.height + d9.i.e;
    }

    public Dimension() {
        this(0, 0);
    }

    public Dimension(double d, double d2) {
        setSize(d, d2);
    }

    public void setSize(Dimension dimension) {
        setSize(dimension.width, dimension.height);
    }

    public void setSize(double d, double d2) {
        setSize((int) Math.ceil(d), (int) Math.ceil(d2));
    }

    public Dimension(int i, int i2) {
        setSize(i, i2);
    }
}
