package oOOO0O0O.o00O0OoO;

import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0OoO.OooO0Oo  reason: case insensitive filesystem */
public abstract class C2174OooO0Oo {
    private static final long MAX_SKIP_BYTES = 262144;
    public final C2216SJowARcXwM HISPj7KHQ7;
    public final C2173OooO0OO Wja3o2vx62;
    public C2214OyIbF7L6XB eyd3OXAZgV;
    private final int minimumSearchRange;

    public C2174OooO0Oo(C2171OooO00o oooO00o, C2173OooO0OO oooO0OO, long j, long j2, long j3, long j4, long j5, int i) {
        this.Wja3o2vx62 = oooO0OO;
        this.minimumSearchRange = i;
        this.HISPj7KHQ7 = new C2216SJowARcXwM(oooO00o, j, j2, j3, j4, j5);
    }

    public static int Wja3o2vx62(C2187OooOOo0 oooOOo0, long j, C2201Oooo00o oooo00o) {
        if (j == oooOOo0.getPosition()) {
            return 0;
        }
        oooo00o.HISPj7KHQ7 = j;
        return 1;
    }

    public final int HISPj7KHQ7(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o) {
        long DxDJysLV5r;
        while (true) {
            C2214OyIbF7L6XB oyIbF7L6XB = this.eyd3OXAZgV;
            C8253OooO0Oo.OooOOOO(oyIbF7L6XB);
            long Wja3o2vx622 = C2214OyIbF7L6XB.Wja3o2vx62(oyIbF7L6XB);
            long eyd3OXAZgV2 = C2214OyIbF7L6XB.eyd3OXAZgV(oyIbF7L6XB);
            DxDJysLV5r = C2214OyIbF7L6XB.DxDJysLV5r(oyIbF7L6XB);
            int i = ((eyd3OXAZgV2 - Wja3o2vx622) > ((long) this.minimumSearchRange) ? 1 : ((eyd3OXAZgV2 - Wja3o2vx622) == ((long) this.minimumSearchRange) ? 0 : -1));
            C2173OooO0OO oooO0OO = this.Wja3o2vx62;
            if (i <= 0) {
                this.eyd3OXAZgV = null;
                oooO0OO.HISPj7KHQ7();
                return Wja3o2vx62(oooOOo0, Wja3o2vx622, oooo00o);
            }
            long position = DxDJysLV5r - oooOOo0.getPosition();
            if (position >= 0 && position <= MAX_SKIP_BYTES) {
                oooOOo0.skipFully((int) position);
                oooOOo0.resetPeekPosition();
                C2172OooO0O0 Wja3o2vx623 = oooO0OO.Wja3o2vx62(oooOOo0, C2214OyIbF7L6XB.BsUTWEAMAI(oyIbF7L6XB));
                int HISPj7KHQ72 = Wja3o2vx623.type;
                if (HISPj7KHQ72 == -3) {
                    this.eyd3OXAZgV = null;
                    oooO0OO.HISPj7KHQ7();
                    return Wja3o2vx62(oooOOo0, DxDJysLV5r, oooo00o);
                } else if (HISPj7KHQ72 == -2) {
                    C2214OyIbF7L6XB.cWbN6pumKk(oyIbF7L6XB, Wja3o2vx623.timestampToUpdate, Wja3o2vx623.bytePositionToUpdate);
                } else if (HISPj7KHQ72 == -1) {
                    C2214OyIbF7L6XB.R7N8DF4OVS(oyIbF7L6XB, Wja3o2vx623.timestampToUpdate, Wja3o2vx623.bytePositionToUpdate);
                } else if (HISPj7KHQ72 == 0) {
                    long eyd3OXAZgV3 = Wja3o2vx623.bytePositionToUpdate - oooOOo0.getPosition();
                    if (eyd3OXAZgV3 >= 0 && eyd3OXAZgV3 <= MAX_SKIP_BYTES) {
                        oooOOo0.skipFully((int) eyd3OXAZgV3);
                    }
                    this.eyd3OXAZgV = null;
                    oooO0OO.HISPj7KHQ7();
                    return Wja3o2vx62(oooOOo0, Wja3o2vx623.bytePositionToUpdate, oooo00o);
                } else {
                    throw new IllegalStateException("Invalid case");
                }
            }
        }
        return Wja3o2vx62(oooOOo0, DxDJysLV5r, oooo00o);
    }

    public final void eyd3OXAZgV(long j) {
        long j2 = j;
        C2214OyIbF7L6XB oyIbF7L6XB = this.eyd3OXAZgV;
        if (oyIbF7L6XB == null || C2214OyIbF7L6XB.HISPj7KHQ7(oyIbF7L6XB) != j2) {
            C2216SJowARcXwM sJowARcXwM = this.HISPj7KHQ7;
            C2214OyIbF7L6XB oyIbF7L6XB2 = r1;
            C2214OyIbF7L6XB oyIbF7L6XB3 = new C2214OyIbF7L6XB(j, sJowARcXwM.SJowARcXwM(j2), sJowARcXwM.floorTimePosition, sJowARcXwM.ceilingTimePosition, sJowARcXwM.floorBytePosition, sJowARcXwM.ceilingBytePosition, sJowARcXwM.approxBytesPerFrame);
            this.eyd3OXAZgV = oyIbF7L6XB2;
        }
    }
}
