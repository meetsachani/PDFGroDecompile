package oOOO0O0O.o0OOo0oO;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OOo0oO.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C4342R7N8DF4OVS {
    private static final long MAX_SKIP_BYTES = 262144;
    public final C4310HISPj7KHQ7 HISPj7KHQ7;
    public final C4308BsUTWEAMAI Wja3o2vx62;
    public C4344Wja3o2vx62 eyd3OXAZgV;
    private final int minimumSearchRange;

    public C4342R7N8DF4OVS(C4346eyd3OXAZgV eyd3oxazgv, C4308BsUTWEAMAI bsUTWEAMAI, long j, long j2, long j3, long j4, long j5, int i) {
        this.Wja3o2vx62 = bsUTWEAMAI;
        this.minimumSearchRange = i;
        this.HISPj7KHQ7 = new C4310HISPj7KHQ7(eyd3oxazgv, j, j2, j3, j4, j5);
    }

    public static int Wja3o2vx62(C4318OooO0oO oooO0oO, long j, C4329OooOOoo oooOOoo) {
        if (j == oooO0oO.getPosition()) {
            return 0;
        }
        oooOOoo.HISPj7KHQ7 = j;
        return 1;
    }

    public final int HISPj7KHQ7(C4318OooO0oO oooO0oO, C4329OooOOoo oooOOoo) {
        long DxDJysLV5r;
        while (true) {
            C4344Wja3o2vx62 wja3o2vx62 = this.eyd3OXAZgV;
            C3607eyd3OXAZgV.OooO0o0(wja3o2vx62);
            long Wja3o2vx622 = C4344Wja3o2vx62.Wja3o2vx62(wja3o2vx62);
            long eyd3OXAZgV2 = C4344Wja3o2vx62.eyd3OXAZgV(wja3o2vx62);
            DxDJysLV5r = C4344Wja3o2vx62.DxDJysLV5r(wja3o2vx62);
            int i = ((eyd3OXAZgV2 - Wja3o2vx622) > ((long) this.minimumSearchRange) ? 1 : ((eyd3OXAZgV2 - Wja3o2vx622) == ((long) this.minimumSearchRange) ? 0 : -1));
            C4308BsUTWEAMAI bsUTWEAMAI = this.Wja3o2vx62;
            if (i <= 0) {
                this.eyd3OXAZgV = null;
                bsUTWEAMAI.HISPj7KHQ7();
                return Wja3o2vx62(oooO0oO, Wja3o2vx622, oooOOoo);
            }
            long position = DxDJysLV5r - oooO0oO.getPosition();
            if (position >= 0 && position <= MAX_SKIP_BYTES) {
                oooO0oO.skipFully((int) position);
                oooO0oO.resetPeekPosition();
                C4309DxDJysLV5r Wja3o2vx623 = bsUTWEAMAI.Wja3o2vx62(oooO0oO, C4344Wja3o2vx62.BsUTWEAMAI(wja3o2vx62));
                int HISPj7KHQ72 = Wja3o2vx623.type;
                if (HISPj7KHQ72 == -3) {
                    this.eyd3OXAZgV = null;
                    bsUTWEAMAI.HISPj7KHQ7();
                    return Wja3o2vx62(oooO0oO, DxDJysLV5r, oooOOoo);
                } else if (HISPj7KHQ72 == -2) {
                    C4344Wja3o2vx62.cWbN6pumKk(wja3o2vx62, Wja3o2vx623.timestampToUpdate, Wja3o2vx623.bytePositionToUpdate);
                } else if (HISPj7KHQ72 == -1) {
                    C4344Wja3o2vx62.R7N8DF4OVS(wja3o2vx62, Wja3o2vx623.timestampToUpdate, Wja3o2vx623.bytePositionToUpdate);
                } else if (HISPj7KHQ72 == 0) {
                    long eyd3OXAZgV3 = Wja3o2vx623.bytePositionToUpdate - oooO0oO.getPosition();
                    if (eyd3OXAZgV3 >= 0 && eyd3OXAZgV3 <= MAX_SKIP_BYTES) {
                        oooO0oO.skipFully((int) eyd3OXAZgV3);
                    }
                    this.eyd3OXAZgV = null;
                    bsUTWEAMAI.HISPj7KHQ7();
                    return Wja3o2vx62(oooO0oO, Wja3o2vx623.bytePositionToUpdate, oooOOoo);
                } else {
                    throw new IllegalStateException("Invalid case");
                }
            }
        }
        return Wja3o2vx62(oooO0oO, DxDJysLV5r, oooOOoo);
    }

    public final void eyd3OXAZgV(long j) {
        long j2 = j;
        C4344Wja3o2vx62 wja3o2vx62 = this.eyd3OXAZgV;
        if (wja3o2vx62 == null || C4344Wja3o2vx62.HISPj7KHQ7(wja3o2vx62) != j2) {
            C4310HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
            C4344Wja3o2vx62 wja3o2vx622 = r1;
            C4344Wja3o2vx62 wja3o2vx623 = new C4344Wja3o2vx62(j, hISPj7KHQ7.cWbN6pumKk(j2), hISPj7KHQ7.floorTimePosition, hISPj7KHQ7.ceilingTimePosition, hISPj7KHQ7.floorBytePosition, hISPj7KHQ7.ceilingBytePosition, hISPj7KHQ7.approxBytesPerFrame);
            this.eyd3OXAZgV = wja3o2vx622;
        }
    }
}
