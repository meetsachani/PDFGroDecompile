package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.C0901SJowARcXwM;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidOverscrollKt$StretchOverscrollNonClippingLayer$2 extends Lambda implements Function3<C1179OooOOOo, C1178OooOO0o, C1483HISPj7KHQ7, OooOOO> {
    public static final AndroidOverscrollKt$StretchOverscrollNonClippingLayer$2 INSTANCE = new AndroidOverscrollKt$StretchOverscrollNonClippingLayer$2();

    public AndroidOverscrollKt$StretchOverscrollNonClippingLayer$2() {
        super(3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m41invoke3p2s80s((C1179OooOOOo) obj, (C1178OooOO0o) obj2, ((C1483HISPj7KHQ7) obj3).OooO0Oo());
    }

    /* renamed from: invoke-3p2s80s  reason: not valid java name */
    public final OooOOO m41invoke3p2s80s(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$layout");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        final C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j);
        final int OooOo00 = oooOOOo.OooOo00(C0901SJowARcXwM.Wja3o2vx62() * ((float) 2));
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO() + OooOo00, cWbN6pumKk.OooO0oO() + OooOo00, HISPj7KHQ7.BsUTWEAMAI(), new Function1<C1187OooOoO0, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C1187OooOoO0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(C1187OooOoO0 oooOoO0) {
                C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
                C1186OooOoO oooOoO = cWbN6pumKk;
                int i = OooOo00 / 2;
                C1187OooOoO0.R7N8DF4OVS(oooOoO, i, i, 0.0f);
            }
        });
    }
}
