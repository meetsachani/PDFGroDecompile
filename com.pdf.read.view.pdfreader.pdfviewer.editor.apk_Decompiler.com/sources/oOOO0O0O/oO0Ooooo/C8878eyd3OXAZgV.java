package oOOO0O0O.oO0oooOo;

import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import org.bouncycastle.asn1.ASN1ParsingException;

/* renamed from: oOOO0O0O.oO0oooOo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C8878eyd3OXAZgV extends C8825OooOOO0 implements C8830OooOOoo, C8810DxDJysLV5r {
    public static final C8876Wja3o2vx62 o0000OO = new C8876Wja3o2vx62(C8878eyd3OXAZgV.class, 1);
    private static final char[] table = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final byte[] o0000OO0;

    public C8878eyd3OXAZgV(boolean z, byte[] bArr) {
        if (z) {
            if (bArr == null) {
                throw new NullPointerException("'contents' cannot be null");
            } else if (bArr.length >= 1) {
                byte b2 = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (b2 > 0) {
                    if (bArr.length < 2) {
                        throw new IllegalArgumentException("zero length data with non-zero pad bits");
                    } else if (b2 > 7) {
                        throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
                    }
                }
            } else {
                throw new IllegalArgumentException("'contents' cannot be empty");
            }
        }
        this.o0000OO0 = bArr;
    }

    public static C8878eyd3OXAZgV OooOO0O(byte[] bArr) {
        int length = bArr.length;
        if (length >= 1) {
            byte b2 = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (b2 > 0) {
                if (b2 > 7 || length < 2) {
                    throw new IllegalArgumentException("invalid pad bits detected");
                }
                byte b3 = bArr[length - 1];
                if (b3 != ((byte) ((255 << b2) & b3))) {
                    return new C8878eyd3OXAZgV(false, bArr);
                }
            }
            return new C8878eyd3OXAZgV(false, bArr);
        }
        throw new IllegalArgumentException("truncated BIT STRING detected");
    }

    public static C8878eyd3OXAZgV OooOOO0(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk == null || (cwbn6pumkk instanceof C8878eyd3OXAZgV)) {
            return (C8878eyd3OXAZgV) cwbn6pumkk;
        }
        C8825OooOOO0 BsUTWEAMAI = cwbn6pumkk.BsUTWEAMAI();
        if (BsUTWEAMAI instanceof C8878eyd3OXAZgV) {
            return (C8878eyd3OXAZgV) BsUTWEAMAI;
        }
        throw new IllegalArgumentException("illegal object in getInstance: ".concat(cwbn6pumkk.getClass().getName()));
    }

    public final C8825OooOOO0 DxDJysLV5r() {
        return this;
    }

    public C8825OooOOO0 OooO() {
        return new C8878eyd3OXAZgV(false, this.o0000OO0);
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8878eyd3OXAZgV)) {
            return false;
        }
        byte[] bArr = ((C8878eyd3OXAZgV) oooOOO0).o0000OO0;
        byte[] bArr2 = this.o0000OO0;
        int length = bArr2.length;
        if (bArr.length != length) {
            return false;
        }
        if (length == 1) {
            return true;
        }
        int i = length - 1;
        for (int i2 = 0; i2 < i; i2++) {
            if (bArr2[i2] != bArr[i2]) {
                return false;
            }
        }
        int i3 = 255 << (bArr2[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        return ((byte) (bArr2[i] & i3)) == ((byte) (bArr[i] & i3));
    }

    public C8825OooOOO0 OooOO0() {
        return new C8878eyd3OXAZgV(false, this.o0000OO0);
    }

    public final byte[] OooOO0o() {
        byte[] bArr = this.o0000OO0;
        if (bArr.length == 1) {
            return C8821OooOO0.o0000OOO;
        }
        byte b2 = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte[] OooOOo = C3607eyd3OXAZgV.OooOOo(1, bArr.length, bArr);
        int length = OooOOo.length - 1;
        OooOOo[length] = (byte) (((byte) (255 << b2)) & OooOOo[length]);
        return OooOOo;
    }

    public final byte[] OooOOO() {
        byte[] bArr = this.o0000OO0;
        if (bArr[0] == 0) {
            return C3607eyd3OXAZgV.OooOOo(1, bArr.length, bArr);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    public final String R7N8DF4OVS() {
        try {
            byte[] encoded = getEncoded();
            StringBuffer stringBuffer = new StringBuffer((encoded.length * 2) + 1);
            stringBuffer.append('#');
            for (int i = 0; i != encoded.length; i++) {
                byte b2 = encoded[i];
                char[] cArr = table;
                stringBuffer.append(cArr[(b2 >>> 4) & 15]);
                stringBuffer.append(cArr[b2 & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e) {
            throw new ASN1ParsingException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("Internal error encoding BitString: ")), e);
        }
    }

    public final int Wja3o2vx62() {
        return this.o0000OO0[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final InputStream cWbN6pumKk() {
        byte[] bArr = this.o0000OO0;
        return new ByteArrayInputStream(bArr, 1, bArr.length - 1);
    }

    public final int hashCode() {
        byte[] bArr = this.o0000OO0;
        if (bArr.length < 2) {
            return 1;
        }
        byte b2 = 0;
        byte b3 = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int length = bArr.length;
        int i = length - 1;
        byte b4 = (byte) ((255 << b3) & bArr[i]);
        if (bArr != null) {
            b2 = length;
            while (true) {
                i--;
                if (i < 0) {
                    break;
                }
                b2 = (b2 * PublisherCallbacks.PRELOAD_FLOW) ^ bArr[i];
            }
        }
        return (b2 * PublisherCallbacks.PRELOAD_FLOW) ^ b4;
    }

    public String toString() {
        return R7N8DF4OVS();
    }

    public C8878eyd3OXAZgV(byte[] bArr, int i) {
        if (bArr == null) {
            throw new NullPointerException("'data' cannot be null");
        } else if (bArr.length == 0 && i != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        } else if (i > 7 || i < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        } else {
            int length = bArr.length;
            byte[] bArr2 = new byte[(length + 1)];
            System.arraycopy(bArr, 0, bArr2, 1, length);
            bArr2[0] = (byte) i;
            this.o0000OO0 = bArr2;
        }
    }
}
