package androidx.compose.material;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOo.C0954OooO0oO;
import oOOO0O0O.o00Ooo.C2593OoooOoo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI;
import oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r;

final class SliderKt$Slider$3 extends Lambda implements Function3<C0954OooO0oO, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ C2593OoooOoo $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ Function0<Unit> $onValueChangeFinished;
    final /* synthetic */ o00000O $onValueChangeState;
    final /* synthetic */ List<Float> $tickFractions;
    final /* synthetic */ float $value;
    final /* synthetic */ C8295BsUTWEAMAI $valueRange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$Slider$3(C8295BsUTWEAMAI bsUTWEAMAI, int i, float f, C0933OooO0OO oooO0OO, boolean z, List<Float> list, C2593OoooOoo ooooOoo, o00000O o00000o, Function0<Unit> function0) {
        super(3);
        this.$valueRange = bsUTWEAMAI;
        this.$$dirty = i;
        this.$value = f;
        this.$interactionSource = oooO0OO;
        this.$enabled = z;
        this.$tickFractions = list;
        this.$colors = ooooOoo;
        this.$onValueChangeState = o00000o;
        this.$onValueChangeFinished = function0;
    }

    /* access modifiers changed from: private */
    public static final float invoke$scaleToOffset(C8295BsUTWEAMAI bsUTWEAMAI, Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, float f) {
        C8296DxDJysLV5r dxDJysLV5r = (C8296DxDJysLV5r) bsUTWEAMAI;
        return C0325Oooo0O0.OooO0Oo(((Number) dxDJysLV5r.eyd3OXAZgV()).floatValue(), ((Number) dxDJysLV5r.Wja3o2vx62()).floatValue(), f, ref$FloatRef.element, ref$FloatRef2.element);
    }

    /* access modifiers changed from: private */
    public static final float invoke$scaleToUserValue(Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, C8295BsUTWEAMAI bsUTWEAMAI, float f) {
        C8296DxDJysLV5r dxDJysLV5r = (C8296DxDJysLV5r) bsUTWEAMAI;
        return C0325Oooo0O0.OooO0Oo(ref$FloatRef.element, ref$FloatRef2.element, f, ((Number) dxDJysLV5r.eyd3OXAZgV()).floatValue(), ((Number) dxDJysLV5r.Wja3o2vx62()).floatValue());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((C0954OooO0oO) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: kotlin.jvm.functions.Function3} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v9, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v13, resolved type: androidx.compose.material.SliderKt$sliderTapModifier$$inlined$debugInspectorInfo$1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: androidx.compose.material.SliderKt$sliderTapModifier$$inlined$debugInspectorInfo$1} */
    /* JADX WARNING: type inference failed for: r7v5, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.OooooOo.C0954OooO0oO r25, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r26, int r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            java.lang.String r2 = "$this$BoxWithConstraints"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            r2 = r27 & 14
            if (r2 != 0) goto L_0x001d
            r2 = r26
            androidx.compose.runtime.DxDJysLV5r r2 = (androidx.compose.runtime.DxDJysLV5r) r2
            boolean r2 = r2.OooO0oO(r1)
            if (r2 == 0) goto L_0x0019
            r2 = 4
            goto L_0x001a
        L_0x0019:
            r2 = 2
        L_0x001a:
            r2 = r27 | r2
            goto L_0x001f
        L_0x001d:
            r2 = r27
        L_0x001f:
            r2 = r2 & 91
            r3 = 18
            if (r2 != r3) goto L_0x0035
            r2 = r26
            androidx.compose.runtime.DxDJysLV5r r2 = (androidx.compose.runtime.DxDJysLV5r) r2
            boolean r3 = r2.OoooO0()
            if (r3 != 0) goto L_0x0030
            goto L_0x0035
        L_0x0030:
            r2.o0OoOo0()
            goto L_0x026a
        L_0x0035:
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            r10 = r26
            androidx.compose.runtime.DxDJysLV5r r10 = (androidx.compose.runtime.DxDJysLV5r) r10
            java.lang.Object r2 = r10.OooOOOO(r2)
            androidx.compose.ui.unit.LayoutDirection r3 = androidx.compose.ui.unit.LayoutDirection.Rtl
            r11 = 0
            if (r2 != r3) goto L_0x0048
            r2 = 1
            goto L_0x0049
        L_0x0048:
            r2 = r11
        L_0x0049:
            oOOO0O0O.OooooOo.OooO0oo r1 = (oOOO0O0O.OooooOo.C0955OooO0oo) r1
            long r3 = r1.Wja3o2vx62()
            int r1 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r3)
            float r1 = (float) r1
            kotlin.jvm.internal.Ref$FloatRef r15 = new kotlin.jvm.internal.Ref$FloatRef
            r15.<init>()
            kotlin.jvm.internal.Ref$FloatRef r14 = new kotlin.jvm.internal.Ref$FloatRef
            r14.<init>()
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r3 = r10.OooOOOO(r3)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r3 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r3
            float r4 = androidx.compose.material.C0325Oooo0O0.OooO0OO()
            float r4 = r3.Oooo(r4)
            float r4 = r1 - r4
            r5 = 0
            float r4 = java.lang.Math.max(r4, r5)
            r15.element = r4
            float r4 = androidx.compose.material.C0325Oooo0O0.OooO0OO()
            float r3 = r3.Oooo(r4)
            float r4 = r15.element
            float r3 = java.lang.Math.min(r3, r4)
            r14.element = r3
            r3 = 773894976(0x2e20b340, float:3.6538994E-11)
            r4 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            java.lang.Object r3 = oOOO0O0O.OoooOoo.C0810OooO0o.cWbN6pumKk(r10, r3, r4)
            java.lang.Object r6 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r6) goto L_0x00a3
            kotlin.coroutines.EmptyCoroutineContext r3 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r3 = oOOO0O0O.o00oO0o.C3017OooOo.SJowARcXwM(r3, r10)
            androidx.compose.runtime.R7N8DF4OVS r3 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.DxDJysLV5r(r3, r10)
        L_0x00a3:
            r10.OooOo(r11)
            androidx.compose.runtime.R7N8DF4OVS r3 = (androidx.compose.runtime.R7N8DF4OVS) r3
            oOOO0O0O.oO0oOoO0.OooOo0 r17 = r3.eyd3OXAZgV()
            r10.OooOo(r11)
            float r3 = r0.$value
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r6 = r0.$valueRange
            r10.o0ooOO0(r4)
            java.lang.Object r7 = r10.OooooOo()
            java.lang.Object r8 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            oOOO0O0O.o00oO0o.Oooo00o r9 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            if (r7 != r8) goto L_0x00d1
            float r3 = invoke$scaleToOffset(r6, r14, r15, r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            androidx.compose.runtime.ParcelableSnapshotMutableState r7 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r3, r9)
            r10.o000000(r7)
        L_0x00d1:
            r10.OooOo(r11)
            r21 = r7
            oOOO0O0O.o00oO0o.Oooo0oO r21 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r21
            r10.o0ooOO0(r4)
            java.lang.Object r3 = r10.OooooOo()
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r4) goto L_0x00f0
            java.lang.Float r3 = java.lang.Float.valueOf(r5)
            androidx.compose.runtime.ParcelableSnapshotMutableState r3 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r3, r9)
            r10.o000000(r3)
        L_0x00f0:
            r10.OooOo(r11)
            r22 = r3
            oOOO0O0O.o00oO0o.Oooo0oO r22 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r22
            float r3 = r14.element
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            float r4 = r15.element
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r9 = r0.$valueRange
            oOOO0O0O.o00oO0o.o00000O r8 = r0.$onValueChangeState
            r5 = 1618982084(0x607fb4c4, float:7.370227E19)
            r10.o0ooOO0(r5)
            boolean r3 = r10.OooO0oO(r3)
            boolean r4 = r10.OooO0oO(r4)
            r3 = r3 | r4
            boolean r4 = r10.OooO0oO(r9)
            r3 = r3 | r4
            java.lang.Object r4 = r10.OooooOo()
            if (r3 != 0) goto L_0x0127
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r4 != r3) goto L_0x013c
        L_0x0127:
            androidx.compose.material.Oooo0 r12 = new androidx.compose.material.Oooo0
            androidx.compose.material.SliderKt$Slider$3$draggableState$1$1 r13 = new androidx.compose.material.SliderKt$Slider$3$draggableState$1$1
            r3 = r13
            r4 = r21
            r5 = r22
            r6 = r14
            r7 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r12.<init>(r13)
            r10.o000000(r12)
            r4 = r12
        L_0x013c:
            r10.OooOo(r11)
            r23 = r4
            androidx.compose.material.Oooo0 r23 = (androidx.compose.material.Oooo0) r23
            androidx.compose.material.SliderKt$Slider$3$2 r3 = new androidx.compose.material.SliderKt$Slider$3$2
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r4 = r0.$valueRange
            r3.<init>(r14, r15)
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r4 = r0.$valueRange
            float r5 = r14.element
            float r6 = r15.element
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r7 = new oOOO0O0O.oO0oOOoO.DxDJysLV5r
            r7.<init>(r5, r6)
            float r8 = r0.$value
            int r5 = r0.$$dirty
            int r6 = r5 >> 9
            r6 = r6 & 112(0x70, float:1.57E-43)
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            int r5 = r5 << 12
            r9 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r9
            r9 = r6 | r5
            r5 = r7
            r6 = r21
            r7 = r8
            r8 = r10
            androidx.compose.material.C0325Oooo0O0.BsUTWEAMAI(r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.material.SliderKt$Slider$3$gestureEndAction$1 r3 = new androidx.compose.material.SliderKt$Slider$3$gestureEndAction$1
            java.util.List<java.lang.Float> r4 = r0.$tickFractions
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r0.$onValueChangeFinished
            r12 = r3
            r13 = r21
            r9 = r14
            r14 = r4
            r8 = r15
            r15 = r9
            r16 = r8
            r18 = r23
            r19 = r5
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            oOOO0O0O.o00oO0o.Oooo0oO r3 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r3, r10)
            oOOO0O0O.o000000o.OyIbF7L6XB r4 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            oOOO0O0O.OooooOO.OooO0OO r5 = r0.$interactionSource
            boolean r6 = r0.$enabled
            boolean r7 = androidx.compose.ui.platform.C0348OooO0Oo.eyd3OXAZgV()
            if (r7 == 0) goto L_0x01aa
            androidx.compose.material.SliderKt$sliderTapModifier$$inlined$debugInspectorInfo$1 r7 = new androidx.compose.material.SliderKt$sliderTapModifier$$inlined$debugInspectorInfo$1
            r12 = r7
            r13 = r23
            r14 = r5
            r15 = r1
            r16 = r2
            r17 = r21
            r18 = r3
            r19 = r22
            r20 = r6
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20)
            goto L_0x01ae
        L_0x01aa:
            kotlin.jvm.functions.Function1 r7 = androidx.compose.ui.platform.C0348OooO0Oo.HISPj7KHQ7()
        L_0x01ae:
            androidx.compose.material.SliderKt$sliderTapModifier$2 r15 = new androidx.compose.material.SliderKt$sliderTapModifier$2
            r12 = r15
            r13 = r6
            r14 = r23
            r6 = r15
            r15 = r5
            r16 = r1
            r17 = r2
            r18 = r22
            r19 = r21
            r20 = r3
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20)
            oOOO0O0O.o000000o.OooO0O0 r1 = androidx.compose.ui.Wja3o2vx62.HISPj7KHQ7(r4, r7, r6)
            androidx.compose.foundation.gestures.Orientation r4 = androidx.compose.foundation.gestures.Orientation.Horizontal
            boolean r7 = r23.cWbN6pumKk()
            boolean r5 = r0.$enabled
            oOOO0O0O.OooooOO.OooO0OO r6 = r0.$interactionSource
            r12 = 1157296644(0x44faf204, float:2007.563)
            r10.o0ooOO0(r12)
            boolean r12 = r10.OooO0oO(r3)
            java.lang.Object r13 = r10.OooooOo()
            if (r12 != 0) goto L_0x01e7
            java.lang.Object r12 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r13 != r12) goto L_0x01f0
        L_0x01e7:
            androidx.compose.material.SliderKt$Slider$3$drag$1$1 r13 = new androidx.compose.material.SliderKt$Slider$3$drag$1$1
            r12 = 0
            r13.<init>(r3, r12)
            r10.o000000(r13)
        L_0x01f0:
            r10.OooOo(r11)
            r11 = r13
            kotlin.jvm.functions.Function3 r11 = (kotlin.jvm.functions.Function3) r11
            r3 = r23
            r12 = r8
            r8 = r11
            r11 = r9
            r9 = r2
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.foundation.gestures.cWbN6pumKk.OyIbF7L6XB(r3, r4, r5, r6, r7, r8, r9)
            float r3 = r0.$value
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r4 = r0.$valueRange
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r4 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r4
            java.lang.Comparable r4 = r4.eyd3OXAZgV()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r5 = r0.$valueRange
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r5 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r5
            java.lang.Comparable r5 = r5.Wja3o2vx62()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r3 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo(r3, r4, r5)
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r4 = r0.$valueRange
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r4 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r4
            java.lang.Comparable r4 = r4.eyd3OXAZgV()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r5 = r0.$valueRange
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r5 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r5
            java.lang.Comparable r5 = r5.Wja3o2vx62()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r4 = androidx.compose.material.C0325Oooo0O0.OooO0O0(r4, r5, r3)
            boolean r3 = r0.$enabled
            java.util.List<java.lang.Float> r5 = r0.$tickFractions
            oOOO0O0O.o00Ooo.OoooOoo r6 = r0.$colors
            float r7 = r12.element
            float r8 = r11.element
            float r7 = r7 - r8
            oOOO0O0O.OooooOO.OooO0OO r8 = r0.$interactionSource
            oOOO0O0O.o000000o.OooO0O0 r9 = r1.OoooO0O(r2)
            int r1 = r0.$$dirty
            int r2 = r1 >> 9
            r2 = r2 & 14
            r2 = r2 | 512(0x200, float:7.175E-43)
            int r11 = r1 >> 15
            r11 = r11 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r11
            int r1 = r1 >> 6
            r11 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r11
            r11 = r2 | r1
            androidx.compose.material.C0325Oooo0O0.cWbN6pumKk(r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L_0x026a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.SliderKt$Slider$3.invoke(oOOO0O0O.OooooOo.OooO0oO, oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
