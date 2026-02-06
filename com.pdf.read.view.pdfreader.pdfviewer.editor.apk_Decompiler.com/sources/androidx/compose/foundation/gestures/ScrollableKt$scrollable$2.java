package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.OooOOO;
import oOOO0O0O.OooooO0.C0911OooO0OO;
import oOOO0O0O.OooooO0.C0918OooOO0O;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ScrollableKt$scrollable$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0911OooO0OO $flingBehavior;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ Orientation $orientation;
    final /* synthetic */ OooOOO $overscrollEffect;
    final /* synthetic */ boolean $reverseDirection;
    final /* synthetic */ C0918OooOO0O $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScrollableKt$scrollable$2(Orientation orientation, C0918OooOO0O oooOO0O, boolean z, C0933OooO0OO oooO0OO, C0911OooO0OO oooO0OO2, OooOOO oooOOO, boolean z2) {
        super(3);
        this.$orientation = orientation;
        this.$state = oooOO0O;
        this.$reverseDirection = z;
        this.$interactionSource = oooO0OO;
        this.$flingBehavior = oooO0OO2;
        this.$overscrollEffect = oooOOO;
        this.$enabled = z2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v1, resolved type: oOOO0O0O.o0000O0O.HISPj7KHQ7} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o000000o.OooO0O0 invoke(oOOO0O0O.o000000o.OooO0O0 r21, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r22, int r23) {
        /*
            r20 = this;
            r0 = r20
            java.lang.String r1 = "$this$composed"
            r2 = r21
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r1)
            r1 = r22
            androidx.compose.runtime.DxDJysLV5r r1 = (androidx.compose.runtime.DxDJysLV5r) r1
            r2 = -629830927(0xffffffffda758af1, float:-1.72785342E16)
            r1.o0ooOO0(r2)
            r2 = 773894976(0x2e20b340, float:3.6538994E-11)
            r1.o0ooOO0(r2)
            r2 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r1.o0ooOO0(r2)
            java.lang.Object r3 = r1.OooooOo()
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r4) goto L_0x0033
            kotlin.coroutines.EmptyCoroutineContext r3 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r3 = oOOO0O0O.o00oO0o.C3017OooOo.SJowARcXwM(r3, r1)
            androidx.compose.runtime.R7N8DF4OVS r3 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.DxDJysLV5r(r3, r1)
        L_0x0033:
            r4 = 0
            r1.OooOo(r4)
            androidx.compose.runtime.R7N8DF4OVS r3 = (androidx.compose.runtime.R7N8DF4OVS) r3
            oOOO0O0O.oO0oOoO0.OooOo0 r3 = r3.eyd3OXAZgV()
            r1.OooOo(r4)
            androidx.compose.foundation.gestures.Orientation r5 = r0.$orientation
            oOOO0O0O.OooooO0.OooOO0O r6 = r0.$state
            boolean r7 = r0.$reverseDirection
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.Object[] r5 = new java.lang.Object[]{r3, r5, r6, r7}
            androidx.compose.foundation.gestures.Orientation r6 = r0.$orientation
            oOOO0O0O.OooooO0.OooOO0O r7 = r0.$state
            boolean r8 = r0.$reverseDirection
            r9 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r1.o0ooOO0(r9)
            r9 = r4
            r10 = r9
        L_0x005c:
            r11 = 4
            if (r9 >= r11) goto L_0x0069
            r11 = r5[r9]
            boolean r11 = r1.OooO0oO(r11)
            r10 = r10 | r11
            int r9 = r9 + 1
            goto L_0x005c
        L_0x0069:
            java.lang.Object r5 = r1.OooooOo()
            if (r10 != 0) goto L_0x0075
            java.lang.Object r9 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r5 != r9) goto L_0x007d
        L_0x0075:
            androidx.compose.foundation.gestures.HISPj7KHQ7 r5 = new androidx.compose.foundation.gestures.HISPj7KHQ7
            r5.<init>(r3, r6, r7, r8)
            r1.o000000(r5)
        L_0x007d:
            r1.OooOo(r4)
            androidx.compose.foundation.gestures.HISPj7KHQ7 r5 = (androidx.compose.foundation.gestures.HISPj7KHQ7) r5
            oOOO0O0O.o000000o.OyIbF7L6XB r3 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            oOOO0O0O.o000000o.OooO0O0 r6 = androidx.compose.foundation.BsUTWEAMAI.HISPj7KHQ7()
            oOOO0O0O.o000000o.OooO0O0 r5 = r5.OooO0Oo()
            oOOO0O0O.o000000o.OooO0O0 r7 = r6.OoooO0O(r5)
            oOOO0O0O.OooooOO.OooO0OO r12 = r0.$interactionSource
            androidx.compose.foundation.gestures.Orientation r10 = r0.$orientation
            boolean r15 = r0.$reverseDirection
            oOOO0O0O.OooooO0.OooOO0O r5 = r0.$state
            oOOO0O0O.OooooO0.OooO0OO r6 = r0.$flingBehavior
            oOOO0O0O.Ooooo0o.OooOOO r8 = r0.$overscrollEffect
            boolean r11 = r0.$enabled
            int r9 = androidx.compose.foundation.gestures.OooO0OO.HISPj7KHQ7
            r9 = -2012025036(0xffffffff8812ef34, float:-4.421646E-34)
            r1.o0ooOO0(r9)
            r9 = -1730187034(0xffffffff98df70e6, float:-5.7758147E-24)
            r1.o0ooOO0(r9)
            if (r6 != 0) goto L_0x00b2
            androidx.compose.foundation.gestures.eyd3OXAZgV r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOoOO(r1)
        L_0x00b2:
            r18 = r6
            r1.OooOo(r4)
            r1.o0ooOO0(r2)
            java.lang.Object r6 = r1.OooooOo()
            java.lang.Object r9 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r6 != r9) goto L_0x00d2
            androidx.compose.ui.input.nestedscroll.HISPj7KHQ7 r6 = new androidx.compose.ui.input.nestedscroll.HISPj7KHQ7
            r6.<init>()
            oOOO0O0O.o00oO0o.Oooo00o r9 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            androidx.compose.runtime.ParcelableSnapshotMutableState r6 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r6, r9)
            r1.o000000(r6)
        L_0x00d2:
            r1.OooOo(r4)
            oOOO0O0O.o00oO0o.Oooo0oO r6 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r6
            androidx.compose.foundation.gestures.OooO0Oo r9 = new androidx.compose.foundation.gestures.OooO0Oo
            r13 = r9
            r14 = r10
            r16 = r6
            r17 = r5
            r19 = r8
            r13.<init>(r14, r15, r16, r17, r18, r19)
            oOOO0O0O.o00oO0o.Oooo0oO r5 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r9, r1)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r11)
            r9 = 1157296644(0x44faf204, float:2007.563)
            r1.o0ooOO0(r9)
            boolean r8 = r1.OooO0oO(r8)
            java.lang.Object r9 = r1.OooooOo()
            if (r8 != 0) goto L_0x0102
            java.lang.Object r8 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r9 != r8) goto L_0x010a
        L_0x0102:
            androidx.compose.foundation.gestures.OooO0O0 r9 = new androidx.compose.foundation.gestures.OooO0O0
            r9.<init>(r5, r11)
            r1.o000000(r9)
        L_0x010a:
            r1.OooOo(r4)
            r15 = r9
            oOOO0O0O.o0000O0O.HISPj7KHQ7 r15 = (oOOO0O0O.o0000O0O.HISPj7KHQ7) r15
            r1.o0ooOO0(r2)
            java.lang.Object r2 = r1.OooooOo()
            java.lang.Object r8 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r8) goto L_0x0125
            androidx.compose.foundation.gestures.OooO00o r2 = new androidx.compose.foundation.gestures.OooO00o
            r2.<init>(r5)
            r1.o000000(r2)
        L_0x0125:
            r1.OooOo(r4)
            androidx.compose.foundation.gestures.OooO00o r2 = (androidx.compose.foundation.gestures.OooO00o) r2
            r8 = -1485272842(0xffffffffa77888f6, float:-3.449116E-15)
            r1.o0ooOO0(r8)
            r1.OooOo(r4)
            oOOO0O0O.OooooO0.HISPj7KHQ7 r14 = oOOO0O0O.OooooO0.C0907HISPj7KHQ7.HISPj7KHQ7
            androidx.compose.foundation.gestures.ScrollableKt$pointerScrollable$1 r8 = new androidx.compose.foundation.gestures.ScrollableKt$pointerScrollable$1
            r8.<init>(r2)
            androidx.compose.foundation.gestures.ScrollableKt$pointerScrollable$2 r9 = androidx.compose.foundation.gestures.ScrollableKt$pointerScrollable$2.INSTANCE
            androidx.compose.foundation.gestures.ScrollableKt$pointerScrollable$3 r13 = new androidx.compose.foundation.gestures.ScrollableKt$pointerScrollable$3
            r13.<init>(r5)
            androidx.compose.foundation.gestures.ScrollableKt$pointerScrollable$4 r2 = new androidx.compose.foundation.gestures.ScrollableKt$pointerScrollable$4
            r4 = 0
            r2.<init>(r6, r5, r4)
            r22 = r3
            androidx.compose.foundation.gestures.DraggableKt$draggable$6 r3 = new androidx.compose.foundation.gestures.DraggableKt$draggable$6
            r3.<init>(r4)
            r16 = 0
            r0 = r14
            r14 = r3
            r3 = r15
            r15 = r2
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.foundation.gestures.cWbN6pumKk.SJowARcXwM(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            androidx.compose.foundation.gestures.ScrollableKt$mouseWheelScroll$1 r7 = new androidx.compose.foundation.gestures.ScrollableKt$mouseWheelScroll$1
            r7.<init>(r0, r5, r4)
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.ui.input.pointer.BsUTWEAMAI.Wja3o2vx62(r2, r5, r0, r7)
            java.lang.Object r2 = r6.getValue()
            androidx.compose.ui.input.nestedscroll.HISPj7KHQ7 r2 = (androidx.compose.ui.input.nestedscroll.HISPj7KHQ7) r2
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.ui.input.nestedscroll.Wja3o2vx62.HISPj7KHQ7(r0, r3, r2)
            r2 = 0
            r1.OooOo(r2)
            r3 = r20
            boolean r4 = r3.$enabled
            if (r4 == 0) goto L_0x0178
            oOOO0O0O.OooooO0.OooO0Oo r4 = oOOO0O0O.OooooO0.C0912OooO0Oo.o0000OO0
            goto L_0x017a
        L_0x0178:
            r4 = r22
        L_0x017a:
            oOOO0O0O.o000000o.OooO0O0 r0 = r0.OoooO0O(r4)
            r1.OooOo(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollableKt$scrollable$2.invoke(oOOO0O0O.o000000o.OooO0O0, oOOO0O0O.o00oO0o.cWbN6pumKk, int):oOOO0O0O.o000000o.OooO0O0");
    }
}
