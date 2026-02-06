package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOo0.C0771OooO;
import oOOO0O0O.OoooOo0.C0778OooO0oO;
import oOOO0O0O.o000000O.Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3047OoooOoo;
import oOOO0O0O.o00oO0o.C3049Ooooo0o;
import oOOO0O0O.o00oO0o.C3060Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.oo0o0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.compose.runtime.OooO0Oo  reason: case insensitive filesystem */
public final class C0346OooO0Oo implements C3047OoooOoo {
    private C3060Wja3o2vx62 anchor;
    private Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> block;
    /* access modifiers changed from: private */
    public int currentToken;
    private int flags;
    private Wja3o2vx62 observer;
    private C3049Ooooo0o owner;
    /* access modifiers changed from: private */
    public C0771OooO trackedDependencies;
    /* access modifiers changed from: private */
    public C0778OooO0oO trackedInstances;

    public C0346OooO0Oo(C3049Ooooo0o ooooo0o) {
        this.owner = ooooo0o;
    }

    public static boolean BsUTWEAMAI(SJowARcXwM sJowARcXwM, C0771OooO oooO) {
        C8255OooO0o0.OooOO0O(sJowARcXwM, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        oo0o0Oo SJowARcXwM = sJowARcXwM.SJowARcXwM();
        if (SJowARcXwM == null) {
            SJowARcXwM = C3031Oooo00o.o0000Oo;
        }
        return !SJowARcXwM.HISPj7KHQ7(sJowARcXwM.OooO0Oo().SJowARcXwM(), oooO.Wja3o2vx62(sJowARcXwM));
    }

    public final void DxDJysLV5r(C3049Ooooo0o ooooo0o) {
        this.owner = ooooo0o;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r2 = r0.eyd3OXAZgV(r1, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.compose.runtime.InvalidationResult OooO(java.lang.Object r2) {
        /*
            r1 = this;
            oOOO0O0O.o00oO0o.Ooooo0o r0 = r1.owner
            if (r0 == 0) goto L_0x000a
            androidx.compose.runtime.InvalidationResult r2 = r0.eyd3OXAZgV(r1, r2)
            if (r2 != 0) goto L_0x000c
        L_0x000a:
            androidx.compose.runtime.InvalidationResult r2 = androidx.compose.runtime.InvalidationResult.IGNORED
        L_0x000c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.C0346OooO0Oo.OooO(java.lang.Object):androidx.compose.runtime.InvalidationResult");
    }

    public final boolean OooO00o() {
        return (this.flags & 2) != 0;
    }

    public final boolean OooO0O0() {
        return (this.flags & 4) != 0;
    }

    public final boolean OooO0OO() {
        return (this.flags & 64) != 0;
    }

    public final boolean OooO0Oo() {
        return (this.flags & 8) != 0;
    }

    public final boolean OooO0o() {
        return (this.flags & 1) != 0;
    }

    public final boolean OooO0o0() {
        return (this.flags & 16) != 0;
    }

    public final boolean OooO0oO() {
        if (this.owner == null) {
            return false;
        }
        C3060Wja3o2vx62 wja3o2vx62 = this.anchor;
        return wja3o2vx62 != null ? wja3o2vx62.Wja3o2vx62() : false;
    }

    public final void OooO0oo() {
        C3049Ooooo0o ooooo0o = this.owner;
        if (ooooo0o != null) {
            ooooo0o.eyd3OXAZgV(this, (Object) null);
        }
    }

    public final boolean OooOO0() {
        return this.trackedDependencies != null;
    }

    public final boolean OooOO0O(Object obj) {
        C0771OooO oooO;
        Object obj2 = obj;
        if (obj2 == null || (oooO = this.trackedDependencies) == null) {
            return true;
        }
        if (obj2 instanceof SJowARcXwM) {
            return BsUTWEAMAI((SJowARcXwM) obj2, oooO);
        }
        if (!(obj2 instanceof androidx.collection.Wja3o2vx62)) {
            return true;
        }
        androidx.collection.Wja3o2vx62 wja3o2vx62 = (androidx.collection.Wja3o2vx62) obj2;
        if (wja3o2vx62.eyd3OXAZgV()) {
            Object[] objArr = wja3o2vx62.Wja3o2vx62;
            long[] jArr = wja3o2vx62.HISPj7KHQ7;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj3 = objArr[(i << 3) + i3];
                                if (!(obj3 instanceof SJowARcXwM) || BsUTWEAMAI((SJowARcXwM) obj3, oooO)) {
                                    return true;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return false;
    }

    public final void OooOO0o(SJowARcXwM sJowARcXwM, Object obj) {
        C0771OooO oooO = this.trackedDependencies;
        if (oooO == null) {
            oooO = new C0771OooO();
            this.trackedDependencies = oooO;
        }
        oooO.OooO00o(sJowARcXwM, obj);
    }

    public final void OooOOO() {
        C3049Ooooo0o ooooo0o = this.owner;
        if (ooooo0o != null) {
            ooooo0o.HISPj7KHQ7();
        }
        this.owner = null;
        this.trackedInstances = null;
        this.trackedDependencies = null;
    }

    public final boolean OooOOO0(Object obj) {
        int i;
        if ((this.flags & 32) != 0) {
            return false;
        }
        C0778OooO0oO oooO0oO = this.trackedInstances;
        if (oooO0oO == null) {
            oooO0oO = new C0778OooO0oO();
            this.trackedInstances = oooO0oO;
        }
        int i2 = this.currentToken;
        int eyd3OXAZgV = oooO0oO.eyd3OXAZgV(obj);
        if (eyd3OXAZgV < 0) {
            eyd3OXAZgV = ~eyd3OXAZgV;
            i = -1;
        } else {
            i = oooO0oO.eyd3OXAZgV[eyd3OXAZgV];
        }
        oooO0oO.Wja3o2vx62[eyd3OXAZgV] = obj;
        oooO0oO.eyd3OXAZgV[eyd3OXAZgV] = i2;
        return i == this.currentToken;
    }

    public final void OooOOOO() {
        C0778OooO0oO oooO0oO;
        C3049Ooooo0o ooooo0o = this.owner;
        if (ooooo0o != null && (oooO0oO = this.trackedInstances) != null) {
            OooOo0(true);
            try {
                Object[] objArr = oooO0oO.Wja3o2vx62;
                int[] iArr = oooO0oO.eyd3OXAZgV;
                long[] jArr = oooO0oO.HISPj7KHQ7;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    int i4 = (i << 3) + i3;
                                    Object obj = objArr[i4];
                                    int i5 = iArr[i4];
                                    ooooo0o.DxDJysLV5r(obj);
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            }
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
            } finally {
                OooOo0(false);
            }
        }
    }

    public final void OooOOOo(C3060Wja3o2vx62 wja3o2vx62) {
        this.anchor = wja3o2vx62;
    }

    public final void OooOOo(boolean z) {
        if (z) {
            this.flags |= 4;
        } else {
            this.flags &= -5;
        }
    }

    public final void OooOOo0() {
        this.flags |= 2;
    }

    public final void OooOOoo() {
        this.flags &= -65;
    }

    public final void OooOo(int i) {
        this.currentToken = i;
        OooOo0O(false);
    }

    public final void OooOo0(boolean z) {
        if (z) {
            this.flags |= 32;
        } else {
            this.flags &= -33;
        }
    }

    public final void OooOo00(boolean z) {
        if (z) {
            this.flags |= 8;
        } else {
            this.flags &= -9;
        }
    }

    public final void OooOo0O(boolean z) {
        if (z) {
            this.flags |= 16;
        } else {
            this.flags &= -17;
        }
    }

    public final void OooOo0o() {
        this.flags |= 1;
    }

    public final void OooOoO0(Function2 function2) {
        this.block = function2;
    }

    public final boolean OyIbF7L6XB() {
        return this.block != null;
    }

    public final void R7N8DF4OVS(C3061cWbN6pumKk cwbn6pumkk) {
        Unit unit;
        Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2 = this.block;
        if (function2 != null) {
            function2.invoke(cwbn6pumkk, 1);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Invalid restart scope".toString());
        }
    }

    public final C3060Wja3o2vx62 SJowARcXwM() {
        return this.anchor;
    }

    public final Function1 cWbN6pumKk(int i) {
        int i2 = i;
        C0778OooO0oO oooO0oO = this.trackedInstances;
        if (oooO0oO == null || OooO0o0()) {
            return null;
        }
        Object[] objArr = oooO0oO.Wja3o2vx62;
        int[] iArr = oooO0oO.eyd3OXAZgV;
        long[] jArr = oooO0oO.HISPj7KHQ7;
        int length = jArr.length - 2;
        if (length < 0) {
            return null;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j) < 128) {
                        int i6 = (i3 << 3) + i5;
                        Object obj = objArr[i6];
                        if (iArr[i6] != i2) {
                            return new RecomposeScopeImpl$end$1$2(this, i2, oooO0oO);
                        }
                    }
                    j >>= 8;
                }
                if (i4 != 8) {
                    return null;
                }
            }
            if (i3 == length) {
                return null;
            }
            i3++;
        }
    }
}
