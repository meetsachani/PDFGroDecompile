package oOOO0O0O.o0O00OOO;

public final class OyIbF7L6XB implements OooO0o {
    public int HISPj7KHQ7;
    private Class<?> arrayClass;
    private final OooO00o pool;

    public OyIbF7L6XB(OooO00o oooO00o) {
        this.pool = oooO00o;
    }

    public final void HISPj7KHQ7() {
        this.pool.eyd3OXAZgV(this);
    }

    public final void Wja3o2vx62(Class cls, int i) {
        this.HISPj7KHQ7 = i;
        this.arrayClass = cls;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof OyIbF7L6XB)) {
            return false;
        }
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) obj;
        return this.HISPj7KHQ7 == oyIbF7L6XB.HISPj7KHQ7 && this.arrayClass == oyIbF7L6XB.arrayClass;
    }

    public final int hashCode() {
        int i = this.HISPj7KHQ7 * 31;
        Class<?> cls = this.arrayClass;
        return i + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.HISPj7KHQ7 + "array=" + this.arrayClass + '}';
    }
}
