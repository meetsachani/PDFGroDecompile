package oOOO0O0O.oOo0000O;

import com.google.common.collect.ImmutableSet;
import java.util.Arrays;
import java.util.Set;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;

/* renamed from: oOOO0O0O.oOo0000O.o00oOoo  reason: case insensitive filesystem */
public final class C9727o00oOoo {
    public final Long BsUTWEAMAI;
    public final double DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final ImmutableSet R7N8DF4OVS;
    public final long Wja3o2vx62;
    public final long eyd3OXAZgV;

    public C9727o00oOoo(int i, long j, long j2, double d, Long l, Set set) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = j;
        this.eyd3OXAZgV = j2;
        this.DxDJysLV5r = d;
        this.BsUTWEAMAI = l;
        this.R7N8DF4OVS = ImmutableSet.copyOf(set);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r7 = (oOOO0O0O.oOo0000O.C9727o00oOoo) r7;
        r0 = r7.HISPj7KHQ7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof oOOO0O0O.oOo0000O.C9727o00oOoo
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            oOOO0O0O.oOo0000O.o00oOoo r7 = (oOOO0O0O.oOo0000O.C9727o00oOoo) r7
            int r0 = r7.HISPj7KHQ7
            int r2 = r6.HISPj7KHQ7
            if (r2 != r0) goto L_0x003d
            long r2 = r6.Wja3o2vx62
            long r4 = r7.Wja3o2vx62
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x003d
            long r2 = r6.eyd3OXAZgV
            long r4 = r7.eyd3OXAZgV
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x003d
            double r2 = r6.DxDJysLV5r
            double r4 = r7.DxDJysLV5r
            int r0 = java.lang.Double.compare(r2, r4)
            if (r0 != 0) goto L_0x003d
            java.lang.Long r0 = r6.BsUTWEAMAI
            java.lang.Long r2 = r7.BsUTWEAMAI
            boolean r0 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo00(r0, r2)
            if (r0 == 0) goto L_0x003d
            com.google.common.collect.ImmutableSet r0 = r6.R7N8DF4OVS
            com.google.common.collect.ImmutableSet r7 = r7.R7N8DF4OVS
            boolean r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo00(r0, r7)
            if (r7 == 0) goto L_0x003d
            r1 = 1
        L_0x003d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9727o00oOoo.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.HISPj7KHQ7), Long.valueOf(this.Wja3o2vx62), Long.valueOf(this.eyd3OXAZgV), Double.valueOf(this.DxDJysLV5r), this.BsUTWEAMAI, this.R7N8DF4OVS});
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.HISPj7KHQ7(this.HISPj7KHQ7, "maxAttempts");
        o000oOoO.Wja3o2vx62(this.Wja3o2vx62, "initialBackoffNanos");
        o000oOoO.Wja3o2vx62(this.eyd3OXAZgV, "maxBackoffNanos");
        o000oOoO.DxDJysLV5r("backoffMultiplier", this.DxDJysLV5r);
        o000oOoO.eyd3OXAZgV(this.BsUTWEAMAI, "perAttemptRecvTimeoutNanos");
        o000oOoO.eyd3OXAZgV(this.R7N8DF4OVS, "retryableStatusCodes");
        return o000oOoO.toString();
    }
}
