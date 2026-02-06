package androidx.compose.ui.text.platform.extensions;

import android.graphics.Typeface;
import android.text.Spannable;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.C1302OooO0oo;
import oOOO0O0O.o0000oO0.C1324OooO0O0;
import oOOO0O0O.o0000oOo.C1338OooO00o;
import oOOO0O0O.o0000oOo.C1342OooO0o;
import oOOO0O0O.o0000oOo.C1344OooO0oO;
import oOOO0O0O.o0000oOo.C1345OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SpannableExtensions_androidKt$setFontAttributes$1 extends Lambda implements Function3<C1302OooO0oo, Integer, Integer, Unit> {
    final /* synthetic */ Function4<C1338OooO00o, C1345OooO0oo, C1342OooO0o, C1344OooO0oO, Typeface> $resolveTypeface;
    final /* synthetic */ Spannable $this_setFontAttributes;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SpannableExtensions_androidKt$setFontAttributes$1(Spannable spannable, Function4<? super C1338OooO00o, ? super C1345OooO0oo, ? super C1342OooO0o, ? super C1344OooO0oO, ? extends Typeface> function4) {
        super(3);
        this.$this_setFontAttributes = spannable;
        this.$resolveTypeface = function4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((C1302OooO0oo) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C1302OooO0oo oooO0oo, int i, int i2) {
        int i3;
        int i4;
        C8255OooO0o0.OooOOO0(oooO0oo, "spanStyle");
        Spannable spannable = this.$this_setFontAttributes;
        Function4<C1338OooO00o, C1345OooO0oo, C1342OooO0o, C1344OooO0oO, Typeface> function4 = this.$resolveTypeface;
        C1338OooO00o R7N8DF4OVS = oooO0oo.R7N8DF4OVS();
        C1345OooO0oo OooO0O0 = oooO0oo.OooO0O0();
        if (OooO0O0 == null) {
            int i5 = C1345OooO0oo.o0000OO0;
            OooO0O0 = C1345OooO0oo.Normal;
        }
        C1342OooO0o OyIbF7L6XB = oooO0oo.OyIbF7L6XB();
        if (OyIbF7L6XB != null) {
            i3 = OyIbF7L6XB.BsUTWEAMAI();
        } else {
            i3 = C1342OooO0o.Normal;
        }
        C1342OooO0o oooO0o = new C1342OooO0o(i3);
        C1344OooO0oO OooO00o = oooO0oo.OooO00o();
        if (OooO00o != null) {
            i4 = OooO00o.cWbN6pumKk();
        } else {
            i4 = C1344OooO0oO.All;
        }
        spannable.setSpan(new C1324OooO0O0(function4.invoke(R7N8DF4OVS, OooO0O0, oooO0o, new C1344OooO0oO(i4))), i, i2, 33);
    }
}
