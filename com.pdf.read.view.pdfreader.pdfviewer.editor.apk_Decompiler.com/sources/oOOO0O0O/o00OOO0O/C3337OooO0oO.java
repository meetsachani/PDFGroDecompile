package oOOO0O0O.o00ooO0O;

/* renamed from: oOOO0O0O.o00ooO0O.OooO0oO  reason: case insensitive filesystem */
public final class C3337OooO0oO {
    private boolean enableOneTimeProducts;
    private boolean enablePrepaidPlans;

    public final C3338OooO0oo HISPj7KHQ7() {
        if (this.enableOneTimeProducts) {
            return new C3338OooO0oo(this.enablePrepaidPlans);
        }
        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
    }

    public final void Wja3o2vx62() {
        this.enableOneTimeProducts = true;
    }
}
