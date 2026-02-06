package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.OooOOO;
import oOOO0O0O.OooooOo.C0950OooO0OO;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0992R7N8DF4OVS;
import oOOO0O0O.Oooooo0.C1023OooO0Oo;
import oOOO0O0O.Oooooo0.C1026OooO0oO;
import oOOO0O0O.Oooooo0.C1042cWbN6pumKk;
import oOOO0O0O.OoooooO.C1055OyIbF7L6XB;
import oOOO0O0O.o000000o.C1080Wja3o2vx62;
import oOOO0O0O.o000000o.eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;

final class LazyListKt$rememberLazyListMeasurePolicy$1$1 extends Lambda implements Function2<C1055OyIbF7L6XB, C1483HISPj7KHQ7, C1026OooO0oO> {
    final /* synthetic */ C1042cWbN6pumKk $beyondBoundsInfo;
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ C1080Wja3o2vx62 $horizontalAlignment;
    final /* synthetic */ C0992R7N8DF4OVS $horizontalArrangement;
    final /* synthetic */ boolean $isVertical;
    final /* synthetic */ C1023OooO0Oo $itemProvider;
    final /* synthetic */ OooOOO $overscrollEffect;
    final /* synthetic */ eyd3OXAZgV $placementAnimator;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ R7N8DF4OVS $state;
    final /* synthetic */ eyd3OXAZgV $verticalAlignment;
    final /* synthetic */ C0950OooO0OO $verticalArrangement;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyListKt$rememberLazyListMeasurePolicy$1$1(boolean z, C0971OooOoO oooOoO, boolean z2, R7N8DF4OVS r7n8df4ovs, C1023OooO0Oo oooO0Oo, C0950OooO0OO oooO0OO, C0992R7N8DF4OVS r7n8df4ovs2, eyd3OXAZgV eyd3oxazgv, C1042cWbN6pumKk cwbn6pumkk, C1080Wja3o2vx62 wja3o2vx62, eyd3OXAZgV eyd3oxazgv2, OooOOO oooOOO) {
        super(2);
        this.$isVertical = z;
        this.$contentPadding = oooOoO;
        this.$reverseLayout = z2;
        this.$state = r7n8df4ovs;
        this.$itemProvider = oooO0Oo;
        this.$verticalArrangement = oooO0OO;
        this.$horizontalArrangement = r7n8df4ovs2;
        this.$placementAnimator = eyd3oxazgv;
        this.$beyondBoundsInfo = cwbn6pumkk;
        this.$horizontalAlignment = wja3o2vx62;
        this.$verticalAlignment = eyd3oxazgv2;
        this.$overscrollEffect = oooOOO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m94invoke0kLqBqw((C1055OyIbF7L6XB) obj, ((C1483HISPj7KHQ7) obj2).OooO0Oo());
    }

    /* JADX WARNING: Removed duplicated region for block: B:134:0x0330  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x036c  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0386  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x0388  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x038b  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x038f  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x039a  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x039c  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x03a3  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x03a5  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x03ac  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x03ae  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x03b1 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x03db  */
    /* JADX WARNING: Removed duplicated region for block: B:218:0x04b5  */
    /* JADX WARNING: Removed duplicated region for block: B:229:0x0521  */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x0598  */
    /* JADX WARNING: Removed duplicated region for block: B:249:0x059b  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x05b7  */
    /* JADX WARNING: Removed duplicated region for block: B:253:0x05bb  */
    /* JADX WARNING: Removed duplicated region for block: B:263:0x05ff  */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x0602  */
    /* renamed from: invoke-0kLqBqw  reason: not valid java name */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.Oooooo0.C1026OooO0oO m94invoke0kLqBqw(oOOO0O0O.OoooooO.C1055OyIbF7L6XB r35, long r36) {
        /*
            r34 = this;
            r1 = r34
            r0 = r35
            r9 = r36
            java.lang.String r2 = "$this$null"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r2)
            boolean r2 = r1.$isVertical
            if (r2 == 0) goto L_0x0012
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Vertical
            goto L_0x0014
        L_0x0012:
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Horizontal
        L_0x0014:
            oOOO0O0O.o0OoooOo.C5505OooOOO0.o000oOoO(r9, r2)
            boolean r2 = r1.$isVertical
            if (r2 == 0) goto L_0x002f
            oOOO0O0O.OooooOo.OooOoO r2 = r1.$contentPadding
            r3 = r0
            oOOO0O0O.OoooooO.OooO00o r3 = (oOOO0O0O.OoooooO.C1047OooO00o) r3
            androidx.compose.ui.unit.LayoutDirection r4 = r3.getLayoutDirection()
            oOOO0O0O.OooooOo.OooOoOO r2 = (oOOO0O0O.OooooOo.C0973OooOoOO) r2
            float r2 = r2.Wja3o2vx62(r4)
            int r2 = r3.OooOo00(r2)
            goto L_0x0040
        L_0x002f:
            oOOO0O0O.OooooOo.OooOoO r2 = r1.$contentPadding
            r3 = r0
            oOOO0O0O.OoooooO.OooO00o r3 = (oOOO0O0O.OoooooO.C1047OooO00o) r3
            androidx.compose.ui.unit.LayoutDirection r4 = r3.getLayoutDirection()
            float r2 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOO0(r2, r4)
            int r2 = r3.OooOo00(r2)
        L_0x0040:
            boolean r3 = r1.$isVertical
            if (r3 == 0) goto L_0x0058
            oOOO0O0O.OooooOo.OooOoO r3 = r1.$contentPadding
            r4 = r0
            oOOO0O0O.OoooooO.OooO00o r4 = (oOOO0O0O.OoooooO.C1047OooO00o) r4
            androidx.compose.ui.unit.LayoutDirection r5 = r4.getLayoutDirection()
            oOOO0O0O.OooooOo.OooOoOO r3 = (oOOO0O0O.OooooOo.C0973OooOoOO) r3
            float r3 = r3.eyd3OXAZgV(r5)
            int r3 = r4.OooOo00(r3)
            goto L_0x0069
        L_0x0058:
            oOOO0O0O.OooooOo.OooOoO r3 = r1.$contentPadding
            r4 = r0
            oOOO0O0O.OoooooO.OooO00o r4 = (oOOO0O0O.OoooooO.C1047OooO00o) r4
            androidx.compose.ui.unit.LayoutDirection r5 = r4.getLayoutDirection()
            float r3 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooO(r3, r5)
            int r3 = r4.OooOo00(r3)
        L_0x0069:
            oOOO0O0O.OooooOo.OooOoO r4 = r1.$contentPadding
            oOOO0O0O.OooooOo.OooOoOO r4 = (oOOO0O0O.OooooOo.C0973OooOoOO) r4
            float r4 = r4.DxDJysLV5r()
            r5 = r0
            oOOO0O0O.OoooooO.OooO00o r5 = (oOOO0O0O.OoooooO.C1047OooO00o) r5
            int r4 = r5.OooOo00(r4)
            oOOO0O0O.OooooOo.OooOoO r6 = r1.$contentPadding
            oOOO0O0O.OooooOo.OooOoOO r6 = (oOOO0O0O.OooooOo.C0973OooOoOO) r6
            float r6 = r6.HISPj7KHQ7()
            int r6 = r5.OooOo00(r6)
            int r12 = r4 + r6
            int r13 = r2 + r3
            boolean r7 = r1.$isVertical
            if (r7 == 0) goto L_0x008e
            r8 = r12
            goto L_0x008f
        L_0x008e:
            r8 = r13
        L_0x008f:
            if (r7 == 0) goto L_0x0097
            boolean r14 = r1.$reverseLayout
            if (r14 != 0) goto L_0x0097
            r14 = r4
            goto L_0x00a8
        L_0x0097:
            if (r7 == 0) goto L_0x009f
            boolean r14 = r1.$reverseLayout
            if (r14 == 0) goto L_0x009f
            r14 = r6
            goto L_0x00a8
        L_0x009f:
            if (r7 != 0) goto L_0x00a7
            boolean r6 = r1.$reverseLayout
            if (r6 != 0) goto L_0x00a7
            r14 = r2
            goto L_0x00a8
        L_0x00a7:
            r14 = r3
        L_0x00a8:
            int r27 = r8 - r14
            int r3 = -r13
            int r6 = -r12
            long r7 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo(r3, r6, r9)
            androidx.compose.foundation.lazy.R7N8DF4OVS r3 = r1.$state
            oOOO0O0O.Oooooo0.OooO0Oo r6 = r1.$itemProvider
            r3.OooOOO(r6)
            androidx.compose.foundation.lazy.R7N8DF4OVS r3 = r1.$state
            r3.OooOO0(r0)
            oOOO0O0O.Oooooo0.OooO0Oo r3 = r1.$itemProvider
            androidx.compose.foundation.lazy.DxDJysLV5r r3 = (androidx.compose.foundation.lazy.DxDJysLV5r) r3
            oOOO0O0O.Oooooo0.BsUTWEAMAI r3 = r3.cWbN6pumKk()
            int r6 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r7)
            float r6 = r5.Oooo0o0(r6)
            r3.Wja3o2vx62(r6)
            oOOO0O0O.Oooooo0.OooO0Oo r3 = r1.$itemProvider
            androidx.compose.foundation.lazy.DxDJysLV5r r3 = (androidx.compose.foundation.lazy.DxDJysLV5r) r3
            oOOO0O0O.Oooooo0.BsUTWEAMAI r3 = r3.cWbN6pumKk()
            int r6 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.SJowARcXwM(r7)
            float r6 = r5.Oooo0o0(r6)
            r3.HISPj7KHQ7(r6)
            boolean r3 = r1.$isVertical
            java.lang.String r15 = "Required value was null."
            if (r3 == 0) goto L_0x00fb
            oOOO0O0O.OooooOo.OooO0OO r3 = r1.$verticalArrangement
            if (r3 == 0) goto L_0x00f1
            float r3 = r3.HISPj7KHQ7()
            goto L_0x0103
        L_0x00f1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r15.toString()
            r0.<init>(r2)
            throw r0
        L_0x00fb:
            oOOO0O0O.OooooOo.R7N8DF4OVS r3 = r1.$horizontalArrangement
            if (r3 == 0) goto L_0x0667
            float r3 = r3.HISPj7KHQ7()
        L_0x0103:
            r5.OooOo00(r3)
            oOOO0O0O.Oooooo0.OooO0Oo r3 = r1.$itemProvider
            androidx.compose.foundation.lazy.DxDJysLV5r r3 = (androidx.compose.foundation.lazy.DxDJysLV5r) r3
            int r6 = r3.eyd3OXAZgV()
            boolean r3 = r1.$isVertical
            if (r3 == 0) goto L_0x0119
            int r3 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.SJowARcXwM(r36)
            int r3 = r3 - r12
        L_0x0117:
            r5 = r3
            goto L_0x011f
        L_0x0119:
            int r3 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r36)
            int r3 = r3 - r13
            goto L_0x0117
        L_0x011f:
            boolean r3 = r1.$reverseLayout
            if (r3 == 0) goto L_0x0133
            if (r5 <= 0) goto L_0x0126
            goto L_0x0133
        L_0x0126:
            boolean r3 = r1.$isVertical
            if (r3 == 0) goto L_0x012b
            goto L_0x012c
        L_0x012b:
            int r2 = r2 + r5
        L_0x012c:
            if (r3 == 0) goto L_0x012f
            int r4 = r4 + r5
        L_0x012f:
            oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(r2, r4)
            goto L_0x0136
        L_0x0133:
            oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(r2, r4)
        L_0x0136:
            oOOO0O0O.Oooooo0.OooOOo0 r3 = new oOOO0O0O.Oooooo0.OooOOo0
            boolean r4 = r1.$isVertical
            oOOO0O0O.Oooooo0.OooO0Oo r2 = r1.$itemProvider
            com.moloco.sdk.acm.db.HISPj7KHQ7 r11 = new com.moloco.sdk.acm.db.HISPj7KHQ7
            r16 = r2
            r2 = 21
            r11.<init>(r2)
            r2 = r3
            r22 = r3
            r17 = r4
            r3 = r7
            r9 = r5
            r5 = r17
            r10 = r6
            r6 = r16
            r16 = r7
            r7 = r35
            r8 = r11
            r2.<init>(r3, r5, r6, r7, r8)
            androidx.compose.foundation.lazy.R7N8DF4OVS r2 = r1.$state
            long r3 = r22.Wja3o2vx62()
            r2.OooOO0o(r3)
            androidx.compose.foundation.lazy.R7N8DF4OVS r2 = r1.$state
            oOOO0O0O.o00oO0o.o000000 r3 = androidx.compose.runtime.snapshots.eyd3OXAZgV.threadSnapshot
            java.lang.Object r3 = r3.HISPj7KHQ7()
            oOOO0O0O.o000000.SJowARcXwM r3 = (oOOO0O0O.o000000.SJowARcXwM) r3
            r8 = 0
            r11 = 0
            oOOO0O0O.o000000.SJowARcXwM r3 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOO0(r3, r8, r11)
            oOOO0O0O.o000000.SJowARcXwM r4 = r3.OooO0OO()     // Catch:{ all -> 0x0662 }
            int r7 = r2.OooO00o()     // Catch:{ all -> 0x065d }
            int r18 = r2.OooO0O0()     // Catch:{ all -> 0x065d }
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x065d }
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r4)     // Catch:{ all -> 0x0662 }
            r3.DxDJysLV5r()
            androidx.compose.foundation.lazy.R7N8DF4OVS r2 = r1.$state
            float r19 = r2.OooO0oo()
            boolean r6 = r1.$isVertical
            oOOO0O0O.Oooooo0.OooO0Oo r2 = r1.$itemProvider
            androidx.compose.foundation.lazy.DxDJysLV5r r2 = (androidx.compose.foundation.lazy.DxDJysLV5r) r2
            java.util.List r4 = r2.R7N8DF4OVS()
            oOOO0O0O.OooooOo.OooO0OO r5 = r1.$verticalArrangement
            oOOO0O0O.OooooOo.R7N8DF4OVS r3 = r1.$horizontalArrangement
            boolean r2 = r1.$reverseLayout
            androidx.compose.foundation.lazy.eyd3OXAZgV r11 = r1.$placementAnimator
            oOOO0O0O.Oooooo0.cWbN6pumKk r8 = r1.$beyondBoundsInfo
            androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$2 r1 = new androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$2
            r25 = r2
            r2 = r1
            r20 = r3
            r3 = r35
            r0 = r5
            r21 = r15
            r15 = r4
            r4 = r36
            r24 = r6
            r6 = r13
            r13 = r7
            r7 = r12
            r2.<init>(r3, r4, r6, r7)
            java.lang.String r2 = "headerIndexes"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r2)
            java.lang.String r2 = "placementAnimator"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r2)
            java.lang.String r2 = "beyondBoundsInfo"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r2)
            java.lang.String r2 = "Failed requirement."
            if (r14 < 0) goto L_0x0651
            if (r27 < 0) goto L_0x0645
            if (r10 > 0) goto L_0x0212
            oOOO0O0O.Oooooo0.OooO0oO r0 = new oOOO0O0O.Oooooo0.OooO0oO
            int r2 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OooO0O0(r16)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OooO00o(r16)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$1 r4 = androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$1.INSTANCE
            java.lang.Object r1 = r1.invoke(r2, r3, r4)
            r20 = r1
            oOOO0O0O.o0000OO.OooOOO r20 = (oOOO0O0O.o0000OO.OooOOO) r20
            kotlin.collections.EmptyList r21 = kotlin.collections.EmptyList.INSTANCE
            int r1 = -r14
            int r23 = r9 + r27
            if (r24 == 0) goto L_0x01f8
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Vertical
        L_0x01f5:
            r26 = r2
            goto L_0x01fb
        L_0x01f8:
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Horizontal
            goto L_0x01f5
        L_0x01fb:
            r17 = 0
            r18 = 0
            r16 = 0
            r19 = 0
            r24 = 0
            r15 = r0
            r22 = r1
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r1 = r34
            r3 = 1
            r29 = 0
            goto L_0x061b
        L_0x0212:
            if (r13 < r10) goto L_0x021a
            r3 = 1
            int r7 = r10 + -1
            r18 = 0
            goto L_0x021b
        L_0x021a:
            r7 = r13
        L_0x021b:
            int r3 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r19)
            int r18 = r18 - r3
            if (r7 != 0) goto L_0x0229
            if (r18 >= 0) goto L_0x0229
            int r3 = r3 + r18
            r18 = 0
        L_0x0229:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            int r4 = r18 - r14
            int r13 = -r14
            if (r4 >= 0) goto L_0x0235
            if (r7 > 0) goto L_0x0238
        L_0x0235:
            r6 = r22
            goto L_0x0241
        L_0x0238:
            r5 = 1
            int r7 = r7 - r5
            r6 = r22
            r6.HISPj7KHQ7(r7)
            r0 = 0
            throw r0
        L_0x0241:
            if (r4 >= r13) goto L_0x0245
            int r3 = r3 + r4
            r4 = r13
        L_0x0245:
            int r4 = r4 + r14
            int r26 = r9 + r27
            r36 = r13
            if (r26 >= 0) goto L_0x024e
            r5 = 0
            goto L_0x0250
        L_0x024e:
            r5 = r26
        L_0x0250:
            int r13 = -r4
            r18 = r13
            int r13 = r12.size()
            r30 = r1
            r22 = r15
            r1 = r18
            r15 = r7
            r18 = r11
            r11 = 0
        L_0x0261:
            if (r11 >= r13) goto L_0x0276
            java.lang.Object r31 = r12.get(r11)
            oOOO0O0O.Oooooo0.OooOOOo r31 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r31
            r28 = 1
            int r15 = r15 + 1
            int r31 = r31.DxDJysLV5r()
            int r1 = r31 + r1
            int r11 = r11 + 1
            goto L_0x0261
        L_0x0276:
            if (r1 <= r5) goto L_0x027e
            boolean r5 = r12.isEmpty()
            if (r5 == 0) goto L_0x0280
        L_0x027e:
            if (r15 < r10) goto L_0x063d
        L_0x0280:
            if (r1 >= r9) goto L_0x0298
            int r5 = r9 - r1
            int r4 = r4 - r5
            int r1 = r1 + r5
            if (r4 >= r14) goto L_0x0292
            if (r7 > 0) goto L_0x028b
            goto L_0x0292
        L_0x028b:
            r11 = 1
            int r7 = r7 - r11
            r6.HISPj7KHQ7(r7)
            r0 = 0
            throw r0
        L_0x0292:
            int r3 = r3 + r5
            if (r4 >= 0) goto L_0x0298
            int r3 = r3 + r4
            int r1 = r1 + r4
            r4 = 0
        L_0x0298:
            int r5 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r19)
            int r5 = java.lang.Integer.signum(r5)
            int r7 = java.lang.Integer.signum(r3)
            if (r5 != r7) goto L_0x02b7
            int r5 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r19)
            int r5 = java.lang.Math.abs(r5)
            int r7 = java.lang.Math.abs(r3)
            if (r5 < r7) goto L_0x02b7
            float r3 = (float) r3
            r11 = r3
            goto L_0x02b9
        L_0x02b7:
            r11 = r19
        L_0x02b9:
            int r3 = -r4
            java.lang.Object r5 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r12)
            oOOO0O0O.Oooooo0.OooOOOo r5 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r5
            if (r14 <= 0) goto L_0x02e7
            int r7 = r12.size()
            r13 = 0
        L_0x02c7:
            if (r13 >= r7) goto L_0x02e7
            java.lang.Object r14 = r12.get(r13)
            oOOO0O0O.Oooooo0.OooOOOo r14 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r14
            int r14 = r14.DxDJysLV5r()
            if (r4 == 0) goto L_0x02e7
            if (r14 > r4) goto L_0x02e7
            int r15 = oOOO0O0O.oO0oO0.OooOO0O.o00Oo0(r12)
            if (r13 == r15) goto L_0x02e7
            int r4 = r4 - r14
            r5 = 1
            int r13 = r13 + r5
            java.lang.Object r5 = r12.get(r13)
            oOOO0O0O.Oooooo0.OooOOOo r5 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r5
            goto L_0x02c7
        L_0x02e7:
            r14 = r4
            r13 = r5
            boolean r4 = r8.DxDJysLV5r()
            if (r4 == 0) goto L_0x0328
            java.lang.Object r4 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r12)
            oOOO0O0O.Oooooo0.OooOOOo r4 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r4
            int r4 = r4.HISPj7KHQ7()
            int r5 = r8.eyd3OXAZgV()
            r7 = 1
            int r15 = r10 + -1
            int r5 = java.lang.Math.min(r5, r15)
            if (r4 <= r5) goto L_0x0328
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.Object r5 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r12)
            oOOO0O0O.Oooooo0.OooOOOo r5 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r5
            int r5 = r5.HISPj7KHQ7()
            int r5 = r5 - r7
            int r7 = r8.eyd3OXAZgV()
            int r7 = java.lang.Math.min(r7, r15)
            if (r7 <= r5) goto L_0x0323
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            goto L_0x032a
        L_0x0323:
            r6.HISPj7KHQ7(r5)
            r0 = 0
            throw r0
        L_0x0328:
            kotlin.collections.EmptyList r4 = kotlin.collections.EmptyList.INSTANCE
        L_0x032a:
            boolean r5 = r8.DxDJysLV5r()
            if (r5 == 0) goto L_0x036c
            java.lang.Object r5 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r12)
            oOOO0O0O.Oooooo0.OooOOOo r5 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r5
            int r5 = r5.HISPj7KHQ7()
            int r7 = r8.Wja3o2vx62()
            r37 = r14
            r15 = 1
            int r14 = r10 + -1
            int r7 = java.lang.Math.min(r7, r14)
            if (r5 >= r7) goto L_0x036e
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.Object r7 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r12)
            oOOO0O0O.Oooooo0.OooOOOo r7 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r7
            int r7 = r7.HISPj7KHQ7()
            int r8 = r8.Wja3o2vx62()
            int r8 = java.lang.Math.min(r8, r14)
            if (r7 < r8) goto L_0x0365
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            goto L_0x0370
        L_0x0365:
            r5 = 1
            int r7 = r7 + r5
            r6.HISPj7KHQ7(r7)
            r0 = 0
            throw r0
        L_0x036c:
            r37 = r14
        L_0x036e:
            kotlin.collections.EmptyList r5 = kotlin.collections.EmptyList.INSTANCE
        L_0x0370:
            java.lang.Object r7 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r12)
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r7)
            if (r7 == 0) goto L_0x0388
            boolean r7 = r4.isEmpty()
            if (r7 == 0) goto L_0x0388
            boolean r7 = r5.isEmpty()
            if (r7 == 0) goto L_0x0388
            r8 = 1
            goto L_0x0389
        L_0x0388:
            r8 = 0
        L_0x0389:
            if (r24 == 0) goto L_0x038f
            r14 = r16
            r7 = 0
            goto L_0x0392
        L_0x038f:
            r7 = r1
            r14 = r16
        L_0x0392:
            int r7 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOOo(r7, r14)
            r16 = r6
            if (r24 == 0) goto L_0x039c
            r6 = r1
            goto L_0x039d
        L_0x039c:
            r6 = 0
        L_0x039d:
            int r14 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOOo0(r6, r14)
            if (r24 == 0) goto L_0x03a5
            r15 = r14
            goto L_0x03a6
        L_0x03a5:
            r15 = r7
        L_0x03a6:
            int r6 = java.lang.Math.min(r15, r9)
            if (r1 >= r6) goto L_0x03ae
            r6 = 1
            goto L_0x03af
        L_0x03ae:
            r6 = 0
        L_0x03af:
            if (r6 == 0) goto L_0x03b3
            if (r3 != 0) goto L_0x03b6
        L_0x03b3:
            r31 = r10
            goto L_0x03c2
        L_0x03b6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x03c2:
            java.util.ArrayList r10 = new java.util.ArrayList
            int r17 = r12.size()
            int r19 = r4.size()
            int r19 = r19 + r17
            int r17 = r5.size()
            r32 = r3
            int r3 = r17 + r19
            r10.<init>(r3)
            if (r6 == 0) goto L_0x04b5
            boolean r3 = r4.isEmpty()
            if (r3 == 0) goto L_0x04ab
            boolean r3 = r5.isEmpty()
            if (r3 == 0) goto L_0x04ab
            int r6 = r12.size()
            int[] r4 = new int[r6]
            r2 = 0
        L_0x03ee:
            if (r2 >= r6) goto L_0x0407
            if (r25 != 0) goto L_0x03f5
            r3 = r2
            r5 = 1
            goto L_0x03f9
        L_0x03f5:
            int r3 = r6 - r2
            r5 = 1
            int r3 = r3 - r5
        L_0x03f9:
            java.lang.Object r3 = r12.get(r3)
            oOOO0O0O.Oooooo0.OooOOOo r3 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r3
            int r3 = r3.eyd3OXAZgV()
            r4[r2] = r3
            int r2 = r2 + r5
            goto L_0x03ee
        L_0x0407:
            r5 = 1
            int[] r3 = new int[r6]
            r2 = 0
        L_0x040b:
            if (r2 >= r6) goto L_0x0413
            r29 = 0
            r3[r2] = r29
            int r2 = r2 + r5
            goto L_0x040b
        L_0x0413:
            r29 = 0
            if (r24 == 0) goto L_0x0433
            if (r0 == 0) goto L_0x0429
            r2 = r0
            r0 = r35
            r2.Wja3o2vx62(r0, r15, r4, r3)
            r17 = r3
            r33 = r13
            r0 = r16
            r16 = r6
            r13 = r7
            goto L_0x044c
        L_0x0429:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r21.toString()
            r0.<init>(r1)
            throw r0
        L_0x0433:
            r0 = r35
            if (r20 == 0) goto L_0x04a1
            androidx.compose.ui.unit.LayoutDirection r5 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r2 = r20
            r17 = r3
            r3 = r15
            r0 = r16
            r16 = r6
            r6 = r35
            r33 = r13
            r13 = r7
            r7 = r17
            r2.eyd3OXAZgV(r3, r4, r5, r6, r7)
        L_0x044c:
            oOOO0O0O.oO0oOOoO.SJowARcXwM r2 = oOOO0O0O.oO0oO0.C8179OooO0oO.o00oO0o(r17)
            if (r25 != 0) goto L_0x0453
            goto L_0x0466
        L_0x0453:
            int r3 = r2.DxDJysLV5r()
            int r4 = r2.HISPj7KHQ7()
            int r2 = r2.BsUTWEAMAI()
            int r2 = -r2
            oOOO0O0O.oO0oOOoO.R7N8DF4OVS r5 = new oOOO0O0O.oO0oOOoO.R7N8DF4OVS
            r5.<init>(r3, r4, r2)
            r2 = r5
        L_0x0466:
            int r3 = r2.HISPj7KHQ7()
            int r4 = r2.DxDJysLV5r()
            int r2 = r2.BsUTWEAMAI()
            if (r2 <= 0) goto L_0x0476
            if (r3 <= r4) goto L_0x047a
        L_0x0476:
            if (r2 >= 0) goto L_0x049e
            if (r4 > r3) goto L_0x049e
        L_0x047a:
            r5 = r17[r3]
            if (r25 != 0) goto L_0x0480
            r6 = r3
            goto L_0x0484
        L_0x0480:
            int r6 = r16 - r3
            r7 = 1
            int r6 = r6 - r7
        L_0x0484:
            java.lang.Object r6 = r12.get(r6)
            oOOO0O0O.Oooooo0.OooOOOo r6 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r6
            if (r25 == 0) goto L_0x0493
            int r5 = r15 - r5
            int r7 = r6.eyd3OXAZgV()
            int r5 = r5 - r7
        L_0x0493:
            oOOO0O0O.Oooooo0.OooOO0O r5 = r6.BsUTWEAMAI(r5, r13, r14)
            r10.add(r5)
            if (r3 == r4) goto L_0x049e
            int r3 = r3 + r2
            goto L_0x047a
        L_0x049e:
            r7 = 1
            goto L_0x0516
        L_0x04a1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r21.toString()
            r0.<init>(r1)
            throw r0
        L_0x04ab:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x04b5:
            r33 = r13
            r0 = r16
            r29 = 0
            r13 = r7
            int r2 = r4.size()
            r3 = r29
            r6 = r32
        L_0x04c4:
            if (r3 >= r2) goto L_0x04db
            java.lang.Object r7 = r4.get(r3)
            oOOO0O0O.Oooooo0.OooOOOo r7 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r7
            int r15 = r7.DxDJysLV5r()
            int r6 = r6 - r15
            oOOO0O0O.Oooooo0.OooOO0O r7 = r7.BsUTWEAMAI(r6, r13, r14)
            r10.add(r7)
            r7 = 1
            int r3 = r3 + r7
            goto L_0x04c4
        L_0x04db:
            r7 = 1
            int r2 = r12.size()
            r4 = r29
            r3 = r32
        L_0x04e4:
            if (r4 >= r2) goto L_0x04fa
            java.lang.Object r6 = r12.get(r4)
            oOOO0O0O.Oooooo0.OooOOOo r6 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r6
            oOOO0O0O.Oooooo0.OooOO0O r15 = r6.BsUTWEAMAI(r3, r13, r14)
            r10.add(r15)
            int r6 = r6.DxDJysLV5r()
            int r3 = r3 + r6
            int r4 = r4 + r7
            goto L_0x04e4
        L_0x04fa:
            int r2 = r5.size()
            r4 = r29
        L_0x0500:
            if (r4 >= r2) goto L_0x0516
            java.lang.Object r6 = r5.get(r4)
            oOOO0O0O.Oooooo0.OooOOOo r6 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r6
            oOOO0O0O.Oooooo0.OooOO0O r15 = r6.BsUTWEAMAI(r3, r13, r14)
            r10.add(r15)
            int r6 = r6.DxDJysLV5r()
            int r3 = r3 + r6
            int r4 = r4 + r7
            goto L_0x0500
        L_0x0516:
            r4 = r22
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r2 = r4.isEmpty()
            r2 = r2 ^ r7
            if (r2 == 0) goto L_0x0584
            java.lang.Object r2 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r10)
            oOOO0O0O.Oooooo0.OooOO0O r2 = (oOOO0O0O.Oooooo0.C1029OooOO0O) r2
            int r2 = r2.eyd3OXAZgV()
            int r3 = r22.size()
            r4 = -1
            r6 = r4
            r5 = r29
        L_0x0533:
            if (r5 >= r3) goto L_0x0568
            r7 = r22
            java.lang.Object r15 = r7.get(r5)
            java.lang.Number r15 = (java.lang.Number) r15
            int r15 = r15.intValue()
            if (r15 > r2) goto L_0x0568
            java.lang.Object r6 = r7.get(r5)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r15 = 1
            int r5 = r5 + r15
            if (r5 < 0) goto L_0x055c
            int r15 = oOOO0O0O.oO0oO0.OooOO0O.o00Oo0(r7)
            if (r5 > r15) goto L_0x055c
            java.lang.Object r15 = r7.get(r5)
            goto L_0x0560
        L_0x055c:
            java.lang.Integer r15 = java.lang.Integer.valueOf(r4)
        L_0x0560:
            java.lang.Number r15 = (java.lang.Number) r15
            r15.intValue()
            r22 = r7
            goto L_0x0533
        L_0x0568:
            int r2 = r10.size()
            r3 = r29
        L_0x056e:
            if (r3 >= r2) goto L_0x057c
            java.lang.Object r5 = r10.get(r3)
            oOOO0O0O.Oooooo0.OooOO0O r5 = (oOOO0O0O.Oooooo0.C1029OooOO0O) r5
            r5.getClass()
            r5 = 1
            int r3 = r3 + r5
            goto L_0x056e
        L_0x057c:
            if (r6 != r4) goto L_0x057f
            goto L_0x0584
        L_0x057f:
            r0.HISPj7KHQ7(r6)
            r0 = 0
            throw r0
        L_0x0584:
            int r2 = (int) r11
            r16 = r18
            r17 = r2
            r18 = r13
            r19 = r14
            r20 = r25
            r21 = r10
            r22 = r0
            r16.eyd3OXAZgV(r17, r18, r19, r20, r21, r22)
            if (r1 <= r9) goto L_0x059b
            r18 = 1
            goto L_0x059d
        L_0x059b:
            r18 = r29
        L_0x059d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r14)
            androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$3 r2 = new androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$3
            r3 = 0
            r2.<init>(r10, r3)
            r3 = r30
            java.lang.Object r0 = r3.invoke(r0, r1, r2)
            r20 = r0
            oOOO0O0O.o0000OO.OooOOO r20 = (oOOO0O0O.o0000OO.OooOOO) r20
            if (r8 == 0) goto L_0x05bb
            r21 = r10
            r3 = 1
            goto L_0x05fd
        L_0x05bb:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r10.size()
            r0.<init>(r1)
            int r1 = r10.size()
            r2 = r29
        L_0x05ca:
            if (r2 >= r1) goto L_0x05fa
            java.lang.Object r3 = r10.get(r2)
            r4 = r3
            oOOO0O0O.Oooooo0.OooOO0O r4 = (oOOO0O0O.Oooooo0.C1029OooOO0O) r4
            int r5 = r4.eyd3OXAZgV()
            java.lang.Object r6 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r12)
            oOOO0O0O.Oooooo0.OooOOOo r6 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r6
            int r6 = r6.HISPj7KHQ7()
            if (r5 < r6) goto L_0x05f7
            int r4 = r4.eyd3OXAZgV()
            java.lang.Object r5 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r12)
            oOOO0O0O.Oooooo0.OooOOOo r5 = (oOOO0O0O.Oooooo0.C1034OooOOOo) r5
            int r5 = r5.HISPj7KHQ7()
            if (r4 <= r5) goto L_0x05f4
            goto L_0x05f7
        L_0x05f4:
            r0.add(r3)
        L_0x05f7:
            r3 = 1
            int r2 = r2 + r3
            goto L_0x05ca
        L_0x05fa:
            r3 = 1
            r21 = r0
        L_0x05fd:
            if (r24 == 0) goto L_0x0602
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            goto L_0x0604
        L_0x0602:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Horizontal
        L_0x0604:
            oOOO0O0O.Oooooo0.OooO0oO r1 = new oOOO0O0O.Oooooo0.OooO0oO
            r15 = r1
            r16 = r33
            r17 = r37
            r19 = r11
            r22 = r36
            r23 = r26
            r24 = r31
            r26 = r0
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r0 = r1
            r1 = r34
        L_0x061b:
            androidx.compose.foundation.lazy.R7N8DF4OVS r2 = r1.$state
            oOOO0O0O.Ooooo0o.OooOOO r4 = r1.$overscrollEffect
            r2.R7N8DF4OVS(r0)
            boolean r2 = r0.BsUTWEAMAI()
            int r5 = r0.SJowARcXwM()
            if (r5 == 0) goto L_0x062e
            r5 = r3
            goto L_0x0630
        L_0x062e:
            r5 = r29
        L_0x0630:
            if (r2 != 0) goto L_0x0638
            if (r5 == 0) goto L_0x0635
            goto L_0x0638
        L_0x0635:
            r11 = r29
            goto L_0x0639
        L_0x0638:
            r11 = r3
        L_0x0639:
            r4.setEnabled(r11)
            return r0
        L_0x063d:
            r1 = r34
            r0 = r6
            r0.HISPj7KHQ7(r15)
            r0 = 0
            throw r0
        L_0x0645:
            r1 = r34
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x0651:
            r1 = r34
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x065d:
            r0 = move-exception
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r4)     // Catch:{ all -> 0x0662 }
            throw r0     // Catch:{ all -> 0x0662 }
        L_0x0662:
            r0 = move-exception
            r3.DxDJysLV5r()
            throw r0
        L_0x0667:
            r21 = r15
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r21.toString()
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.m94invoke0kLqBqw(oOOO0O0O.OoooooO.OyIbF7L6XB, long):oOOO0O0O.Oooooo0.OooO0oO");
    }
}
