package com.bytedance.sdk.component.vDE.Is.vDE;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class EM implements Serializable, Comparable<EM> {
    public static final EM Eq = Is(new byte[0]);
    static final char[] Is = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final Charset vDE = Charset.forName(C.UTF8_NAME);
    final byte[] EM;
    transient int eV;
    transient String rJU;

    public EM(byte[] bArr) {
        this.EM = bArr;
    }

    public static EM Is(byte... bArr) {
        if (bArr != null) {
            return new EM((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public byte[] EM() {
        return (byte[]) this.EM.clone();
    }

    public int Eq() {
        return this.EM.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EM) {
            EM em = (EM) obj;
            int Eq2 = em.Eq();
            byte[] bArr = this.EM;
            return Eq2 == bArr.length && em.Is(0, bArr, 0, bArr.length);
        }
    }

    public int hashCode() {
        int i = this.eV;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.EM);
        this.eV = hashCode;
        return hashCode;
    }

    public String toString() {
        if (this.EM.length == 0) {
            return "[size=0]";
        }
        String Is2 = Is();
        int Is3 = Is(Is2, 64);
        if (Is3 != -1) {
            String replace = Is2.substring(0, Is3).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
            if (Is3 >= Is2.length()) {
                return OooOOO0.OooO00o("[text=", replace, d9.i.e);
            }
            return "[size=" + this.EM.length + " text=" + replace + "…]";
        } else if (this.EM.length <= 64) {
            return "[hex=" + vDE() + d9.i.e;
        } else {
            return "[size=" + this.EM.length + " hex=" + Is(0, 64).vDE() + "…]";
        }
    }

    public String vDE() {
        byte[] bArr = this.EM;
        char[] cArr = new char[(bArr.length * 2)];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            char[] cArr2 = Is;
            cArr[i] = cArr2[(b2 >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public String Is() {
        String str = this.rJU;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.EM, vDE);
        this.rJU = str2;
        return str2;
    }

    public EM Is(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.EM;
            if (i2 <= bArr.length) {
                int i3 = i2 - i;
                if (i3 < 0) {
                    throw new IllegalArgumentException("endIndex < beginIndex");
                } else if (i == 0 && i2 == bArr.length) {
                    return this;
                } else {
                    byte[] bArr2 = new byte[i3];
                    System.arraycopy(bArr, i, bArr2, 0, i3);
                    return new EM(bArr2);
                }
            } else {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0o0(new StringBuilder("endIndex > length("), this.EM.length, ")"));
            }
        } else {
            throw new IllegalArgumentException("beginIndex < 0");
        }
    }

    public byte Is(int i) {
        return this.EM[i];
    }

    public boolean Is(int i, EM em, int i2, int i3) {
        return em.Is(i2, this.EM, i, i3);
    }

    public boolean Is(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.EM;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && VH.Is(bArr2, i, bArr, i2, i3);
    }

    /* renamed from: Is */
    public int compareTo(EM em) {
        int Eq2 = Eq();
        int Eq3 = em.Eq();
        int min = Math.min(Eq2, Eq3);
        for (int i = 0; i < min; i++) {
            byte Is2 = Is(i) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            byte Is3 = em.Is(i) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (Is2 != Is3) {
                return Is2 < Is3 ? -1 : 1;
            }
        }
        if (Eq2 == Eq3) {
            return 0;
        }
        return Eq2 < Eq3 ? -1 : 1;
    }

    public static int Is(String str, int i) {
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            if (i3 == i) {
                return i2;
            }
            int codePointAt = str.codePointAt(i2);
            if ((Character.isISOControl(codePointAt) && codePointAt != 10 && codePointAt != 13) || codePointAt == 65533) {
                return -1;
            }
            i3++;
            i2 += Character.charCount(codePointAt);
        }
        return str.length();
    }
}
