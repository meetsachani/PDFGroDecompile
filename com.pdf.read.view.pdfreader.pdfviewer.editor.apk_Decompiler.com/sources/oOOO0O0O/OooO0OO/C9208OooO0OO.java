package oOOO0O0O.oOOO0OO;

/* renamed from: oOOO0O0O.oOOO0OO.OooO0OO  reason: case insensitive filesystem */
public final class C9208OooO0OO {
    private C9207OooO0O0 head;
    private C9207OooO0O0 tail;

    public final synchronized void HISPj7KHQ7(C9207OooO0O0 oooO0O0) {
        try {
            C9207OooO0O0 oooO0O02 = this.tail;
            if (oooO0O02 != null) {
                oooO0O02.eyd3OXAZgV = oooO0O0;
                this.tail = oooO0O0;
            } else if (this.head == null) {
                this.tail = oooO0O0;
                this.head = oooO0O0;
            } else {
                throw new IllegalStateException("Head present, but no tail");
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized C9207OooO0O0 Wja3o2vx62() {
        C9207OooO0O0 oooO0O0;
        oooO0O0 = this.head;
        if (oooO0O0 != null) {
            C9207OooO0O0 oooO0O02 = oooO0O0.eyd3OXAZgV;
            this.head = oooO0O02;
            if (oooO0O02 == null) {
                this.tail = null;
            }
        }
        return oooO0O0;
    }

    public final synchronized C9207OooO0O0 eyd3OXAZgV() {
        try {
            if (this.head == null) {
                wait((long) 1000);
            }
        } catch (Throwable th) {
            throw th;
        }
        return Wja3o2vx62();
    }
}
