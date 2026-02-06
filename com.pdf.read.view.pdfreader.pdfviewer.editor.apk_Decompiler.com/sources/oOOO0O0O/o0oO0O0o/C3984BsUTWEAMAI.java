package oOOO0O0O.o0OO0o0O;

import com.five_corp.ad.internal.ad.beacon.i;
import com.five_corp.ad.internal.ad.beacon.k;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0OO0o0O.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3984BsUTWEAMAI {
    public static final C3984BsUTWEAMAI BsUTWEAMAI = new C3984BsUTWEAMAI(k.NOT_OBSTRUCTED_RATIO, i.MAIN_ASSET, 0.5d);
    public final int DxDJysLV5r;
    public final k HISPj7KHQ7;
    public final i Wja3o2vx62;
    public final double eyd3OXAZgV;

    public C3984BsUTWEAMAI(k kVar, i iVar, double d) {
        this.HISPj7KHQ7 = kVar;
        this.Wja3o2vx62 = iVar;
        this.eyd3OXAZgV = d;
        this.DxDJysLV5r = (int) (d * 1000000.0d);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r4 = (oOOO0O0O.o0OO0o0O.C3984BsUTWEAMAI) r4;
        r0 = r4.HISPj7KHQ7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof oOOO0O0O.o0OO0o0O.C3984BsUTWEAMAI
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            oOOO0O0O.o0OO0o0O.BsUTWEAMAI r4 = (oOOO0O0O.o0OO0o0O.C3984BsUTWEAMAI) r4
            com.five_corp.ad.internal.ad.beacon.k r0 = r4.HISPj7KHQ7
            com.five_corp.ad.internal.ad.beacon.k r2 = r3.HISPj7KHQ7
            if (r2 != r0) goto L_0x001b
            com.five_corp.ad.internal.ad.beacon.i r0 = r3.Wja3o2vx62
            com.five_corp.ad.internal.ad.beacon.i r2 = r4.Wja3o2vx62
            if (r0 != r2) goto L_0x001b
            int r0 = r3.DxDJysLV5r
            int r4 = r4.DxDJysLV5r
            if (r0 != r4) goto L_0x001b
            r1 = 1
        L_0x001b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0o0O.C3984BsUTWEAMAI.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, this.Wja3o2vx62, Integer.valueOf(this.DxDJysLV5r)});
    }
}
