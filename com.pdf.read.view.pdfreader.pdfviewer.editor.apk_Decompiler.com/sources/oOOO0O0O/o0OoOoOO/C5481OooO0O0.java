package oOOO0O0O.o0OoooOO;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0OoooOO.OooO0O0  reason: case insensitive filesystem */
public abstract class C5481OooO0O0 {
    private static final int UNSIGNED_MASK = 255;

    public static byte HISPj7KHQ7(long j) {
        C5505OooOOO0.Oooo0oo((j >> 8) == 0, "out of range: %s", j);
        return (byte) ((int) j);
    }

    public static int Wja3o2vx62(byte b2, byte b3) {
        return (b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) - (b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }
}
