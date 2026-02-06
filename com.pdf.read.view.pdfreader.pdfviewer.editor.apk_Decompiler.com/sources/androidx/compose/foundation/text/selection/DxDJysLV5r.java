package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.HISPj7KHQ7;
import androidx.compose.animation.core.SJowARcXwM;
import androidx.compose.runtime.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.Ooooo00.C0857OooOoO;
import oOOO0O0O.Ooooo00.C0884cWbN6pumKk;
import oOOO0O0O.Ooooo00.Oooo0;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class DxDJysLV5r {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final C0857OooOoO MagnifierSpringSpec;
    private static final long OffsetDisplacementThreshold;
    /* access modifiers changed from: private */
    public static final C0884cWbN6pumKk UnspecifiedAnimationVector2D = new C0884cWbN6pumKk(Float.NaN, Float.NaN);
    private static final Oooo0 UnspecifiedSafeOffsetVectorConverter = SJowARcXwM.HISPj7KHQ7(SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$1.INSTANCE, SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$2.INSTANCE);

    static {
        long BsUTWEAMAI = Wja3o2vx62.BsUTWEAMAI(0.01f, 0.01f);
        OffsetDisplacementThreshold = BsUTWEAMAI;
        MagnifierSpringSpec = new C0857OooOoO(new eyd3OXAZgV(BsUTWEAMAI), 3);
    }

    public static final C0831BsUTWEAMAI eyd3OXAZgV(Function0 function0, C3061cWbN6pumKk cwbn6pumkk) {
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r, -1589795249, -492369756);
        if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            cWbN6pumKk = BsUTWEAMAI.BsUTWEAMAI(function0);
            dxDJysLV5r.o000000(cWbN6pumKk);
        }
        dxDJysLV5r.OooOo(false);
        o00000O o00000o = (o00000O) cWbN6pumKk;
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new HISPj7KHQ7(new eyd3OXAZgV(((eyd3OXAZgV) o00000o.getValue()).OooO0OO()), UnspecifiedSafeOffsetVectorConverter, new eyd3OXAZgV(OffsetDisplacementThreshold));
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) OooooOo;
        C3017OooOo.BsUTWEAMAI(Unit.INSTANCE, new SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1(o00000o, hISPj7KHQ7, (C9872eyd3OXAZgV<? super SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1>) null), dxDJysLV5r);
        C0831BsUTWEAMAI R7N8DF4OVS = hISPj7KHQ7.R7N8DF4OVS();
        dxDJysLV5r.OooOo(false);
        return R7N8DF4OVS;
    }
}
