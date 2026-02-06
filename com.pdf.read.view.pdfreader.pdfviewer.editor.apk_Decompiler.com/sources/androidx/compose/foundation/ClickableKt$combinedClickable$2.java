package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000o0.C1292BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ClickableKt$combinedClickable$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ String $onClickLabel;
    final /* synthetic */ Function0<Unit> $onDoubleClick;
    final /* synthetic */ Function0<Unit> $onLongClick;
    final /* synthetic */ String $onLongClickLabel;
    final /* synthetic */ C1292BsUTWEAMAI $role;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickableKt$combinedClickable$2(boolean z, String str, C1292BsUTWEAMAI bsUTWEAMAI, String str2, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        super(3);
        this.$enabled = z;
        this.$onClickLabel = str;
        this.$role = bsUTWEAMAI;
        this.$onLongClickLabel = str2;
        this.$onLongClick = function0;
        this.$onDoubleClick = function02;
        this.$onClick = function03;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v0, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v2, resolved type: androidx.compose.foundation.ClickableKt$combinedClickable-XVZzFYc$$inlined$debugInspectorInfo$1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v9, resolved type: androidx.compose.foundation.ClickableKt$combinedClickable-XVZzFYc$$inlined$debugInspectorInfo$1} */
    /* JADX WARNING: type inference failed for: r16v1 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o000000o.OooO0O0 invoke(oOOO0O0O.o000000o.OooO0O0 r25, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r26, int r27) {
        /*
            r24 = this;
            r0 = r24
            java.lang.String r1 = "$this$composed"
            r2 = r25
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r1)
            r1 = r26
            androidx.compose.runtime.DxDJysLV5r r1 = (androidx.compose.runtime.DxDJysLV5r) r1
            r2 = 1969174843(0x755f393b, float:2.8296948E32)
            r1.o0ooOO0(r2)
            oOOO0O0O.o000000o.OyIbF7L6XB r2 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.foundation.OyIbF7L6XB.HISPj7KHQ7()
            java.lang.Object r3 = r1.OooOOOO(r3)
            oOOO0O0O.Ooooo0o.OooO0oO r3 = (oOOO0O0O.Ooooo0o.C0891OooO0oO) r3
            r4 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r1.o0ooOO0(r4)
            java.lang.Object r4 = r1.OooooOo()
            java.lang.Object r5 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r4 != r5) goto L_0x0033
            oOOO0O0O.OooooOO.OooO0Oo r4 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOo(r1)
        L_0x0033:
            r14 = 0
            r1.OooOo(r14)
            r15 = r4
            oOOO0O0O.OooooOO.OooO0OO r15 = (oOOO0O0O.OooooOO.C0933OooO0OO) r15
            boolean r13 = r0.$enabled
            java.lang.String r12 = r0.$onClickLabel
            oOOO0O0O.o0000o0.BsUTWEAMAI r11 = r0.$role
            java.lang.String r10 = r0.$onLongClickLabel
            kotlin.jvm.functions.Function0<kotlin.Unit> r9 = r0.$onLongClick
            kotlin.jvm.functions.Function0<kotlin.Unit> r8 = r0.$onDoubleClick
            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r0.$onClick
            java.lang.String r4 = "interactionSource"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r4)
            java.lang.String r4 = "onClick"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r4)
            boolean r4 = androidx.compose.ui.platform.C0348OooO0Oo.eyd3OXAZgV()
            if (r4 == 0) goto L_0x007d
            androidx.compose.foundation.ClickableKt$combinedClickable-XVZzFYc$$inlined$debugInspectorInfo$1 r16 = new androidx.compose.foundation.ClickableKt$combinedClickable-XVZzFYc$$inlined$debugInspectorInfo$1
            r4 = r16
            r5 = r13
            r6 = r12
            r17 = r7
            r7 = r11
            r18 = r8
            r8 = r17
            r19 = r9
            r9 = r18
            r20 = r10
            r10 = r19
            r21 = r11
            r11 = r20
            r22 = r12
            r12 = r3
            r23 = r13
            r13 = r15
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L_0x007a:
            r13 = r16
            goto L_0x0090
        L_0x007d:
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r10
            r21 = r11
            r22 = r12
            r23 = r13
            kotlin.jvm.functions.Function1 r16 = androidx.compose.ui.platform.C0348OooO0Oo.HISPj7KHQ7()
            goto L_0x007a
        L_0x0090:
            androidx.compose.foundation.ClickableKt$combinedClickable$4 r12 = new androidx.compose.foundation.ClickableKt$combinedClickable$4
            r4 = r12
            r5 = r17
            r6 = r19
            r7 = r18
            r8 = r23
            r9 = r15
            r10 = r3
            r11 = r22
            r3 = r12
            r12 = r21
            r15 = r13
            r13 = r20
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.ui.Wja3o2vx62.HISPj7KHQ7(r2, r15, r3)
            r1.OooOo(r14)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.ClickableKt$combinedClickable$2.invoke(oOOO0O0O.o000000o.OooO0O0, oOOO0O0O.o00oO0o.cWbN6pumKk, int):oOOO0O0O.o000000o.OooO0O0");
    }
}
