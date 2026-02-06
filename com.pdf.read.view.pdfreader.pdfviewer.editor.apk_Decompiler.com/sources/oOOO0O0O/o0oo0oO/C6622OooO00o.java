package oOOO0O0O.o0oo0oo;

import com.itextpdf.awt.geom.AffineTransform;
import oOOO0O0O.o0oo0ooO.C6633HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oo0oo.OooO00o  reason: case insensitive filesystem */
public abstract class C6622OooO00o extends C6623OooO0O0 {
    public static final int OUT_BOTTOM = 8;
    public static final int OUT_LEFT = 1;
    public static final int OUT_RIGHT = 4;
    public static final int OUT_TOP = 2;

    public static void intersect(C6622OooO00o oooO00o, C6622OooO00o oooO00o2, C6622OooO00o oooO00o3) {
        double max = Math.max(oooO00o.getMinX(), oooO00o2.getMinX());
        double max2 = Math.max(oooO00o.getMinY(), oooO00o2.getMinY());
        C6622OooO00o oooO00o4 = oooO00o3;
        oooO00o4.setFrame(max, max2, Math.min(oooO00o.getMaxX(), oooO00o2.getMaxX()) - max, Math.min(oooO00o.getMaxY(), oooO00o2.getMaxY()) - max2);
    }

    public static void union(C6622OooO00o oooO00o, C6622OooO00o oooO00o2, C6622OooO00o oooO00o3) {
        double min = Math.min(oooO00o.getMinX(), oooO00o2.getMinX());
        double min2 = Math.min(oooO00o.getMinY(), oooO00o2.getMinY());
        C6622OooO00o oooO00o4 = oooO00o3;
        oooO00o4.setFrame(min, min2, Math.max(oooO00o.getMaxX(), oooO00o2.getMaxX()) - min, Math.max(oooO00o.getMaxY(), oooO00o2.getMaxY()) - min2);
    }

    public void add(double d, double d2) {
        double min = Math.min(getMinX(), d);
        double min2 = Math.min(getMinY(), d2);
        setRect(min, min2, Math.max(getMaxX(), d) - min, Math.max(getMaxY(), d2) - min2);
    }

    public boolean contains(double d, double d2) {
        if (isEmpty()) {
            return false;
        }
        double x = getX();
        double y = getY();
        double width = getWidth() + x;
        double height = getHeight() + y;
        if (x > d || d >= width || y > d2 || d2 >= height) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6622OooO00o)) {
            return false;
        }
        C6622OooO00o oooO00o = (C6622OooO00o) obj;
        return getX() == oooO00o.getX() && getY() == oooO00o.getY() && getWidth() == oooO00o.getWidth() && getHeight() == oooO00o.getHeight();
    }

    public C6620DxDJysLV5r getPathIterator(AffineTransform affineTransform) {
        return new C6625OyIbF7L6XB(this, affineTransform);
    }

    public int hashCode() {
        C6633HISPj7KHQ7 hISPj7KHQ7 = new C6633HISPj7KHQ7();
        hISPj7KHQ7.HISPj7KHQ7(getX());
        hISPj7KHQ7.HISPj7KHQ7(getY());
        hISPj7KHQ7.HISPj7KHQ7(getWidth());
        hISPj7KHQ7.HISPj7KHQ7(getHeight());
        return hISPj7KHQ7.hashCode();
    }

    public boolean intersects(double d, double d2, double d3, double d4) {
        if (isEmpty() || d3 <= 0.0d || d4 <= 0.0d) {
            return false;
        }
        double x = getX();
        double y = getY();
        return d + d3 > x && d < getWidth() + x && d2 + d4 > y && d2 < getHeight() + y;
    }

    public boolean intersectsLine(double d, double d2, double d3, double d4) {
        double x = getX();
        double y = getY();
        double width = getWidth() + x;
        double height = getHeight() + y;
        return (x <= d && d <= width && y <= d2 && d2 <= height) || (x <= d3 && d3 <= width && y <= d4 && d4 <= height) || C6630eyd3OXAZgV.HISPj7KHQ7(x, y, width, height, d, d2, d3, d4) || C6630eyd3OXAZgV.HISPj7KHQ7(width, y, x, height, d, d2, d3, d4);
    }

    public abstract int outcode(double d, double d2);

    public int outcode(C6629cWbN6pumKk cwbn6pumkk) {
        return outcode(cwbn6pumkk.getX(), cwbn6pumkk.getY());
    }

    public void setFrame(double d, double d2, double d3, double d4) {
        setRect(d, d2, d3, d4);
    }

    public abstract void setRect(double d, double d2, double d3, double d4);

    public void setRect(C6622OooO00o oooO00o) {
        setRect(oooO00o.getX(), oooO00o.getY(), oooO00o.getWidth(), oooO00o.getHeight());
    }

    public C6620DxDJysLV5r getPathIterator(AffineTransform affineTransform, double d) {
        return new C6625OyIbF7L6XB(this, affineTransform);
    }

    public void add(C6629cWbN6pumKk cwbn6pumkk) {
        add(cwbn6pumkk.getX(), cwbn6pumkk.getY());
    }

    public boolean contains(double d, double d2, double d3, double d4) {
        if (isEmpty() || d3 <= 0.0d || d4 <= 0.0d) {
            return false;
        }
        double x = getX();
        double y = getY();
        double width = getWidth() + x;
        double height = getHeight() + y;
        if (x > d || d + d3 > width || y > d2 || d2 + d4 > height) {
            return false;
        }
        return true;
    }

    public void add(C6622OooO00o oooO00o) {
        union(this, oooO00o, this);
    }

    public boolean intersectsLine(C6630eyd3OXAZgV eyd3oxazgv) {
        throw null;
    }
}
