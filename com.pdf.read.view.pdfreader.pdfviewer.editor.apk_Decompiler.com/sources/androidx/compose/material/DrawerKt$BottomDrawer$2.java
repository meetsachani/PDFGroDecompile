package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2539BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class DrawerKt$BottomDrawer$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ long $drawerBackgroundColor;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $drawerContent;
    final /* synthetic */ long $drawerContentColor;
    final /* synthetic */ float $drawerElevation;
    final /* synthetic */ C1113Oooo0o $drawerShape;
    final /* synthetic */ C2539BsUTWEAMAI $drawerState;
    final /* synthetic */ boolean $gesturesEnabled;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ long $scrimColor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawerKt$BottomDrawer$2(Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, OooO0O0 oooO0O0, C2539BsUTWEAMAI bsUTWEAMAI, boolean z, C1113Oooo0o oooo0o, float f, long j, long j2, long j3, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.$drawerContent = function3;
        this.$modifier = oooO0O0;
        this.$drawerState = bsUTWEAMAI;
        this.$gesturesEnabled = z;
        this.$drawerShape = oooo0o;
        this.$drawerElevation = f;
        this.$drawerBackgroundColor = j;
        this.$drawerContentColor = j2;
        this.$scrimColor = j3;
        this.$content = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v26, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: oOOO0O0O.o00Ooo.BsUTWEAMAI} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0152  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x02e4  */
    /* JADX WARNING: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x011d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r39, int r40) {
        /*
            r38 = this;
            r0 = r38
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooO, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r15 = r0.$drawerContent
            oOOO0O0O.o000000o.OooO0O0 r7 = r0.$modifier
            oOOO0O0O.o00Ooo.BsUTWEAMAI r8 = r0.$drawerState
            boolean r9 = r0.$gesturesEnabled
            oOOO0O0O.o00000Oo.Oooo0o r10 = r0.$drawerShape
            float r11 = r0.$drawerElevation
            long r12 = r0.$drawerBackgroundColor
            long r3 = r0.$drawerContentColor
            long r5 = r0.$scrimColor
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r1 = r0.$content
            int r14 = r0.$$changed
            r20 = 1
            r2 = r14 | 1
            r22 = r5
            int r5 = r0.$$default
            int r6 = androidx.compose.material.C0308OooOOOo.HISPj7KHQ7
            java.lang.String r6 = "drawerContent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r6)
            java.lang.String r6 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r6)
            r6 = r39
            androidx.compose.runtime.DxDJysLV5r r6 = (androidx.compose.runtime.DxDJysLV5r) r6
            r0 = 625649286(0x254aa686, float:1.7577127E-16)
            r6.o0ooOOo(r0)
            r0 = r5 & 1
            if (r0 == 0) goto L_0x003e
            r0 = r14 | 7
        L_0x003c:
            r14 = 2
            goto L_0x004f
        L_0x003e:
            r0 = r2 & 14
            if (r0 != 0) goto L_0x004d
            boolean r0 = r6.OooO0oO(r15)
            if (r0 == 0) goto L_0x004a
            r0 = 4
            goto L_0x004b
        L_0x004a:
            r0 = 2
        L_0x004b:
            r0 = r0 | r2
            goto L_0x003c
        L_0x004d:
            r0 = r2
            goto L_0x003c
        L_0x004f:
            r21 = r5 & 2
            if (r21 == 0) goto L_0x0056
            r0 = r0 | 48
            goto L_0x0066
        L_0x0056:
            r14 = r2 & 112(0x70, float:1.57E-43)
            if (r14 != 0) goto L_0x0066
            boolean r14 = r6.OooO0oO(r7)
            if (r14 == 0) goto L_0x0063
            r14 = 32
            goto L_0x0065
        L_0x0063:
            r14 = 16
        L_0x0065:
            r0 = r0 | r14
        L_0x0066:
            r14 = r2 & 896(0x380, float:1.256E-42)
            if (r14 != 0) goto L_0x007b
            r14 = 4
            r24 = r5 & 4
            if (r24 != 0) goto L_0x0078
            boolean r14 = r6.OooO0oO(r8)
            if (r14 == 0) goto L_0x0078
            r14 = 256(0x100, float:3.59E-43)
            goto L_0x007a
        L_0x0078:
            r14 = 128(0x80, float:1.794E-43)
        L_0x007a:
            r0 = r0 | r14
        L_0x007b:
            r30 = r5 & 8
            if (r30 == 0) goto L_0x0082
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L_0x0092
        L_0x0082:
            r14 = r2 & 7168(0x1c00, float:1.0045E-41)
            if (r14 != 0) goto L_0x0092
            boolean r14 = r6.OooO0oo(r9)
            if (r14 == 0) goto L_0x008f
            r14 = 2048(0x800, float:2.87E-42)
            goto L_0x0091
        L_0x008f:
            r14 = 1024(0x400, float:1.435E-42)
        L_0x0091:
            r0 = r0 | r14
        L_0x0092:
            r14 = 57344(0xe000, float:8.0356E-41)
            r14 = r14 & r2
            if (r14 != 0) goto L_0x00aa
            r14 = 16
            r24 = r5 & 16
            if (r24 != 0) goto L_0x00a7
            boolean r14 = r6.OooO0oO(r10)
            if (r14 == 0) goto L_0x00a7
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00a9
        L_0x00a7:
            r14 = 8192(0x2000, float:1.14794E-41)
        L_0x00a9:
            r0 = r0 | r14
        L_0x00aa:
            r14 = 32
            r18 = r5 & 32
            if (r18 == 0) goto L_0x00b4
            r14 = 196608(0x30000, float:2.75506E-40)
        L_0x00b2:
            r0 = r0 | r14
            goto L_0x00c5
        L_0x00b4:
            r14 = 458752(0x70000, float:6.42848E-40)
            r14 = r14 & r2
            if (r14 != 0) goto L_0x00c5
            boolean r14 = r6.OooO0Oo(r11)
            if (r14 == 0) goto L_0x00c2
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00b2
        L_0x00c2:
            r14 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00b2
        L_0x00c5:
            r14 = 3670016(0x380000, float:5.142788E-39)
            r14 = r14 & r2
            if (r14 != 0) goto L_0x00da
            r14 = r5 & 64
            if (r14 != 0) goto L_0x00d7
            boolean r14 = r6.OooO0o(r12)
            if (r14 == 0) goto L_0x00d7
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00d9
        L_0x00d7:
            r14 = 524288(0x80000, float:7.34684E-40)
        L_0x00d9:
            r0 = r0 | r14
        L_0x00da:
            r14 = 29360128(0x1c00000, float:7.052966E-38)
            r14 = r14 & r2
            r24 = r7
            if (r14 != 0) goto L_0x00f3
            r14 = 128(0x80, float:1.794E-43)
            r7 = r5 & 128(0x80, float:1.794E-43)
            if (r7 != 0) goto L_0x00f0
            boolean r7 = r6.OooO0o(r3)
            if (r7 == 0) goto L_0x00f0
            r7 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00f2
        L_0x00f0:
            r7 = 4194304(0x400000, float:5.877472E-39)
        L_0x00f2:
            r0 = r0 | r7
        L_0x00f3:
            r7 = 234881024(0xe000000, float:1.5777218E-30)
            r7 = r7 & r2
            if (r7 != 0) goto L_0x0111
            r7 = 256(0x100, float:3.59E-43)
            r14 = r5 & 256(0x100, float:3.59E-43)
            r7 = r14
            r19 = r15
            r14 = r22
            if (r7 != 0) goto L_0x010c
            boolean r22 = r6.OooO0o(r14)
            if (r22 == 0) goto L_0x010c
            r22 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x010e
        L_0x010c:
            r22 = 33554432(0x2000000, float:9.403955E-38)
        L_0x010e:
            r0 = r0 | r22
            goto L_0x0115
        L_0x0111:
            r19 = r15
            r14 = r22
        L_0x0115:
            r7 = r5 & 512(0x200, float:7.175E-43)
            if (r7 == 0) goto L_0x011d
            r7 = 805306368(0x30000000, float:4.656613E-10)
        L_0x011b:
            r0 = r0 | r7
            goto L_0x012e
        L_0x011d:
            r7 = 1879048192(0x70000000, float:1.58456325E29)
            r7 = r7 & r2
            if (r7 != 0) goto L_0x012e
            boolean r7 = r6.OooO0oO(r1)
            if (r7 == 0) goto L_0x012b
            r7 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x011b
        L_0x012b:
            r7 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x011b
        L_0x012e:
            r7 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r7 = r7 & r0
            r22 = r3
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r7 != r3) goto L_0x0152
            boolean r3 = r6.OoooO0()
            if (r3 != 0) goto L_0x0140
            goto L_0x0152
        L_0x0140:
            r6.o0OoOo0()
            r34 = r19
            r16 = r22
            r18 = r14
            r14 = r12
            r12 = r10
            r13 = r11
            r10 = r8
            r11 = r9
            r9 = r24
            goto L_0x02dd
        L_0x0152:
            r6.o00O0O()
            boolean r3 = r6.Oooo0oO()
            r31 = -3670017(0xffffffffffc7ffff, float:NaN)
            r32 = -57345(0xffffffffffff1fff, float:NaN)
            r4 = 0
            if (r3 == 0) goto L_0x0230
            if (r21 == 0) goto L_0x0169
            oOOO0O0O.o000000o.OyIbF7L6XB r3 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x0166:
            r17 = 4
            goto L_0x016c
        L_0x0169:
            r3 = r24
            goto L_0x0166
        L_0x016c:
            r17 = r5 & 4
            if (r17 == 0) goto L_0x01bd
            androidx.compose.material.BottomDrawerValue r8 = androidx.compose.material.BottomDrawerValue.Closed
            java.lang.String r7 = "initialValue"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r7)
            r7 = -598115156(0xffffffffdc597cac, float:-2.44868592E17)
            r6.o0ooOO0(r7)
            androidx.compose.material.DrawerKt$rememberBottomDrawerState$1 r7 = androidx.compose.material.DrawerKt$rememberBottomDrawerState$1.INSTANCE
            r17 = r3
            java.lang.Object[] r3 = new java.lang.Object[r4]
            java.lang.String r4 = "confirmStateChange"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r4)
            androidx.compose.material.BottomDrawerState$Companion$Saver$1 r4 = androidx.compose.material.BottomDrawerState$Companion$Saver$1.INSTANCE
            r35 = r9
            androidx.compose.material.BottomDrawerState$Companion$Saver$2 r9 = new androidx.compose.material.BottomDrawerState$Companion$Saver$2
            r9.<init>(r7)
            int r24 = androidx.compose.runtime.saveable.cWbN6pumKk.HISPj7KHQ7
            r36 = r10
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r10 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            r37 = r11
            r11 = 15
            r10.<init>((int) r11, (java.lang.Object) r4, (java.lang.Object) r9)
            androidx.compose.material.DrawerKt$rememberBottomDrawerState$2 r4 = new androidx.compose.material.DrawerKt$rememberBottomDrawerState$2
            r4.<init>(r8, r7)
            r28 = 72
            r29 = 4
            r24 = r3
            r25 = r10
            r26 = r4
            r27 = r6
            java.lang.Object r3 = androidx.compose.runtime.saveable.Wja3o2vx62.Wja3o2vx62(r24, r25, r26, r27, r28, r29)
            r8 = r3
            oOOO0O0O.o00Ooo.BsUTWEAMAI r8 = (oOOO0O0O.o00Ooo.C2539BsUTWEAMAI) r8
            r3 = 0
            r6.OooOo(r3)
            r0 = r0 & -897(0xfffffffffffffc7f, float:NaN)
            goto L_0x01c5
        L_0x01bd:
            r17 = r3
            r35 = r9
            r36 = r10
            r37 = r11
        L_0x01c5:
            if (r30 == 0) goto L_0x01cc
            r9 = r20
        L_0x01c9:
            r3 = 16
            goto L_0x01cf
        L_0x01cc:
            r9 = r35
            goto L_0x01c9
        L_0x01cf:
            r3 = r3 & r5
            if (r3 == 0) goto L_0x01e3
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.material.C0324Oooo00o.HISPj7KHQ7()
            java.lang.Object r3 = r6.OooOOOO(r3)
            oOOO0O0O.o00Ooo.OoooOoO r3 = (oOOO0O0O.o00Ooo.C2592OoooOoO) r3
            oOOO0O0O.ooOO.HISPj7KHQ7 r10 = r3.HISPj7KHQ7()
            r0 = r0 & r32
            goto L_0x01e5
        L_0x01e3:
            r10 = r36
        L_0x01e5:
            if (r18 == 0) goto L_0x01ec
            float r11 = oOOO0O0O.o00Ooo.C2561OooOo.HISPj7KHQ7()
            goto L_0x01ee
        L_0x01ec:
            r11 = r37
        L_0x01ee:
            r3 = r5 & 64
            if (r3 == 0) goto L_0x0202
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r3 = r6.OooOOOO(r3)
            oOOO0O0O.o00Ooo.OooOO0O r3 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r3
            long r12 = r3.OooO0OO()
            r0 = r0 & r31
        L_0x0202:
            r3 = 128(0x80, float:1.794E-43)
            r3 = r3 & r5
            if (r3 == 0) goto L_0x0212
            long r3 = androidx.compose.material.OooO0OO.Wja3o2vx62(r12, r6)
            r7 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r0 = r0 & r7
        L_0x020f:
            r7 = 256(0x100, float:3.59E-43)
            goto L_0x0215
        L_0x0212:
            r3 = r22
            goto L_0x020f
        L_0x0215:
            r7 = r7 & r5
            if (r7 == 0) goto L_0x0220
            long r14 = oOOO0O0O.o00Ooo.C2561OooOo.Wja3o2vx62(r6)
            r7 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r0 = r0 & r7
        L_0x0220:
            r31 = r8
            r35 = r9
            r36 = r10
            r37 = r11
            r32 = r12
            r22 = r14
            r11 = r0
            r0 = r17
            goto L_0x0269
        L_0x0230:
            r35 = r9
            r36 = r10
            r37 = r11
            r6.o0OoOo0()
            r4 = 4
            r4 = r4 & r5
            if (r4 == 0) goto L_0x023f
            r0 = r0 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x023f:
            r4 = 16
            r4 = r4 & r5
            if (r4 == 0) goto L_0x0246
            r0 = r0 & r32
        L_0x0246:
            r4 = r5 & 64
            if (r4 == 0) goto L_0x024c
            r0 = r0 & r31
        L_0x024c:
            r4 = 128(0x80, float:1.794E-43)
            r4 = r4 & r5
            if (r4 == 0) goto L_0x0255
            r4 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r0 = r0 & r4
        L_0x0255:
            r3 = 256(0x100, float:3.59E-43)
            r3 = r3 & r5
            if (r3 == 0) goto L_0x025e
            r3 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r0 = r0 & r3
        L_0x025e:
            r11 = r0
            r31 = r8
            r32 = r12
            r3 = r22
            r0 = r24
            r22 = r14
        L_0x0269:
            r6.OooOoO0()
            r7 = 773894976(0x2e20b340, float:3.6538994E-11)
            r6.o0ooOO0(r7)
            r7 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r6.o0ooOO0(r7)
            java.lang.Object r7 = r6.OooooOo()
            java.lang.Object r8 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r7 != r8) goto L_0x028c
            kotlin.coroutines.EmptyCoroutineContext r7 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r7 = oOOO0O0O.o00oO0o.C3017OooOo.SJowARcXwM(r7, r6)
            androidx.compose.runtime.R7N8DF4OVS r7 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.DxDJysLV5r(r7, r6)
        L_0x028c:
            r8 = 0
            r6.OooOo(r8)
            androidx.compose.runtime.R7N8DF4OVS r7 = (androidx.compose.runtime.R7N8DF4OVS) r7
            oOOO0O0O.oO0oOoO0.OooOo0 r20 = r7.eyd3OXAZgV()
            r6.OooOo(r8)
            oOOO0O0O.o000000o.OooO0O0 r24 = androidx.compose.foundation.layout.OooO.BsUTWEAMAI(r0)
            androidx.compose.material.DrawerKt$BottomDrawer$1 r15 = new androidx.compose.material.DrawerKt$BottomDrawer$1
            r7 = r15
            r8 = r35
            r9 = r31
            r10 = r1
            r12 = r22
            r14 = r36
            r39 = r0
            r0 = r15
            r34 = r19
            r15 = r32
            r17 = r3
            r19 = r37
            r21 = r34
            r7.<init>(r8, r9, r10, r11, r12, r14, r15, r17, r19, r20, r21)
            r7 = 1220102512(0x48b94970, float:379467.5)
            androidx.compose.runtime.internal.HISPj7KHQ7 r27 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r6, r7, r0)
            r29 = 3072(0xc00, float:4.305E-42)
            r30 = 6
            r25 = 0
            r26 = 0
            r28 = r6
            androidx.compose.foundation.layout.R7N8DF4OVS.HISPj7KHQ7(r24, r25, r26, r27, r28, r29, r30)
            r9 = r39
            r16 = r3
            r18 = r22
            r10 = r31
            r14 = r32
            r11 = r35
            r12 = r36
            r13 = r37
        L_0x02dd:
            androidx.compose.runtime.OooO0Oo r0 = r6.OooOoo0()
            if (r0 != 0) goto L_0x02e4
            goto L_0x02f5
        L_0x02e4:
            androidx.compose.material.DrawerKt$BottomDrawer$2 r3 = new androidx.compose.material.DrawerKt$BottomDrawer$2
            r7 = r3
            r8 = r34
            r20 = r1
            r21 = r2
            r22 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r16, r18, r20, r21, r22)
            r0.OooOoO0(r3)
        L_0x02f5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.DrawerKt$BottomDrawer$2.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
