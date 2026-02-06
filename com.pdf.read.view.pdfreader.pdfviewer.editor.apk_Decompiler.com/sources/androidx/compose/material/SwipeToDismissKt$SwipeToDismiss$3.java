package androidx.compose.material;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2565OooOo0o;
import oOOO0O0O.o00Ooo.C2612o00Ooo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class SwipeToDismissKt$SwipeToDismiss$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> $background;
    final /* synthetic */ Set<DismissDirection> $directions;
    final /* synthetic */ Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> $dismissContent;
    final /* synthetic */ Function1<DismissDirection, C2612o00Ooo> $dismissThresholds;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ C2565OooOo0o $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SwipeToDismissKt$SwipeToDismiss$3(C2565OooOo0o oooOo0o, OooO0O0 oooO0O0, Set<? extends DismissDirection> set, Function1<? super DismissDirection, ? extends C2612o00Ooo> function1, Function3<? super C0974OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, Function3<? super C0974OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function32, int i, int i2) {
        super(2);
        this.$state = oooOo0o;
        this.$modifier = oooO0O0;
        this.$directions = set;
        this.$dismissThresholds = function1;
        this.$background = function3;
        this.$dismissContent = function32;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r24, int r25) {
        /*
            r23 = this;
            r0 = r23
            oOOO0O0O.o00Ooo.OooOo0o r8 = r0.$state
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.$modifier
            java.util.Set<androidx.compose.material.DismissDirection> r2 = r0.$directions
            kotlin.jvm.functions.Function1<androidx.compose.material.DismissDirection, oOOO0O0O.o00Ooo.o00Ooo> r3 = r0.$dismissThresholds
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooOoo, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r9 = r0.$background
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooOoo, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r10 = r0.$dismissContent
            int r4 = r0.$$changed
            r11 = r4 | 1
            int r12 = r0.$$default
            java.lang.String r5 = "state"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r5)
            java.lang.String r5 = "background"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r5)
            java.lang.String r5 = "dismissContent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r5)
            r15 = r24
            androidx.compose.runtime.DxDJysLV5r r15 = (androidx.compose.runtime.DxDJysLV5r) r15
            r5 = 634380143(0x25cfdf6f, float:3.606018E-16)
            r15.o0ooOOo(r5)
            r5 = r12 & 1
            r6 = 4
            if (r5 == 0) goto L_0x0035
            r4 = r4 | 7
            goto L_0x0045
        L_0x0035:
            r4 = r11 & 14
            if (r4 != 0) goto L_0x0044
            boolean r4 = r15.OooO0oO(r8)
            if (r4 == 0) goto L_0x0041
            r4 = r6
            goto L_0x0042
        L_0x0041:
            r4 = 2
        L_0x0042:
            r4 = r4 | r11
            goto L_0x0045
        L_0x0044:
            r4 = r11
        L_0x0045:
            r5 = r12 & 2
            if (r5 == 0) goto L_0x004c
            r4 = r4 | 48
            goto L_0x005c
        L_0x004c:
            r7 = r11 & 112(0x70, float:1.57E-43)
            if (r7 != 0) goto L_0x005c
            boolean r7 = r15.OooO0oO(r1)
            if (r7 == 0) goto L_0x0059
            r7 = 32
            goto L_0x005b
        L_0x0059:
            r7 = 16
        L_0x005b:
            r4 = r4 | r7
        L_0x005c:
            r7 = r12 & 4
            if (r7 == 0) goto L_0x0062
            r4 = r4 | 128(0x80, float:1.794E-43)
        L_0x0062:
            r13 = r12 & 8
            if (r13 == 0) goto L_0x0069
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L_0x0079
        L_0x0069:
            r14 = r11 & 7168(0x1c00, float:1.0045E-41)
            if (r14 != 0) goto L_0x0079
            boolean r14 = r15.OooO0oO(r3)
            if (r14 == 0) goto L_0x0076
            r14 = 2048(0x800, float:2.87E-42)
            goto L_0x0078
        L_0x0076:
            r14 = 1024(0x400, float:1.435E-42)
        L_0x0078:
            r4 = r4 | r14
        L_0x0079:
            r14 = r12 & 16
            if (r14 == 0) goto L_0x0080
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L_0x0092
        L_0x0080:
            r14 = 57344(0xe000, float:8.0356E-41)
            r14 = r14 & r11
            if (r14 != 0) goto L_0x0092
            boolean r14 = r15.OooO0oO(r9)
            if (r14 == 0) goto L_0x008f
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0091
        L_0x008f:
            r14 = 8192(0x2000, float:1.14794E-41)
        L_0x0091:
            r4 = r4 | r14
        L_0x0092:
            r14 = r12 & 32
            if (r14 == 0) goto L_0x009a
            r14 = 196608(0x30000, float:2.75506E-40)
        L_0x0098:
            r4 = r4 | r14
            goto L_0x00ab
        L_0x009a:
            r14 = 458752(0x70000, float:6.42848E-40)
            r14 = r14 & r11
            if (r14 != 0) goto L_0x00ab
            boolean r14 = r15.OooO0oO(r10)
            if (r14 == 0) goto L_0x00a8
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L_0x0098
        L_0x00a8:
            r14 = 65536(0x10000, float:9.18355E-41)
            goto L_0x0098
        L_0x00ab:
            if (r7 != r6) goto L_0x00c7
            r6 = 374491(0x5b6db, float:5.24774E-40)
            r6 = r6 & r4
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r6 != r14) goto L_0x00c7
            boolean r6 = r15.OoooO0()
            if (r6 != 0) goto L_0x00bd
            goto L_0x00c7
        L_0x00bd:
            r15.o0OoOo0()
            r20 = r1
            r4 = r2
            r5 = r3
            r3 = r15
            goto L_0x0129
        L_0x00c7:
            r15.o00O0O()
            boolean r6 = r15.Oooo0oO()
            if (r6 == 0) goto L_0x00f0
            if (r5 == 0) goto L_0x00d4
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x00d4:
            if (r7 == 0) goto L_0x00e4
            androidx.compose.material.DismissDirection r2 = androidx.compose.material.DismissDirection.EndToStart
            androidx.compose.material.DismissDirection r5 = androidx.compose.material.DismissDirection.StartToEnd
            androidx.compose.material.DismissDirection[] r2 = new androidx.compose.material.DismissDirection[]{r2, r5}
            java.util.Set r2 = oOOO0O0O.oO0oO0.C8179OooO0oO.o00000O0(r2)
            r4 = r4 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x00e4:
            if (r13 == 0) goto L_0x00e8
            androidx.compose.material.SwipeToDismissKt$SwipeToDismiss$1 r3 = androidx.compose.material.SwipeToDismissKt$SwipeToDismiss$1.INSTANCE
        L_0x00e8:
            r20 = r1
            r21 = r2
            r22 = r3
            r13 = r4
            goto L_0x00f8
        L_0x00f0:
            r15.o0OoOo0()
            if (r7 == 0) goto L_0x00e8
            r4 = r4 & -897(0xfffffffffffffc7f, float:NaN)
            goto L_0x00e8
        L_0x00f8:
            r15.OooOoO0()
            androidx.compose.material.SwipeToDismissKt$SwipeToDismiss$2 r14 = new androidx.compose.material.SwipeToDismissKt$SwipeToDismiss$2
            r1 = r14
            r2 = r21
            r3 = r22
            r4 = r13
            r5 = r8
            r6 = r9
            r7 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r1 = 338007641(0x14259659, float:8.360022E-27)
            androidx.compose.runtime.internal.HISPj7KHQ7 r16 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(r15, r1, r14)
            int r1 = r13 >> 3
            r1 = r1 & 14
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            r2 = 0
            r19 = 6
            r14 = 0
            r13 = r20
            r3 = r15
            r15 = r2
            r17 = r3
            r18 = r1
            androidx.compose.foundation.layout.R7N8DF4OVS.HISPj7KHQ7(r13, r14, r15, r16, r17, r18, r19)
            r4 = r21
            r5 = r22
        L_0x0129:
            androidx.compose.runtime.OooO0Oo r13 = r3.OooOoo0()
            if (r13 != 0) goto L_0x0130
            goto L_0x0140
        L_0x0130:
            androidx.compose.material.SwipeToDismissKt$SwipeToDismiss$3 r14 = new androidx.compose.material.SwipeToDismissKt$SwipeToDismiss$3
            r1 = r14
            r2 = r8
            r3 = r20
            r6 = r9
            r7 = r10
            r8 = r11
            r9 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r13.OooOoO0(r14)
        L_0x0140:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.SwipeToDismissKt$SwipeToDismiss$3.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
