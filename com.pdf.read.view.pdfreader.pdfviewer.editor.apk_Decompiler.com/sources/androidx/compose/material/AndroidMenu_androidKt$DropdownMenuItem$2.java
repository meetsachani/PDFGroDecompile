package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AndroidMenu_androidKt$DropdownMenuItem$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function0<Unit> $onClick;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidMenu_androidKt$DropdownMenuItem$2(Function0<Unit> function0, OooO0O0 oooO0O0, boolean z, C0971OooOoO oooOoO, C0933OooO0OO oooO0OO, Function3<? super C0974OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$onClick = function0;
        this.$modifier = oooO0O0;
        this.$enabled = z;
        this.$contentPadding = oooOoO;
        this.$interactionSource = oooO0OO;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: oOOO0O0O.OooooOO.OooO0OO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r19, int r20) {
        /*
            r18 = this;
            r0 = r18
            kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r0.$onClick
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.$modifier
            boolean r2 = r0.$enabled
            oOOO0O0O.OooooOo.OooOoO r3 = r0.$contentPadding
            oOOO0O0O.OooooOO.OooO0OO r4 = r0.$interactionSource
            kotlin.jvm.functions.Function3<oOOO0O0O.OooooOo.OooOoo, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r11 = r0.$content
            int r5 = r0.$$changed
            r12 = r5 | 1
            int r13 = r0.$$default
            java.lang.String r6 = "onClick"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r6)
            java.lang.String r6 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r6)
            r14 = r19
            androidx.compose.runtime.DxDJysLV5r r14 = (androidx.compose.runtime.DxDJysLV5r) r14
            r6 = -1988562892(0xffffffff8978f034, float:-2.9964857E-33)
            r14.o0ooOOo(r6)
            r6 = r13 & 1
            if (r6 == 0) goto L_0x002f
            r5 = r5 | 7
            goto L_0x003f
        L_0x002f:
            r5 = r12 & 14
            if (r5 != 0) goto L_0x003e
            boolean r5 = r14.OooO0oO(r10)
            if (r5 == 0) goto L_0x003b
            r5 = 4
            goto L_0x003c
        L_0x003b:
            r5 = 2
        L_0x003c:
            r5 = r5 | r12
            goto L_0x003f
        L_0x003e:
            r5 = r12
        L_0x003f:
            r6 = r13 & 2
            if (r6 == 0) goto L_0x0046
            r5 = r5 | 48
            goto L_0x0056
        L_0x0046:
            r7 = r12 & 112(0x70, float:1.57E-43)
            if (r7 != 0) goto L_0x0056
            boolean r7 = r14.OooO0oO(r1)
            if (r7 == 0) goto L_0x0053
            r7 = 32
            goto L_0x0055
        L_0x0053:
            r7 = 16
        L_0x0055:
            r5 = r5 | r7
        L_0x0056:
            r7 = r13 & 4
            if (r7 == 0) goto L_0x005d
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L_0x006d
        L_0x005d:
            r8 = r12 & 896(0x380, float:1.256E-42)
            if (r8 != 0) goto L_0x006d
            boolean r8 = r14.OooO0oo(r2)
            if (r8 == 0) goto L_0x006a
            r8 = 256(0x100, float:3.59E-43)
            goto L_0x006c
        L_0x006a:
            r8 = 128(0x80, float:1.794E-43)
        L_0x006c:
            r5 = r5 | r8
        L_0x006d:
            r8 = r13 & 8
            if (r8 == 0) goto L_0x0074
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L_0x0084
        L_0x0074:
            r9 = r12 & 7168(0x1c00, float:1.0045E-41)
            if (r9 != 0) goto L_0x0084
            boolean r9 = r14.OooO0oO(r3)
            if (r9 == 0) goto L_0x0081
            r9 = 2048(0x800, float:2.87E-42)
            goto L_0x0083
        L_0x0081:
            r9 = 1024(0x400, float:1.435E-42)
        L_0x0083:
            r5 = r5 | r9
        L_0x0084:
            r9 = r13 & 16
            if (r9 == 0) goto L_0x008b
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto L_0x009d
        L_0x008b:
            r15 = 57344(0xe000, float:8.0356E-41)
            r15 = r15 & r12
            if (r15 != 0) goto L_0x009d
            boolean r15 = r14.OooO0oO(r4)
            if (r15 == 0) goto L_0x009a
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L_0x009c
        L_0x009a:
            r15 = 8192(0x2000, float:1.14794E-41)
        L_0x009c:
            r5 = r5 | r15
        L_0x009d:
            r15 = r13 & 32
            if (r15 == 0) goto L_0x00a5
            r15 = 196608(0x30000, float:2.75506E-40)
        L_0x00a3:
            r5 = r5 | r15
            goto L_0x00b6
        L_0x00a5:
            r15 = 458752(0x70000, float:6.42848E-40)
            r15 = r15 & r12
            if (r15 != 0) goto L_0x00b6
            boolean r15 = r14.OooO0oO(r11)
            if (r15 == 0) goto L_0x00b3
            r15 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00a3
        L_0x00b3:
            r15 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00a3
        L_0x00b6:
            r15 = 374491(0x5b6db, float:5.24774E-40)
            r15 = r15 & r5
            r0 = 74898(0x12492, float:1.04954E-40)
            if (r15 != r0) goto L_0x00ce
            boolean r0 = r14.OoooO0()
            if (r0 != 0) goto L_0x00c6
            goto L_0x00ce
        L_0x00c6:
            r14.o0OoOo0()
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L_0x0116
        L_0x00ce:
            if (r6 == 0) goto L_0x00d2
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x00d2:
            r0 = r1
            if (r7 == 0) goto L_0x00d6
            r2 = 1
        L_0x00d6:
            r15 = r2
            if (r8 == 0) goto L_0x00dd
            oOOO0O0O.OooooOo.OooOoO r3 = oOOO0O0O.o00Ooo.C2583Oooo0oo.HISPj7KHQ7()
        L_0x00dd:
            r16 = r3
            if (r9 == 0) goto L_0x00fc
            r1 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r14.o0ooOO0(r1)
            java.lang.Object r1 = r14.OooooOo()
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r2) goto L_0x00f5
            oOOO0O0O.OooooOO.OooO0Oo r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r14)
        L_0x00f5:
            r2 = 0
            r14.OooOo(r2)
            r4 = r1
            oOOO0O0O.OooooOO.OooO0OO r4 = (oOOO0O0O.OooooOO.C0933OooO0OO) r4
        L_0x00fc:
            r17 = r4
            r1 = 524286(0x7fffe, float:7.34681E-40)
            r8 = r5 & r1
            r9 = 0
            r1 = r10
            r2 = r0
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r11
            r7 = r14
            androidx.compose.material.C0314OooOo0o.Wja3o2vx62(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r3 = r0
            r4 = r15
            r5 = r16
            r6 = r17
        L_0x0116:
            androidx.compose.runtime.OooO0Oo r0 = r14.OooOoo0()
            if (r0 != 0) goto L_0x011d
            goto L_0x012a
        L_0x011d:
            androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$2 r14 = new androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$2
            r1 = r14
            r2 = r10
            r7 = r11
            r8 = r12
            r9 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.OooOoO0(r14)
        L_0x012a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.AndroidMenu_androidKt$DropdownMenuItem$2.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
