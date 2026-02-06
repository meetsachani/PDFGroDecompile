package oOOO0O0O.o0OOoOo;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o0OOo0oO.C4342R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0OOoOo.OooOOoo  reason: case insensitive filesystem */
public final class C4428OooOOoo extends C4342R7N8DF4OVS {
    private static final int MINIMUM_SEARCH_RANGE_BYTES = 1000;
    private static final long SEEK_TOLERANCE_US = 100000;
    private static final int TIMESTAMP_SEARCH_BYTES = 20000;

    public static int DxDJysLV5r(int i, byte[] bArr) {
        return (bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }
}
