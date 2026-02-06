package androidx.compose.material.ripple;

import androidx.compose.animation.core.HISPj7KHQ7;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.OooooOO.C0930HISPj7KHQ7;
import oOOO0O0O.OooooOO.C0931OooO00o;
import oOOO0O0O.OooooOO.C0938OyIbF7L6XB;
import oOOO0O0O.OooooOO.C0939R7N8DF4OVS;
import oOOO0O0O.OooooOO.C0940SJowARcXwM;
import oOOO0O0O.OooooOO.C0941Wja3o2vx62;
import oOOO0O0O.OooooOO.C0942cWbN6pumKk;
import oOOO0O0O.OooooOO.C0943eyd3OXAZgV;
import oOOO0O0O.o00000Oo.OooOO0;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Ooo.C1284OyIbF7L6XB;
import oOOO0O0O.o0000Ooo.C1285R7N8DF4OVS;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oo000o.DxDJysLV5r;
import oOOO0O0O.oo000o.OyIbF7L6XB;

public final class R7N8DF4OVS {
    /* access modifiers changed from: private */
    public final HISPj7KHQ7 animatedAlpha = SJowARcXwM.Wja3o2vx62(0.0f);
    private final boolean bounded;
    private C0931OooO00o currentInteraction;
    private final List<C0931OooO00o> interactions = new ArrayList();
    private final o00000O rippleAlpha;

    public R7N8DF4OVS(C3036Oooo0oO oooo0oO, boolean z) {
        this.bounded = z;
        this.rippleAlpha = oooo0oO;
    }

    public final void Wja3o2vx62(C1200OooO0oO oooO0oO, float f, long j) {
        float HISPj7KHQ7 = Float.isNaN(f) ? DxDJysLV5r.HISPj7KHQ7(oooO0oO, this.bounded, oooO0oO.SJowARcXwM()) : oooO0oO.Oooo(f);
        float floatValue = ((Number) this.animatedAlpha.OooO00o()).floatValue();
        if (floatValue > 0.0f) {
            long OyIbF7L6XB = OooOO0O.OyIbF7L6XB(j, floatValue);
            if (this.bounded) {
                float cWbN6pumKk = oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(oooO0oO.SJowARcXwM());
                float BsUTWEAMAI = oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(oooO0oO.SJowARcXwM());
                int Wja3o2vx62 = OooOO0.Intersect;
                C1287Wja3o2vx62 wja3o2vx62 = (C1287Wja3o2vx62) oooO0oO.OoooO0();
                long Wja3o2vx622 = wja3o2vx62.Wja3o2vx62();
                wja3o2vx62.HISPj7KHQ7().OooO0OO();
                ((C1287Wja3o2vx62) ((C1285R7N8DF4OVS) ((eyd3OXAZgV) wja3o2vx62.eyd3OXAZgV()).o0000OO)).HISPj7KHQ7().R7N8DF4OVS(0.0f, 0.0f, cWbN6pumKk, BsUTWEAMAI, Wja3o2vx62);
                C1286SJowARcXwM.OooO0o0(oooO0oO, OyIbF7L6XB, HISPj7KHQ7, 0, (C1284OyIbF7L6XB) null, Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                wja3o2vx62.HISPj7KHQ7().OyIbF7L6XB();
                wja3o2vx62.DxDJysLV5r(Wja3o2vx622);
                return;
            }
            C1286SJowARcXwM.OooO0o0(oooO0oO, OyIbF7L6XB, HISPj7KHQ7, 0, (C1284OyIbF7L6XB) null, Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        }
    }

    public final void eyd3OXAZgV(C0931OooO00o oooO00o, C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooO00o, "interaction");
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        boolean z = oooO00o instanceof C0940SJowARcXwM;
        if (z) {
            this.interactions.add(oooO00o);
        } else if (oooO00o instanceof C0938OyIbF7L6XB) {
            this.interactions.remove(((C0938OyIbF7L6XB) oooO00o).HISPj7KHQ7());
        } else if (oooO00o instanceof C0939R7N8DF4OVS) {
            this.interactions.add(oooO00o);
        } else if (oooO00o instanceof C0942cWbN6pumKk) {
            this.interactions.remove(((C0942cWbN6pumKk) oooO00o).HISPj7KHQ7());
        } else if (oooO00o instanceof C0941Wja3o2vx62) {
            this.interactions.add(oooO00o);
        } else if (oooO00o instanceof C0943eyd3OXAZgV) {
            this.interactions.remove(((C0943eyd3OXAZgV) oooO00o).HISPj7KHQ7());
        } else if (oooO00o instanceof C0930HISPj7KHQ7) {
            this.interactions.remove(((C0930HISPj7KHQ7) oooO00o).HISPj7KHQ7());
        } else {
            return;
        }
        C0931OooO00o oooO00o2 = (C0931OooO00o) oOOO0O0O.oO0oO0.OooOO0.o0000O(this.interactions);
        if (!C8255OooO0o0.OooO0o(this.currentInteraction, oooO00o2)) {
            if (oooO00o2 != null) {
                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new StateLayer$handleInteraction$1(this, z ? ((oOOO0O0O.oo000o.eyd3OXAZgV) this.rippleAlpha.getValue()).eyd3OXAZgV() : oooO00o instanceof C0939R7N8DF4OVS ? ((oOOO0O0O.oo000o.eyd3OXAZgV) this.rippleAlpha.getValue()).Wja3o2vx62() : oooO00o instanceof C0941Wja3o2vx62 ? ((oOOO0O0O.oo000o.eyd3OXAZgV) this.rippleAlpha.getValue()).HISPj7KHQ7() : 0.0f, OyIbF7L6XB.HISPj7KHQ7(oooO00o2), (C9872eyd3OXAZgV<? super StateLayer$handleInteraction$1>) null), 3);
            } else {
                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new StateLayer$handleInteraction$2(this, OyIbF7L6XB.Wja3o2vx62(this.currentInteraction), (C9872eyd3OXAZgV<? super StateLayer$handleInteraction$2>) null), 3);
            }
            this.currentInteraction = oooO00o2;
        }
    }
}
