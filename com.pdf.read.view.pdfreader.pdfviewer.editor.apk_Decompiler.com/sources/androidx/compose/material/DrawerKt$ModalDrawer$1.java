package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.OooooOo.C0954OooO0oO;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2567OooOoO0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;

final class DrawerKt$ModalDrawer$1 extends Lambda implements Function3<C0954OooO0oO, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ long $drawerBackgroundColor;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $drawerContent;
    final /* synthetic */ long $drawerContentColor;
    final /* synthetic */ float $drawerElevation;
    final /* synthetic */ C1113Oooo0o $drawerShape;
    final /* synthetic */ C2567OooOoO0 $drawerState;
    final /* synthetic */ boolean $gesturesEnabled;
    final /* synthetic */ C8365OooOo0 $scope;
    final /* synthetic */ long $scrimColor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawerKt$ModalDrawer$1(C2567OooOoO0 oooOoO0, boolean z, int i, long j, C1113Oooo0o oooo0o, long j2, long j3, float f, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, C8365OooOo0 oooOo0, Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3) {
        super(3);
        this.$drawerState = oooOoO0;
        this.$gesturesEnabled = z;
        this.$$dirty = i;
        this.$scrimColor = j;
        this.$drawerShape = oooo0o;
        this.$drawerBackgroundColor = j2;
        this.$drawerContentColor = j3;
        this.$drawerElevation = f;
        this.$content = function2;
        this.$scope = oooOo0;
        this.$drawerContent = function3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((C0954OooO0oO) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v9, resolved type: kotlin.jvm.functions.Function0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.OooooOo.C0954OooO0oO r29, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r30, int r31) {
        /*
            r28 = this;
            r0 = r28
            r1 = r29
            java.lang.String r2 = "$this$BoxWithConstraints"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            r2 = r31 & 14
            if (r2 != 0) goto L_0x001d
            r2 = r30
            androidx.compose.runtime.DxDJysLV5r r2 = (androidx.compose.runtime.DxDJysLV5r) r2
            boolean r2 = r2.OooO0oO(r1)
            if (r2 == 0) goto L_0x0019
            r2 = 4
            goto L_0x001a
        L_0x0019:
            r2 = 2
        L_0x001a:
            r2 = r31 | r2
            goto L_0x001f
        L_0x001d:
            r2 = r31
        L_0x001f:
            r2 = r2 & 91
            r3 = 18
            if (r2 != r3) goto L_0x0035
            r2 = r30
            androidx.compose.runtime.DxDJysLV5r r2 = (androidx.compose.runtime.DxDJysLV5r) r2
            boolean r3 = r2.OoooO0()
            if (r3 != 0) goto L_0x0030
            goto L_0x0035
        L_0x0030:
            r2.o0OoOo0()
            goto L_0x02d0
        L_0x0035:
            oOOO0O0O.OooooOo.OooO0oo r1 = (oOOO0O0O.OooooOo.C0955OooO0oo) r1
            long r1 = r1.Wja3o2vx62()
            boolean r3 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.BsUTWEAMAI(r1)
            if (r3 == 0) goto L_0x02db
            int r3 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r1)
            float r3 = (float) r3
            float r3 = -r3
            java.lang.Float r4 = java.lang.Float.valueOf(r3)
            androidx.compose.material.DrawerValue r5 = androidx.compose.material.DrawerValue.Closed
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r4, r5)
            r4 = 0
            java.lang.Float r5 = java.lang.Float.valueOf(r4)
            androidx.compose.material.DrawerValue r7 = androidx.compose.material.DrawerValue.Open
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r5, r7)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r6, r8}
            java.util.Map r10 = kotlin.collections.HISPj7KHQ7.SJowARcXwM(r5)
            oOOO0O0O.o00oO0o.OoooOo0 r5 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            r6 = r30
            androidx.compose.runtime.DxDJysLV5r r6 = (androidx.compose.runtime.DxDJysLV5r) r6
            java.lang.Object r5 = r6.OooOOOO(r5)
            androidx.compose.ui.unit.LayoutDirection r8 = androidx.compose.ui.unit.LayoutDirection.Rtl
            r15 = 1
            r14 = 0
            if (r5 != r8) goto L_0x007a
            r13 = r15
            goto L_0x007b
        L_0x007a:
            r13 = r14
        L_0x007b:
            oOOO0O0O.o000000o.OyIbF7L6XB r5 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            oOOO0O0O.o00Ooo.OooOoO0 r8 = r0.$drawerState
            androidx.compose.material.OoooO00 r9 = r8.DxDJysLV5r()
            androidx.compose.foundation.gestures.Orientation r11 = androidx.compose.foundation.gestures.Orientation.Horizontal
            float r17 = androidx.compose.material.C0308OooOOOo.DrawerVelocityThreshold
            boolean r12 = r0.$gesturesEnabled
            androidx.compose.material.DrawerKt$ModalDrawer$1$1 r16 = androidx.compose.material.DrawerKt$ModalDrawer$1.AnonymousClass1.INSTANCE
            r18 = 0
            r19 = 0
            r20 = 32
            r8 = r5
            r4 = r14
            r14 = r18
            r15 = r16
            r16 = r19
            r18 = r20
            oOOO0O0O.o000000o.OooO0O0 r8 = androidx.compose.material.DxDJysLV5r.OooO0oo(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            oOOO0O0O.o00Ooo.OooOoO0 r9 = r0.$drawerState
            int r10 = r0.$$dirty
            long r14 = r0.$scrimColor
            oOOO0O0O.o00000Oo.Oooo0o r13 = r0.$drawerShape
            long r11 = r0.$drawerBackgroundColor
            r30 = r5
            long r4 = r0.$drawerContentColor
            r18 = r4
            float r4 = r0.$drawerElevation
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r5 = r0.$content
            r16 = r11
            boolean r11 = r0.$gesturesEnabled
            oOOO0O0O.oO0oOoO0.OooOo0 r12 = r0.$scope
            r20 = r4
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooO, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r4 = r0.$drawerContent
            r0 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r21 = r13
            r13 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r23 = r1
            r22 = r4
            r4 = 0
            oOOO0O0O.o0000OO.OooOOO0 r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOO(r6, r0, r4, r6, r13)
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r2 = r6.OooOOOO(r2)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r2 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r2
            oOOO0O0O.o00oO0o.OoooOo0 r4 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r4 = r6.OooOOOO(r4)
            androidx.compose.ui.unit.LayoutDirection r4 = (androidx.compose.ui.unit.LayoutDirection) r4
            oOOO0O0O.o00oO0o.OoooOo0 r13 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r13 = r6.OooOOOO(r13)
            oOOO0O0O.o0000Oo0.o00O0O r13 = (oOOO0O0O.o0000Oo0.o00O0O) r13
            androidx.compose.ui.node.HISPj7KHQ7 r25 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r25.getClass()
            kotlin.jvm.functions.Function0 r0 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r8 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r8)
            r26 = r14
            oOOO0O0O.o00oO0o.DxDJysLV5r r14 = r6.Oooo00O()
            boolean r14 = r14 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r14 == 0) goto L_0x02d6
            r6.o0OOO0o()
            boolean r14 = r6.Oooo()
            if (r14 == 0) goto L_0x0112
            r6.OooOOOo(r0)
            goto L_0x0115
        L_0x0112:
            r6.o00000()
        L_0x0115:
            kotlin.jvm.functions.Function2 r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r6, r6, r1, r6, r2)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r4, r0, r6)
            kotlin.jvm.functions.Function2 r0 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r13, r0, r6)
            r6.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r0 = new oOOO0O0O.o00oO0o.o0OoOo0
            r0.<init>(r6)
            r1 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r2 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r2, r8, r0, r6, r1)
            r0 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r6.o0ooOO0(r0)
            r4 = -1263168067(0xffffffffb4b595bd, float:-3.3822826E-7)
            r6.o0ooOO0(r4)
            r4 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r6.o0ooOO0(r4)
            oOOO0O0O.o000000o.DxDJysLV5r r4 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OooO0o()
            oOOO0O0O.o0000OO.OooOOO0 r4 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(r4, r2, r6)
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.Object r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.R7N8DF4OVS(r6, r2)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r2 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r2
            oOOO0O0O.o00oO0o.OoooOo0 r8 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r8 = r6.OooOOOO(r8)
            androidx.compose.ui.unit.LayoutDirection r8 = (androidx.compose.ui.unit.LayoutDirection) r8
            oOOO0O0O.o00oO0o.OoooOo0 r13 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r13 = r6.OooOOOO(r13)
            oOOO0O0O.o0000Oo0.o00O0O r13 = (oOOO0O0O.o0000Oo0.o00O0O) r13
            kotlin.jvm.functions.Function0 r14 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r15 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r30)
            oOOO0O0O.o00oO0o.DxDJysLV5r r0 = r6.Oooo00O()
            boolean r0 = r0 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r0 == 0) goto L_0x02d1
            r6.o0OOO0o()
            boolean r0 = r6.Oooo()
            if (r0 == 0) goto L_0x0186
            r6.OooOOOo(r14)
            goto L_0x0189
        L_0x0186:
            r6.o00000()
        L_0x0189:
            kotlin.jvm.functions.Function2 r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r6, r6, r4, r6, r2)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r8, r0, r6)
            kotlin.jvm.functions.Function2 r0 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r13, r0, r6)
            r6.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r0 = new oOOO0O0O.o00oO0o.o0OoOo0
            r0.<init>(r6)
            r2 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r2, r15, r0, r6, r1)
            r0 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r6.o0ooOO0(r0)
            r0 = 32495683(0x1efd843, float:8.8105055E-38)
            r6.o0ooOO0(r0)
            int r0 = r10 >> 27
            r0 = r0 & 14
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0o(r0, r5, r6, r2, r2)
            r0 = 1
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r6, r2, r0, r2, r2)
            androidx.compose.material.DrawerValue r1 = r9.Wja3o2vx62()
            if (r1 != r7) goto L_0x01c2
            r1 = r0
            goto L_0x01c3
        L_0x01c2:
            r1 = 0
        L_0x01c3:
            androidx.compose.material.DrawerKt$ModalDrawer$1$2$2 r2 = new androidx.compose.material.DrawerKt$ModalDrawer$1$2$2
            r2.<init>(r11, r9, r12)
            java.lang.Float r4 = java.lang.Float.valueOf(r3)
            r5 = 0
            java.lang.Float r7 = java.lang.Float.valueOf(r5)
            r5 = 1618982084(0x607fb4c4, float:7.370227E19)
            r6.o0ooOO0(r5)
            boolean r4 = r6.OooO0oO(r4)
            boolean r5 = r6.OooO0oO(r7)
            r4 = r4 | r5
            boolean r5 = r6.OooO0oO(r9)
            r4 = r4 | r5
            java.lang.Object r5 = r6.OooooOo()
            if (r4 != 0) goto L_0x01f4
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r5 != r4) goto L_0x01f2
            goto L_0x01f4
        L_0x01f2:
            r3 = 0
            goto L_0x01fe
        L_0x01f4:
            androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1 r5 = new androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
            r4 = 0
            r5.<init>(r3, r4, r9)
            r6.o000000(r5)
            goto L_0x01f2
        L_0x01fe:
            r6.OooOo(r3)
            r13 = r5
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            int r3 = r10 >> 15
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r4 = r16
            r11 = r1
            r1 = r12
            r12 = r2
            r2 = r21
            r14 = r26
            r16 = r6
            r17 = r3
            androidx.compose.material.C0308OooOOOo.eyd3OXAZgV(r11, r12, r13, r14, r16, r17)
            int r3 = oOOO0O0O.o00Ooo.C2597OooooOO.NavigationMenu
            java.lang.String r3 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOo0O(r6, r3)
            oOOO0O0O.o00oO0o.OoooOo0 r7 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r7 = r6.OooOOOO(r7)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r7 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r7
            int r8 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OooO0O0(r23)
            float r8 = r7.Oooo0o0(r8)
            int r11 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OooO00o(r23)
            float r11 = r7.Oooo0o0(r11)
            int r12 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r23)
            float r12 = r7.Oooo0o0(r12)
            int r13 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.SJowARcXwM(r23)
            float r7 = r7.Oooo0o0(r13)
            r13 = r30
            oOOO0O0O.o000000o.OooO0O0 r7 = androidx.compose.foundation.layout.OooO.OooO0Oo(r13, r8, r11, r12, r7)
            r8 = 1157296644(0x44faf204, float:2007.563)
            r6.o0ooOO0(r8)
            boolean r8 = r6.OooO0oO(r9)
            java.lang.Object r11 = r6.OooooOo()
            if (r8 != 0) goto L_0x0269
            java.lang.Object r8 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r11 != r8) goto L_0x0267
            goto L_0x0269
        L_0x0267:
            r8 = 0
            goto L_0x0272
        L_0x0269:
            androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1 r11 = new androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
            r11.<init>(r9)
            r6.o000000(r11)
            goto L_0x0267
        L_0x0272:
            r6.OooOo(r8)
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            oOOO0O0O.o000000o.OooO0O0 r12 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0oo(r7, r11)
            float r15 = androidx.compose.material.C0308OooOOOo.EndDrawerPadding
            r14 = 0
            r16 = 0
            r13 = 0
            r17 = 11
            oOOO0O0O.o000000o.OooO0O0 r7 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooO00(r12, r13, r14, r15, r16, r17)
            androidx.compose.material.DrawerKt$ModalDrawer$1$2$6 r8 = new androidx.compose.material.DrawerKt$ModalDrawer$1$2$6
            r8.<init>(r3, r9, r1)
            r1 = 0
            oOOO0O0O.o000000o.OooO0O0 r11 = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(r7, r1, r8)
            androidx.compose.material.DrawerKt$ModalDrawer$1$2$7 r1 = new androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
            r3 = r22
            r1.<init>(r3, r10)
            r3 = -1941234439(0xffffffff8c4b1cf9, float:-1.564727E-31)
            androidx.compose.runtime.internal.HISPj7KHQ7 r1 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r6, r3, r1)
            int r3 = r10 >> 9
            r3 = r3 & 112(0x70, float:1.57E-43)
            r7 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 | r7
            int r7 = r10 >> 12
            r8 = r7 & 896(0x380, float:1.256E-42)
            r3 = r3 | r8
            r7 = r7 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r7
            r7 = 458752(0x70000, float:6.42848E-40)
            r7 = r7 & r10
            r21 = r3 | r7
            r22 = 16
            r17 = 0
            r12 = r2
            r13 = r4
            r15 = r18
            r18 = r20
            r19 = r1
            r20 = r6
            androidx.compose.material.DxDJysLV5r.BsUTWEAMAI(r11, r12, r13, r15, r17, r18, r19, r20, r21, r22)
            r1 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r6, r1, r1, r1, r0)
            r6.OooOo(r1)
            r6.OooOo(r1)
        L_0x02d0:
            return
        L_0x02d1:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            r0 = 0
            throw r0
        L_0x02d6:
            r0 = 0
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            throw r0
        L_0x02db:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Drawer shouldn't have infinite width"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.DrawerKt$ModalDrawer$1.invoke(oOOO0O0O.OooooOo.OooO0oO, oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
