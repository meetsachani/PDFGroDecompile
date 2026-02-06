package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.OooooOo.C0954OooO0oO;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2539BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;

final class DrawerKt$BottomDrawer$1 extends Lambda implements Function3<C0954OooO0oO, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ long $drawerBackgroundColor;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $drawerContent;
    final /* synthetic */ long $drawerContentColor;
    final /* synthetic */ float $drawerElevation;
    final /* synthetic */ C1113Oooo0o $drawerShape;
    final /* synthetic */ C2539BsUTWEAMAI $drawerState;
    final /* synthetic */ boolean $gesturesEnabled;
    final /* synthetic */ C8365OooOo0 $scope;
    final /* synthetic */ long $scrimColor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawerKt$BottomDrawer$1(boolean z, C2539BsUTWEAMAI bsUTWEAMAI, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, long j, C1113Oooo0o oooo0o, long j2, long j3, float f, C8365OooOo0 oooOo0, Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3) {
        super(3);
        this.$gesturesEnabled = z;
        this.$drawerState = bsUTWEAMAI;
        this.$content = function2;
        this.$$dirty = i;
        this.$scrimColor = j;
        this.$drawerShape = oooo0o;
        this.$drawerBackgroundColor = j2;
        this.$drawerContentColor = j3;
        this.$drawerElevation = f;
        this.$scope = oooOo0;
        this.$drawerContent = function3;
    }

    /* renamed from: invoke$lambda-1  reason: not valid java name */
    private static final float m164invoke$lambda1(C3036Oooo0oO oooo0oO) {
        return ((Number) oooo0oO.getValue()).floatValue();
    }

    /* access modifiers changed from: private */
    /* renamed from: invoke$lambda-2  reason: not valid java name */
    public static final void m165invoke$lambda2(C3036Oooo0oO oooo0oO, float f) {
        oooo0oO.setValue(Float.valueOf(f));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((C0954OooO0oO) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: oOOO0O0O.o00oO0o.Oooo0oO} */
    /* JADX WARNING: type inference failed for: r2v31, types: [oOOO0O0O.o000000o.OooO0O0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.OooooOo.C0954OooO0oO r28, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r29, int r30) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            java.lang.String r2 = "$this$BoxWithConstraints"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            r2 = r30 & 14
            if (r2 != 0) goto L_0x001d
            r2 = r29
            androidx.compose.runtime.DxDJysLV5r r2 = (androidx.compose.runtime.DxDJysLV5r) r2
            boolean r2 = r2.OooO0oO(r1)
            if (r2 == 0) goto L_0x0019
            r2 = 4
            goto L_0x001a
        L_0x0019:
            r2 = 2
        L_0x001a:
            r2 = r30 | r2
            goto L_0x001f
        L_0x001d:
            r2 = r30
        L_0x001f:
            r2 = r2 & 91
            r3 = 18
            if (r2 != r3) goto L_0x0035
            r2 = r29
            androidx.compose.runtime.DxDJysLV5r r2 = (androidx.compose.runtime.DxDJysLV5r) r2
            boolean r3 = r2.OoooO0()
            if (r3 != 0) goto L_0x0030
            goto L_0x0035
        L_0x0030:
            r2.o0OoOo0()
            goto L_0x02b3
        L_0x0035:
            oOOO0O0O.OooooOo.OooO0oo r1 = (oOOO0O0O.OooooOo.C0955OooO0oo) r1
            long r2 = r1.Wja3o2vx62()
            int r2 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.SJowARcXwM(r2)
            float r2 = (float) r2
            java.lang.Float r3 = java.lang.Float.valueOf(r2)
            r15 = r29
            androidx.compose.runtime.DxDJysLV5r r15 = (androidx.compose.runtime.DxDJysLV5r) r15
            r10 = 1157296644(0x44faf204, float:2007.563)
            r15.o0ooOO0(r10)
            boolean r3 = r15.OooO0oO(r3)
            java.lang.Object r4 = r15.OooooOo()
            if (r3 != 0) goto L_0x005e
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r4 != r3) goto L_0x006b
        L_0x005e:
            java.lang.Float r3 = java.lang.Float.valueOf(r2)
            oOOO0O0O.o00oO0o.Oooo00o r4 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            androidx.compose.runtime.ParcelableSnapshotMutableState r4 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r3, r4)
            r15.o000000(r4)
        L_0x006b:
            r3 = 0
            r15.OooOo(r3)
            r11 = r4
            oOOO0O0O.o00oO0o.Oooo0oO r11 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r11
            long r4 = r1.Wja3o2vx62()
            int r4 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r4)
            long r5 = r1.Wja3o2vx62()
            int r5 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.SJowARcXwM(r5)
            if (r4 <= r5) goto L_0x0086
            r4 = 1
            goto L_0x0087
        L_0x0086:
            r4 = r3
        L_0x0087:
            r5 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 * r2
            float r6 = m164invoke$lambda1(r11)
            float r6 = r2 - r6
            r7 = 0
            float r6 = java.lang.Math.max(r7, r6)
            float r7 = m164invoke$lambda1(r11)
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 < 0) goto L_0x00cc
            if (r4 == 0) goto L_0x00a0
            goto L_0x00cc
        L_0x00a0:
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            androidx.compose.material.BottomDrawerValue r4 = androidx.compose.material.BottomDrawerValue.Closed
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r2, r4)
            java.lang.Float r2 = java.lang.Float.valueOf(r5)
            androidx.compose.material.BottomDrawerValue r4 = androidx.compose.material.BottomDrawerValue.Open
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r2, r4)
            java.lang.Float r2 = java.lang.Float.valueOf(r6)
            androidx.compose.material.BottomDrawerValue r4 = androidx.compose.material.BottomDrawerValue.Expanded
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r2, r4)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r7, r5, r6}
            java.util.Map r2 = kotlin.collections.HISPj7KHQ7.SJowARcXwM(r2)
        L_0x00c9:
            r18 = r2
            goto L_0x00eb
        L_0x00cc:
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            androidx.compose.material.BottomDrawerValue r4 = androidx.compose.material.BottomDrawerValue.Closed
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r2, r4)
            java.lang.Float r2 = java.lang.Float.valueOf(r6)
            androidx.compose.material.BottomDrawerValue r4 = androidx.compose.material.BottomDrawerValue.Expanded
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r2, r4)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r5, r6}
            java.util.Map r2 = kotlin.collections.HISPj7KHQ7.SJowARcXwM(r2)
            goto L_0x00c9
        L_0x00eb:
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r2 = r15.OooOOOO(r2)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r2 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r2
            oOOO0O0O.o000000o.OyIbF7L6XB r12 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            long r4 = r1.Wja3o2vx62()
            int r4 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r4)
            float r7 = r2.Oooo0o0(r4)
            long r4 = r1.Wja3o2vx62()
            int r1 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.SJowARcXwM(r4)
            float r8 = r2.Oooo0o0(r1)
            r5 = 0
            r6 = 0
            r9 = 3
            r4 = r12
            oOOO0O0O.o000000o.OooO0O0 r1 = androidx.compose.foundation.layout.OooO.OooO0o0(r4, r5, r6, r7, r8, r9)
            boolean r2 = r0.$gesturesEnabled
            r4 = 0
            if (r2 == 0) goto L_0x0127
            oOOO0O0O.o00Ooo.BsUTWEAMAI r2 = r0.$drawerState
            oOOO0O0O.o0000O0O.HISPj7KHQ7 r2 = r2.OooOo0O()
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.ui.input.nestedscroll.Wja3o2vx62.HISPj7KHQ7(r12, r2, r4)
            r12 = r2
        L_0x0127:
            java.lang.String r2 = "other"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r2)
            oOOO0O0O.o00Ooo.BsUTWEAMAI r2 = r0.$drawerState
            androidx.compose.foundation.gestures.Orientation r19 = androidx.compose.foundation.gestures.Orientation.Vertical
            boolean r5 = r0.$gesturesEnabled
            r24 = 0
            r25 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r26 = 368(0x170, float:5.16E-43)
            r16 = r12
            r17 = r2
            r20 = r5
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.material.DxDJysLV5r.OooO0oo(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r5 = r0.$content
            int r12 = r0.$$dirty
            long r6 = r0.$scrimColor
            oOOO0O0O.o00Ooo.BsUTWEAMAI r13 = r0.$drawerState
            oOOO0O0O.o00000Oo.Oooo0o r9 = r0.$drawerShape
            r29 = r11
            long r10 = r0.$drawerBackgroundColor
            long r3 = r0.$drawerContentColor
            float r14 = r0.$drawerElevation
            boolean r8 = r0.$gesturesEnabled
            r18 = r3
            oOOO0O0O.oO0oOoO0.OooOo0 r3 = r0.$scope
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooO, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r4 = r0.$drawerContent
            r0 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r20 = r4
            r4 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r21 = r9
            r9 = 0
            oOOO0O0O.o0000OO.OooOOO0 r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOO(r15, r0, r9, r15, r4)
            oOOO0O0O.o00oO0o.OoooOo0 r4 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r4 = r15.OooOOOO(r4)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r4 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r4
            oOOO0O0O.o00oO0o.OoooOo0 r9 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r9 = r15.OooOOOO(r9)
            androidx.compose.ui.unit.LayoutDirection r9 = (androidx.compose.ui.unit.LayoutDirection) r9
            r22 = r14
            oOOO0O0O.o00oO0o.OoooOo0 r14 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r14 = r15.OooOOOO(r14)
            oOOO0O0O.o0000Oo0.o00O0O r14 = (oOOO0O0O.o0000Oo0.o00O0O) r14
            androidx.compose.ui.node.HISPj7KHQ7 r23 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r23.getClass()
            r23 = r10
            kotlin.jvm.functions.Function0 r10 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r2)
            oOOO0O0O.o00oO0o.DxDJysLV5r r11 = r15.Oooo00O()
            boolean r11 = r11 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r11 == 0) goto L_0x02b4
            r15.o0OOO0o()
            boolean r11 = r15.Oooo()
            if (r11 == 0) goto L_0x01b5
            r15.OooOOOo(r10)
            goto L_0x01b8
        L_0x01b5:
            r15.o00000()
        L_0x01b8:
            kotlin.jvm.functions.Function2 r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r15, r15, r0, r15, r4)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r9, r0, r15)
            kotlin.jvm.functions.Function2 r0 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r14, r0, r15)
            r15.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r0 = new oOOO0O0O.o00oO0o.o0OoOo0
            r0.<init>(r15)
            r4 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r9 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r9, r2, r0, r15, r4)
            r0 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r15.o0ooOO0(r0)
            r0 = -1660053078(0xffffffff9d0d99aa, float:-1.8740637E-21)
            r15.o0ooOO0(r0)
            int r0 = r12 >> 27
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.invoke(r15, r0)
            androidx.compose.material.DrawerKt$BottomDrawer$1$1$1 r0 = new androidx.compose.material.DrawerKt$BottomDrawer$1$1$1
            r0.<init>(r8, r13, r3)
            java.lang.Object r2 = r13.OooOO0()
            androidx.compose.material.BottomDrawerValue r4 = androidx.compose.material.BottomDrawerValue.Closed
            if (r2 == r4) goto L_0x01fb
            r2 = 1
            goto L_0x01fc
        L_0x01fb:
            r2 = 0
        L_0x01fc:
            int r4 = r12 >> 24
            r9 = r4 & 14
            r10 = r18
            r14 = r20
            r4 = r6
            r6 = r0
            r7 = r2
            r8 = r15
            r0 = r21
            androidx.compose.material.C0308OooOOOo.Wja3o2vx62(r4, r6, r7, r8, r9)
            int r2 = oOOO0O0O.o00Ooo.C2597OooooOO.NavigationMenu
            java.lang.String r2 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOo0O(r15, r2)
            r4 = 1157296644(0x44faf204, float:2007.563)
            r15.o0ooOO0(r4)
            boolean r4 = r15.OooO0oO(r13)
            java.lang.Object r5 = r15.OooooOo()
            if (r4 != 0) goto L_0x022e
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r5 != r4) goto L_0x022c
            goto L_0x022e
        L_0x022c:
            r4 = 0
            goto L_0x0237
        L_0x022e:
            androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1 r5 = new androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1
            r5.<init>(r13)
            r15.o000000(r5)
            goto L_0x022c
        L_0x0237:
            r15.OooOo(r4)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            oOOO0O0O.o000000o.OooO0O0 r1 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0oo(r1, r5)
            r4 = 1157296644(0x44faf204, float:2007.563)
            r15.o0ooOO0(r4)
            r4 = r29
            boolean r5 = r15.OooO0oO(r4)
            java.lang.Object r6 = r15.OooooOo()
            if (r5 != 0) goto L_0x025b
            java.lang.Object r5 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r6 != r5) goto L_0x0259
            goto L_0x025b
        L_0x0259:
            r4 = 0
            goto L_0x0264
        L_0x025b:
            androidx.compose.material.DrawerKt$BottomDrawer$1$1$3$1 r6 = new androidx.compose.material.DrawerKt$BottomDrawer$1$1$3$1
            r6.<init>(r4)
            r15.o000000(r6)
            goto L_0x0259
        L_0x0264:
            r15.OooOo(r4)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            oOOO0O0O.o000000o.OooO0O0 r1 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOo(r1, r6)
            androidx.compose.material.DrawerKt$BottomDrawer$1$1$4 r5 = new androidx.compose.material.DrawerKt$BottomDrawer$1$1$4
            r5.<init>(r2, r13, r3)
            oOOO0O0O.o000000o.OooO0O0 r1 = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(r1, r4, r5)
            androidx.compose.material.DrawerKt$BottomDrawer$1$1$5 r2 = new androidx.compose.material.DrawerKt$BottomDrawer$1$1$5
            r2.<init>(r14, r12)
            r3 = 457750254(0x1b48b6ee, float:1.660272E-22)
            androidx.compose.runtime.internal.HISPj7KHQ7 r2 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r15, r3, r2)
            int r3 = r12 >> 9
            r3 = r3 & 112(0x70, float:1.57E-43)
            r4 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 | r4
            int r4 = r12 >> 12
            r5 = r4 & 896(0x380, float:1.256E-42)
            r3 = r3 | r5
            r4 = r4 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r12
            r14 = r3 | r4
            r3 = 16
            r12 = 0
            r4 = r1
            r5 = r0
            r6 = r23
            r8 = r10
            r10 = r12
            r11 = r22
            r12 = r2
            r13 = r15
            r0 = 1
            r1 = r15
            r15 = r3
            androidx.compose.material.DxDJysLV5r.BsUTWEAMAI(r4, r5, r6, r8, r10, r11, r12, r13, r14, r15)
            r2 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r1, r2, r2, r2, r0)
            r1.OooOo(r2)
            r1.OooOo(r2)
        L_0x02b3:
            return
        L_0x02b4:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.DrawerKt$BottomDrawer$1.invoke(oOOO0O0O.OooooOo.OooO0oO, oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
