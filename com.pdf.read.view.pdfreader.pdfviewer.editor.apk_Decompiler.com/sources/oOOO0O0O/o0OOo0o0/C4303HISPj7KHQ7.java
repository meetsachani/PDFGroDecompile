package oOOO0O0O.o0OOo0o0;

/* renamed from: oOOO0O0O.o0OOo0o0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C4303HISPj7KHQ7 {
    private int flags;

    public final void BsUTWEAMAI(int i) {
        this.flags = i;
    }

    public final boolean DxDJysLV5r(int i) {
        return (this.flags & i) == i;
    }

    public final void HISPj7KHQ7(int i) {
        this.flags = i | this.flags;
    }

    public void Wja3o2vx62() {
        this.flags = 0;
    }

    public final void eyd3OXAZgV() {
        this.flags &= Integer.MAX_VALUE;
    }
}
