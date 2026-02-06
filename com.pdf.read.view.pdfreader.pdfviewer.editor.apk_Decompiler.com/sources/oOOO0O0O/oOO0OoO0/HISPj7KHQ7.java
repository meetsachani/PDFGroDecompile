package oOOO0O0O.oOO0OoO0;

import oOOO0O0O.o00oo000.OooO0O0;

public abstract class HISPj7KHQ7 {
    private static final long M32 = 1431655765;
    private static final long M64 = 6148914691236517205L;
    private static final long M64R = -6148914691236517206L;

    public static long HISPj7KHQ7(int i) {
        int OooO0Oo = OooO0O0.OooO0Oo(OooO0O0.OooO0Oo(OooO0O0.OooO0Oo(OooO0O0.OooO0Oo(i, 65280, 8), 15728880, 4), 202116108, 2), 572662306, 1);
        return ((((long) (OooO0Oo >>> 1)) & M32) << 32) | (M32 & ((long) OooO0Oo));
    }

    public static void Wja3o2vx62(int i, long[] jArr, long[] jArr2) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            long OooO0o0 = OooO0O0.OooO0o0(1, OooO0O0.OooO0o0(2, OooO0O0.OooO0o0(4, OooO0O0.OooO0o0(8, OooO0O0.OooO0o0(16, jArr[i3], 4294901760L), 280375465148160L), 67555025218437360L), 868082074056920076L), 2459565876494606882L);
            jArr2[i2] = OooO0o0 & M64;
            jArr2[i2 + 1] = (OooO0o0 >>> 1) & M64;
            i2 += 2;
        }
    }

    public static long eyd3OXAZgV(long j) {
        return OooO0O0.OooO0o0(16, OooO0O0.OooO0o0(8, OooO0O0.OooO0o0(4, OooO0O0.OooO0o0(2, OooO0O0.OooO0o0(1, j, 2459565876494606882L), 868082074056920076L), 67555025218437360L), 280375465148160L), 4294901760L);
    }
}
