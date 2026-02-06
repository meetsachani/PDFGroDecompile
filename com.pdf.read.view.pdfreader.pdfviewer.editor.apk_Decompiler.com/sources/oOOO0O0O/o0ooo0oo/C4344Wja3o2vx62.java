package oOOO0O0O.o0OOo0oO;

import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4344Wja3o2vx62 {
    private final long approxBytesPerFrame;
    private long ceilingBytePosition;
    private long ceilingTimePosition;
    private long floorBytePosition;
    private long floorTimePosition;
    private long nextSearchBytePosition;
    private final long seekTimeUs;
    private final long targetTimePosition;

    public C4344Wja3o2vx62(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.seekTimeUs = j;
        this.targetTimePosition = j2;
        this.floorTimePosition = j3;
        this.ceilingTimePosition = j4;
        this.floorBytePosition = j5;
        this.ceilingBytePosition = j6;
        this.approxBytesPerFrame = j7;
        this.nextSearchBytePosition = SJowARcXwM(j2, j3, j4, j5, j6, j7);
    }

    public static long BsUTWEAMAI(C4344Wja3o2vx62 wja3o2vx62) {
        return wja3o2vx62.targetTimePosition;
    }

    public static long DxDJysLV5r(C4344Wja3o2vx62 wja3o2vx62) {
        return wja3o2vx62.nextSearchBytePosition;
    }

    public static long HISPj7KHQ7(C4344Wja3o2vx62 wja3o2vx62) {
        return wja3o2vx62.seekTimeUs;
    }

    public static void R7N8DF4OVS(C4344Wja3o2vx62 wja3o2vx62, long j, long j2) {
        C4344Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        wja3o2vx622.ceilingTimePosition = j;
        wja3o2vx622.ceilingBytePosition = j2;
        wja3o2vx622.nextSearchBytePosition = SJowARcXwM(wja3o2vx622.targetTimePosition, wja3o2vx622.floorTimePosition, j, wja3o2vx622.floorBytePosition, j2, wja3o2vx622.approxBytesPerFrame);
    }

    public static long SJowARcXwM(long j, long j2, long j3, long j4, long j5, long j6) {
        if (j4 + 1 >= j5 || j2 + 1 >= j3) {
            return j4;
        }
        long j7 = (long) (((float) (j - j2)) * (((float) (j5 - j4)) / ((float) (j3 - j2))));
        return C4650Oooo0o0.OooO00o(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
    }

    public static long Wja3o2vx62(C4344Wja3o2vx62 wja3o2vx62) {
        return wja3o2vx62.floorBytePosition;
    }

    public static void cWbN6pumKk(C4344Wja3o2vx62 wja3o2vx62, long j, long j2) {
        C4344Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        wja3o2vx622.floorTimePosition = j;
        wja3o2vx622.floorBytePosition = j2;
        wja3o2vx622.nextSearchBytePosition = SJowARcXwM(wja3o2vx622.targetTimePosition, j, wja3o2vx622.ceilingTimePosition, j2, wja3o2vx622.ceilingBytePosition, wja3o2vx622.approxBytesPerFrame);
    }

    public static long eyd3OXAZgV(C4344Wja3o2vx62 wja3o2vx62) {
        return wja3o2vx62.ceilingBytePosition;
    }
}
