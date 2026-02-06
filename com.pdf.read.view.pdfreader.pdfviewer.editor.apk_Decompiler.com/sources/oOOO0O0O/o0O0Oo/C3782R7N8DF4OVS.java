package oOOO0O0O.o0O0OO;

/* renamed from: oOOO0O0O.o0O0OO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3782R7N8DF4OVS extends C3784cWbN6pumKk {
    private volatile boolean isReleased;

    public final void HISPj7KHQ7(boolean z) {
        this.isReleased = z;
    }

    public final void Wja3o2vx62() {
        if (this.isReleased) {
            throw new IllegalStateException("Already released");
        }
    }
}
