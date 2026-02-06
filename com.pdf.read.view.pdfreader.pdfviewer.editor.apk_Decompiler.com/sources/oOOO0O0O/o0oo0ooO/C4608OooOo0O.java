package oOOO0O0O.o0Oo0OOo;

import android.view.TextureView;
import android.view.View;
import androidx.annotation.Nullable;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4203o00000o0;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0O.C4207o00oO0o;
import oOOO0O0O.o0OOo0O.C4209o0ooOO0;
import oOOO0O0O.o0OOo0O.o0000;
import oOOO0O0O.o0OOo0O.o00oO0O;
import oOOO0O0O.o0Oo0O0.C4558BsUTWEAMAI;
import oOOO0O0O.o0Oo0OoO.C4697OooOOOO;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooOo0O  reason: case insensitive filesystem */
public final class C4608OooOo0O implements C4207o00oO0o, View.OnLayoutChangeListener, View.OnClickListener, OooOOOO, C4595OooO0o0 {
    @Nullable
    private Object lastPeriodUidWithTracks;
    public final /* synthetic */ C4611OooOoO0 o0000OO0;
    private final C4203o00000o0 period = new C4203o00000o0();

    public C4608OooOo0O(C4611OooOoO0 oooOoO0) {
        this.o0000OO0 = oooOoO0;
    }

    public final void OooO(C4558BsUTWEAMAI bsUTWEAMAI) {
        C4611OooOoO0 oooOoO0 = this.o0000OO0;
        if (oooOoO0.subtitleView != null) {
            oooOoO0.subtitleView.setCues(bsUTWEAMAI.o0000OO0);
        }
    }

    public final void OooO0Oo(o00oO0O o00oo0o, o00oO0O o00oo0o2, int i) {
        C4611OooOoO0 oooOoO0 = this.o0000OO0;
        if (oooOoO0.OyIbF7L6XB() && oooOoO0.controllerHideDuringAds) {
            oooOoO0.SJowARcXwM();
        }
    }

    public final void OooO0oO(o0000 o0000) {
        C4611OooOoO0 oooOoO0 = this.o0000OO0;
        C4209o0ooOO0 DxDJysLV5r = oooOoO0.player;
        DxDJysLV5r.getClass();
        C4159OooOo0o oooOo0o = (C4159OooOo0o) DxDJysLV5r;
        C4204o00000oO Oooooo = oooOo0o.Oooooo();
        if (Oooooo.OooO0oo()) {
            this.lastPeriodUidWithTracks = null;
        } else if (!oooOo0o.OoooooO().Wja3o2vx62()) {
            this.lastPeriodUidWithTracks = Oooooo.cWbN6pumKk(oooOo0o.OooooOO(), this.period, true).o0000OO;
        } else {
            Object obj = this.lastPeriodUidWithTracks;
            if (obj != null) {
                int Wja3o2vx62 = Oooooo.Wja3o2vx62(obj);
                if (Wja3o2vx62 == -1 || oooOo0o.OooooO0() != Oooooo.cWbN6pumKk(Wja3o2vx62, this.period, false).o0000OOO) {
                    this.lastPeriodUidWithTracks = null;
                } else {
                    return;
                }
            }
        }
        oooOoO0.OooOO0O(false);
    }

    public final void OooOo00(C4697OooOOOO oooOOOO) {
        this.o0000OO0.OooO0oO();
    }

    public final void Wja3o2vx62(int i) {
        C4611OooOoO0 oooOoO0 = this.o0000OO0;
        oooOoO0.OooO0oo();
        oooOoO0.OooOO0();
        C4611OooOoO0.BsUTWEAMAI(oooOoO0);
    }

    public final void cWbN6pumKk(int i, boolean z) {
        C4611OooOoO0 oooOoO0 = this.o0000OO0;
        oooOoO0.OooO0oo();
        C4611OooOoO0.BsUTWEAMAI(oooOoO0);
    }

    public final void onClick(View view) {
        this.o0000OO0.OooO0o();
    }

    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        C4611OooOoO0.cWbN6pumKk((TextureView) view, this.o0000OO0.textureViewRotation);
    }

    public final void onRenderedFirstFrame() {
        C4611OooOoO0 oooOoO0 = this.o0000OO0;
        if (oooOoO0.shutterView != null) {
            oooOoO0.shutterView.setVisibility(4);
        }
    }
}
