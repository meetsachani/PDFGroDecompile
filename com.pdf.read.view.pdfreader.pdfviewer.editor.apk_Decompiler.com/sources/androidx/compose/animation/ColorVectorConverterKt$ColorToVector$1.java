package androidx.compose.animation;

import androidx.compose.animation.core.SJowARcXwM;
import androidx.compose.ui.graphics.colorspace.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0882SJowARcXwM;
import oOOO0O0O.Ooooo00.Oooo0;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00000o0.C1125DxDJysLV5r;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ColorVectorConverterKt$ColorToVector$1 extends Lambda implements Function1<C1125DxDJysLV5r, Oooo0> {
    public static final ColorVectorConverterKt$ColorToVector$1 INSTANCE = new ColorVectorConverterKt$ColorToVector$1();

    public ColorVectorConverterKt$ColorToVector$1() {
        super(1);
    }

    public final Oooo0 invoke(final C1125DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "colorSpace");
        return SJowARcXwM.HISPj7KHQ7(AnonymousClass1.INSTANCE, new Function1<C0882SJowARcXwM, OooOO0O>() {
            public /* synthetic */ Object invoke(Object obj) {
                return new OooOO0O(m5invokevNxB06k((C0882SJowARcXwM) obj));
            }

            /* renamed from: invoke-vNxB06k  reason: not valid java name */
            public final long m5invokevNxB06k(C0882SJowARcXwM sJowARcXwM) {
                C8255OooO0o0.OooOOO0(sJowARcXwM, "it");
                double d = (double) 3.0f;
                float pow = (float) Math.pow((double) sJowARcXwM.cWbN6pumKk(), d);
                float pow2 = (float) Math.pow((double) sJowARcXwM.SJowARcXwM(), d);
                float pow3 = (float) Math.pow((double) sJowARcXwM.OyIbF7L6XB(), d);
                float eyd3OXAZgV = BsUTWEAMAI.eyd3OXAZgV(0, pow, pow2, pow3, BsUTWEAMAI.InverseM1);
                float eyd3OXAZgV2 = BsUTWEAMAI.eyd3OXAZgV(1, pow, pow2, pow3, BsUTWEAMAI.InverseM1);
                float eyd3OXAZgV3 = BsUTWEAMAI.eyd3OXAZgV(2, pow, pow2, pow3, BsUTWEAMAI.InverseM1);
                return OooOO0O.SJowARcXwM(C6676OooO0o.OooOo(C6676OooO0o.Oooo(eyd3OXAZgV, -2.0f, 2.0f), C6676OooO0o.Oooo(eyd3OXAZgV2, -2.0f, 2.0f), C6676OooO0o.Oooo(eyd3OXAZgV3, -2.0f, 2.0f), C6676OooO0o.Oooo(sJowARcXwM.R7N8DF4OVS(), 0.0f, 1.0f), HISPj7KHQ7.cWbN6pumKk()), dxDJysLV5r);
            }
        });
    }
}
