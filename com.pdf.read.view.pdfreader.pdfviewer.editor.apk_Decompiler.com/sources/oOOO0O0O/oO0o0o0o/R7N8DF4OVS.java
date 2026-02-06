package oOOO0O0O.oO0O0o0O;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;

public abstract /* synthetic */ class R7N8DF4OVS {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private static final char[] digits = C9591OooOO0o.Oooo0o("0123456789abcdef");

    public static final String HISPj7KHQ7(byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "bytes");
        char[] cArr = new char[(bArr.length * 2)];
        char[] cArr2 = digits;
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            cArr[i] = cArr2[(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4];
            i += 2;
            cArr[i2] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }
}
