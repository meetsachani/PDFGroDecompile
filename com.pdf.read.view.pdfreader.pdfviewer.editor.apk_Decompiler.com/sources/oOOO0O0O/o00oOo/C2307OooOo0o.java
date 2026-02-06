package oOOO0O0O.o00OOO;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o00O0OoO.C2174OooO0Oo;

/* renamed from: oOOO0O0O.o00OOO.OooOo0o  reason: case insensitive filesystem */
public final class C2307OooOo0o extends C2174OooO0Oo {
    private static final int MINIMUM_SEARCH_RANGE_BYTES = 1000;
    private static final long SEEK_TOLERANCE_US = 100000;
    private static final int TIMESTAMP_SEARCH_BYTES = 20000;

    public static int DxDJysLV5r(int i, byte[] bArr) {
        return (bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }
}
