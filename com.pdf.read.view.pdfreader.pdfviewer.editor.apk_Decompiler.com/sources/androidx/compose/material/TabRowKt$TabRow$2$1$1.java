package androidx.compose.material;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1192OooOooo;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2614o0OoOo0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public final class TabRowKt$TabRow$2$1$1 extends Lambda implements Function2<C1192OooOooo, C1483HISPj7KHQ7, OooOOO> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $divider;
    final /* synthetic */ Function3<List<C2614o0OoOo0>, C3061cWbN6pumKk, Integer, Unit> $indicator;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $tabs;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TabRowKt$TabRow$2$1$1(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function3<? super List<C2614o0OoOo0>, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i) {
        super(2);
        this.$tabs = function2;
        this.$divider = function22;
        this.$indicator = function3;
        this.$$dirty = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m181invoke0kLqBqw((C1192OooOooo) obj, ((C1483HISPj7KHQ7) obj2).OooO0Oo());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: oOOO0O0O.o0000OO.OooOoO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: invoke-0kLqBqw  reason: not valid java name */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0000OO.OooOOO m181invoke0kLqBqw(oOOO0O0O.o0000OO.C1192OooOooo r17, long r18) {
        /*
            r16 = this;
            r0 = r16
            r13 = r17
            java.lang.String r1 = "$this$SubcomposeLayout"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r1)
            int r14 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r18)
            androidx.compose.material.TabSlots r1 = androidx.compose.material.TabSlots.Tabs
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r2 = r0.$tabs
            r3 = r13
            oOOO0O0O.o0000OO.OooO r3 = (oOOO0O0O.o0000OO.OooO) r3
            java.util.List r1 = r3.DxDJysLV5r(r1, r2)
            int r2 = r1.size()
            int r10 = r14 / r2
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r11 = new java.util.ArrayList
            r3 = 10
            int r3 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r1, r3)
            r11.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L_0x002f:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0050
            java.lang.Object r3 = r1.next()
            r12 = r3
            oOOO0O0O.o0000OO.OooOO0o r12 = (oOOO0O0O.o0000OO.C1178OooOO0o) r12
            r7 = 0
            r8 = 0
            r9 = 12
            r3 = r18
            r5 = r10
            r6 = r10
            long r3 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.Wja3o2vx62(r3, r5, r6, r7, r8, r9)
            oOOO0O0O.o0000OO.OooOoO r3 = r12.cWbN6pumKk(r3)
            r11.add(r3)
            goto L_0x002f
        L_0x0050:
            java.util.Iterator r1 = r11.iterator()
            boolean r3 = r1.hasNext()
            if (r3 != 0) goto L_0x005c
            r1 = 0
            goto L_0x0085
        L_0x005c:
            java.lang.Object r3 = r1.next()
            boolean r4 = r1.hasNext()
            if (r4 != 0) goto L_0x0068
        L_0x0066:
            r1 = r3
            goto L_0x0085
        L_0x0068:
            r4 = r3
            oOOO0O0O.o0000OO.OooOoO r4 = (oOOO0O0O.o0000OO.C1186OooOoO) r4
            int r4 = r4.OooO0oO()
        L_0x006f:
            java.lang.Object r5 = r1.next()
            r6 = r5
            oOOO0O0O.o0000OO.OooOoO r6 = (oOOO0O0O.o0000OO.C1186OooOoO) r6
            int r6 = r6.OooO0oO()
            if (r4 >= r6) goto L_0x007e
            r3 = r5
            r4 = r6
        L_0x007e:
            boolean r5 = r1.hasNext()
            if (r5 != 0) goto L_0x00cb
            goto L_0x0066
        L_0x0085:
            oOOO0O0O.o0000OO.OooOoO r1 = (oOOO0O0O.o0000OO.C1186OooOoO) r1
            r3 = 0
            if (r1 == 0) goto L_0x0090
            int r1 = r1.OooO0oO()
            r15 = r1
            goto L_0x0091
        L_0x0090:
            r15 = r3
        L_0x0091:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>(r2)
        L_0x0096:
            if (r3 >= r2) goto L_0x00ad
            oOOO0O0O.o00Ooo.o0OoOo0 r1 = new oOOO0O0O.o00Ooo.o0OoOo0
            float r4 = r13.Oooo0o0(r10)
            float r5 = (float) r3
            float r4 = r4 * r5
            float r5 = r13.Oooo0o0(r10)
            r1.<init>(r4, r5)
            r12.add(r1)
            int r3 = r3 + 1
            goto L_0x0096
        L_0x00ad:
            androidx.compose.material.TabRowKt$TabRow$2$1$1$1 r9 = new androidx.compose.material.TabRowKt$TabRow$2$1$1$1
            kotlin.jvm.functions.Function2<oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r4 = r0.$divider
            kotlin.jvm.functions.Function3<java.util.List<oOOO0O0O.o00Ooo.o0OoOo0>, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r8 = r0.$indicator
            int r6 = r0.$$dirty
            r1 = r9
            r2 = r11
            r3 = r17
            r5 = r10
            r11 = r6
            r6 = r18
            r10 = r8
            r8 = r15
            r0 = r9
            r9 = r10
            r10 = r12
            r12 = r14
            r1.<init>(r2, r3, r4, r5, r6, r8, r9, r10, r11, r12)
            oOOO0O0O.o0000OO.OooOOO r0 = r13.OooOooo(r14, r15, kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), r0)
            return r0
        L_0x00cb:
            r0 = r16
            goto L_0x006f
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TabRowKt$TabRow$2$1$1.m181invoke0kLqBqw(oOOO0O0O.o0000OO.OooOooo, long):oOOO0O0O.o0000OO.OooOOO");
    }
}
