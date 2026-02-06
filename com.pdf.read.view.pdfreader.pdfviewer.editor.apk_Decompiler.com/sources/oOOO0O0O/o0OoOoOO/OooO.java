package oOOO0O0O.o0OOOoOo;

import java.util.Arrays;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;

public final class OooO {
    private final byte[] bytes;
    private final C4049eyd3OXAZgV encoding;

    public OooO(C4049eyd3OXAZgV eyd3oxazgv, byte[] bArr) {
        if (eyd3oxazgv == null) {
            throw new NullPointerException("encoding is null");
        } else if (bArr != null) {
            this.encoding = eyd3oxazgv;
            this.bytes = bArr;
        } else {
            throw new NullPointerException("bytes is null");
        }
    }

    public final byte[] HISPj7KHQ7() {
        return this.bytes;
    }

    public final C4049eyd3OXAZgV Wja3o2vx62() {
        return this.encoding;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO)) {
            return false;
        }
        OooO oooO = (OooO) obj;
        if (!this.encoding.equals(oooO.encoding)) {
            return false;
        }
        return Arrays.equals(this.bytes, oooO.bytes);
    }

    public final int hashCode() {
        return ((this.encoding.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.bytes);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.encoding + ", bytes=[...]}";
    }
}
