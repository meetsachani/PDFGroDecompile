package com.itextpdf.awt.geom;

import com.ironsource.d9;
import java.io.Serializable;
import oOOO0O0O.o0oo0oo.C6622OooO00o;
import oOOO0O0O.o0oo0ooo.C6650OooOOO;

public class Rectangle extends C6622OooO00o implements Serializable {
    private static final long serialVersionUID = -4345857070255674764L;
    public double height;
    public double width;
    public double x;
    public double y;

    public Rectangle() {
        setBounds(0, 0, 0, 0);
    }

    public void add(int i, int i2) {
        add((double) i, (double) i2);
    }

    public boolean contains(int i, int i2) {
        return contains((double) i, (double) i2);
    }

    public C6622OooO00o createIntersection(C6622OooO00o oooO00o) {
        if (oooO00o instanceof Rectangle) {
            return intersection((Rectangle) oooO00o);
        }
        C6622OooO00o oooO00o2 = new C6622OooO00o();
        C6622OooO00o.intersect(this, oooO00o, oooO00o2);
        return oooO00o2;
    }

    public C6622OooO00o createUnion(C6622OooO00o oooO00o) {
        if (oooO00o instanceof Rectangle) {
            return union((Rectangle) oooO00o);
        }
        C6622OooO00o oooO00o2 = new C6622OooO00o();
        C6622OooO00o.union(this, oooO00o, oooO00o2);
        return oooO00o2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Rectangle)) {
            return false;
        }
        Rectangle rectangle = (Rectangle) obj;
        return rectangle.x == this.x && rectangle.y == this.y && rectangle.width == this.width && rectangle.height == this.height;
    }

    public Rectangle getBounds() {
        return new Rectangle(this.x, this.y, this.width, this.height);
    }

    public C6622OooO00o getBounds2D() {
        return getBounds();
    }

    public double getHeight() {
        return this.height;
    }

    public Point getLocation() {
        return new Point(this.x, this.y);
    }

    public Dimension getSize() {
        return new Dimension(this.width, this.height);
    }

    public double getWidth() {
        return this.width;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public void grow(int i, int i2) {
        translate((double) i, (double) i2);
    }

    public Rectangle intersection(Rectangle rectangle) {
        double max = Math.max(this.x, rectangle.x);
        double max2 = Math.max(this.y, rectangle.y);
        return new Rectangle(max, max2, Math.min(this.x + this.width, rectangle.x + rectangle.width) - max, Math.min(this.y + this.height, rectangle.y + rectangle.height) - max2);
    }

    public boolean intersects(Rectangle rectangle) {
        return !intersection(rectangle).isEmpty();
    }

    public boolean isEmpty() {
        return this.width <= 0.0d || this.height <= 0.0d;
    }

    public int outcode(double d, double d2) {
        int i;
        double d3 = this.width;
        if (d3 <= 0.0d) {
            i = 5;
        } else {
            double d4 = this.x;
            i = d < d4 ? 1 : d > d4 + d3 ? 4 : 0;
        }
        double d5 = this.height;
        if (d5 <= 0.0d) {
            return i | 10;
        }
        double d6 = this.y;
        return d2 < d6 ? i | 2 : d2 > d6 + d5 ? i | 8 : i;
    }

    public void setBounds(int i, int i2, int i3, int i4) {
        setBounds((double) i, (double) i2, (double) i3, (double) i4);
    }

    public void setLocation(int i, int i2) {
        setLocation((double) i, (double) i2);
    }

    public void setRect(double d, double d2, double d3, double d4) {
        int floor = (int) Math.floor(d);
        int floor2 = (int) Math.floor(d2);
        setBounds(floor, floor2, ((int) Math.ceil(d + d3)) - floor, ((int) Math.ceil(d2 + d4)) - floor2);
    }

    public void setSize(int i, int i2) {
        setSize((double) i, (double) i2);
    }

    public String toString() {
        return getClass().getName() + "[x=" + this.x + ",y=" + this.y + ",width=" + this.width + ",height=" + this.height + d9.i.e;
    }

    public void translate(int i, int i2) {
        translate((double) i, (double) i2);
    }

    public Rectangle union(Rectangle rectangle) {
        Rectangle rectangle2 = new Rectangle(this);
        rectangle2.add(rectangle);
        return rectangle2;
    }

    public void add(double d, double d2) {
        double min = Math.min(this.x, d);
        double max = Math.max(this.x + this.width, d);
        double min2 = Math.min(this.y, d2);
        setBounds(min, min2, max - min, Math.max(this.y + this.height, d2) - min2);
    }

    public boolean contains(double d, double d2) {
        if (isEmpty()) {
            return false;
        }
        double d3 = this.x;
        if (d < d3) {
            return false;
        }
        double d4 = this.y;
        if (d2 < d4) {
            return false;
        }
        double d5 = d2 - d4;
        if (d - d3 >= this.width || d5 >= this.height) {
            return false;
        }
        return true;
    }

    public void grow(double d, double d2) {
        this.x -= d;
        this.y -= d2;
        this.width = d + d + this.width;
        this.height = d2 + d2 + this.height;
    }

    public void setBounds(double d, double d2, double d3, double d4) {
        this.x = d;
        this.y = d2;
        this.height = d4;
        this.width = d3;
    }

    public void setLocation(double d, double d2) {
        this.x = d;
        this.y = d2;
    }

    public void setSize(double d, double d2) {
        this.width = d;
        this.height = d2;
    }

    public void translate(double d, double d2) {
        this.x += d;
        this.y += d2;
    }

    public Rectangle(Point point) {
        setBounds(point.x, point.y, 0.0d, 0.0d);
    }

    public void setLocation(Point point) {
        setLocation(point.x, point.y);
    }

    public void setSize(Dimension dimension) {
        setSize(dimension.width, dimension.height);
    }

    public Rectangle(Point point, Dimension dimension) {
        setBounds(point.x, point.y, dimension.width, dimension.height);
    }

    public boolean contains(Point point) {
        return contains(point.x, point.y);
    }

    public boolean contains(int i, int i2, int i3, int i4) {
        return contains(i, i2) && contains((i + i3) - 1, (i2 + i4) - 1);
    }

    public void setBounds(Rectangle rectangle) {
        setBounds(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
    }

    public Rectangle(double d, double d2, double d3, double d4) {
        setBounds(d, d2, d3, d4);
    }

    public void add(Point point) {
        add(point.x, point.y);
    }

    public boolean contains(double d, double d2, double d3, double d4) {
        return contains(d, d2) && contains((d + d3) - 0.01d, (d2 + d4) - 0.01d);
    }

    public void add(Rectangle rectangle) {
        double min = Math.min(this.x, rectangle.x);
        double max = Math.max(this.x + this.width, rectangle.x + rectangle.width);
        double min2 = Math.min(this.y, rectangle.y);
        setBounds(min, min2, max - min, Math.max(this.y + this.height, rectangle.y + rectangle.height) - min2);
    }

    public boolean contains(Rectangle rectangle) {
        return contains(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
    }

    public Rectangle(int i, int i2) {
        setBounds(0, 0, i, i2);
    }

    public Rectangle(Rectangle rectangle) {
        setBounds(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
    }

    public Rectangle(C6650OooOOO oooOOO) {
        oooOOO.SJowARcXwM();
        setBounds((double) oooOOO.o0000OO0, (double) oooOOO.o0000OO, (double) oooOOO.BsUTWEAMAI(), (double) oooOOO.Wja3o2vx62());
    }

    public Rectangle(Dimension dimension) {
        setBounds(0.0d, 0.0d, dimension.width, dimension.height);
    }
}
