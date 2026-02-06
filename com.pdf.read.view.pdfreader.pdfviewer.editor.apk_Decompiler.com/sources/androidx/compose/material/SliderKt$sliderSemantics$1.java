package androidx.compose.material;

import androidx.compose.ui.semantics.Wja3o2vx62;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import oOOO0O0O.o0000o0.C1294HISPj7KHQ7;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.o0000o0.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI;

final class SliderKt$sliderSemantics$1 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ float $coerced;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function1<Float, Unit> $onValueChange;
    final /* synthetic */ int $steps;
    final /* synthetic */ List<Float> $tickFractions;
    final /* synthetic */ C8295BsUTWEAMAI $valueRange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$sliderSemantics$1(boolean z, C8295BsUTWEAMAI bsUTWEAMAI, int i, List<Float> list, float f, Function1<? super Float, Unit> function1) {
        super(1);
        this.$enabled = z;
        this.$valueRange = bsUTWEAMAI;
        this.$steps = i;
        this.$tickFractions = list;
        this.$coerced = f;
        this.$onValueChange = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        if (!this.$enabled) {
            OooO0OO.Wja3o2vx62(oooO0Oo);
        }
        final C8295BsUTWEAMAI bsUTWEAMAI = this.$valueRange;
        final int i = this.$steps;
        final List<Float> list = this.$tickFractions;
        final float f = this.$coerced;
        final Function1<Float, Unit> function1 = this.$onValueChange;
        AnonymousClass1 r1 = new Function1<Float, Boolean>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).floatValue());
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.Number} */
            /* JADX WARNING: Multi-variable type inference failed */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Boolean invoke(float r7) {
                /*
                    r6 = this;
                    oOOO0O0O.oO0oOOoO.BsUTWEAMAI r0 = r2
                    oOOO0O0O.oO0oOOoO.DxDJysLV5r r0 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r0
                    java.lang.Comparable r0 = r0.eyd3OXAZgV()
                    java.lang.Number r0 = (java.lang.Number) r0
                    float r0 = r0.floatValue()
                    oOOO0O0O.oO0oOOoO.BsUTWEAMAI r1 = r2
                    oOOO0O0O.oO0oOOoO.DxDJysLV5r r1 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r1
                    java.lang.Comparable r1 = r1.Wja3o2vx62()
                    java.lang.Number r1 = (java.lang.Number) r1
                    float r1 = r1.floatValue()
                    float r7 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo(r7, r0, r1)
                    int r0 = r3
                    if (r0 <= 0) goto L_0x00b7
                    java.util.List<java.lang.Float> r0 = r4
                    java.lang.Iterable r0 = (java.lang.Iterable) r0
                    oOOO0O0O.oO0oOOoO.BsUTWEAMAI r1 = r2
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r3 = 10
                    int r3 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r0, r3)
                    r2.<init>(r3)
                    java.util.Iterator r0 = r0.iterator()
                L_0x0039:
                    boolean r3 = r0.hasNext()
                    if (r3 == 0) goto L_0x006c
                    java.lang.Object r3 = r0.next()
                    java.lang.Number r3 = (java.lang.Number) r3
                    float r3 = r3.floatValue()
                    r4 = r1
                    oOOO0O0O.oO0oOOoO.DxDJysLV5r r4 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r4
                    java.lang.Comparable r5 = r4.eyd3OXAZgV()
                    java.lang.Number r5 = (java.lang.Number) r5
                    float r5 = r5.floatValue()
                    java.lang.Comparable r4 = r4.Wja3o2vx62()
                    java.lang.Number r4 = (java.lang.Number) r4
                    float r4 = r4.floatValue()
                    float r3 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.Oooo0(r5, r4, r3)
                    java.lang.Float r3 = java.lang.Float.valueOf(r3)
                    r2.add(r3)
                    goto L_0x0039
                L_0x006c:
                    java.util.Iterator r0 = r2.iterator()
                    boolean r1 = r0.hasNext()
                    if (r1 != 0) goto L_0x0078
                    r0 = 0
                    goto L_0x00af
                L_0x0078:
                    java.lang.Object r1 = r0.next()
                    boolean r2 = r0.hasNext()
                    if (r2 != 0) goto L_0x0084
                L_0x0082:
                    r0 = r1
                    goto L_0x00af
                L_0x0084:
                    r2 = r1
                    java.lang.Number r2 = (java.lang.Number) r2
                    float r2 = r2.floatValue()
                    float r2 = r2 - r7
                    float r2 = java.lang.Math.abs(r2)
                L_0x0090:
                    java.lang.Object r3 = r0.next()
                    r4 = r3
                    java.lang.Number r4 = (java.lang.Number) r4
                    float r4 = r4.floatValue()
                    float r4 = r4 - r7
                    float r4 = java.lang.Math.abs(r4)
                    int r5 = java.lang.Float.compare(r2, r4)
                    if (r5 <= 0) goto L_0x00a8
                    r1 = r3
                    r2 = r4
                L_0x00a8:
                    boolean r3 = r0.hasNext()
                    if (r3 != 0) goto L_0x0090
                    goto L_0x0082
                L_0x00af:
                    java.lang.Float r0 = (java.lang.Float) r0
                    if (r0 == 0) goto L_0x00b7
                    float r7 = r0.floatValue()
                L_0x00b7:
                    float r0 = r5
                    int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                    if (r0 != 0) goto L_0x00bf
                    r7 = 0
                    goto L_0x00c9
                L_0x00bf:
                    kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r0 = r6
                    java.lang.Float r7 = java.lang.Float.valueOf(r7)
                    r0.invoke(r7)
                    r7 = 1
                L_0x00c9:
                    java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.SliderKt$sliderSemantics$1.AnonymousClass1.invoke(float):java.lang.Boolean");
            }
        };
        KProperty[] kPropertyArr = OooO0OO.HISPj7KHQ7;
        ((cWbN6pumKk) oooO0Oo).OooO0Oo(Wja3o2vx62.OooO0o0(), new C1294HISPj7KHQ7((String) null, r1));
    }
}
