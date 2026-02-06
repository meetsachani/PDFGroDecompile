package com.bytedance.sdk.component.vDE.Is.vDE;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class Is implements Eq, vDE, Cloneable, ByteChannel {
    private static final byte[] Eq = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    eV Is;
    long vDE;

    /* renamed from: EM */
    public Is clone() {
        Is is = new Is();
        if (this.vDE == 0) {
            return is;
        }
        eV Is2 = this.Is.Is();
        is.Is = Is2;
        Is2.bTR = Is2;
        Is2.rJU = Is2;
        eV eVVar = this.Is;
        while (true) {
            eVVar = eVVar.rJU;
            if (eVVar != this.Is) {
                is.Is.bTR.Is(eVVar.Is());
            } else {
                is.vDE = this.vDE;
                return is;
            }
        }
    }

    public String Eq() {
        try {
            return Is(this.vDE, VH.Is);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public boolean Is() {
        return this.vDE == 0;
    }

    public void close() {
    }

    public final EM eV() {
        long j = this.vDE;
        if (j <= 2147483647L) {
            return EM((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.vDE);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Is)) {
            return false;
        }
        Is is = (Is) obj;
        long j = this.vDE;
        if (j != is.vDE) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        eV eVVar = this.Is;
        eV eVVar2 = is.Is;
        int i = eVVar.vDE;
        int i2 = eVVar2.vDE;
        while (j2 < this.vDE) {
            long min = (long) Math.min(eVVar.Eq - i, eVVar2.Eq - i2);
            int i3 = 0;
            while (((long) i3) < min) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (eVVar.Is[i] != eVVar2.Is[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == eVVar.Eq) {
                eVVar = eVVar.rJU;
                i = eVVar.vDE;
            }
            if (i2 == eVVar2.Eq) {
                eVVar2 = eVVar2.rJU;
                i2 = eVVar2.vDE;
            }
            j2 += min;
        }
        return true;
    }

    public void flush() {
    }

    public int hashCode() {
        eV eVVar = this.Is;
        if (eVVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = eVVar.Eq;
            for (int i3 = eVVar.vDE; i3 < i2; i3++) {
                i = (i * 31) + eVVar.Is[i3];
            }
            eVVar = eVVar.rJU;
        } while (eVVar != this.Is);
        return i;
    }

    public boolean isOpen() {
        return true;
    }

    public int read(ByteBuffer byteBuffer) throws IOException {
        eV eVVar = this.Is;
        if (eVVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), eVVar.Eq - eVVar.vDE);
        byteBuffer.put(eVVar.Is, eVVar.vDE, min);
        int i = eVVar.vDE + min;
        eVVar.vDE = i;
        this.vDE -= (long) min;
        if (i == eVVar.Eq) {
            this.Is = eVVar.vDE();
            rJU.Is(eVVar);
        }
        return min;
    }

    public String toString() {
        return eV().toString();
    }

    public byte vDE() {
        long j = this.vDE;
        if (j != 0) {
            eV eVVar = this.Is;
            int i = eVVar.vDE;
            int i2 = eVVar.Eq;
            int i3 = i + 1;
            byte b2 = eVVar.Is[i];
            this.vDE = j - 1;
            if (i3 == i2) {
                this.Is = eVVar.vDE();
                rJU.Is(eVVar);
            } else {
                eVVar.vDE = i3;
            }
            return b2;
        }
        throw new IllegalStateException("size == 0");
    }

    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i = remaining;
            while (i > 0) {
                eV Eq2 = Eq(1);
                int min = Math.min(i, 8192 - Eq2.Eq);
                byteBuffer.get(Eq2.Is, Eq2.Eq, min);
                i -= min;
                Eq2.Eq += min;
            }
            this.vDE += (long) remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    public String Is(long j, Charset charset) throws EOFException {
        VH.Is(this.vDE, 0, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        } else if (j == 0) {
            return "";
        } else {
            eV eVVar = this.Is;
            int i = eVVar.vDE;
            if (((long) i) + j > ((long) eVVar.Eq)) {
                return new String(Is(j), charset);
            }
            String str = new String(eVVar.Is, i, (int) j, charset);
            int i2 = (int) (((long) eVVar.vDE) + j);
            eVVar.vDE = i2;
            this.vDE -= j;
            if (i2 == eVVar.Eq) {
                this.Is = eVVar.vDE();
                rJU.Is(eVVar);
            }
            return str;
        }
    }

    public eV Eq(int i) {
        if (i <= 0 || i > 8192) {
            throw new IllegalArgumentException();
        }
        eV eVVar = this.Is;
        if (eVVar == null) {
            eV Is2 = rJU.Is();
            this.Is = Is2;
            Is2.bTR = Is2;
            Is2.rJU = Is2;
            return Is2;
        }
        eV eVVar2 = eVVar.bTR;
        return (eVVar2.Eq + i > 8192 || !eVVar2.eV) ? eVVar2.Is(rJU.Is()) : eVVar2;
    }

    public final EM EM(int i) {
        if (i == 0) {
            return EM.Eq;
        }
        return new bTR(this, i);
    }

    public Is vDE(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = (long) i2;
            VH.Is((long) bArr.length, (long) i, j);
            int i3 = i2 + i;
            while (i < i3) {
                eV Eq2 = Eq(1);
                int min = Math.min(i3 - i, 8192 - Eq2.Eq);
                System.arraycopy(bArr, i, Eq2.Is, Eq2.Eq, min);
                i += min;
                Eq2.Eq += min;
            }
            this.vDE += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public byte[] Is(long j) throws EOFException {
        VH.Is(this.vDE, 0, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[((int) j)];
            Is(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
    }

    public void Is(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int Is2 = Is(bArr, i, bArr.length - i);
            if (Is2 != -1) {
                i += Is2;
            } else {
                throw new EOFException();
            }
        }
    }

    public Is vDE(int i) {
        eV Eq2 = Eq(1);
        byte[] bArr = Eq2.Is;
        int i2 = Eq2.Eq;
        Eq2.Eq = i2 + 1;
        bArr[i2] = (byte) i;
        this.vDE++;
        return this;
    }

    public int Is(byte[] bArr, int i, int i2) {
        VH.Is((long) bArr.length, (long) i, (long) i2);
        eV eVVar = this.Is;
        if (eVVar == null) {
            return -1;
        }
        int min = Math.min(i2, eVVar.Eq - eVVar.vDE);
        System.arraycopy(eVVar.Is, eVVar.vDE, bArr, i, min);
        int i3 = eVVar.vDE + min;
        eVVar.vDE = i3;
        this.vDE -= (long) min;
        if (i3 == eVVar.Eq) {
            this.Is = eVVar.vDE();
            rJU.Is(eVVar);
        }
        return min;
    }

    public Is vDE(long j) {
        if (j == 0) {
            return vDE(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        eV Eq2 = Eq(numberOfTrailingZeros);
        byte[] bArr = Eq2.Is;
        int i = Eq2.Eq;
        for (int i2 = (i + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = Eq[(int) (15 & j)];
            j >>>= 4;
        }
        Eq2.Eq += numberOfTrailingZeros;
        this.vDE += (long) numberOfTrailingZeros;
        return this;
    }

    public Is Is(String str) {
        return Is(str, 0, str.length());
    }

    public Is Is(String str, int i, int i2) {
        char charAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i)));
        } else if (i2 < i) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i2, i, "endIndex < beginIndex: ", " < "));
        } else if (i2 <= str.length()) {
            while (i < i2) {
                char charAt2 = str.charAt(i);
                if (charAt2 < 128) {
                    eV Eq2 = Eq(1);
                    byte[] bArr = Eq2.Is;
                    int i3 = Eq2.Eq - i;
                    int min = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) charAt2;
                    while (true) {
                        i = i4;
                        if (i >= min || (charAt = str.charAt(i)) >= 128) {
                            int i5 = Eq2.Eq;
                            int i6 = (i3 + i) - i5;
                            Eq2.Eq = i5 + i6;
                            this.vDE += (long) i6;
                        } else {
                            i4 = i + 1;
                            bArr[i + i3] = (byte) charAt;
                        }
                    }
                    int i52 = Eq2.Eq;
                    int i62 = (i3 + i) - i52;
                    Eq2.Eq = i52 + i62;
                    this.vDE += (long) i62;
                } else {
                    if (charAt2 < 2048) {
                        vDE((charAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                        vDE((int) (charAt2 & '?') | 128);
                    } else if (charAt2 < 55296 || charAt2 > 57343) {
                        vDE((charAt2 >> 12) | 224);
                        vDE(((charAt2 >> 6) & 63) | 128);
                        vDE((int) (charAt2 & '?') | 128);
                    } else {
                        int i7 = i + 1;
                        char charAt3 = i7 < i2 ? str.charAt(i7) : 0;
                        if (charAt2 > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                            vDE(63);
                            i = i7;
                        } else {
                            int i8 = (((charAt2 & 10239) << 10) | (9215 & charAt3)) + 0;
                            vDE((i8 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                            vDE(((i8 >> 12) & 63) | 128);
                            vDE(((i8 >> 6) & 63) | 128);
                            vDE((i8 & 63) | 128);
                            i += 2;
                        }
                    }
                    i++;
                }
            }
            return this;
        } else {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i2, "endIndex > string.length: ", " > ");
            OooOO0.append(str.length());
            throw new IllegalArgumentException(OooOO0.toString());
        }
    }

    public Is Is(int i) {
        if (i < 128) {
            vDE(i);
        } else if (i < 2048) {
            vDE((i >> 6) | PsExtractor.AUDIO_STREAM);
            vDE((i & 63) | 128);
        } else if (i < 65536) {
            if (i < 55296 || i > 57343) {
                vDE((i >> 12) | 224);
                vDE(((i >> 6) & 63) | 128);
                vDE((i & 63) | 128);
            } else {
                vDE(63);
            }
        } else if (i <= 1114111) {
            vDE((i >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            vDE(((i >> 12) & 63) | 128);
            vDE(((i >> 6) & 63) | 128);
            vDE((i & 63) | 128);
        } else {
            throw new IllegalArgumentException(C0810OooO0o.OyIbF7L6XB(i, new StringBuilder("Unexpected code point: ")));
        }
        return this;
    }

    public Is Is(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i)));
        } else if (i2 < i) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i2, i, "endIndex < beginIndex: ", " < "));
        } else if (i2 > str.length()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i2, "endIndex > string.length: ", " > ");
            OooOO0.append(str.length());
            throw new IllegalArgumentException(OooOO0.toString());
        } else if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (charset.equals(VH.Is)) {
            return Is(str, i, i2);
        } else {
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            return vDE(bytes, 0, bytes.length);
        }
    }
}
