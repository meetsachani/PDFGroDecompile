package androidx.compose.ui.input.nestedscroll;

import androidx.compose.runtime.BsUTWEAMAI;
import oOOO0O0O.o0000O0O.HISPj7KHQ7;
import oOOO0O0O.o0000OOO.DxDJysLV5r;
import oOOO0O0O.o0000OOO.Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;

public final class eyd3OXAZgV implements Wja3o2vx62, oOOO0O0O.o0000OOO.eyd3OXAZgV, HISPj7KHQ7 {
    public static final /* synthetic */ int o0000OO0 = 0;
    private final HISPj7KHQ7 connection;
    private final HISPj7KHQ7 dispatcher;
    private final C3036Oooo0oO parent$delegate = BsUTWEAMAI.cWbN6pumKk((Object) null, C3031Oooo00o.o0000Oo);

    public eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, "connection");
        this.dispatcher = hISPj7KHQ7;
        this.connection = hISPj7KHQ72;
        hISPj7KHQ7.cWbN6pumKk(new NestedScrollModifierLocal$1(this));
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooO0O0(long r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPreFling$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPreFling$1 r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPreFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPreFling$1 r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPreFling$1
            r0.<init>(r8, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            long r9 = r0.J$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x007b
        L_0x002c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0034:
            long r9 = r0.J$0
            java.lang.Object r2 = r0.L$0
            androidx.compose.ui.input.nestedscroll.eyd3OXAZgV r2 = (androidx.compose.ui.input.nestedscroll.eyd3OXAZgV) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x0055
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            androidx.compose.ui.input.nestedscroll.eyd3OXAZgV r11 = r8.OooO0o()
            if (r11 == 0) goto L_0x005f
            r0.L$0 = r8
            r0.J$0 = r9
            r0.label = r4
            java.lang.Object r11 = r11.OooO0O0(r9, r0)
            if (r11 != r1) goto L_0x0054
            return r1
        L_0x0054:
            r2 = r8
        L_0x0055:
            oOOO0O0O.o000Ooo.OooO0Oo r11 = (oOOO0O0O.o000Ooo.C1487OooO0Oo) r11
            long r4 = r11.R7N8DF4OVS()
        L_0x005b:
            r6 = r9
            r9 = r4
            r4 = r6
            goto L_0x0067
        L_0x005f:
            int r11 = oOOO0O0O.o000Ooo.C1487OooO0Oo.HISPj7KHQ7
            long r4 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Zero
            r2 = r8
            goto L_0x005b
        L_0x0067:
            oOOO0O0O.o0000O0O.HISPj7KHQ7 r11 = r2.connection
            long r4 = oOOO0O0O.o000Ooo.C1487OooO0Oo.DxDJysLV5r(r4, r9)
            r2 = 0
            r0.L$0 = r2
            r0.J$0 = r9
            r0.label = r3
            java.lang.Object r11 = r11.OooO0O0(r4, r0)
            if (r11 != r1) goto L_0x007b
            return r1
        L_0x007b:
            oOOO0O0O.o000Ooo.OooO0Oo r11 = (oOOO0O0O.o000Ooo.C1487OooO0Oo) r11
            long r0 = r11.R7N8DF4OVS()
            long r9 = oOOO0O0O.o000Ooo.C1487OooO0Oo.BsUTWEAMAI(r9, r0)
            oOOO0O0O.o000Ooo.OooO0Oo r11 = new oOOO0O0O.o000Ooo.OooO0Oo
            r11.<init>(r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.eyd3OXAZgV.OooO0O0(long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final long OooO0Oo(int i, long j, long j2) {
        long j3;
        long OooO0Oo = this.connection.OooO0Oo(i, j, j2);
        eyd3OXAZgV OooO0o = OooO0o();
        if (OooO0o != null) {
            j3 = OooO0o.OooO0Oo(i, oOOO0O0O.o00000OO.eyd3OXAZgV.OyIbF7L6XB(j, OooO0Oo), oOOO0O0O.o00000OO.eyd3OXAZgV.SJowARcXwM(j2, OooO0Oo));
        } else {
            int i2 = oOOO0O0O.o00000OO.eyd3OXAZgV.HISPj7KHQ7;
            j3 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero;
        }
        return oOOO0O0O.o00000OO.eyd3OXAZgV.OyIbF7L6XB(OooO0Oo, j3);
    }

    public final eyd3OXAZgV OooO0o() {
        return (eyd3OXAZgV) this.parent$delegate.getValue();
    }

    public final C8365OooOo0 OooO0o0() {
        C8365OooOo0 oooOo0;
        eyd3OXAZgV OooO0o = OooO0o();
        if ((OooO0o != null && (oooOo0 = OooO0o.OooO0o0()) != null) || (oooOo0 = this.dispatcher.R7N8DF4OVS()) != null) {
            return oooOo0;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    public final void OoooOO0(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "scope");
        this.parent$delegate.setValue((eyd3OXAZgV) dxDJysLV5r.R7N8DF4OVS(DxDJysLV5r.HISPj7KHQ7()));
        this.dispatcher.OyIbF7L6XB(OooO0o());
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object R7N8DF4OVS(long r16, long r18, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r20) {
        /*
            r15 = this;
            r0 = r15
            r1 = r20
            boolean r2 = r1 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPostFling$1
            if (r2 == 0) goto L_0x0016
            r2 = r1
            androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPostFling$1 r2 = (androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPostFling$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0016
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001b
        L_0x0016:
            androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPostFling$1 r2 = new androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPostFling$1
            r2.<init>(r15, r1)
        L_0x001b:
            java.lang.Object r1 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r2.label
            r10 = 2
            r4 = 1
            if (r3 == 0) goto L_0x0045
            if (r3 == r4) goto L_0x0037
            if (r3 != r10) goto L_0x002f
            long r2 = r2.J$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            goto L_0x008a
        L_0x002f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0037:
            long r3 = r2.J$1
            long r5 = r2.J$0
            java.lang.Object r7 = r2.L$0
            androidx.compose.ui.input.nestedscroll.eyd3OXAZgV r7 = (androidx.compose.ui.input.nestedscroll.eyd3OXAZgV) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            r13 = r3
            r11 = r5
            goto L_0x0063
        L_0x0045:
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            oOOO0O0O.o0000O0O.HISPj7KHQ7 r3 = r0.connection
            r2.L$0 = r0
            r11 = r16
            r2.J$0 = r11
            r13 = r18
            r2.J$1 = r13
            r2.label = r4
            r4 = r16
            r6 = r18
            r8 = r2
            java.lang.Object r1 = r3.R7N8DF4OVS(r4, r6, r8)
            if (r1 != r9) goto L_0x0062
            return r9
        L_0x0062:
            r7 = r0
        L_0x0063:
            oOOO0O0O.o000Ooo.OooO0Oo r1 = (oOOO0O0O.o000Ooo.C1487OooO0Oo) r1
            long r4 = r1.R7N8DF4OVS()
            androidx.compose.ui.input.nestedscroll.eyd3OXAZgV r3 = r7.OooO0o()
            if (r3 == 0) goto L_0x0092
            long r6 = oOOO0O0O.o000Ooo.C1487OooO0Oo.BsUTWEAMAI(r11, r4)
            long r11 = oOOO0O0O.o000Ooo.C1487OooO0Oo.DxDJysLV5r(r13, r4)
            r1 = 0
            r2.L$0 = r1
            r2.J$0 = r4
            r2.label = r10
            r13 = r4
            r4 = r6
            r6 = r11
            r8 = r2
            java.lang.Object r1 = r3.R7N8DF4OVS(r4, r6, r8)
            if (r1 != r9) goto L_0x0089
            return r9
        L_0x0089:
            r2 = r13
        L_0x008a:
            oOOO0O0O.o000Ooo.OooO0Oo r1 = (oOOO0O0O.o000Ooo.C1487OooO0Oo) r1
            long r4 = r1.R7N8DF4OVS()
            r13 = r2
            goto L_0x0099
        L_0x0092:
            r13 = r4
            int r1 = oOOO0O0O.o000Ooo.C1487OooO0Oo.HISPj7KHQ7
            long r4 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Zero
        L_0x0099:
            long r1 = oOOO0O0O.o000Ooo.C1487OooO0Oo.BsUTWEAMAI(r13, r4)
            oOOO0O0O.o000Ooo.OooO0Oo r3 = new oOOO0O0O.o000Ooo.OooO0Oo
            r3.<init>(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.eyd3OXAZgV.R7N8DF4OVS(long, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final long SJowARcXwM(int i, long j) {
        long j2;
        eyd3OXAZgV OooO0o = OooO0o();
        if (OooO0o != null) {
            j2 = OooO0o.SJowARcXwM(i, j);
        } else {
            int i2 = oOOO0O0O.o00000OO.eyd3OXAZgV.HISPj7KHQ7;
            j2 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero;
        }
        return oOOO0O0O.o00000OO.eyd3OXAZgV.OyIbF7L6XB(j2, this.connection.SJowARcXwM(i, oOOO0O0O.o00000OO.eyd3OXAZgV.SJowARcXwM(j, j2)));
    }

    public final oOOO0O0O.o0000OOO.BsUTWEAMAI getKey() {
        return DxDJysLV5r.HISPj7KHQ7();
    }

    public final Object getValue() {
        return this;
    }
}
