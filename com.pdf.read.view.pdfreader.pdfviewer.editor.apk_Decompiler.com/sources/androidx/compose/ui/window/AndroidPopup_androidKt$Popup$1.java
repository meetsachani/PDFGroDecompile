package androidx.compose.ui.window;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000O00.OooO0OO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AndroidPopup_androidKt$Popup$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ DxDJysLV5r $alignment;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ long $offset;
    final /* synthetic */ Function0<Unit> $onDismissRequest;
    final /* synthetic */ OooO0OO $properties;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidPopup_androidKt$Popup$1(DxDJysLV5r dxDJysLV5r, long j, Function0<Unit> function0, OooO0OO oooO0OO, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.$alignment = dxDJysLV5r;
        this.$offset = j;
        this.$onDismissRequest = function0;
        this.$properties = oooO0OO;
        this.$content = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: oOOO0O0O.o000O00.HISPj7KHQ7} */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00df, code lost:
        if ((r13 & 8) != 0) goto L_0x00d7;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r19, int r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = 16
            r2 = 2
            r3 = 4
            oOOO0O0O.o000000o.DxDJysLV5r r4 = r0.$alignment
            long r5 = r0.$offset
            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r0.$onDismissRequest
            oOOO0O0O.o000O00.OooO0OO r8 = r0.$properties
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r15 = r0.$content
            int r9 = r0.$$changed
            r14 = r9 | 1
            int r13 = r0.$$default
            int r10 = androidx.compose.ui.window.DxDJysLV5r.HISPj7KHQ7
            java.lang.String r10 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r10)
            r12 = r19
            androidx.compose.runtime.DxDJysLV5r r12 = (androidx.compose.runtime.DxDJysLV5r) r12
            r10 = 295309329(0x119a1011, float:2.4306818E-28)
            r12.o0ooOOo(r10)
            r10 = r13 & 1
            if (r10 == 0) goto L_0x002e
            r9 = r9 | 7
            goto L_0x003e
        L_0x002e:
            r9 = r14 & 14
            if (r9 != 0) goto L_0x003d
            boolean r9 = r12.OooO0oO(r4)
            if (r9 == 0) goto L_0x003a
            r9 = r3
            goto L_0x003b
        L_0x003a:
            r9 = r2
        L_0x003b:
            r9 = r9 | r14
            goto L_0x003e
        L_0x003d:
            r9 = r14
        L_0x003e:
            r2 = r2 & r13
            if (r2 == 0) goto L_0x0044
            r9 = r9 | 48
            goto L_0x0053
        L_0x0044:
            r11 = r14 & 112(0x70, float:1.57E-43)
            if (r11 != 0) goto L_0x0053
            boolean r11 = r12.OooO0o(r5)
            if (r11 == 0) goto L_0x0051
            r11 = 32
            goto L_0x0052
        L_0x0051:
            r11 = r1
        L_0x0052:
            r9 = r9 | r11
        L_0x0053:
            r3 = r3 & r13
            if (r3 == 0) goto L_0x0059
            r9 = r9 | 384(0x180, float:5.38E-43)
            goto L_0x0069
        L_0x0059:
            r11 = r14 & 896(0x380, float:1.256E-42)
            if (r11 != 0) goto L_0x0069
            boolean r11 = r12.OooO0oO(r7)
            if (r11 == 0) goto L_0x0066
            r11 = 256(0x100, float:3.59E-43)
            goto L_0x0068
        L_0x0066:
            r11 = 128(0x80, float:1.794E-43)
        L_0x0068:
            r9 = r9 | r11
        L_0x0069:
            r11 = r14 & 7168(0x1c00, float:1.0045E-41)
            if (r11 != 0) goto L_0x007d
            r11 = r13 & 8
            if (r11 != 0) goto L_0x007a
            boolean r11 = r12.OooO0oO(r8)
            if (r11 == 0) goto L_0x007a
            r11 = 2048(0x800, float:2.87E-42)
            goto L_0x007c
        L_0x007a:
            r11 = 1024(0x400, float:1.435E-42)
        L_0x007c:
            r9 = r9 | r11
        L_0x007d:
            r1 = r1 & r13
            if (r1 == 0) goto L_0x0083
            r9 = r9 | 24576(0x6000, float:3.4438E-41)
            goto L_0x0095
        L_0x0083:
            r1 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r14
            if (r1 != 0) goto L_0x0095
            boolean r1 = r12.OooO0oO(r15)
            if (r1 == 0) goto L_0x0092
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0094
        L_0x0092:
            r1 = 8192(0x2000, float:1.14794E-41)
        L_0x0094:
            r9 = r9 | r1
        L_0x0095:
            r1 = 46811(0xb6db, float:6.5596E-41)
            r1 = r1 & r9
            r11 = 9362(0x2492, float:1.3119E-41)
            if (r1 != r11) goto L_0x00b3
            boolean r1 = r12.OoooO0()
            if (r1 != 0) goto L_0x00a4
            goto L_0x00b3
        L_0x00a4:
            r12.o0OoOo0()
            r10 = r4
            r1 = r12
            r17 = r13
            r16 = r14
            r2 = r15
        L_0x00ae:
            r11 = r5
            r13 = r7
            r14 = r8
            goto L_0x012a
        L_0x00b3:
            r12.o00O0O()
            boolean r1 = r12.Oooo0oO()
            r11 = 0
            if (r1 == 0) goto L_0x00da
            if (r10 == 0) goto L_0x00c3
            oOOO0O0O.o000000o.DxDJysLV5r r4 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OooO0o()
        L_0x00c3:
            if (r2 == 0) goto L_0x00c9
            long r5 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(r11, r11)
        L_0x00c9:
            if (r3 == 0) goto L_0x00cc
            r7 = 0
        L_0x00cc:
            r1 = r13 & 8
            if (r1 == 0) goto L_0x00e2
            oOOO0O0O.o000O00.OooO0OO r8 = new oOOO0O0O.o000O00.OooO0OO
            r1 = 63
            r8.<init>(r1, r11, r11)
        L_0x00d7:
            r9 = r9 & -7169(0xffffffffffffe3ff, float:NaN)
            goto L_0x00e2
        L_0x00da:
            r12.o0OoOo0()
            r1 = r13 & 8
            if (r1 == 0) goto L_0x00e2
            goto L_0x00d7
        L_0x00e2:
            r12.OooOoO0()
            oOOO0O0O.o000Ooo.cWbN6pumKk r1 = new oOOO0O0O.o000Ooo.cWbN6pumKk
            r1.<init>(r5)
            r2 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r12.o0ooOO0(r2)
            boolean r2 = r12.OooO0oO(r4)
            boolean r1 = r12.OooO0oO(r1)
            r1 = r1 | r2
            java.lang.Object r2 = r12.OooooOo()
            if (r1 != 0) goto L_0x0105
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r1) goto L_0x010d
        L_0x0105:
            oOOO0O0O.o000O00.HISPj7KHQ7 r2 = new oOOO0O0O.o000O00.HISPj7KHQ7
            r2.<init>(r4, r5)
            r12.o000000(r2)
        L_0x010d:
            r12.OooOo(r11)
            r1 = r2
            oOOO0O0O.o000O00.HISPj7KHQ7 r1 = (oOOO0O0O.o000O00.HISPj7KHQ7) r1
            int r2 = r9 >> 3
            r2 = r2 & 8176(0x1ff0, float:1.1457E-41)
            r3 = 0
            r9 = r1
            r10 = r7
            r11 = r8
            r1 = r12
            r12 = r15
            r17 = r13
            r13 = r1
            r16 = r14
            r14 = r2
            r2 = r15
            r15 = r3
            androidx.compose.ui.window.DxDJysLV5r.HISPj7KHQ7(r9, r10, r11, r12, r13, r14, r15)
            r10 = r4
            goto L_0x00ae
        L_0x012a:
            androidx.compose.runtime.OooO0Oo r1 = r1.OooOoo0()
            if (r1 != 0) goto L_0x0131
            goto L_0x013b
        L_0x0131:
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1 r3 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
            r9 = r3
            r15 = r2
            r9.<init>(r10, r11, r13, r14, r15, r16, r17)
            r1.OooOoO0(r3)
        L_0x013b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
