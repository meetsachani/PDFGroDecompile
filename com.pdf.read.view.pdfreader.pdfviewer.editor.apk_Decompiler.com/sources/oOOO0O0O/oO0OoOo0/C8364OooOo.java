package oOOO0O0O.oO0oOoO0;

import kotlinx.coroutines.DxDJysLV5r;
import oOOO0O0O.oO0oo00O.C8554OooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8571OooOOo0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.OooOo  reason: case insensitive filesystem */
public abstract class C8364OooOo {
    @NotNull
    private static final C8371OooOoOO DefaultDelay;
    private static final boolean defaultMainDelayOptIn;

    static {
        String str;
        C8371OooOoOO oooOoOO;
        int i = C8571OooOOo0.HISPj7KHQ7;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        boolean parseBoolean = str != null ? Boolean.parseBoolean(str) : false;
        defaultMainDelayOptIn = parseBoolean;
        if (!parseBoolean) {
            oooOoOO = DxDJysLV5r.o0000OOO;
        } else {
            int i2 = C8374OooOooO.HISPj7KHQ7;
            o00O0O o00o0o = C8562OooO0oo.HISPj7KHQ7;
            oooOoOO = ((o00o0o.OooO0O0() instanceof C8554OooO) || !(o00o0o instanceof C8371OooOoOO)) ? DxDJysLV5r.o0000OOO : (C8371OooOoOO) o00o0o;
        }
        DefaultDelay = oooOoOO;
    }

    public static final C8371OooOoOO HISPj7KHQ7() {
        return DefaultDelay;
    }
}
