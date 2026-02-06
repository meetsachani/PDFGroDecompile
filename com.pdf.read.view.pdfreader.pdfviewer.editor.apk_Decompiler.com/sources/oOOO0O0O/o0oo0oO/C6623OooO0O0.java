package oOOO0O0O.o0oo0oo;

/* renamed from: oOOO0O0O.o0oo0oo.OooO0O0  reason: case insensitive filesystem */
public abstract class C6623OooO0O0 implements C6624OooO0OO, Cloneable {
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public boolean contains(C6629cWbN6pumKk cwbn6pumkk) {
        return contains(cwbn6pumkk.getX(), cwbn6pumkk.getY());
    }

    public double getCenterX() {
        return (getWidth() / 2.0d) + getX();
    }

    public double getCenterY() {
        return (getHeight() / 2.0d) + getY();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: oOOO0O0O.o0oo0oo.OooO00o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: oOOO0O0O.o0oo0oo.SJowARcXwM} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.o0oo0oo.C6622OooO00o getFrame() {
        /*
            r10 = this;
            oOOO0O0O.o0oo0oo.SJowARcXwM r9 = new oOOO0O0O.o0oo0oo.SJowARcXwM
            double r1 = r10.getX()
            double r3 = r10.getY()
            double r5 = r10.getWidth()
            double r7 = r10.getHeight()
            r9.<init>()
            r0 = r9
            r0.setRect(r1, r3, r5, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oo0oo.C6623OooO0O0.getFrame():oOOO0O0O.o0oo0oo.OooO00o");
    }

    public abstract double getHeight();

    public double getMaxX() {
        return getWidth() + getX();
    }

    public double getMaxY() {
        return getHeight() + getY();
    }

    public double getMinX() {
        return getX();
    }

    public double getMinY() {
        return getY();
    }

    public abstract double getWidth();

    public abstract double getX();

    public abstract double getY();

    public boolean intersects(C6622OooO00o oooO00o) {
        return intersects(oooO00o.getX(), oooO00o.getY(), oooO00o.getWidth(), oooO00o.getHeight());
    }

    public abstract boolean isEmpty();

    public abstract void setFrame(double d, double d2, double d3, double d4);

    public void setFrame(C6629cWbN6pumKk cwbn6pumkk, C6621HISPj7KHQ7 hISPj7KHQ7) {
        setFrame(cwbn6pumkk.getX(), cwbn6pumkk.getY(), hISPj7KHQ7.getWidth(), hISPj7KHQ7.getHeight());
    }

    public void setFrameFromCenter(double d, double d2, double d3, double d4) {
        double abs = Math.abs(d3 - d);
        double abs2 = Math.abs(d4 - d2);
        setFrame(d - abs, d2 - abs2, abs * 2.0d, abs2 * 2.0d);
    }

    public void setFrameFromDiagonal(double d, double d2, double d3, double d4) {
        double d5;
        double d6;
        double d7;
        double d8;
        if (d < d3) {
            d5 = d3 - d;
            d6 = d;
        } else {
            d5 = d - d3;
            d6 = d3;
        }
        double d9 = d5;
        if (d2 < d4) {
            d7 = d4 - d2;
            d8 = d2;
        } else {
            d7 = d2 - d4;
            d8 = d4;
        }
        setFrame(d6, d8, d9, d7);
    }

    public boolean contains(C6622OooO00o oooO00o) {
        return contains(oooO00o.getX(), oooO00o.getY(), oooO00o.getWidth(), oooO00o.getHeight());
    }

    public void setFrame(C6622OooO00o oooO00o) {
        setFrame(oooO00o.getX(), oooO00o.getY(), oooO00o.getWidth(), oooO00o.getHeight());
    }

    public void setFrameFromDiagonal(C6629cWbN6pumKk cwbn6pumkk, C6629cWbN6pumKk cwbn6pumkk2) {
        setFrameFromDiagonal(cwbn6pumkk.getX(), cwbn6pumkk.getY(), cwbn6pumkk2.getX(), cwbn6pumkk2.getY());
    }

    public void setFrameFromCenter(C6629cWbN6pumKk cwbn6pumkk, C6629cWbN6pumKk cwbn6pumkk2) {
        setFrameFromCenter(cwbn6pumkk.getX(), cwbn6pumkk.getY(), cwbn6pumkk2.getX(), cwbn6pumkk2.getY());
    }
}
