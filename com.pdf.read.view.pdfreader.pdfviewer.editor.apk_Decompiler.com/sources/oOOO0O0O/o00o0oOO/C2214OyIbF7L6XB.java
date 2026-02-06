package oOOO0O0O.o00O0OoO;

import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O0OoO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C2214OyIbF7L6XB {
    private final long approxBytesPerFrame;
    private long ceilingBytePosition;
    private long ceilingTimePosition;
    private long floorBytePosition;
    private long floorTimePosition;
    private long nextSearchBytePosition;
    private final long seekTimeUs;
    private final long targetTimePosition;

    public C2214OyIbF7L6XB(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.seekTimeUs = j;
        this.targetTimePosition = j2;
        this.floorTimePosition = j3;
        this.ceilingTimePosition = j4;
        this.floorBytePosition = j5;
        this.ceilingBytePosition = j6;
        this.approxBytesPerFrame = j7;
        this.nextSearchBytePosition = SJowARcXwM(j2, j3, j4, j5, j6, j7);
    }

    public static long BsUTWEAMAI(C2214OyIbF7L6XB oyIbF7L6XB) {
        return oyIbF7L6XB.targetTimePosition;
    }

    public static long DxDJysLV5r(C2214OyIbF7L6XB oyIbF7L6XB) {
        return oyIbF7L6XB.nextSearchBytePosition;
    }

    public static long HISPj7KHQ7(C2214OyIbF7L6XB oyIbF7L6XB) {
        return oyIbF7L6XB.seekTimeUs;
    }

    public static void R7N8DF4OVS(C2214OyIbF7L6XB oyIbF7L6XB, long j, long j2) {
        C2214OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        oyIbF7L6XB2.ceilingTimePosition = j;
        oyIbF7L6XB2.ceilingBytePosition = j2;
        oyIbF7L6XB2.nextSearchBytePosition = SJowARcXwM(oyIbF7L6XB2.targetTimePosition, oyIbF7L6XB2.floorTimePosition, j, oyIbF7L6XB2.floorBytePosition, j2, oyIbF7L6XB2.approxBytesPerFrame);
    }

    public static long SJowARcXwM(long j, long j2, long j3, long j4, long j5, long j6) {
        if (j4 + 1 >= j5 || j2 + 1 >= j3) {
            return j4;
        }
        long j7 = (long) (((float) (j - j2)) * (((float) (j5 - j4)) / ((float) (j3 - j2))));
        return C1919OooOo0o.OyIbF7L6XB(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
    }

    public static long Wja3o2vx62(C2214OyIbF7L6XB oyIbF7L6XB) {
        return oyIbF7L6XB.floorBytePosition;
    }

    public static void cWbN6pumKk(C2214OyIbF7L6XB oyIbF7L6XB, long j, long j2) {
        C2214OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        oyIbF7L6XB2.floorTimePosition = j;
        oyIbF7L6XB2.floorBytePosition = j2;
        oyIbF7L6XB2.nextSearchBytePosition = SJowARcXwM(oyIbF7L6XB2.targetTimePosition, j, oyIbF7L6XB2.ceilingTimePosition, j2, oyIbF7L6XB2.ceilingBytePosition, oyIbF7L6XB2.approxBytesPerFrame);
    }

    public static long eyd3OXAZgV(C2214OyIbF7L6XB oyIbF7L6XB) {
        return oyIbF7L6XB.ceilingBytePosition;
    }
}
