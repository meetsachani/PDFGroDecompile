package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.OooOOO;
import oOOO0O0O.OooooOo.C0950OooO0OO;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0992R7N8DF4OVS;
import oOOO0O0O.Oooooo.C1002OooO0o0;
import oOOO0O0O.Oooooo.C1012SJowARcXwM;
import oOOO0O0O.OoooooO.C1055OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;

final class LazyGridKt$rememberLazyGridMeasurePolicy$1$1 extends Lambda implements Function2<C1055OyIbF7L6XB, C1483HISPj7KHQ7, C1002OooO0o0> {
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ C0992R7N8DF4OVS $horizontalArrangement;
    final /* synthetic */ boolean $isVertical;
    final /* synthetic */ C1012SJowARcXwM $itemProvider;
    final /* synthetic */ OooOOO $overscrollEffect;
    final /* synthetic */ HISPj7KHQ7 $placementAnimator;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ Function2<C1491Wja3o2vx62, C1483HISPj7KHQ7, List<Integer>> $slotSizesSums;
    final /* synthetic */ SJowARcXwM $state;
    final /* synthetic */ C0950OooO0OO $verticalArrangement;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridKt$rememberLazyGridMeasurePolicy$1$1(boolean z, C0971OooOoO oooOoO, boolean z2, SJowARcXwM sJowARcXwM, C1012SJowARcXwM sJowARcXwM2, Function2<? super C1491Wja3o2vx62, ? super C1483HISPj7KHQ7, ? extends List<Integer>> function2, C0950OooO0OO oooO0OO, C0992R7N8DF4OVS r7n8df4ovs, HISPj7KHQ7 hISPj7KHQ7, OooOOO oooOOO) {
        super(2);
        this.$isVertical = z;
        this.$contentPadding = oooOoO;
        this.$reverseLayout = z2;
        this.$state = sJowARcXwM;
        this.$itemProvider = sJowARcXwM2;
        this.$slotSizesSums = function2;
        this.$verticalArrangement = oooO0OO;
        this.$horizontalArrangement = r7n8df4ovs;
        this.$placementAnimator = hISPj7KHQ7;
        this.$overscrollEffect = oooOOO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m101invoke0kLqBqw((C1055OyIbF7L6XB) obj, ((C1483HISPj7KHQ7) obj2).OooO0Oo());
    }

    /* JADX WARNING: Removed duplicated region for block: B:128:0x030b  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x0335  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x033d  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0346  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x034c  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0353  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0355  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x035c  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x035e  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x037c A[LOOP:5: B:156:0x037a->B:157:0x037c, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x0396  */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x047f  */
    /* JADX WARNING: Removed duplicated region for block: B:203:0x04bb  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x04be  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x04d7  */
    /* JADX WARNING: Removed duplicated region for block: B:209:0x04dc  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x059a  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x013f A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01a5 A[Catch:{ all -> 0x01b2, all -> 0x05aa }] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0201  */
    /* renamed from: invoke-0kLqBqw  reason: not valid java name */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.Oooooo.C1002OooO0o0 m101invoke0kLqBqw(oOOO0O0O.OoooooO.C1055OyIbF7L6XB r40, long r41) {
        /*
            r39 = this;
            r1 = r39
            r0 = r40
            r4 = r41
            java.lang.String r2 = "$this$null"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r2)
            boolean r2 = r1.$isVertical
            if (r2 == 0) goto L_0x0012
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Vertical
            goto L_0x0014
        L_0x0012:
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Horizontal
        L_0x0014:
            oOOO0O0O.o0OoooOo.C5505OooOOO0.o000oOoO(r4, r2)
            boolean r2 = r1.$isVertical
            if (r2 == 0) goto L_0x002f
            oOOO0O0O.OooooOo.OooOoO r2 = r1.$contentPadding
            r3 = r0
            oOOO0O0O.OoooooO.OooO00o r3 = (oOOO0O0O.OoooooO.C1047OooO00o) r3
            androidx.compose.ui.unit.LayoutDirection r6 = r3.getLayoutDirection()
            oOOO0O0O.OooooOo.OooOoOO r2 = (oOOO0O0O.OooooOo.C0973OooOoOO) r2
            float r2 = r2.Wja3o2vx62(r6)
            int r2 = r3.OooOo00(r2)
            goto L_0x0040
        L_0x002f:
            oOOO0O0O.OooooOo.OooOoO r2 = r1.$contentPadding
            r3 = r0
            oOOO0O0O.OoooooO.OooO00o r3 = (oOOO0O0O.OoooooO.C1047OooO00o) r3
            androidx.compose.ui.unit.LayoutDirection r6 = r3.getLayoutDirection()
            float r2 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOO0(r2, r6)
            int r2 = r3.OooOo00(r2)
        L_0x0040:
            boolean r3 = r1.$isVertical
            if (r3 == 0) goto L_0x0058
            oOOO0O0O.OooooOo.OooOoO r3 = r1.$contentPadding
            r6 = r0
            oOOO0O0O.OoooooO.OooO00o r6 = (oOOO0O0O.OoooooO.C1047OooO00o) r6
            androidx.compose.ui.unit.LayoutDirection r7 = r6.getLayoutDirection()
            oOOO0O0O.OooooOo.OooOoOO r3 = (oOOO0O0O.OooooOo.C0973OooOoOO) r3
            float r3 = r3.eyd3OXAZgV(r7)
            int r3 = r6.OooOo00(r3)
            goto L_0x0069
        L_0x0058:
            oOOO0O0O.OooooOo.OooOoO r3 = r1.$contentPadding
            r6 = r0
            oOOO0O0O.OoooooO.OooO00o r6 = (oOOO0O0O.OoooooO.C1047OooO00o) r6
            androidx.compose.ui.unit.LayoutDirection r7 = r6.getLayoutDirection()
            float r3 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooO(r3, r7)
            int r3 = r6.OooOo00(r3)
        L_0x0069:
            oOOO0O0O.OooooOo.OooOoO r6 = r1.$contentPadding
            oOOO0O0O.OooooOo.OooOoOO r6 = (oOOO0O0O.OooooOo.C0973OooOoOO) r6
            float r6 = r6.DxDJysLV5r()
            r7 = r0
            oOOO0O0O.OoooooO.OooO00o r7 = (oOOO0O0O.OoooooO.C1047OooO00o) r7
            int r6 = r7.OooOo00(r6)
            oOOO0O0O.OooooOo.OooOoO r9 = r1.$contentPadding
            oOOO0O0O.OooooOo.OooOoOO r9 = (oOOO0O0O.OooooOo.C0973OooOoOO) r9
            float r9 = r9.HISPj7KHQ7()
            int r9 = r7.OooOo00(r9)
            int r10 = r6 + r9
            int r11 = r2 + r3
            boolean r12 = r1.$isVertical
            if (r12 == 0) goto L_0x008e
            r13 = r10
            goto L_0x008f
        L_0x008e:
            r13 = r11
        L_0x008f:
            if (r12 == 0) goto L_0x0097
            boolean r14 = r1.$reverseLayout
            if (r14 != 0) goto L_0x0097
            r9 = r6
            goto L_0x00a7
        L_0x0097:
            if (r12 == 0) goto L_0x009e
            boolean r14 = r1.$reverseLayout
            if (r14 == 0) goto L_0x009e
            goto L_0x00a7
        L_0x009e:
            if (r12 != 0) goto L_0x00a6
            boolean r9 = r1.$reverseLayout
            if (r9 != 0) goto L_0x00a6
            r9 = r2
            goto L_0x00a7
        L_0x00a6:
            r9 = r3
        L_0x00a7:
            int r26 = r13 - r9
            int r3 = -r11
            int r12 = -r10
            long r12 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo(r3, r12, r4)
            androidx.compose.foundation.lazy.grid.SJowARcXwM r3 = r1.$state
            oOOO0O0O.Oooooo.SJowARcXwM r14 = r1.$itemProvider
            r3.OooOOOO(r14)
            oOOO0O0O.Oooooo.SJowARcXwM r3 = r1.$itemProvider
            androidx.compose.foundation.lazy.grid.Wja3o2vx62 r3 = (androidx.compose.foundation.lazy.grid.Wja3o2vx62) r3
            androidx.compose.foundation.lazy.grid.cWbN6pumKk r3 = r3.R7N8DF4OVS()
            kotlin.jvm.functions.Function2<oOOO0O0O.o000Ooo.Wja3o2vx62, oOOO0O0O.o000Ooo.HISPj7KHQ7, java.util.List<java.lang.Integer>> r14 = r1.$slotSizesSums
            oOOO0O0O.o000Ooo.HISPj7KHQ7 r15 = new oOOO0O0O.o000Ooo.HISPj7KHQ7
            r15.<init>(r4)
            java.lang.Object r14 = r14.invoke(r0, r15)
            r15 = r14
            java.util.List r15 = (java.util.List) r15
            int r14 = r15.size()
            r3.DxDJysLV5r(r14)
            androidx.compose.foundation.lazy.grid.SJowARcXwM r14 = r1.$state
            r14.OooO(r0)
            androidx.compose.foundation.lazy.grid.SJowARcXwM r14 = r1.$state
            int r8 = r15.size()
            r14.OooOO0o(r8)
            boolean r8 = r1.$isVertical
            java.lang.String r23 = "Required value was null."
            if (r8 == 0) goto L_0x00fa
            oOOO0O0O.OooooOo.OooO0OO r8 = r1.$verticalArrangement
            if (r8 == 0) goto L_0x00f0
            float r8 = r8.HISPj7KHQ7()
            goto L_0x0102
        L_0x00f0:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r23.toString()
            r0.<init>(r2)
            throw r0
        L_0x00fa:
            oOOO0O0O.OooooOo.R7N8DF4OVS r8 = r1.$horizontalArrangement
            if (r8 == 0) goto L_0x05b2
            float r8 = r8.HISPj7KHQ7()
        L_0x0102:
            int r8 = r7.OooOo00(r8)
            boolean r14 = r1.$isVertical
            r24 = r12
            r12 = 0
            if (r14 == 0) goto L_0x0118
            oOOO0O0O.OooooOo.R7N8DF4OVS r13 = r1.$horizontalArrangement
            if (r13 == 0) goto L_0x0116
            float r13 = r13.HISPj7KHQ7()
            goto L_0x0120
        L_0x0116:
            float r13 = (float) r12
            goto L_0x0120
        L_0x0118:
            oOOO0O0O.OooooOo.OooO0OO r13 = r1.$verticalArrangement
            if (r13 == 0) goto L_0x0116
            float r13 = r13.HISPj7KHQ7()
        L_0x0120:
            int r7 = r7.OooOo00(r13)
            oOOO0O0O.Oooooo.SJowARcXwM r13 = r1.$itemProvider
            androidx.compose.foundation.lazy.grid.Wja3o2vx62 r13 = (androidx.compose.foundation.lazy.grid.Wja3o2vx62) r13
            int r13 = r13.eyd3OXAZgV()
            boolean r14 = r1.$isVertical
            if (r14 == 0) goto L_0x0136
            int r14 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.SJowARcXwM(r41)
            int r14 = r14 - r10
            goto L_0x013b
        L_0x0136:
            int r14 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r41)
            int r14 = r14 - r11
        L_0x013b:
            boolean r12 = r1.$reverseLayout
            if (r12 == 0) goto L_0x014f
            if (r14 <= 0) goto L_0x0142
            goto L_0x014f
        L_0x0142:
            boolean r12 = r1.$isVertical
            if (r12 == 0) goto L_0x0147
            goto L_0x0148
        L_0x0147:
            int r2 = r2 + r14
        L_0x0148:
            if (r12 == 0) goto L_0x014b
            int r6 = r6 + r14
        L_0x014b:
            oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(r2, r6)
            goto L_0x0152
        L_0x014f:
            oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(r2, r6)
        L_0x0152:
            oOOO0O0O.Oooooo.OooOOO r12 = new oOOO0O0O.Oooooo.OooOOO
            oOOO0O0O.Oooooo.SJowARcXwM r2 = r1.$itemProvider
            com.moloco.sdk.acm.db.HISPj7KHQ7 r6 = new com.moloco.sdk.acm.db.HISPj7KHQ7
            r4 = 20
            r6.<init>(r4)
            r12.<init>(r2, r0, r8, r6)
            androidx.compose.foundation.lazy.grid.OyIbF7L6XB r6 = new androidx.compose.foundation.lazy.grid.OyIbF7L6XB
            boolean r2 = r1.$isVertical
            oOOO0O0O.Oooooo.OooO0OO r4 = new oOOO0O0O.Oooooo.OooO0OO
            r4.<init>(r2, r15, r0, r7)
            r5 = r14
            r14 = r6
            r27 = r15
            r15 = r2
            r16 = r27
            r17 = r7
            r18 = r13
            r19 = r8
            r20 = r12
            r21 = r3
            r22 = r4
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22)
            androidx.compose.foundation.lazy.grid.SJowARcXwM r2 = r1.$state
            androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$1 r4 = new androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$1
            r4.<init>(r3, r6)
            r2.OooOO0O(r4)
            androidx.compose.foundation.lazy.grid.SJowARcXwM r2 = r1.$state
            oOOO0O0O.o00oO0o.o000000 r4 = androidx.compose.runtime.snapshots.eyd3OXAZgV.threadSnapshot
            java.lang.Object r4 = r4.HISPj7KHQ7()
            oOOO0O0O.o000000.SJowARcXwM r4 = (oOOO0O0O.o000000.SJowARcXwM) r4
            r7 = 0
            r8 = 0
            oOOO0O0O.o000000.SJowARcXwM r4 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOO0(r4, r7, r8)
            oOOO0O0O.o000000.SJowARcXwM r7 = r4.OooO0OO()     // Catch:{ all -> 0x05ac }
            int r8 = r2.OooO00o()     // Catch:{ all -> 0x01b2 }
            if (r8 < r13) goto L_0x01b6
            if (r13 > 0) goto L_0x01a8
            goto L_0x01b6
        L_0x01a8:
            r8 = 1
            int r2 = r13 + -1
            int r2 = r3.eyd3OXAZgV(r2)     // Catch:{ all -> 0x01b2 }
            r8 = r2
            r14 = 0
            goto L_0x01c4
        L_0x01b2:
            r0 = move-exception
            r14 = r1
            goto L_0x05a6
        L_0x01b6:
            int r8 = r2.OooO00o()     // Catch:{ all -> 0x01b2 }
            int r3 = r3.eyd3OXAZgV(r8)     // Catch:{ all -> 0x01b2 }
            int r2 = r2.OooO0O0()     // Catch:{ all -> 0x01b2 }
            r14 = r2
            r8 = r3
        L_0x01c4:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x01b2 }
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r7)     // Catch:{ all -> 0x05ac }
            r4.DxDJysLV5r()
            int r31 = r27.size()
            androidx.compose.foundation.lazy.grid.SJowARcXwM r2 = r1.$state
            float r15 = r2.OooO0oO()
            boolean r7 = r1.$isVertical
            oOOO0O0O.OooooOo.OooO0OO r4 = r1.$verticalArrangement
            oOOO0O0O.OooooOo.R7N8DF4OVS r3 = r1.$horizontalArrangement
            boolean r2 = r1.$reverseLayout
            r16 = r12
            androidx.compose.foundation.lazy.grid.HISPj7KHQ7 r12 = r1.$placementAnimator
            androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$3 r1 = new androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$3
            r35 = r2
            r2 = r1
            r17 = r3
            r3 = r40
            r36 = r4
            r0 = r5
            r4 = r41
            r37 = r6
            r6 = r11
            r11 = r7
            r7 = r10
            r2.<init>(r3, r4, r6, r7)
            java.lang.String r2 = "placementAnimator"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r2)
            java.lang.String r2 = "Failed requirement."
            if (r9 < 0) goto L_0x059a
            if (r26 < 0) goto L_0x058e
            if (r13 > 0) goto L_0x0245
            oOOO0O0O.Oooooo.OooO0o0 r2 = new oOOO0O0O.Oooooo.OooO0o0
            int r3 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OooO0O0(r24)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OooO00o(r24)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$1 r5 = androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$1.INSTANCE
            java.lang.Object r1 = r1.invoke(r3, r4, r5)
            r19 = r1
            oOOO0O0O.o0000OO.OooOOO r19 = (oOOO0O0O.o0000OO.OooOOO) r19
            kotlin.collections.EmptyList r20 = kotlin.collections.EmptyList.INSTANCE
            int r1 = -r9
            int r22 = r0 + r26
            if (r11 == 0) goto L_0x022d
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
        L_0x022a:
            r25 = r0
            goto L_0x0230
        L_0x022d:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Horizontal
            goto L_0x022a
        L_0x0230:
            r16 = 0
            r17 = 0
            r15 = 0
            r18 = 0
            r23 = 0
            r14 = r2
            r21 = r1
            r24 = r35
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        L_0x0241:
            r14 = r39
            goto L_0x04f6
        L_0x0245:
            int r2 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r15)
            int r3 = r14 - r2
            if (r8 != 0) goto L_0x0251
            if (r3 >= 0) goto L_0x0251
            int r2 = r2 + r3
            r3 = 0
        L_0x0251:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            int r3 = r3 - r9
            int r14 = -r9
        L_0x0258:
            if (r3 >= 0) goto L_0x0270
            if (r8 <= 0) goto L_0x0270
            r4 = 1
            int r8 = r8 - r4
            r4 = r37
            oOOO0O0O.Oooooo.OooOOOO r5 = r4.Wja3o2vx62(r8)
            r6 = 0
            r10.add(r6, r5)
            int r5 = r5.DxDJysLV5r()
            int r3 = r3 + r5
            r37 = r4
            goto L_0x0258
        L_0x0270:
            r4 = r37
            if (r3 >= r14) goto L_0x0278
            int r2 = r2 + r3
            r3 = r2
            r2 = r14
            goto L_0x027d
        L_0x0278:
            r38 = r3
            r3 = r2
            r2 = r38
        L_0x027d:
            int r2 = r2 + r9
            int r22 = r0 + r26
            if (r22 >= 0) goto L_0x0284
            r5 = 0
            goto L_0x0286
        L_0x0284:
            r5 = r22
        L_0x0286:
            int r6 = -r2
            int r7 = r10.size()
            r41 = r2
            r18 = r8
            r2 = 0
        L_0x0290:
            if (r2 >= r7) goto L_0x02a5
            java.lang.Object r19 = r10.get(r2)
            oOOO0O0O.Oooooo.OooOOOO r19 = (oOOO0O0O.Oooooo.OooOOOO) r19
            r20 = 1
            int r18 = r18 + 1
            int r19 = r19.DxDJysLV5r()
            int r6 = r19 + r6
            int r2 = r2 + 1
            goto L_0x0290
        L_0x02a5:
            r2 = r41
            r7 = r18
        L_0x02a9:
            if (r6 <= r5) goto L_0x02b1
            boolean r18 = r10.isEmpty()
            if (r18 == 0) goto L_0x02bd
        L_0x02b1:
            r18 = r5
            oOOO0O0O.Oooooo.OooOOOO r5 = r4.Wja3o2vx62(r7)
            boolean r19 = r5.BsUTWEAMAI()
            if (r19 == 0) goto L_0x0534
        L_0x02bd:
            if (r6 >= r0) goto L_0x02e3
            int r5 = r0 - r6
            int r2 = r2 - r5
            int r6 = r6 + r5
        L_0x02c3:
            if (r2 >= r9) goto L_0x02db
            if (r8 <= 0) goto L_0x02db
            r7 = 1
            int r8 = r8 - r7
            oOOO0O0O.Oooooo.OooOOOO r7 = r4.Wja3o2vx62(r8)
            r37 = r4
            r4 = 0
            r10.add(r4, r7)
            int r4 = r7.DxDJysLV5r()
            int r2 = r2 + r4
            r4 = r37
            goto L_0x02c3
        L_0x02db:
            int r3 = r3 + r5
            if (r2 >= 0) goto L_0x02e3
            int r3 = r3 + r2
            int r6 = r6 + r2
            r8 = r6
            r2 = 0
            goto L_0x02e4
        L_0x02e3:
            r8 = r6
        L_0x02e4:
            int r4 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r15)
            int r4 = java.lang.Integer.signum(r4)
            int r5 = java.lang.Integer.signum(r3)
            if (r4 != r5) goto L_0x0302
            int r4 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r15)
            int r4 = java.lang.Math.abs(r4)
            int r5 = java.lang.Math.abs(r3)
            if (r4 < r5) goto L_0x0302
            float r3 = (float) r3
            r15 = r3
        L_0x0302:
            int r3 = -r2
            java.lang.Object r4 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r10)
            oOOO0O0O.Oooooo.OooOOOO r4 = (oOOO0O0O.Oooooo.OooOOOO) r4
            if (r9 <= 0) goto L_0x0330
            int r5 = r10.size()
            r6 = 0
        L_0x0310:
            if (r6 >= r5) goto L_0x0330
            java.lang.Object r7 = r10.get(r6)
            oOOO0O0O.Oooooo.OooOOOO r7 = (oOOO0O0O.Oooooo.OooOOOO) r7
            int r7 = r7.DxDJysLV5r()
            if (r2 == 0) goto L_0x0330
            if (r7 > r2) goto L_0x0330
            int r9 = oOOO0O0O.oO0oO0.OooOO0O.o00Oo0(r10)
            if (r6 == r9) goto L_0x0330
            int r2 = r2 - r7
            r4 = 1
            int r6 = r6 + r4
            java.lang.Object r4 = r10.get(r6)
            oOOO0O0O.Oooooo.OooOOOO r4 = (oOOO0O0O.Oooooo.OooOOOO) r4
            goto L_0x0310
        L_0x0330:
            r18 = r2
            r9 = r4
            if (r11 == 0) goto L_0x033d
            int r2 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r24)
            r7 = r2
            r4 = r24
            goto L_0x0344
        L_0x033d:
            r4 = r24
            int r2 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOOo(r8, r4)
            r7 = r2
        L_0x0344:
            if (r11 == 0) goto L_0x034c
            int r2 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOOo0(r8, r4)
        L_0x034a:
            r6 = r2
            goto L_0x0351
        L_0x034c:
            int r2 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.SJowARcXwM(r4)
            goto L_0x034a
        L_0x0351:
            if (r11 == 0) goto L_0x0355
            r5 = r6
            goto L_0x0356
        L_0x0355:
            r5 = r7
        L_0x0356:
            int r2 = java.lang.Math.min(r5, r0)
            if (r8 >= r2) goto L_0x035e
            r2 = 1
            goto L_0x035f
        L_0x035e:
            r2 = 0
        L_0x035f:
            if (r2 == 0) goto L_0x0370
            if (r3 != 0) goto L_0x0364
            goto L_0x0370
        L_0x0364:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0370:
            int r4 = r10.size()
            r19 = r0
            r20 = r3
            r0 = 0
            r3 = 0
        L_0x037a:
            if (r0 >= r4) goto L_0x038f
            java.lang.Object r21 = r10.get(r0)
            oOOO0O0O.Oooooo.OooOOOO r21 = (oOOO0O0O.Oooooo.OooOOOO) r21
            r41 = r4
            oOOO0O0O.Oooooo.OooOOO0[] r4 = r21.Wja3o2vx62()
            int r4 = r4.length
            int r3 = r3 + r4
            r4 = 1
            int r0 = r0 + r4
            r4 = r41
            goto L_0x037a
        L_0x038f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r3)
            if (r2 == 0) goto L_0x047f
            int r4 = r10.size()
            int[] r3 = new int[r4]
            r2 = 0
        L_0x039d:
            if (r2 >= r4) goto L_0x03c2
            if (r35 != 0) goto L_0x03a7
            r41 = r6
            r21 = 1
            r6 = r2
            goto L_0x03b1
        L_0x03a7:
            int r20 = r4 - r2
            r21 = 1
            int r20 = r20 + -1
            r41 = r6
            r6 = r20
        L_0x03b1:
            java.lang.Object r6 = r10.get(r6)
            oOOO0O0O.Oooooo.OooOOOO r6 = (oOOO0O0O.Oooooo.OooOOOO) r6
            int r6 = r6.eyd3OXAZgV()
            r3[r2] = r6
            int r2 = r2 + 1
            r6 = r41
            goto L_0x039d
        L_0x03c2:
            r41 = r6
            r21 = 1
            int[] r6 = new int[r4]
            r2 = 0
        L_0x03c9:
            if (r2 >= r4) goto L_0x03d2
            r20 = 0
            r6[r2] = r20
            int r2 = r2 + 1
            goto L_0x03c9
        L_0x03d2:
            if (r11 == 0) goto L_0x03f9
            r2 = r36
            if (r2 == 0) goto L_0x03ef
            r24 = r13
            r21 = r14
            r13 = r19
            r14 = r40
            r2.Wja3o2vx62(r14, r5, r3, r6)
            r14 = r41
            r20 = r4
            r17 = r5
            r19 = r6
            r41 = r9
            r9 = r7
            goto L_0x0420
        L_0x03ef:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r23.toString()
            r0.<init>(r1)
            throw r0
        L_0x03f9:
            r24 = r13
            r21 = r14
            r13 = r19
            r14 = r40
            if (r17 == 0) goto L_0x0475
            androidx.compose.ui.unit.LayoutDirection r19 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r2 = r17
            r17 = r3
            r3 = r5
            r20 = r4
            r4 = r17
            r17 = r5
            r5 = r19
            r14 = r41
            r19 = r6
            r6 = r40
            r41 = r9
            r9 = r7
            r7 = r19
            r2.eyd3OXAZgV(r3, r4, r5, r6, r7)
        L_0x0420:
            if (r35 == 0) goto L_0x0439
            oOOO0O0O.oO0oOOoO.SJowARcXwM r2 = oOOO0O0O.oO0oO0.C8179OooO0oO.o00oO0o(r19)
            int r3 = r2.DxDJysLV5r()
            int r4 = r2.HISPj7KHQ7()
            int r2 = r2.BsUTWEAMAI()
            int r2 = -r2
            oOOO0O0O.oO0oOOoO.R7N8DF4OVS r5 = new oOOO0O0O.oO0oOOoO.R7N8DF4OVS
            r5.<init>(r3, r4, r2)
            goto L_0x043d
        L_0x0439:
            oOOO0O0O.oO0oOOoO.SJowARcXwM r5 = oOOO0O0O.oO0oO0.C8179OooO0oO.o00oO0o(r19)
        L_0x043d:
            int r2 = r5.HISPj7KHQ7()
            int r3 = r5.DxDJysLV5r()
            int r4 = r5.BsUTWEAMAI()
            if (r4 <= 0) goto L_0x044d
            if (r2 <= r3) goto L_0x0451
        L_0x044d:
            if (r4 >= 0) goto L_0x04a7
            if (r3 > r2) goto L_0x04a7
        L_0x0451:
            r5 = r19[r2]
            if (r35 != 0) goto L_0x0457
            r6 = r2
            goto L_0x045b
        L_0x0457:
            int r6 = r20 - r2
            r7 = 1
            int r6 = r6 - r7
        L_0x045b:
            java.lang.Object r6 = r10.get(r6)
            oOOO0O0O.Oooooo.OooOOOO r6 = (oOOO0O0O.Oooooo.OooOOOO) r6
            if (r35 == 0) goto L_0x046a
            int r5 = r17 - r5
            int r7 = r6.eyd3OXAZgV()
            int r5 = r5 - r7
        L_0x046a:
            java.util.ArrayList r5 = r6.R7N8DF4OVS(r5, r9, r14)
            r0.addAll(r5)
            if (r2 == r3) goto L_0x04a7
            int r2 = r2 + r4
            goto L_0x0451
        L_0x0475:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r23.toString()
            r0.<init>(r1)
            throw r0
        L_0x047f:
            r41 = r9
            r24 = r13
            r21 = r14
            r13 = r19
            r14 = r6
            r9 = r7
            int r2 = r10.size()
            r3 = r20
            r4 = 0
        L_0x0490:
            if (r4 >= r2) goto L_0x04a7
            java.lang.Object r5 = r10.get(r4)
            oOOO0O0O.Oooooo.OooOOOO r5 = (oOOO0O0O.Oooooo.OooOOOO) r5
            java.util.ArrayList r6 = r5.R7N8DF4OVS(r3, r9, r14)
            r0.addAll(r6)
            int r5 = r5.DxDJysLV5r()
            int r3 = r3 + r5
            r5 = 1
            int r4 = r4 + r5
            goto L_0x0490
        L_0x04a7:
            int r2 = (int) r15
            r27 = r12
            r28 = r2
            r29 = r9
            r30 = r14
            r32 = r35
            r33 = r0
            r34 = r16
            r27.eyd3OXAZgV(r28, r29, r30, r31, r32, r33, r34)
            if (r8 <= r13) goto L_0x04be
            r17 = 1
            goto L_0x04c0
        L_0x04be:
            r17 = 0
        L_0x04c0:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r14)
            androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$3 r4 = new androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$3
            r4.<init>(r0)
            java.lang.Object r1 = r1.invoke(r2, r3, r4)
            r19 = r1
            oOOO0O0O.o0000OO.OooOOO r19 = (oOOO0O0O.o0000OO.OooOOO) r19
            if (r11 == 0) goto L_0x04dc
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
        L_0x04d9:
            r25 = r1
            goto L_0x04df
        L_0x04dc:
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            goto L_0x04d9
        L_0x04df:
            oOOO0O0O.Oooooo.OooO0o0 r2 = new oOOO0O0O.Oooooo.OooO0o0
            r1 = r21
            r14 = r2
            r3 = r15
            r15 = r41
            r16 = r18
            r18 = r3
            r20 = r0
            r23 = r24
            r24 = r35
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            goto L_0x0241
        L_0x04f6:
            androidx.compose.foundation.lazy.grid.SJowARcXwM r0 = r14.$state
            oOOO0O0O.Ooooo0o.OooOOO r1 = r14.$overscrollEffect
            r0.R7N8DF4OVS(r2)
            boolean r0 = r2.BsUTWEAMAI()
            oOOO0O0O.Oooooo.OooOOOO r3 = r2.cWbN6pumKk()
            r4 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            if (r3 == 0) goto L_0x0518
            oOOO0O0O.Oooooo.OooOOO0[] r3 = r3.Wja3o2vx62()
            if (r3 == 0) goto L_0x0518
            int r6 = r3.length
            if (r6 != 0) goto L_0x0516
            goto L_0x0518
        L_0x0516:
            r3 = r3[r4]
        L_0x0518:
            boolean r3 = r5.equals(r5)
            if (r3 == 0) goto L_0x0527
            int r3 = r2.SJowARcXwM()
            if (r3 == 0) goto L_0x0525
            goto L_0x0527
        L_0x0525:
            r3 = r4
            goto L_0x0528
        L_0x0527:
            r3 = 1
        L_0x0528:
            if (r0 != 0) goto L_0x052f
            if (r3 == 0) goto L_0x052d
            goto L_0x052f
        L_0x052d:
            r8 = r4
            goto L_0x0530
        L_0x052f:
            r8 = 1
        L_0x0530:
            r1.setEnabled(r8)
            return r2
        L_0x0534:
            r21 = r1
            r37 = r4
            r1 = r14
            r19 = r24
            r4 = 0
            r14 = r39
            r24 = r13
            r13 = r0
            r0 = r36
            int r25 = r5.DxDJysLV5r()
            int r6 = r25 + r6
            if (r6 > r1) goto L_0x0579
            oOOO0O0O.Oooooo.OooOOO0[] r4 = r5.Wja3o2vx62()
            r36 = r0
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            int r0 = r4.length
            if (r0 == 0) goto L_0x0571
            int r0 = r4.length
            r25 = 1
            int r0 = r0 + -1
            r0 = r4[r0]
            int r0 = r0.Wja3o2vx62()
            int r4 = r24 + -1
            if (r0 == r4) goto L_0x057b
            int r8 = r7 + 1
            int r0 = r5.DxDJysLV5r()
            int r2 = r2 - r0
        L_0x056f:
            r0 = 1
            goto L_0x057f
        L_0x0571:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "Array is empty."
            r0.<init>(r1)
            throw r0
        L_0x0579:
            r36 = r0
        L_0x057b:
            r10.add(r5)
            goto L_0x056f
        L_0x057f:
            int r7 = r7 + r0
            r14 = r1
            r0 = r13
            r5 = r18
            r1 = r21
            r13 = r24
            r4 = r37
            r24 = r19
            goto L_0x02a9
        L_0x058e:
            r14 = r39
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x059a:
            r14 = r39
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x05a6:
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r7)     // Catch:{ all -> 0x05aa }
            throw r0     // Catch:{ all -> 0x05aa }
        L_0x05aa:
            r0 = move-exception
            goto L_0x05ae
        L_0x05ac:
            r0 = move-exception
            r14 = r1
        L_0x05ae:
            r4.DxDJysLV5r()
            throw r0
        L_0x05b2:
            r14 = r1
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r23.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1.m101invoke0kLqBqw(oOOO0O0O.OoooooO.OyIbF7L6XB, long):oOOO0O0O.Oooooo.OooO0o0");
    }
}
