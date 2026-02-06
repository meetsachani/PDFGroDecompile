package okio;

import com.ironsource.dc;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8796OooOoo0;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8806Wja3o2vx62;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SegmentedByteString extends ByteString {
    @NotNull
    private final transient int[] directory;
    @NotNull
    private final transient byte[][] segments;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SegmentedByteString(@NotNull byte[][] bArr, @NotNull int[] iArr) {
        super(ByteString.EMPTY.getData$okio());
        C8255OooO0o0.OooOOO0(bArr, "segments");
        C8255OooO0o0.OooOOO0(iArr, "directory");
        this.segments = bArr;
        this.directory = iArr;
    }

    private final ByteString toByteString() {
        return new ByteString(toByteArray());
    }

    private final Object writeReplace() {
        ByteString byteString = toByteString();
        C8255OooO0o0.OooOO0O(byteString, "null cannot be cast to non-null type java.lang.Object");
        return byteString;
    }

    @NotNull
    public ByteBuffer asByteBuffer() {
        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
        C8255OooO0o0.OooOO0o(asReadOnlyBuffer, "wrap(toByteArray()).asReadOnlyBuffer()");
        return asReadOnlyBuffer;
    }

    @NotNull
    public String base64() {
        return toByteString().base64();
    }

    @NotNull
    public String base64Url() {
        return toByteString().base64Url();
    }

    public void copyInto(int i, @NotNull byte[] bArr, int i2, int i3) {
        C8255OooO0o0.OooOOO0(bArr, "target");
        long j = (long) i3;
        C8806Wja3o2vx62.Wja3o2vx62((long) size(), (long) i, j);
        C8806Wja3o2vx62.Wja3o2vx62((long) bArr.length, (long) i2, j);
        int i4 = i3 + i;
        int OooOoO = SJowARcXwM.OooOoO(this, i);
        while (i < i4) {
            int i5 = OooOoO == 0 ? 0 : getDirectory$okio()[OooOoO - 1];
            int i6 = getDirectory$okio()[getSegments$okio().length + OooOoO];
            int min = Math.min(i4, (getDirectory$okio()[OooOoO] - i5) + i5) - i;
            int i7 = (i - i5) + i6;
            C8179OooO0oO.OooooOO(getSegments$okio()[OooOoO], i2, i7, bArr, i7 + min);
            i2 += min;
            i += min;
            OooOoO++;
        }
    }

    @NotNull
    public ByteString digest$okio(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "algorithm");
        MessageDigest instance = MessageDigest.getInstance(str);
        int length = getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = getDirectory$okio()[length + i];
            int i4 = getDirectory$okio()[i];
            instance.update(getSegments$okio()[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] digest = instance.digest();
        C8255OooO0o0.OooOO0o(digest, "digestBytes");
        return new ByteString(digest);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == size() && rangeEquals(0, byteString, 0, size())) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final int[] getDirectory$okio() {
        return this.directory;
    }

    @NotNull
    public final byte[][] getSegments$okio() {
        return this.segments;
    }

    public int getSize$okio() {
        return getDirectory$okio()[getSegments$okio().length - 1];
    }

    public int hashCode() {
        int hashCode$okio = getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = getSegments$okio().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = getDirectory$okio()[length + i];
            int i5 = getDirectory$okio()[i];
            byte[] bArr = getSegments$okio()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        setHashCode$okio(i2);
        return i2;
    }

    @NotNull
    public String hex() {
        return toByteString().hex();
    }

    @NotNull
    public ByteString hmac$okio(@NotNull String str, @NotNull ByteString byteString) {
        C8255OooO0o0.OooOOO0(str, "algorithm");
        C8255OooO0o0.OooOOO0(byteString, "key");
        try {
            Mac instance = Mac.getInstance(str);
            instance.init(new SecretKeySpec(byteString.toByteArray(), str));
            int length = getSegments$okio().length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = getDirectory$okio()[length + i];
                int i4 = getDirectory$okio()[i];
                instance.update(getSegments$okio()[i], i3, i4 - i2);
                i++;
                i2 = i4;
            }
            byte[] doFinal = instance.doFinal();
            C8255OooO0o0.OooOO0o(doFinal, "mac.doFinal()");
            return new ByteString(doFinal);
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public int indexOf(@NotNull byte[] bArr, int i) {
        C8255OooO0o0.OooOOO0(bArr, "other");
        return toByteString().indexOf(bArr, i);
    }

    @NotNull
    public byte[] internalArray$okio() {
        return toByteArray();
    }

    public byte internalGet$okio(int i) {
        C8806Wja3o2vx62.Wja3o2vx62((long) getDirectory$okio()[getSegments$okio().length - 1], (long) i, 1);
        int OooOoO = SJowARcXwM.OooOoO(this, i);
        return getSegments$okio()[OooOoO][(i - (OooOoO == 0 ? 0 : getDirectory$okio()[OooOoO - 1])) + getDirectory$okio()[getSegments$okio().length + OooOoO]];
    }

    public int lastIndexOf(@NotNull byte[] bArr, int i) {
        C8255OooO0o0.OooOOO0(bArr, "other");
        return toByteString().lastIndexOf(bArr, i);
    }

    public boolean rangeEquals(int i, @NotNull ByteString byteString, int i2, int i3) {
        int i4;
        C8255OooO0o0.OooOOO0(byteString, "other");
        if (i < 0 || i > size() - i3) {
            return false;
        }
        int i5 = i3 + i;
        int OooOoO = SJowARcXwM.OooOoO(this, i);
        while (i < i5) {
            if (OooOoO == 0) {
                i4 = 0;
            } else {
                i4 = getDirectory$okio()[OooOoO - 1];
            }
            int i6 = getDirectory$okio()[getSegments$okio().length + OooOoO];
            int min = Math.min(i5, (getDirectory$okio()[OooOoO] - i4) + i4) - i;
            if (!byteString.rangeEquals(i2, getSegments$okio()[OooOoO], (i - i4) + i6, min)) {
                return false;
            }
            i2 += min;
            i += min;
            OooOoO++;
        }
        return true;
    }

    @NotNull
    public String string(@NotNull Charset charset) {
        C8255OooO0o0.OooOOO0(charset, dc.M);
        return toByteString().string(charset);
    }

    @NotNull
    public ByteString substring(int i, int i2) {
        int R7N8DF4OVS = C8806Wja3o2vx62.R7N8DF4OVS(this, i2);
        if (i < 0) {
            throw new IllegalArgumentException(OooOOO0.SJowARcXwM("beginIndex=", i, " < 0").toString());
        } else if (R7N8DF4OVS <= size()) {
            int i3 = R7N8DF4OVS - i;
            if (i3 < 0) {
                throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(R7N8DF4OVS, i, "endIndex=", " < beginIndex=").toString());
            } else if (i == 0 && R7N8DF4OVS == size()) {
                return this;
            } else {
                if (i == R7N8DF4OVS) {
                    return ByteString.EMPTY;
                }
                int OooOoO = SJowARcXwM.OooOoO(this, i);
                int OooOoO2 = SJowARcXwM.OooOoO(this, R7N8DF4OVS - 1);
                byte[][] bArr = (byte[][]) C8179OooO0oO.ooOO(getSegments$okio(), OooOoO, OooOoO2 + 1);
                int[] iArr = new int[(bArr.length * 2)];
                int i4 = 0;
                if (OooOoO <= OooOoO2) {
                    int i5 = OooOoO;
                    int i6 = 0;
                    while (true) {
                        iArr[i6] = Math.min(getDirectory$okio()[i5] - i, i3);
                        int i7 = i6 + 1;
                        iArr[i6 + bArr.length] = getDirectory$okio()[getSegments$okio().length + i5];
                        if (i5 == OooOoO2) {
                            break;
                        }
                        i5++;
                        i6 = i7;
                    }
                }
                if (OooOoO != 0) {
                    i4 = getDirectory$okio()[OooOoO - 1];
                }
                int length = bArr.length;
                iArr[length] = (i - i4) + iArr[length];
                return new SegmentedByteString(bArr, iArr);
            }
        } else {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(R7N8DF4OVS, "endIndex=", " > length(");
            OooOO0.append(size());
            OooOO0.append(')');
            throw new IllegalArgumentException(OooOO0.toString().toString());
        }
    }

    @NotNull
    public ByteString toAsciiLowercase() {
        return toByteString().toAsciiLowercase();
    }

    @NotNull
    public ByteString toAsciiUppercase() {
        return toByteString().toAsciiUppercase();
    }

    @NotNull
    public byte[] toByteArray() {
        byte[] bArr = new byte[size()];
        int length = getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = getDirectory$okio()[length + i];
            int i5 = getDirectory$okio()[i];
            int i6 = i5 - i2;
            C8179OooO0oO.OooooOO(getSegments$okio()[i], i3, i4, bArr, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @NotNull
    public String toString() {
        return toByteString().toString();
    }

    public void write(@NotNull OutputStream outputStream) throws IOException {
        C8255OooO0o0.OooOOO0(outputStream, "out");
        int length = getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = getDirectory$okio()[length + i];
            int i4 = getDirectory$okio()[i];
            outputStream.write(getSegments$okio()[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
    }

    public void write$okio(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, int i, int i2) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "buffer");
        int i3 = i + i2;
        int OooOoO = SJowARcXwM.OooOoO(this, i);
        while (i < i3) {
            int i4 = OooOoO == 0 ? 0 : getDirectory$okio()[OooOoO - 1];
            int i5 = getDirectory$okio()[getSegments$okio().length + OooOoO];
            int min = Math.min(i3, (getDirectory$okio()[OooOoO] - i4) + i4) - i;
            int i6 = (i - i4) + i5;
            C8796OooOoo0 oooOoo0 = new C8796OooOoo0(getSegments$okio()[OooOoO], i6, i6 + min, true, false);
            C8796OooOoo0 oooOoo02 = oyIbF7L6XB.o0000OO0;
            if (oooOoo02 == null) {
                oooOoo0.cWbN6pumKk = oooOoo0;
                oooOoo0.R7N8DF4OVS = oooOoo0;
                oyIbF7L6XB.o0000OO0 = oooOoo0;
            } else {
                C8796OooOoo0 oooOoo03 = oooOoo02.cWbN6pumKk;
                C8255OooO0o0.OooOO0(oooOoo03);
                oooOoo03.Wja3o2vx62(oooOoo0);
            }
            i += min;
            OooOoO++;
        }
        oyIbF7L6XB.OoooO00(oyIbF7L6XB.o000oOoO() + ((long) i2));
    }

    public boolean rangeEquals(int i, @NotNull byte[] bArr, int i2, int i3) {
        int i4;
        C8255OooO0o0.OooOOO0(bArr, "other");
        if (i < 0 || i > size() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i5 = i3 + i;
        int OooOoO = SJowARcXwM.OooOoO(this, i);
        while (i < i5) {
            if (OooOoO == 0) {
                i4 = 0;
            } else {
                i4 = getDirectory$okio()[OooOoO - 1];
            }
            int i6 = getDirectory$okio()[getSegments$okio().length + OooOoO];
            int min = Math.min(i5, (getDirectory$okio()[OooOoO] - i4) + i4) - i;
            if (!C8806Wja3o2vx62.HISPj7KHQ7(getSegments$okio()[OooOoO], (i - i4) + i6, i2, bArr, min)) {
                return false;
            }
            i2 += min;
            i += min;
            OooOoO++;
        }
        return true;
    }
}
