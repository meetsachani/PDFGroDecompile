package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SelectionMagnifierKt$animatedSelectionMagnifier$1 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ Function0<eyd3OXAZgV> $magnifierCenter;
    final /* synthetic */ Function1<Function0<eyd3OXAZgV>, OooO0O0> $platformMagnifier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectionMagnifierKt$animatedSelectionMagnifier$1(Function0<eyd3OXAZgV> function0, Function1<? super Function0<eyd3OXAZgV>, ? extends OooO0O0> function1) {
        super(3);
        this.$magnifierCenter = function0;
        this.$platformMagnifier = function1;
    }

    /* access modifiers changed from: private */
    /* renamed from: invoke$lambda-0  reason: not valid java name */
    public static final long m129invoke$lambda0(o00000O o00000o) {
        return ((eyd3OXAZgV) o00000o.getValue()).OooO0OO();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(759876635);
        final C0831BsUTWEAMAI eyd3OXAZgV = DxDJysLV5r.eyd3OXAZgV(this.$magnifierCenter, dxDJysLV5r);
        OooO0O0 invoke = this.$platformMagnifier.invoke(new Function0<eyd3OXAZgV>() {
            public /* synthetic */ Object invoke() {
                return new eyd3OXAZgV(m130invokeF1C5BW0());
            }

            /* renamed from: invoke-F1C5BW0  reason: not valid java name */
            public final long m130invokeF1C5BW0() {
                return SelectionMagnifierKt$animatedSelectionMagnifier$1.m129invoke$lambda0(eyd3OXAZgV);
            }
        });
        dxDJysLV5r.OooOo(false);
        return invoke;
    }
}
