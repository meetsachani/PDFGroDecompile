package androidx.compose.material;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Ooo.C2614o0OoOo0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TabRowKt$ScrollableTabRow$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $divider;
    final /* synthetic */ float $edgePadding;
    final /* synthetic */ Function3<List<C2614o0OoOo0>, C3061cWbN6pumKk, Integer, Unit> $indicator;
    final /* synthetic */ int $selectedTabIndex;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $tabs;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TabRowKt$ScrollableTabRow$2(float f, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, int i, Function3<? super List<C2614o0OoOo0>, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i2) {
        super(2);
        this.$edgePadding = f;
        this.$tabs = function2;
        this.$divider = function22;
        this.$selectedTabIndex = i;
        this.$indicator = function3;
        this.$$dirty = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: androidx.compose.material.Oooo00O} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(oOOO0O0O.o00oO0o.C3061cWbN6pumKk r13, int r14) {
        /*
            r12 = this;
            r14 = r14 & 11
            r0 = 2
            if (r14 != r0) goto L_0x0014
            r14 = r13
            androidx.compose.runtime.DxDJysLV5r r14 = (androidx.compose.runtime.DxDJysLV5r) r14
            boolean r0 = r14.OoooO0()
            if (r0 != 0) goto L_0x000f
            goto L_0x0014
        L_0x000f:
            r14.o0OoOo0()
            goto L_0x00a2
        L_0x0014:
            androidx.compose.foundation.OooO0Oo r2 = androidx.compose.foundation.eyd3OXAZgV.OooO0OO(r13)
            androidx.compose.runtime.DxDJysLV5r r13 = (androidx.compose.runtime.DxDJysLV5r) r13
            r14 = 773894976(0x2e20b340, float:3.6538994E-11)
            r0 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            java.lang.Object r14 = oOOO0O0O.OoooOoo.C0810OooO0o.cWbN6pumKk(r13, r14, r0)
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r14 != r0) goto L_0x0034
            kotlin.coroutines.EmptyCoroutineContext r14 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r14 = oOOO0O0O.o00oO0o.C3017OooOo.SJowARcXwM(r14, r13)
            androidx.compose.runtime.R7N8DF4OVS r14 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.DxDJysLV5r(r14, r13)
        L_0x0034:
            r0 = 0
            r13.OooOo(r0)
            androidx.compose.runtime.R7N8DF4OVS r14 = (androidx.compose.runtime.R7N8DF4OVS) r14
            oOOO0O0O.oO0oOoO0.OooOo0 r14 = r14.eyd3OXAZgV()
            r13.OooOo(r0)
            r1 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r13.o0ooOO0(r1)
            boolean r1 = r13.OooO0oO(r2)
            boolean r3 = r13.OooO0oO(r14)
            r1 = r1 | r3
            java.lang.Object r3 = r13.OooooOo()
            if (r1 != 0) goto L_0x005c
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r1) goto L_0x0064
        L_0x005c:
            androidx.compose.material.Oooo00O r3 = new androidx.compose.material.Oooo00O
            r3.<init>(r2, r14)
            r13.o000000(r3)
        L_0x0064:
            r13.OooOo(r0)
            r8 = r3
            androidx.compose.material.Oooo00O r8 = (androidx.compose.material.C0323Oooo00O) r8
            oOOO0O0O.o000000o.OyIbF7L6XB r14 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            oOOO0O0O.o000000o.OooO0O0 r14 = androidx.compose.foundation.layout.OooO.R7N8DF4OVS(r14)
            oOOO0O0O.o000000o.DxDJysLV5r r1 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.SJowARcXwM()
            oOOO0O0O.o000000o.OooO0O0 r1 = androidx.compose.foundation.layout.OooO.OooO0oo(r14, r1)
            java.lang.String r14 = "state"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r14)
            r4 = 0
            r5 = 1
            r3 = 0
            r6 = 0
            oOOO0O0O.o000000o.OooO0O0 r14 = androidx.compose.foundation.eyd3OXAZgV.OooO0Oo(r1, r2, r3, r4, r5, r6)
            oOOO0O0O.o000000o.OooO0O0 r14 = androidx.compose.foundation.selection.HISPj7KHQ7.Wja3o2vx62(r14)
            oOOO0O0O.o000000o.OooO0O0 r14 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOo00(r14)
            androidx.compose.material.TabRowKt$ScrollableTabRow$2$1 r1 = new androidx.compose.material.TabRowKt$ScrollableTabRow$2$1
            float r5 = r12.$edgePadding
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r6 = r12.$tabs
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r7 = r12.$divider
            int r9 = r12.$selectedTabIndex
            kotlin.jvm.functions.Function3<java.util.List<oOOO0O0O.o00Ooo.o0OoOo0>, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r10 = r12.$indicator
            int r11 = r12.$$dirty
            r4 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            androidx.compose.ui.layout.DxDJysLV5r.Wja3o2vx62(r14, r1, r13, r0, r0)
        L_0x00a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TabRowKt$ScrollableTabRow$2.invoke(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }
}
