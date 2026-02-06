package oOOO0O0O.o0O0Oo;

/* renamed from: oOOO0O0O.o0O0Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3815eyd3OXAZgV implements Runnable {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ C3801BsUTWEAMAI o0000OOO;

    public /* synthetic */ C3815eyd3OXAZgV(C3801BsUTWEAMAI bsUTWEAMAI, boolean z, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = bsUTWEAMAI;
        this.o0000OO = z;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                boolean z = this.o0000OO;
                C3801BsUTWEAMAI bsUTWEAMAI = this.o0000OOO;
                if (!bsUTWEAMAI.Da() && bsUTWEAMAI.nO != null) {
                    try {
                        boolean unused = bsUTWEAMAI.aW = z;
                        ((C3809OooO0oO) bsUTWEAMAI.nO).OooO(z);
                        return;
                    } catch (Throwable unused2) {
                        return;
                    }
                } else {
                    return;
                }
            default:
                C3801BsUTWEAMAI bsUTWEAMAI2 = this.o0000OOO;
                if (bsUTWEAMAI2.nO != null) {
                    ((C3808OooO0o0) bsUTWEAMAI2.nO).HISPj7KHQ7 = this.o0000OO;
                    return;
                }
                return;
        }
    }
}
