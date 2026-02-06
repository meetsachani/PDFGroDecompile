package oOOO0O0O.o00ooO00;

/* renamed from: oOOO0O0O.o00ooO00.SJowARcXwM  reason: case insensitive filesystem */
public final class C3323SJowARcXwM {
    private int n;
    private float sum;

    public final void HISPj7KHQ7(float f) {
        float f2 = this.sum + f;
        this.sum = f2;
        int i = this.n + 1;
        this.n = i;
        if (i == Integer.MAX_VALUE) {
            this.sum = f2 / 2.0f;
            this.n = i / 2;
        }
    }
}
