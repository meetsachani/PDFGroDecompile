package oOOO0O0O.o0oo0oo;

import oOOO0O0O.o0oo0ooO.C6633HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oo0oo.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C6629cWbN6pumKk implements Cloneable {
    public static double distance(double d, double d2, double d3, double d4) {
        return Math.sqrt(distanceSq(d, d2, d3, d4));
    }

    public static double distanceSq(double d, double d2, double d3, double d4) {
        double d5 = d3 - d;
        double d6 = d4 - d2;
        return (d6 * d6) + (d5 * d5);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6629cWbN6pumKk)) {
            return false;
        }
        C6629cWbN6pumKk cwbn6pumkk = (C6629cWbN6pumKk) obj;
        return getX() == cwbn6pumkk.getX() && getY() == cwbn6pumkk.getY();
    }

    public abstract double getX();

    public abstract double getY();

    public int hashCode() {
        C6633HISPj7KHQ7 hISPj7KHQ7 = new C6633HISPj7KHQ7();
        hISPj7KHQ7.HISPj7KHQ7(getX());
        hISPj7KHQ7.HISPj7KHQ7(getY());
        return hISPj7KHQ7.hashCode();
    }

    public abstract void setLocation(double d, double d2);

    public void setLocation(C6629cWbN6pumKk cwbn6pumkk) {
        setLocation(cwbn6pumkk.getX(), cwbn6pumkk.getY());
    }

    public double distance(double d, double d2) {
        return Math.sqrt(distanceSq(d, d2));
    }

    public double distanceSq(double d, double d2) {
        return distanceSq(getX(), getY(), d, d2);
    }

    public double distance(C6629cWbN6pumKk cwbn6pumkk) {
        return Math.sqrt(distanceSq(cwbn6pumkk));
    }

    public double distanceSq(C6629cWbN6pumKk cwbn6pumkk) {
        return distanceSq(getX(), getY(), cwbn6pumkk.getX(), cwbn6pumkk.getY());
    }
}
