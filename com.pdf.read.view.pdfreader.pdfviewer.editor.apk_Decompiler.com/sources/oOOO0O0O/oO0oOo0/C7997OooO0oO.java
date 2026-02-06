package oOOO0O0O.oO0Ooo0;

/* renamed from: oOOO0O0O.oO0Ooo0.OooO0oO  reason: case insensitive filesystem */
public final class C7997OooO0oO implements Comparable {
    public final long o0000OO;
    public final Runnable o0000OO0;
    public final int o0000OOO;
    public volatile boolean o0000OOo;

    public C7997OooO0oO(Runnable runnable, Long l, int i) {
        this.o0000OO0 = runnable;
        this.o0000OO = l.longValue();
        this.o0000OOO = i;
    }

    public final int compareTo(Object obj) {
        C7997OooO0oO oooO0oO = (C7997OooO0oO) obj;
        int i = (this.o0000OO > oooO0oO.o0000OO ? 1 : (this.o0000OO == oooO0oO.o0000OO ? 0 : -1));
        int i2 = 0;
        int i3 = i < 0 ? -1 : i > 0 ? 1 : 0;
        if (i3 != 0) {
            return i3;
        }
        int i4 = this.o0000OOO;
        int i5 = oooO0oO.o0000OOO;
        if (i4 < i5) {
            i2 = -1;
        } else if (i4 > i5) {
            i2 = 1;
        }
        return i2;
    }
}
