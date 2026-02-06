package oOOO0O0O.oO0ooO0O;

import com.inmobi.commons.core.configs.AdConfig;

/* renamed from: oOOO0O0O.oO0ooO0O.OooO0OO  reason: case insensitive filesystem */
public final class C8720OooO0OO extends C8718OooO00o {
    private final boolean forceQuoting;

    public C8720OooO0OO(C8728OooOO0o oooOO0o, boolean z) {
        super(oooOO0o);
        this.forceQuoting = z;
    }

    public final void BsUTWEAMAI(byte b2) {
        if (this.forceQuoting) {
            OooO0O0(String.valueOf(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        } else {
            OyIbF7L6XB(String.valueOf(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        }
    }

    public final void OooO00o(short s) {
        if (this.forceQuoting) {
            OooO0O0(String.valueOf(s & 65535));
        } else {
            OyIbF7L6XB(String.valueOf(s & 65535));
        }
    }

    public final void SJowARcXwM(long j) {
        boolean z = this.forceQuoting;
        String unsignedString = Long.toUnsignedString(j);
        if (z) {
            OooO0O0(unsignedString);
        } else {
            OyIbF7L6XB(unsignedString);
        }
    }

    public final void cWbN6pumKk(int i) {
        boolean z = this.forceQuoting;
        String unsignedString = Integer.toUnsignedString(i);
        if (z) {
            OooO0O0(unsignedString);
        } else {
            OyIbF7L6XB(unsignedString);
        }
    }
}
