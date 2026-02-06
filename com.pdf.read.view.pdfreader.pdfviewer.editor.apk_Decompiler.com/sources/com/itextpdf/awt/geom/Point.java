package com.itextpdf.awt.geom;

import com.ironsource.d9;
import java.io.Serializable;
import oOOO0O0O.o0oo0oo.C6629cWbN6pumKk;

public class Point extends C6629cWbN6pumKk implements Serializable {
    private static final long serialVersionUID = -5276940640259749850L;
    public double x;
    public double y;

    public Point() {
        setLocation(0, 0);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Point)) {
            return false;
        }
        Point point = (Point) obj;
        return this.x == point.x && this.y == point.y;
    }

    public Point getLocation() {
        return new Point(this.x, this.y);
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public void move(int i, int i2) {
        move((double) i, (double) i2);
    }

    public void setLocation(Point point) {
        setLocation(point.x, point.y);
    }

    public String toString() {
        return getClass().getName() + "[x=" + this.x + ",y=" + this.y + d9.i.e;
    }

    public void translate(int i, int i2) {
        translate((double) i, (double) i2);
    }

    public void move(double d, double d2) {
        setLocation(d, d2);
    }

    public void setLocation(int i, int i2) {
        setLocation((double) i, (double) i2);
    }

    public void translate(double d, double d2) {
        this.x += d;
        this.y += d2;
    }

    public Point(int i, int i2) {
        setLocation(i, i2);
    }

    public void setLocation(double d, double d2) {
        this.x = d;
        this.y = d2;
    }

    public Point(double d, double d2) {
        setLocation(d, d2);
    }

    public Point(Point point) {
        setLocation(point.x, point.y);
    }
}
