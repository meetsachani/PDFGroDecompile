package oOOO0O0O.OoooooO;

import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0000OO.C1191OooOooO;

/* renamed from: oOOO0O0O.OoooooO.OooO0Oo  reason: case insensitive filesystem */
public final class C1050OooO0Oo implements C1048OooO0O0 {
    private boolean canceled;
    private final long constraints;
    private final int index;
    private boolean measured;
    private C1191OooOooO precomposeHandle;

    public C1050OooO0Oo(int i, long j) {
        this.index = i;
        this.constraints = j;
    }

    public final C1191OooOooO BsUTWEAMAI() {
        return this.precomposeHandle;
    }

    public final boolean DxDJysLV5r() {
        return this.measured;
    }

    public final boolean HISPj7KHQ7() {
        return this.canceled;
    }

    public final long Wja3o2vx62() {
        return this.constraints;
    }

    public final void cancel() {
        if (!this.canceled) {
            this.canceled = true;
            C1191OooOooO oooOooO = this.precomposeHandle;
            if (oooOooO != null) {
                ((Wja3o2vx62) oooOooO).getClass();
                throw null;
            }
        }
    }

    public final int eyd3OXAZgV() {
        return this.index;
    }
}
