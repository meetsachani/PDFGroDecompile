package oOOO0O0O.oOOO0OO;

/* renamed from: oOOO0O0O.oOOO0OO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9205HISPj7KHQ7 implements Runnable, C9209OooO0Oo {
    private final C9203BsUTWEAMAI eventBus;
    private final C9208OooO0OO queue = new Object();

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oOOO0OO.OooO0OO, java.lang.Object] */
    public C9205HISPj7KHQ7(C9203BsUTWEAMAI bsUTWEAMAI) {
        this.eventBus = bsUTWEAMAI;
    }

    public final void HISPj7KHQ7(OooOO0 oooOO0, Object obj) {
        this.queue.HISPj7KHQ7(C9207OooO0O0.HISPj7KHQ7(oooOO0, obj));
        this.eventBus.eyd3OXAZgV().execute(this);
    }

    public final void run() {
        C9207OooO0O0 Wja3o2vx62 = this.queue.Wja3o2vx62();
        if (Wja3o2vx62 != null) {
            C9203BsUTWEAMAI bsUTWEAMAI = this.eventBus;
            bsUTWEAMAI.getClass();
            Object obj = Wja3o2vx62.HISPj7KHQ7;
            OooOO0 oooOO0 = Wja3o2vx62.Wja3o2vx62;
            C9207OooO0O0.Wja3o2vx62(Wja3o2vx62);
            if (oooOO0.eyd3OXAZgV) {
                bsUTWEAMAI.BsUTWEAMAI(oooOO0, obj);
                return;
            }
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}
