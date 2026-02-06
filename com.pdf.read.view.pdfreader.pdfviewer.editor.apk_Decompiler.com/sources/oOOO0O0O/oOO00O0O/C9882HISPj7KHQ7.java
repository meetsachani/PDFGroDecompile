package oOOO0O0O.oOo00o0O;

/* renamed from: oOOO0O0O.oOo00o0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9882HISPj7KHQ7 {
    private long previousTime = -1;

    public final float HISPj7KHQ7() {
        if (this.previousTime == -1) {
            this.previousTime = System.nanoTime();
        }
        long nanoTime = System.nanoTime();
        this.previousTime = nanoTime;
        return (((float) (nanoTime - this.previousTime)) / 1000000.0f) / ((float) 1000);
    }

    public final void Wja3o2vx62() {
        this.previousTime = -1;
    }
}
