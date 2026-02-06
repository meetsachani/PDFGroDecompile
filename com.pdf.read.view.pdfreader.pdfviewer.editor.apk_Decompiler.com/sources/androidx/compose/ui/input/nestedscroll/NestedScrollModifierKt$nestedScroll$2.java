package androidx.compose.ui.input.nestedscroll;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000O0O.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class NestedScrollModifierKt$nestedScroll$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ HISPj7KHQ7 $connection;
    final /* synthetic */ HISPj7KHQ7 $dispatcher;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NestedScrollModifierKt$nestedScroll$2(HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72) {
        super(3);
        this.$dispatcher = hISPj7KHQ7;
        this.$connection = hISPj7KHQ72;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: androidx.compose.ui.input.nestedscroll.HISPj7KHQ7} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o000000o.OooO0O0 invoke(oOOO0O0O.o000000o.OooO0O0 r5, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r6, int r7) {
        /*
            r4 = this;
            java.lang.String r7 = "$this$composed"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r7)
            androidx.compose.runtime.DxDJysLV5r r6 = (androidx.compose.runtime.DxDJysLV5r) r6
            r5 = 410346167(0x187562b7, float:3.1715346E-24)
            r6.o0ooOO0(r5)
            r5 = 773894976(0x2e20b340, float:3.6538994E-11)
            r6.o0ooOO0(r5)
            r5 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r6.o0ooOO0(r5)
            java.lang.Object r7 = r6.OooooOo()
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r7 != r0) goto L_0x002d
            kotlin.coroutines.EmptyCoroutineContext r7 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r7 = oOOO0O0O.o00oO0o.C3017OooOo.SJowARcXwM(r7, r6)
            androidx.compose.runtime.R7N8DF4OVS r7 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.DxDJysLV5r(r7, r6)
        L_0x002d:
            r0 = 0
            r6.OooOo(r0)
            androidx.compose.runtime.R7N8DF4OVS r7 = (androidx.compose.runtime.R7N8DF4OVS) r7
            oOOO0O0O.oO0oOoO0.OooOo0 r7 = r7.eyd3OXAZgV()
            r6.OooOo(r0)
            androidx.compose.ui.input.nestedscroll.HISPj7KHQ7 r1 = r4.$dispatcher
            r2 = 100475938(0x5fd2422, float:2.3805279E-35)
            r6.o0ooOO0(r2)
            if (r1 != 0) goto L_0x005f
            r6.o0ooOO0(r5)
            java.lang.Object r5 = r6.OooooOo()
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r5 != r1) goto L_0x0059
            androidx.compose.ui.input.nestedscroll.HISPj7KHQ7 r5 = new androidx.compose.ui.input.nestedscroll.HISPj7KHQ7
            r5.<init>()
            r6.o000000(r5)
        L_0x0059:
            r6.OooOo(r0)
            r1 = r5
            androidx.compose.ui.input.nestedscroll.HISPj7KHQ7 r1 = (androidx.compose.ui.input.nestedscroll.HISPj7KHQ7) r1
        L_0x005f:
            r6.OooOo(r0)
            oOOO0O0O.o0000O0O.HISPj7KHQ7 r5 = r4.$connection
            r2 = 1618982084(0x607fb4c4, float:7.370227E19)
            r6.o0ooOO0(r2)
            boolean r2 = r6.OooO0oO(r5)
            boolean r3 = r6.OooO0oO(r1)
            r2 = r2 | r3
            boolean r3 = r6.OooO0oO(r7)
            r2 = r2 | r3
            java.lang.Object r3 = r6.OooooOo()
            if (r2 != 0) goto L_0x0084
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r2) goto L_0x008f
        L_0x0084:
            r1.SJowARcXwM(r7)
            androidx.compose.ui.input.nestedscroll.eyd3OXAZgV r3 = new androidx.compose.ui.input.nestedscroll.eyd3OXAZgV
            r3.<init>(r1, r5)
            r6.o000000(r3)
        L_0x008f:
            r6.OooOo(r0)
            androidx.compose.ui.input.nestedscroll.eyd3OXAZgV r3 = (androidx.compose.ui.input.nestedscroll.eyd3OXAZgV) r3
            r6.OooOo(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt$nestedScroll$2.invoke(oOOO0O0O.o000000o.OooO0O0, oOOO0O0O.o00oO0o.cWbN6pumKk, int):oOOO0O0O.o000000o.OooO0O0");
    }
}
