package androidx.compose.animation;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0802BsUTWEAMAI;
import oOOO0O0O.OoooOoo.C0807OooO0O0;
import oOOO0O0O.OoooOoo.C0825OyIbF7L6XB;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AnimatedVisibilityKt$AnimatedVisibility$4 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function3<C0802BsUTWEAMAI, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C0825OyIbF7L6XB $enter;
    final /* synthetic */ C0807OooO0O0 $exit;
    final /* synthetic */ String $label;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ C0974OooOoo $this_AnimatedVisibility;
    final /* synthetic */ boolean $visible;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityKt$AnimatedVisibility$4(C0974OooOoo oooOoo, boolean z, OooO0O0 oooO0O0, C0825OyIbF7L6XB oyIbF7L6XB, C0807OooO0O0 oooO0O02, String str, Function3<? super C0802BsUTWEAMAI, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$this_AnimatedVisibility = oooOoo;
        this.$visible = z;
        this.$modifier = oooO0O0;
        this.$enter = oyIbF7L6XB;
        this.$exit = oooO0O02;
        this.$label = str;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r20, int r21) {
        /*
            r19 = this;
            r0 = r19
            oOOO0O0O.OooooOo.OooOoo r2 = r0.$this_AnimatedVisibility
            boolean r3 = r0.$visible
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.$modifier
            oOOO0O0O.OoooOoo.OyIbF7L6XB r4 = r0.$enter
            oOOO0O0O.OoooOoo.OooO0O0 r5 = r0.$exit
            java.lang.String r6 = r0.$label
            kotlin.jvm.functions.Function3<oOOO0O0O.OoooOoo.BsUTWEAMAI, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r15 = r0.$content
            int r7 = r0.$$changed
            r14 = r7 | 1
            int r13 = r0.$$default
            java.lang.String r8 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r8)
            java.lang.String r8 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r8)
            r12 = r20
            androidx.compose.runtime.DxDJysLV5r r12 = (androidx.compose.runtime.DxDJysLV5r) r12
            r8 = -1741346906(0xffffffff983527a6, float:-2.341372E-24)
            r12.o0ooOOo(r8)
            r8 = r13 & 1
            if (r8 == 0) goto L_0x0031
            r7 = r7 | 49
            goto L_0x0043
        L_0x0031:
            r7 = r14 & 112(0x70, float:1.57E-43)
            if (r7 != 0) goto L_0x0042
            boolean r7 = r12.OooO0oo(r3)
            if (r7 == 0) goto L_0x003e
            r7 = 32
            goto L_0x0040
        L_0x003e:
            r7 = 16
        L_0x0040:
            r7 = r7 | r14
            goto L_0x0043
        L_0x0042:
            r7 = r14
        L_0x0043:
            r8 = r13 & 2
            if (r8 == 0) goto L_0x004a
            r7 = r7 | 384(0x180, float:5.38E-43)
            goto L_0x005a
        L_0x004a:
            r9 = r14 & 896(0x380, float:1.256E-42)
            if (r9 != 0) goto L_0x005a
            boolean r9 = r12.OooO0oO(r1)
            if (r9 == 0) goto L_0x0057
            r9 = 256(0x100, float:3.59E-43)
            goto L_0x0059
        L_0x0057:
            r9 = 128(0x80, float:1.794E-43)
        L_0x0059:
            r7 = r7 | r9
        L_0x005a:
            r9 = r13 & 4
            if (r9 == 0) goto L_0x0061
            r7 = r7 | 3072(0xc00, float:4.305E-42)
            goto L_0x0071
        L_0x0061:
            r10 = r14 & 7168(0x1c00, float:1.0045E-41)
            if (r10 != 0) goto L_0x0071
            boolean r10 = r12.OooO0oO(r4)
            if (r10 == 0) goto L_0x006e
            r10 = 2048(0x800, float:2.87E-42)
            goto L_0x0070
        L_0x006e:
            r10 = 1024(0x400, float:1.435E-42)
        L_0x0070:
            r7 = r7 | r10
        L_0x0071:
            r10 = r13 & 8
            r11 = 57344(0xe000, float:8.0356E-41)
            if (r10 == 0) goto L_0x007b
            r7 = r7 | 24576(0x6000, float:3.4438E-41)
            goto L_0x008c
        L_0x007b:
            r16 = r14 & r11
            if (r16 != 0) goto L_0x008c
            boolean r16 = r12.OooO0oO(r5)
            if (r16 == 0) goto L_0x0088
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L_0x008a
        L_0x0088:
            r16 = 8192(0x2000, float:1.14794E-41)
        L_0x008a:
            r7 = r7 | r16
        L_0x008c:
            r16 = r13 & 16
            r17 = 458752(0x70000, float:6.42848E-40)
            if (r16 == 0) goto L_0x0097
            r18 = 196608(0x30000, float:2.75506E-40)
        L_0x0094:
            r7 = r7 | r18
            goto L_0x00a7
        L_0x0097:
            r18 = r14 & r17
            if (r18 != 0) goto L_0x00a7
            boolean r18 = r12.OooO0oO(r6)
            if (r18 == 0) goto L_0x00a4
            r18 = 131072(0x20000, float:1.83671E-40)
            goto L_0x0094
        L_0x00a4:
            r18 = 65536(0x10000, float:9.18355E-41)
            goto L_0x0094
        L_0x00a7:
            r18 = r13 & 32
            if (r18 == 0) goto L_0x00b0
            r18 = 1572864(0x180000, float:2.204052E-39)
        L_0x00ad:
            r7 = r7 | r18
            goto L_0x00c2
        L_0x00b0:
            r18 = 3670016(0x380000, float:5.142788E-39)
            r18 = r14 & r18
            if (r18 != 0) goto L_0x00c2
            boolean r18 = r12.OooO0oO(r15)
            if (r18 == 0) goto L_0x00bf
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00ad
        L_0x00bf:
            r18 = 524288(0x80000, float:7.34684E-40)
            goto L_0x00ad
        L_0x00c2:
            r18 = 2995921(0x2db6d1, float:4.19818E-39)
            r11 = r7 & r18
            r0 = 599184(0x92490, float:8.39636E-40)
            if (r11 != r0) goto L_0x00e0
            boolean r0 = r12.OoooO0()
            if (r0 != 0) goto L_0x00d3
            goto L_0x00e0
        L_0x00d3:
            r12.o0OoOo0()
            r7 = r6
            r0 = r12
            r17 = r13
            r18 = r14
        L_0x00dc:
            r6 = r5
            r5 = r4
            r4 = r1
            goto L_0x013d
        L_0x00e0:
            if (r8 == 0) goto L_0x00e4
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x00e4:
            r0 = 3
            r8 = 0
            if (r9 == 0) goto L_0x00f4
            oOOO0O0O.OoooOoo.OooO00o r4 = androidx.compose.animation.cWbN6pumKk.OyIbF7L6XB(r8, r0)
            oOOO0O0O.OoooOoo.OooO00o r9 = androidx.compose.animation.cWbN6pumKk.BsUTWEAMAI()
            oOOO0O0O.OoooOoo.OooO00o r4 = r4.Wja3o2vx62(r9)
        L_0x00f4:
            if (r10 == 0) goto L_0x0102
            oOOO0O0O.OoooOoo.OooO0OO r0 = androidx.compose.animation.cWbN6pumKk.OooO00o(r8, r0)
            oOOO0O0O.OoooOoo.OooO0OO r5 = androidx.compose.animation.cWbN6pumKk.OooO0OO()
            oOOO0O0O.OoooOoo.OooO0OO r5 = r0.Wja3o2vx62(r5)
        L_0x0102:
            if (r16 == 0) goto L_0x0106
            java.lang.String r6 = "AnimatedVisibility"
        L_0x0106:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            int r8 = r7 >> 3
            r9 = r8 & 14
            int r10 = r7 >> 12
            r10 = r10 & 112(0x70, float:1.57E-43)
            r9 = r9 | r10
            r10 = 0
            androidx.compose.animation.core.cWbN6pumKk r0 = androidx.compose.animation.core.BsUTWEAMAI.OooO0o0(r0, r6, r12, r9, r10)
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3 r9 = androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3.INSTANCE
            r10 = r7 & 896(0x380, float:1.256E-42)
            r10 = r10 | 48
            r11 = r7 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r11
            r7 = r7 | r10
            r8 = r8 & r17
            r16 = r7 | r8
            r7 = r0
            r8 = r9
            r9 = r1
            r10 = r4
            r11 = r5
            r0 = r12
            r12 = r15
            r17 = r13
            r13 = r0
            r18 = r14
            r14 = r16
            androidx.compose.animation.HISPj7KHQ7.Wja3o2vx62(r7, r8, r9, r10, r11, r12, r13, r14)
            r7 = r6
            goto L_0x00dc
        L_0x013d:
            androidx.compose.runtime.OooO0Oo r0 = r0.OooOoo0()
            if (r0 != 0) goto L_0x0144
            goto L_0x0152
        L_0x0144:
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4 r11 = new androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
            r1 = r11
            r8 = r15
            r9 = r18
            r10 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0.OooOoO0(r11)
        L_0x0152:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
