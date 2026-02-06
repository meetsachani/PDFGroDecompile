package androidx.compose.animation.core;

import androidx.compose.runtime.C0346OooO0Oo;
import oOOO0O0O.Ooooo00.C0849OooOOOo;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class DxDJysLV5r {
    private final BsUTWEAMAI animations = new BsUTWEAMAI(new C0849OooOOOo[16]);
    private final C3036Oooo0oO isRunning$delegate;
    private final C3036Oooo0oO refreshChildNeeded$delegate;
    /* access modifiers changed from: private */
    public long startTimeNanos;

    public DxDJysLV5r() {
        Boolean bool = Boolean.FALSE;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.refreshChildNeeded$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(bool, oooo00o);
        this.startTimeNanos = Long.MIN_VALUE;
        this.isRunning$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(Boolean.TRUE, oooo00o);
    }

    public static final void Wja3o2vx62(DxDJysLV5r dxDJysLV5r, long j) {
        boolean z;
        BsUTWEAMAI bsUTWEAMAI = dxDJysLV5r.animations;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
            z = true;
            int i = 0;
            do {
                C0849OooOOOo oooOOOo = (C0849OooOOOo) OooO0OO[i];
                if (!oooOOOo.DxDJysLV5r()) {
                    oooOOOo.BsUTWEAMAI(j);
                }
                if (!oooOOOo.DxDJysLV5r()) {
                    z = false;
                }
                i++;
            } while (i < OooO0Oo);
        } else {
            z = true;
        }
        dxDJysLV5r.isRunning$delegate.setValue(Boolean.valueOf(!z));
    }

    public final BsUTWEAMAI BsUTWEAMAI() {
        return this.animations;
    }

    public final void DxDJysLV5r(C0849OooOOOo oooOOOo) {
        C8255OooO0o0.OooOOO0(oooOOOo, "animation");
        this.animations.Wja3o2vx62(oooOOOo);
        SJowARcXwM(true);
    }

    public final void R7N8DF4OVS(C0849OooOOOo oooOOOo) {
        C8255OooO0o0.OooOOO0(oooOOOo, "animation");
        this.animations.OooO(oooOOOo);
    }

    public final void SJowARcXwM(boolean z) {
        this.refreshChildNeeded$delegate.setValue(Boolean.valueOf(z));
    }

    public final void cWbN6pumKk(C3061cWbN6pumKk cwbn6pumkk, int i) {
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-318043801);
        if (((Boolean) this.isRunning$delegate.getValue()).booleanValue() || ((Boolean) this.refreshChildNeeded$delegate.getValue()).booleanValue()) {
            C3017OooOo.BsUTWEAMAI(this, new InfiniteTransition$run$1(this, (C9872eyd3OXAZgV<? super InfiniteTransition$run$1>) null), dxDJysLV5r);
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new InfiniteTransition$run$2(this, i));
        }
    }
}
