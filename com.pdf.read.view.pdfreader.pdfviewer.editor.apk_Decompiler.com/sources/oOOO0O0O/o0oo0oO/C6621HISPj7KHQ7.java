package oOOO0O0O.o0oo0oo;

/* renamed from: oOOO0O0O.o0oo0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C6621HISPj7KHQ7 implements Cloneable {
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public abstract double getHeight();

    public abstract double getWidth();

    public abstract void setSize(double d, double d2);

    public void setSize(C6621HISPj7KHQ7 hISPj7KHQ7) {
        setSize(hISPj7KHQ7.getWidth(), hISPj7KHQ7.getHeight());
    }
}
