package androidx.compose.ui.node;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO00o;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;

final class LayoutNode$hasNewPositioningCallback$1 extends Lambda implements Function2<OooO00o, Boolean, Boolean> {
    final /* synthetic */ BsUTWEAMAI $onPositionedCallbacks;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LayoutNode$hasNewPositioningCallback$1(BsUTWEAMAI bsUTWEAMAI) {
        super(2);
        this.$onPositionedCallbacks = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((OooO00o) obj, ((Boolean) obj2).booleanValue());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: java.lang.Object[]} */
    /* JADX WARNING: type inference failed for: r4v0 */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0033, code lost:
        if (r1 == null) goto L_0x0035;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean invoke(oOOO0O0O.o000000o.OooO00o r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r0 = "mod"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            if (r8 != 0) goto L_0x0035
            boolean r8 = r7 instanceof oOOO0O0O.o0000OO.C1180OooOOo
            r0 = 0
            if (r8 == 0) goto L_0x0036
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r8 = r6.$onPositionedCallbacks
            r1 = 0
            if (r8 == 0) goto L_0x0033
            int r2 = r8.OooO0Oo()
            if (r2 <= 0) goto L_0x0031
            java.lang.Object[] r8 = r8.OooO0OO()
            r3 = r0
        L_0x001c:
            r4 = r8[r3]
            r5 = r4
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.Object r5 = r5.getSecond()
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L_0x002d
            r1 = r4
            goto L_0x0031
        L_0x002d:
            int r3 = r3 + 1
            if (r3 < r2) goto L_0x001c
        L_0x0031:
            kotlin.Pair r1 = (kotlin.Pair) r1
        L_0x0033:
            if (r1 != 0) goto L_0x0036
        L_0x0035:
            r0 = 1
        L_0x0036:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LayoutNode$hasNewPositioningCallback$1.invoke(oOOO0O0O.o000000o.OooO00o, boolean):java.lang.Boolean");
    }
}
