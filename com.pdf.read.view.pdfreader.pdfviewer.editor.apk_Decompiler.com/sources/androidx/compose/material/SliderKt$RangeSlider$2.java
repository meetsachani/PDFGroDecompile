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

final class SliderKt$RangeSlider$2 extends Lambda implements Function3<C0954OooO0oO, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ C2593OoooOoo $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $endInteractionSource;
    final /* synthetic */ Function0<Unit> $onValueChangeFinished;
    final /* synthetic */ o00000O $onValueChangeState;
    final /* synthetic */ C0933OooO0OO $startInteractionSource;
    final /* synthetic */ int $steps;
    final /* synthetic */ List<Float> $tickFractions;
    final /* synthetic */ C8295BsUTWEAMAI $valueRange;
    final /* synthetic */ C8295BsUTWEAMAI $values;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$RangeSlider$2(C8295BsUTWEAMAI bsUTWEAMAI, C8295BsUTWEAMAI bsUTWEAMAI2, int i, o00000O o00000o, C0933OooO0OO oooO0OO, C0933OooO0OO oooO0OO2, boolean z, List<Float> list, int i2, C2593OoooOoo ooooOoo, Function0<Unit> function0) {
        super(3);
        this.$valueRange = bsUTWEAMAI;
        this.$values = bsUTWEAMAI2;
        this.$$dirty = i;
        this.$onValueChangeState = o00000o;
        this.$startInteractionSource = oooO0OO;
        this.$endInteractionSource = oooO0OO2;
        this.$enabled = z;
        this.$tickFractions = list;
        this.$steps = i2;
        this.$colors = ooooOoo;
        this.$onValueChangeFinished = function0;
    }

    /* access modifiers changed from: private */
    public static final float invoke$scaleToOffset(C8295BsUTWEAMAI bsUTWEAMAI, Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, float f) {
        C8296DxDJysLV5r dxDJysLV5r = (C8296DxDJysLV5r) bsUTWEAMAI;
        return C0325Oooo0O0.OooO0Oo(((Number) dxDJysLV5r.eyd3OXAZgV()).floatValue(), ((Number) dxDJysLV5r.Wja3o2vx62()).floatValue(), f, ref$FloatRef.element, ref$FloatRef2.element);
    }

    /* access modifiers changed from: private */
    public static final C8295BsUTWEAMAI invoke$scaleToUserValue(Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, C8295BsUTWEAMAI bsUTWEAMAI, C8295BsUTWEAMAI bsUTWEAMAI2) {
        float f = ref$FloatRef.element;
        float f2 = ref$FloatRef2.element;
        C8296DxDJysLV5r dxDJysLV5r = (C8296DxDJysLV5r) bsUTWEAMAI;
        float floatValue = ((Number) dxDJysLV5r.eyd3OXAZgV()).floatValue();
        float floatValue2 = ((Number) dxDJysLV5r.Wja3o2vx62()).floatValue();
        int i = C0325Oooo0O0.HISPj7KHQ7;
        C8296DxDJysLV5r dxDJysLV5r2 = (C8296DxDJysLV5r) bsUTWEAMAI2;
        return new C8296DxDJysLV5r(C0325Oooo0O0.OooO0Oo(f, f2, ((Number) dxDJysLV5r2.eyd3OXAZgV()).floatValue(), floatValue, floatValue2), C0325Oooo0O0.OooO0Oo(f, f2, ((Number) dxDJysLV5r2.Wja3o2vx62()).floatValue(), floatValue, floatValue2));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((C0954OooO0oO) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v12, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v50, resolved type: androidx.compose.material.SliderKt$RangeSlider$2$onDrag$1$1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v104, resolved type: androidx.compose.material.SliderKt$RangeSlider$2$onDrag$1$1} */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x01d2, code lost:
        if (r2 == oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()) goto L_0x01d4;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.OooooOo.C0954OooO0oO r34, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r35, int r36) {
        /*
            r33 = this;
            r0 = r33
            r1 = r34
            r2 = 1
            java.lang.String r3 = "$this$BoxWithConstraints"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)
            r3 = r36 & 14
            if (r3 != 0) goto L_0x001e
            r3 = r35
            androidx.compose.runtime.DxDJysLV5r r3 = (androidx.compose.runtime.DxDJysLV5r) r3
            boolean r3 = r3.OooO0oO(r1)
            if (r3 == 0) goto L_0x001a
            r3 = 4
            goto L_0x001b
        L_0x001a:
            r3 = 2
        L_0x001b:
            r3 = r36 | r3
            goto L_0x0020
        L_0x001e:
            r3 = r36
        L_0x0020:
            r3 = r3 & 91
            r4 = 18
            if (r3 != r4) goto L_0x0036
            r3 = r35
            androidx.compose.runtime.DxDJysLV5r r3 = (androidx.compose.runtime.DxDJysLV5r) r3
            boolean r4 = r3.OoooO0()
            if (r4 != 0) goto L_0x0031
            goto L_0x0036
        L_0x0031:
            r3.o0OoOo0()
            goto L_0x0389
        L_0x0036:
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            r15 = r35
            androidx.compose.runtime.DxDJysLV5r r15 = (androidx.compose.runtime.DxDJysLV5r) r15
            java.lang.Object r3 = r15.OooOOOO(r3)
            androidx.compose.ui.unit.LayoutDirection r4 = androidx.compose.ui.unit.LayoutDirection.Rtl
            r11 = 0
            if (r3 != r4) goto L_0x004a
            r22 = r2
            goto L_0x004c
        L_0x004a:
            r22 = r11
        L_0x004c:
            oOOO0O0O.OooooOo.OooO0oo r1 = (oOOO0O0O.OooooOo.C0955OooO0oo) r1
            long r3 = r1.Wja3o2vx62()
            int r1 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r3)
            float r1 = (float) r1
            kotlin.jvm.internal.Ref$FloatRef r12 = new kotlin.jvm.internal.Ref$FloatRef
            r12.<init>()
            kotlin.jvm.internal.Ref$FloatRef r13 = new kotlin.jvm.internal.Ref$FloatRef
            r13.<init>()
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r3 = r15.OooOOOO(r3)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r3 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r3
            float r4 = androidx.compose.material.C0325Oooo0O0.OooO0OO()
            float r4 = r3.Oooo(r4)
            float r4 = r1 - r4
            r12.element = r4
            float r4 = androidx.compose.material.C0325Oooo0O0.OooO0OO()
            float r3 = r3.Oooo(r4)
            r13.element = r3
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r3 = r0.$values
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r4 = r0.$valueRange
            r14 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r15.o0ooOO0(r14)
            java.lang.Object r5 = r15.OooooOo()
            java.lang.Object r6 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            oOOO0O0O.o00oO0o.Oooo00o r7 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            if (r5 != r6) goto L_0x00b4
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r3 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r3
            java.lang.Comparable r3 = r3.eyd3OXAZgV()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r3 = invoke$scaleToOffset(r4, r13, r12, r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            androidx.compose.runtime.ParcelableSnapshotMutableState r5 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r3, r7)
            r15.o000000(r5)
        L_0x00b4:
            r15.OooOo(r11)
            r19 = r5
            oOOO0O0O.o00oO0o.Oooo0oO r19 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r19
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r3 = r0.$values
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r4 = r0.$valueRange
            r15.o0ooOO0(r14)
            java.lang.Object r5 = r15.OooooOo()
            java.lang.Object r6 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r5 != r6) goto L_0x00e7
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r3 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r3
            java.lang.Comparable r3 = r3.Wja3o2vx62()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r3 = invoke$scaleToOffset(r4, r13, r12, r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            androidx.compose.runtime.ParcelableSnapshotMutableState r5 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r3, r7)
            r15.o000000(r5)
        L_0x00e7:
            r15.OooOo(r11)
            r20 = r5
            oOOO0O0O.o00oO0o.Oooo0oO r20 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r20
            androidx.compose.material.SliderKt$RangeSlider$2$2 r4 = new androidx.compose.material.SliderKt$RangeSlider$2$2
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r3 = r0.$valueRange
            r4.<init>(r13, r12)
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r5 = r0.$valueRange
            float r3 = r13.element
            float r6 = r12.element
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r7 = new oOOO0O0O.oO0oOOoO.DxDJysLV5r
            r7.<init>(r3, r6)
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r3 = r0.$values
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r3 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r3
            java.lang.Comparable r3 = r3.eyd3OXAZgV()
            java.lang.Number r3 = (java.lang.Number) r3
            float r8 = r3.floatValue()
            int r3 = r0.$$dirty
            int r3 = r3 >> 9
            r3 = r3 & 112(0x70, float:1.57E-43)
            r10 = r3 | 3072(0xc00, float:4.305E-42)
            r6 = r7
            r7 = r19
            r9 = r15
            androidx.compose.material.C0325Oooo0O0.BsUTWEAMAI(r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.material.SliderKt$RangeSlider$2$3 r4 = new androidx.compose.material.SliderKt$RangeSlider$2$3
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r3 = r0.$valueRange
            r4.<init>(r13, r12)
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r5 = r0.$valueRange
            float r3 = r13.element
            float r6 = r12.element
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r7 = new oOOO0O0O.oO0oOOoO.DxDJysLV5r
            r7.<init>(r3, r6)
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r3 = r0.$values
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r3 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r3
            java.lang.Comparable r3 = r3.Wja3o2vx62()
            java.lang.Number r3 = (java.lang.Number) r3
            float r8 = r3.floatValue()
            int r3 = r0.$$dirty
            int r3 = r3 >> 9
            r3 = r3 & 112(0x70, float:1.57E-43)
            r10 = r3 | 3072(0xc00, float:4.305E-42)
            r6 = r7
            r7 = r20
            r9 = r15
            androidx.compose.material.C0325Oooo0O0.BsUTWEAMAI(r4, r5, r6, r7, r8, r9, r10)
            r3 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.Object r3 = oOOO0O0O.OoooOoo.C0810OooO0o.cWbN6pumKk(r15, r3, r14)
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r4) goto L_0x0163
            kotlin.coroutines.EmptyCoroutineContext r3 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r3 = oOOO0O0O.o00oO0o.C3017OooOo.SJowARcXwM(r3, r15)
            androidx.compose.runtime.R7N8DF4OVS r3 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.DxDJysLV5r(r3, r15)
        L_0x0163:
            r15.OooOo(r11)
            androidx.compose.runtime.R7N8DF4OVS r3 = (androidx.compose.runtime.R7N8DF4OVS) r3
            oOOO0O0O.oO0oOoO0.OooOo0 r30 = r3.eyd3OXAZgV()
            r15.OooOo(r11)
            androidx.compose.material.SliderKt$RangeSlider$2$gestureEndAction$1 r3 = new androidx.compose.material.SliderKt$RangeSlider$2$gestureEndAction$1
            java.util.List<java.lang.Float> r4 = r0.$tickFractions
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r0.$onValueChangeFinished
            oOOO0O0O.o00oO0o.o00000O r6 = r0.$onValueChangeState
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r7 = r0.$valueRange
            r23 = r3
            r24 = r19
            r25 = r20
            r26 = r4
            r27 = r13
            r28 = r12
            r29 = r5
            r31 = r6
            r32 = r7
            r23.<init>(r24, r25, r26, r27, r28, r29, r30, r31, r32)
            oOOO0O0O.o00oO0o.Oooo0oO r14 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r3, r15)
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r3 = r0.$valueRange
            float r4 = r13.element
            java.lang.Float r26 = java.lang.Float.valueOf(r4)
            float r4 = r12.element
            java.lang.Float r27 = java.lang.Float.valueOf(r4)
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r6 = r0.$values
            oOOO0O0O.o00oO0o.o00000O r9 = r0.$onValueChangeState
            r23 = r19
            r24 = r20
            r25 = r3
            r28 = r6
            r29 = r9
            java.lang.Object[] r3 = new java.lang.Object[]{r23, r24, r25, r26, r27, r28, r29}
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r10 = r0.$valueRange
            r4 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r15.o0ooOO0(r4)
            r4 = r11
            r5 = r4
        L_0x01bc:
            r7 = 7
            if (r4 >= r7) goto L_0x01c8
            r7 = r3[r4]
            boolean r7 = r15.OooO0oO(r7)
            r5 = r5 | r7
            int r4 = r4 + r2
            goto L_0x01bc
        L_0x01c8:
            java.lang.Object r2 = r15.OooooOo()
            if (r5 != 0) goto L_0x01d4
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r3) goto L_0x01e3
        L_0x01d4:
            androidx.compose.material.SliderKt$RangeSlider$2$onDrag$1$1 r2 = new androidx.compose.material.SliderKt$RangeSlider$2$onDrag$1$1
            r3 = r2
            r4 = r19
            r5 = r20
            r7 = r13
            r8 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r15.o000000(r2)
        L_0x01e3:
            r15.OooOo(r11)
            oOOO0O0O.o00oO0o.Oooo0oO r21 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r2, r15)
            oOOO0O0O.o000000o.OyIbF7L6XB r9 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            oOOO0O0O.OooooOO.OooO0OO r2 = r0.$startInteractionSource
            oOOO0O0O.OooooOO.OooO0OO r3 = r0.$endInteractionSource
            boolean r4 = r0.$enabled
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r5 = r0.$valueRange
            if (r4 == 0) goto L_0x0218
            java.lang.Float r4 = java.lang.Float.valueOf(r1)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r22)
            java.lang.Object[] r4 = new java.lang.Object[]{r2, r3, r4, r6, r5}
            androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1 r5 = new androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1
            r25 = 0
            r16 = r5
            r17 = r2
            r18 = r3
            r23 = r1
            r24 = r14
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25)
            oOOO0O0O.o000000o.OooO0O0 r1 = androidx.compose.ui.input.pointer.BsUTWEAMAI.DxDJysLV5r(r9, r4, r5)
            goto L_0x0219
        L_0x0218:
            r1 = r9
        L_0x0219:
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r2 = r0.$values
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r2 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r2
            java.lang.Comparable r2 = r2.eyd3OXAZgV()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r3 = r0.$valueRange
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r3 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r3
            java.lang.Comparable r3 = r3.eyd3OXAZgV()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r4 = r0.$values
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r4 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r4
            java.lang.Comparable r4 = r4.Wja3o2vx62()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r10 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo(r2, r3, r4)
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r2 = r0.$values
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r2 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r2
            java.lang.Comparable r2 = r2.Wja3o2vx62()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r3 = r0.$values
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r3 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r3
            java.lang.Comparable r3 = r3.eyd3OXAZgV()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r4 = r0.$valueRange
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r4 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r4
            java.lang.Comparable r4 = r4.Wja3o2vx62()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r14 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo(r2, r3, r4)
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r2 = r0.$valueRange
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r2 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r2
            java.lang.Comparable r2 = r2.eyd3OXAZgV()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r3 = r0.$valueRange
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r3 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r3
            java.lang.Comparable r3 = r3.Wja3o2vx62()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r16 = androidx.compose.material.C0325Oooo0O0.OooO0O0(r2, r3, r10)
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r2 = r0.$valueRange
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r2 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r2
            java.lang.Comparable r2 = r2.eyd3OXAZgV()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r3 = r0.$valueRange
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r3 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r3
            java.lang.Comparable r3 = r3.Wja3o2vx62()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r17 = androidx.compose.material.C0325Oooo0O0.OooO0O0(r2, r3, r14)
            java.util.List<java.lang.Float> r4 = r0.$tickFractions
            boolean r5 = r0.$enabled
            oOOO0O0O.o00oO0o.o00000O r2 = r0.$onValueChangeState
            java.lang.Float r3 = java.lang.Float.valueOf(r14)
            oOOO0O0O.o00oO0o.o00000O r6 = r0.$onValueChangeState
            r8 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r15.o0ooOO0(r8)
            boolean r2 = r15.OooO0oO(r2)
            boolean r3 = r15.OooO0oO(r3)
            r2 = r2 | r3
            java.lang.Object r3 = r15.OooooOo()
            if (r2 != 0) goto L_0x02dc
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r2) goto L_0x02e4
        L_0x02dc:
            androidx.compose.material.SliderKt$RangeSlider$2$startThumbSemantics$1$1 r3 = new androidx.compose.material.SliderKt$RangeSlider$2$startThumbSemantics$1$1
            r3.<init>(r6, r14)
            r15.o000000(r3)
        L_0x02e4:
            r15.OooOo(r11)
            r6 = r3
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r2 = r0.$valueRange
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r2 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r2
            java.lang.Comparable r2 = r2.eyd3OXAZgV()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r7 = new oOOO0O0O.oO0oOOoO.DxDJysLV5r
            r7.<init>(r2, r14)
            int r3 = r0.$steps
            r2 = r9
            r18 = r3
            r3 = r10
            r11 = r8
            r8 = r18
            oOOO0O0O.o000000o.OooO0O0 r18 = androidx.compose.material.C0325Oooo0O0.OooO0o0(r2, r3, r4, r5, r6, r7, r8)
            java.util.List<java.lang.Float> r4 = r0.$tickFractions
            boolean r5 = r0.$enabled
            oOOO0O0O.o00oO0o.o00000O r2 = r0.$onValueChangeState
            java.lang.Float r3 = java.lang.Float.valueOf(r10)
            oOOO0O0O.o00oO0o.o00000O r6 = r0.$onValueChangeState
            r15.o0ooOO0(r11)
            boolean r2 = r15.OooO0oO(r2)
            boolean r3 = r15.OooO0oO(r3)
            r2 = r2 | r3
            java.lang.Object r3 = r15.OooooOo()
            if (r2 != 0) goto L_0x0331
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r2) goto L_0x032f
            goto L_0x0331
        L_0x032f:
            r2 = 0
            goto L_0x033a
        L_0x0331:
            androidx.compose.material.SliderKt$RangeSlider$2$endThumbSemantics$1$1 r3 = new androidx.compose.material.SliderKt$RangeSlider$2$endThumbSemantics$1$1
            r3.<init>(r6, r10)
            r15.o000000(r3)
            goto L_0x032f
        L_0x033a:
            r15.OooOo(r2)
            r6 = r3
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r2 = r0.$valueRange
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r2 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r2
            java.lang.Comparable r2 = r2.Wja3o2vx62()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r7 = new oOOO0O0O.oO0oOOoO.DxDJysLV5r
            r7.<init>(r10, r2)
            int r8 = r0.$steps
            r2 = r9
            r3 = r14
            oOOO0O0O.o000000o.OooO0O0 r14 = androidx.compose.material.C0325Oooo0O0.OooO0o0(r2, r3, r4, r5, r6, r7, r8)
            boolean r4 = r0.$enabled
            java.util.List<java.lang.Float> r7 = r0.$tickFractions
            oOOO0O0O.o00Ooo.OoooOoo r8 = r0.$colors
            float r2 = r12.element
            float r3 = r13.element
            float r9 = r2 - r3
            oOOO0O0O.OooooOO.OooO0OO r10 = r0.$startInteractionSource
            oOOO0O0O.OooooOO.OooO0OO r11 = r0.$endInteractionSource
            int r2 = r0.$$dirty
            int r2 = r2 >> 9
            r3 = r2 & 14
            r5 = 14159872(0xd81000, float:1.9842207E-38)
            r3 = r3 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r5
            r2 = r2 | r3
            r3 = 0
            r5 = r16
            r6 = r17
            r12 = r1
            r13 = r18
            r16 = r2
            r17 = r3
            androidx.compose.material.C0325Oooo0O0.R7N8DF4OVS(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        L_0x0389:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.SliderKt$RangeSlider$2.invoke(oOOO0O0O.OooooOo.OooO0oO, oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
