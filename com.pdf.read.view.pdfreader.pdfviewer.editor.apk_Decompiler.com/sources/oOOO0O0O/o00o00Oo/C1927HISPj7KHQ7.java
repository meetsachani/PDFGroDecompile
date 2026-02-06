package oOOO0O0O.o00O00Oo;

/* renamed from: oOOO0O0O.o00O00Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C1927HISPj7KHQ7 {
    private int flags;

    public final void DxDJysLV5r(int i) {
        this.flags = i;
    }

    public final void HISPj7KHQ7(int i) {
        this.flags = i | this.flags;
    }

    public void Wja3o2vx62() {
        this.flags = 0;
    }

    public final boolean eyd3OXAZgV(int i) {
        return (this.flags & i) == i;
    }
}
