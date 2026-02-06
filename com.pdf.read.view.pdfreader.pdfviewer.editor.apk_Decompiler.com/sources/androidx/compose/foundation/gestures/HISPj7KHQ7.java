package androidx.compose.foundation.gestures;

import androidx.compose.foundation.R7N8DF4OVS;
import androidx.compose.foundation.relocation.eyd3OXAZgV;
import com.ironsource.d9;
import com.ironsource.e9;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.OooooO0.C0918OooOO0O;
import oOOO0O0O.OooooO0.C0925Wja3o2vx62;
import oOOO0O0O.Ooooooo.C1064R7N8DF4OVS;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OO.C1183OooOo0;
import oOOO0O0O.o0000OO.OooOo00;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 implements C1064R7N8DF4OVS, C1183OooOo0, OooOo00 {
    public static final /* synthetic */ int o0000OO0 = 0;
    private C1174OooO0Oo coordinates;
    /* access modifiers changed from: private */
    public C1174OooO0Oo focusedChild;
    private final OooO0O0 modifier = eyd3OXAZgV.Wja3o2vx62(R7N8DF4OVS.Wja3o2vx62(this, new ContentInViewModifier$modifier$1(this)), this);
    private C1488OyIbF7L6XB oldSize;
    private final Orientation orientation;
    private final boolean reverseDirection;
    private final C8365OooOo0 scope;
    private final C0918OooOO0O scrollableState;

    public HISPj7KHQ7(C8365OooOo0 oooOo0, Orientation orientation2, C0918OooOO0O oooOO0O, boolean z) {
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        C8255OooO0o0.OooOOO0(orientation2, d9.h.n);
        C8255OooO0o0.OooOOO0(oooOO0O, "scrollableState");
        this.scope = oooOo0;
        this.orientation = orientation2;
        this.scrollableState = oooOO0O;
        this.reverseDirection = z;
    }

    public static float OooO0o(float f, float f2, float f3) {
        if ((f >= 0.0f && f2 <= f3) || (f < 0.0f && f2 > f3)) {
            return 0.0f;
        }
        float f4 = f2 - f3;
        return Math.abs(f) < Math.abs(f4) ? f : f4;
    }

    public final DxDJysLV5r OooO0O0(long j, DxDJysLV5r dxDJysLV5r) {
        long Oooo0oo = C9591OooOO0o.Oooo0oo(j);
        int i = C0925Wja3o2vx62.HISPj7KHQ7[this.orientation.ordinal()];
        if (i == 1) {
            return dxDJysLV5r.OooO0oo(0.0f, OooO0o(dxDJysLV5r.OooO0O0(), dxDJysLV5r.DxDJysLV5r(), oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(Oooo0oo)));
        }
        if (i == 2) {
            return dxDJysLV5r.OooO0oo(OooO0o(dxDJysLV5r.OyIbF7L6XB(), dxDJysLV5r.OooO00o(), oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(Oooo0oo)), 0.0f);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void OooO0OO(long j) {
        DxDJysLV5r o00000oO;
        C1174OooO0Oo oooO0Oo = this.coordinates;
        C1488OyIbF7L6XB oyIbF7L6XB = this.oldSize;
        if (!(oyIbF7L6XB == null || C1488OyIbF7L6XB.Wja3o2vx62(oyIbF7L6XB.DxDJysLV5r(), j) || oooO0Oo == null)) {
            androidx.compose.ui.node.R7N8DF4OVS r7n8df4ovs = (androidx.compose.ui.node.R7N8DF4OVS) oooO0Oo;
            if (r7n8df4ovs.o00000Oo()) {
                long DxDJysLV5r = oyIbF7L6XB.DxDJysLV5r();
                if (this.orientation != Orientation.Horizontal ? ((int) (r7n8df4ovs.OooOO0O() & 4294967295L)) < ((int) (DxDJysLV5r & 4294967295L)) : ((int) (r7n8df4ovs.OooOO0O() >> 32)) < ((int) (DxDJysLV5r >> 32))) {
                    C1174OooO0Oo oooO0Oo2 = this.focusedChild;
                    if (!(oooO0Oo2 == null || (o00000oO = r7n8df4ovs.o00000oO(oooO0Oo2, false)) == null)) {
                        DxDJysLV5r Wja3o2vx62 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.Wja3o2vx62(oOOO0O0O.o00000OO.eyd3OXAZgV.Zero, C9591OooOO0o.Oooo0oo(DxDJysLV5r));
                        DxDJysLV5r OooO0O0 = OooO0O0(r7n8df4ovs.OooOO0O(), o00000oO);
                        boolean OooO0oO = Wja3o2vx62.OooO0oO(o00000oO);
                        boolean z = !OooO0O0.equals(o00000oO);
                        if (OooO0oO && z) {
                            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.scope, (C9869SJowARcXwM) null, (CoroutineStart) null, new ContentInViewModifier$onSizeChanged$1(this, o00000oO, OooO0O0, (C9872eyd3OXAZgV<? super ContentInViewModifier$onSizeChanged$1>) null), 3);
                        }
                    }
                }
            }
        }
        this.oldSize = new C1488OyIbF7L6XB(j);
    }

    public final OooO0O0 OooO0Oo() {
        return this.modifier;
    }

    public final Object OooO0o0(DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, C9872eyd3OXAZgV eyd3oxazgv) {
        float OooO0O0;
        float OooO0O02;
        int i = C0925Wja3o2vx62.HISPj7KHQ7[this.orientation.ordinal()];
        if (i == 1) {
            OooO0O0 = dxDJysLV5r.OooO0O0();
            OooO0O02 = dxDJysLV5r2.OooO0O0();
        } else if (i == 2) {
            OooO0O0 = dxDJysLV5r.OyIbF7L6XB();
            OooO0O02 = dxDJysLV5r2.OyIbF7L6XB();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        float f = OooO0O0 - OooO0O02;
        if (this.reverseDirection) {
            f = -f;
        }
        Object R7N8DF4OVS = cWbN6pumKk.BsUTWEAMAI(this.scrollableState, f, oOOO0O0O.o00oo000.OooO0O0.OooOoo(0.0f, (Object) null, 7), eyd3oxazgv);
        return R7N8DF4OVS == CoroutineSingletons.COROUTINE_SUSPENDED ? R7N8DF4OVS : Unit.INSTANCE;
    }

    public final void OooO0oo(C1174OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, e9.f);
        this.coordinates = oooO0Oo;
    }

    public final DxDJysLV5r SJowARcXwM(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "localRect");
        C1488OyIbF7L6XB oyIbF7L6XB = this.oldSize;
        if (oyIbF7L6XB != null) {
            return OooO0O0(oyIbF7L6XB.DxDJysLV5r(), dxDJysLV5r);
        }
        throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.".toString());
    }
}
