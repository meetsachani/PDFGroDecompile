package androidx.compose.foundation.text.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class SelectionContainerKt$SelectionContainer$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ OooO0O0 $modifier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectionContainerKt$SelectionContainer$2(OooO0O0 oooO0O0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$content = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r11, int r12) {
        /*
            r10 = this;
            oOOO0O0O.o000000o.OooO0O0 r12 = r10.$modifier
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r7 = r10.$content
            int r0 = r10.$$changed
            r8 = r0 | 1
            int r9 = r10.$$default
            java.lang.String r1 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r1)
            androidx.compose.runtime.DxDJysLV5r r11 = (androidx.compose.runtime.DxDJysLV5r) r11
            r1 = -1075498320(0xffffffffbfe532b0, float:-1.7906094)
            r11.o0ooOOo(r1)
            r1 = r9 & 1
            if (r1 == 0) goto L_0x001e
            r0 = r0 | 7
            goto L_0x002e
        L_0x001e:
            r0 = r8 & 14
            if (r0 != 0) goto L_0x002d
            boolean r0 = r11.OooO0oO(r12)
            if (r0 == 0) goto L_0x002a
            r0 = 4
            goto L_0x002b
        L_0x002a:
            r0 = 2
        L_0x002b:
            r0 = r0 | r8
            goto L_0x002e
        L_0x002d:
            r0 = r8
        L_0x002e:
            r2 = r9 & 2
            if (r2 == 0) goto L_0x0035
            r0 = r0 | 48
            goto L_0x0045
        L_0x0035:
            r2 = r8 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L_0x0045
            boolean r2 = r11.OooO0oO(r7)
            if (r2 == 0) goto L_0x0042
            r2 = 32
            goto L_0x0044
        L_0x0042:
            r2 = 16
        L_0x0044:
            r0 = r0 | r2
        L_0x0045:
            r2 = r0 & 91
            r3 = 18
            if (r2 != r3) goto L_0x0056
            boolean r2 = r11.OoooO0()
            if (r2 != 0) goto L_0x0052
            goto L_0x0056
        L_0x0052:
            r11.o0OoOo0()
            goto L_0x00b4
        L_0x0056:
            if (r1 == 0) goto L_0x005a
            oOOO0O0O.o000000o.OyIbF7L6XB r12 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x005a:
            r1 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r11.o0ooOO0(r1)
            java.lang.Object r1 = r11.OooooOo()
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r2) goto L_0x0074
            oOOO0O0O.o00oO0o.Oooo00o r1 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            r2 = 0
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r2, r1)
            r11.o000000(r1)
        L_0x0074:
            r2 = 0
            r11.OooOo(r2)
            oOOO0O0O.o00oO0o.Oooo0oO r1 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r1
            java.lang.Object r3 = r1.getValue()
            oOOO0O0O.o00Oo0.OooO00o r3 = (oOOO0O0O.o00Oo0.OooO00o) r3
            r4 = 1157296644(0x44faf204, float:2007.563)
            r11.o0ooOO0(r4)
            boolean r4 = r11.OooO0oO(r1)
            java.lang.Object r5 = r11.OooooOo()
            if (r4 != 0) goto L_0x0096
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r5 != r4) goto L_0x009e
        L_0x0096:
            androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$1$1 r5 = new androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$1$1
            r5.<init>(r1)
            r11.o000000(r5)
        L_0x009e:
            r11.OooOo(r2)
            r2 = r5
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1 = r0 & 14
            int r0 = r0 << 6
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r5 = r1 | r0
            r6 = 0
            r0 = r12
            r1 = r3
            r3 = r7
            r4 = r11
            androidx.compose.foundation.text.selection.HISPj7KHQ7.eyd3OXAZgV(r0, r1, r2, r3, r4, r5, r6)
        L_0x00b4:
            androidx.compose.runtime.OooO0Oo r11 = r11.OooOoo0()
            if (r11 != 0) goto L_0x00bb
            goto L_0x00c3
        L_0x00bb:
            androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$2 r0 = new androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$2
            r0.<init>(r12, r7, r8, r9)
            r11.OooOoO0(r0)
        L_0x00c3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$2.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
