package androidx.datastore.preferences.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o000oOoo.C1680OooO0oO;
import oOOO0O0O.o000oOoo.C1681OooO0oo;
import oOOO0O0O.o000oOoo.C1703OooOooo;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class R7N8DF4OVS extends C1681OooO0oo {
    private final byte[] buffer;
    private int bufferSize;
    private int bufferSizeAfterLimit;
    private int currentLimit = Integer.MAX_VALUE;
    private final InputStream input;
    private int lastTag;
    private int pos;
    private C1680OooO0oO refillCallback;
    private int totalBytesRetired;

    public R7N8DF4OVS(InputStream inputStream) {
        Charset charset = C1703OooOooo.HISPj7KHQ7;
        this.input = inputStream;
        this.buffer = new byte[4096];
        this.bufferSize = 0;
        this.pos = 0;
        this.totalBytesRetired = 0;
    }

    public final boolean BsUTWEAMAI() {
        return this.pos == this.bufferSize && !OooOooo(1);
    }

    public final int DxDJysLV5r() {
        return this.totalBytesRetired + this.pos;
    }

    public final void HISPj7KHQ7(int i) {
        if (this.lastTag != i) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    public final int OooO() {
        return OooOo0o();
    }

    public final ByteString OooO00o() {
        int OooOoO0 = OooOoO0();
        int i = this.bufferSize;
        int i2 = this.pos;
        if (OooOoO0 <= i - i2 && OooOoO0 > 0) {
            ByteString copyFrom = ByteString.copyFrom(this.buffer, i2, OooOoO0);
            this.pos += OooOoO0;
            return copyFrom;
        } else if (OooOoO0 == 0) {
            return ByteString.EMPTY;
        } else {
            if (OooOoO0 >= 0) {
                byte[] OooOo0 = OooOo0(OooOoO0);
                if (OooOo0 != null) {
                    return ByteString.copyFrom(OooOo0);
                }
                int i3 = this.pos;
                int i4 = this.bufferSize;
                int i5 = i4 - i3;
                this.totalBytesRetired += i4;
                this.pos = 0;
                this.bufferSize = 0;
                ArrayList OooOo0O = OooOo0O(OooOoO0 - i5);
                byte[] bArr = new byte[OooOoO0];
                System.arraycopy(this.buffer, i3, bArr, 0, i5);
                Iterator it2 = OooOo0O.iterator();
                while (it2.hasNext()) {
                    byte[] bArr2 = (byte[]) it2.next();
                    System.arraycopy(bArr2, 0, bArr, i5, bArr2.length);
                    i5 += bArr2.length;
                }
                return ByteString.wrap(bArr);
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
    }

    public final double OooO0O0() {
        return Double.longBitsToDouble(OooOo());
    }

    public final int OooO0OO() {
        return OooOoO0();
    }

    public final int OooO0Oo() {
        return OooOo0o();
    }

    public final float OooO0o() {
        return Float.intBitsToFloat(OooOo0o());
    }

    public final long OooO0o0() {
        return OooOo();
    }

    public final int OooO0oO() {
        return OooOoO0();
    }

    public final long OooO0oo() {
        return OooOoO();
    }

    public final long OooOO0() {
        return OooOo();
    }

    public final int OooOO0O() {
        return C1681OooO0oo.Wja3o2vx62(OooOoO0());
    }

    public final long OooOO0o() {
        return C1681OooO0oo.eyd3OXAZgV(OooOoO());
    }

    public final String OooOOO() {
        byte[] bArr;
        int OooOoO0 = OooOoO0();
        int i = this.pos;
        int i2 = this.bufferSize;
        if (OooOoO0 <= i2 - i && OooOoO0 > 0) {
            bArr = this.buffer;
            this.pos = i + OooOoO0;
        } else if (OooOoO0 == 0) {
            return "";
        } else {
            if (OooOoO0 >= 0) {
                i = 0;
                if (OooOoO0 <= i2) {
                    OooOoo(OooOoO0);
                    bArr = this.buffer;
                    this.pos = OooOoO0;
                } else {
                    bArr = OooOo00(OooOoO0);
                }
            } else {
                throw InvalidProtocolBufferException.negativeSize();
            }
        }
        return C0359OooOOo0.DxDJysLV5r(bArr, i, OooOoO0);
    }

    public final String OooOOO0() {
        int OooOoO0 = OooOoO0();
        if (OooOoO0 > 0) {
            int i = this.bufferSize;
            int i2 = this.pos;
            if (OooOoO0 <= i - i2) {
                String str = new String(this.buffer, i2, OooOoO0, C1703OooOooo.HISPj7KHQ7);
                this.pos += OooOoO0;
                return str;
            }
        }
        if (OooOoO0 == 0) {
            return "";
        }
        if (OooOoO0 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else if (OooOoO0 > this.bufferSize) {
            return new String(OooOo00(OooOoO0), C1703OooOooo.HISPj7KHQ7);
        } else {
            OooOoo(OooOoO0);
            String str2 = new String(this.buffer, this.pos, OooOoO0, C1703OooOooo.HISPj7KHQ7);
            this.pos += OooOoO0;
            return str2;
        }
    }

    public final int OooOOOO() {
        if (BsUTWEAMAI()) {
            this.lastTag = 0;
            return 0;
        }
        int OooOoO0 = OooOoO0();
        this.lastTag = OooOoO0;
        if ((OooOoO0 >>> 3) != 0) {
            return OooOoO0;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public final int OooOOOo() {
        return OooOoO0();
    }

    public final boolean OooOOo(int i) {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.bufferSize - this.pos >= 10) {
                while (i3 < 10) {
                    byte[] bArr = this.buffer;
                    int i4 = this.pos;
                    this.pos = i4 + 1;
                    if (bArr[i4] < 0) {
                        i3++;
                    }
                }
                throw InvalidProtocolBufferException.malformedVarint();
            }
            while (i3 < 10) {
                if (this.pos == this.bufferSize) {
                    OooOoo(1);
                }
                byte[] bArr2 = this.buffer;
                int i5 = this.pos;
                this.pos = i5 + 1;
                if (bArr2[i5] < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
            return true;
        } else if (i2 == 1) {
            OooOooO(8);
            return true;
        } else if (i2 == 2) {
            OooOooO(OooOoO0());
            return true;
        } else if (i2 == 3) {
            OooOOoo();
            HISPj7KHQ7(((i >>> 3) << 3) | 4);
            return true;
        } else if (i2 == 4) {
            return false;
        } else {
            if (i2 == 5) {
                OooOooO(4);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public final long OooOOo0() {
        return OooOoO();
    }

    public final long OooOo() {
        int i = this.pos;
        if (this.bufferSize - i < 8) {
            OooOoo(8);
            i = this.pos;
        }
        byte[] bArr = this.buffer;
        this.pos = i + 8;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public final byte[] OooOo0(int i) {
        if (i == 0) {
            return C1703OooOooo.Wja3o2vx62;
        }
        if (i >= 0) {
            int i2 = this.totalBytesRetired;
            int i3 = this.pos;
            int i4 = i2 + i3 + i;
            if (i4 - this.eyd3OXAZgV <= 0) {
                int i5 = this.currentLimit;
                if (i4 <= i5) {
                    int i6 = this.bufferSize - i3;
                    int i7 = i - i6;
                    if (i7 >= 4096) {
                        try {
                            if (i7 > this.input.available()) {
                                return null;
                            }
                        } catch (InvalidProtocolBufferException e) {
                            e.setThrownFromInputStream();
                            throw e;
                        }
                    }
                    byte[] bArr = new byte[i];
                    System.arraycopy(this.buffer, this.pos, bArr, 0, i6);
                    this.totalBytesRetired += this.bufferSize;
                    this.pos = 0;
                    this.bufferSize = 0;
                    while (i6 < i) {
                        try {
                            int read = this.input.read(bArr, i6, i - i6);
                            if (read != -1) {
                                this.totalBytesRetired += read;
                                i6 += read;
                            } else {
                                throw InvalidProtocolBufferException.truncatedMessage();
                            }
                        } catch (InvalidProtocolBufferException e2) {
                            e2.setThrownFromInputStream();
                            throw e2;
                        }
                    }
                    return bArr;
                }
                OooOooO((i5 - i2) - i3);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public final byte[] OooOo00(int i) {
        byte[] OooOo0 = OooOo0(i);
        if (OooOo0 != null) {
            return OooOo0;
        }
        int i2 = this.pos;
        int i3 = this.bufferSize;
        int i4 = i3 - i2;
        this.totalBytesRetired += i3;
        this.pos = 0;
        this.bufferSize = 0;
        ArrayList OooOo0O = OooOo0O(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.buffer, i2, bArr, 0, i4);
        Iterator it2 = OooOo0O.iterator();
        while (it2.hasNext()) {
            byte[] bArr2 = (byte[]) it2.next();
            System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
            i4 += bArr2.length;
        }
        return bArr;
    }

    public final ArrayList OooOo0O(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                int read = this.input.read(bArr, i2, min - i2);
                if (read != -1) {
                    this.totalBytesRetired += read;
                    i2 += read;
                } else {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int OooOo0o() {
        int i = this.pos;
        if (this.bufferSize - i < 4) {
            OooOoo(4);
            i = this.pos;
        }
        byte[] bArr = this.buffer;
        this.pos = i + 4;
        return ((bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public final long OooOoO() {
        long j;
        long j2;
        long j3;
        int i = this.pos;
        int i2 = this.bufferSize;
        if (i2 != i) {
            byte[] bArr = this.buffer;
            int i3 = i + 1;
            byte b2 = bArr[i];
            if (b2 >= 0) {
                this.pos = i3;
                return (long) b2;
            } else if (i2 - i3 >= 9) {
                int i4 = i + 2;
                byte b3 = (bArr[i3] << 7) ^ b2;
                if (b3 < 0) {
                    j = (long) (b3 ^ Byte.MIN_VALUE);
                } else {
                    int i5 = i + 3;
                    byte b4 = (bArr[i4] << 14) ^ b3;
                    if (b4 >= 0) {
                        j = (long) (b4 ^ 16256);
                        i4 = i5;
                    } else {
                        int i6 = i + 4;
                        byte b5 = b4 ^ (bArr[i5] << 21);
                        if (b5 < 0) {
                            i4 = i6;
                            j = (long) (-2080896 ^ b5);
                        } else {
                            long j4 = (long) b5;
                            int i7 = i + 5;
                            long j5 = j4 ^ (((long) bArr[i6]) << 28);
                            if (j5 >= 0) {
                                j3 = 266354560;
                            } else {
                                int i8 = i + 6;
                                long j6 = j5 ^ (((long) bArr[i7]) << 35);
                                if (j6 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i7 = i + 7;
                                    j5 = j6 ^ (((long) bArr[i8]) << 42);
                                    if (j5 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j6 = j5 ^ (((long) bArr[i7]) << 49);
                                        if (j6 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j7 = (j6 ^ (((long) bArr[i8]) << 56)) ^ 71499008037633920L;
                                            if (j7 < 0) {
                                                int i9 = i + 10;
                                                if (((long) bArr[i4]) >= 0) {
                                                    i4 = i9;
                                                }
                                            }
                                            j = j7;
                                        }
                                    }
                                }
                                j = j6 ^ j2;
                                i4 = i8;
                            }
                            j = j5 ^ j3;
                        }
                    }
                }
                this.pos = i4;
                return j;
            }
        }
        return OooOoOO();
    }

    public final int OooOoO0() {
        byte b2;
        byte b3;
        int i = this.pos;
        int i2 = this.bufferSize;
        if (i2 != i) {
            byte[] bArr = this.buffer;
            int i3 = i + 1;
            byte b4 = bArr[i];
            if (b4 >= 0) {
                this.pos = i3;
                return b4;
            } else if (i2 - i3 >= 9) {
                int i4 = i + 2;
                byte b5 = (bArr[i3] << 7) ^ b4;
                if (b5 < 0) {
                    b2 = b5 ^ Byte.MIN_VALUE;
                } else {
                    int i5 = i + 3;
                    byte b6 = (bArr[i4] << 14) ^ b5;
                    if (b6 >= 0) {
                        b3 = b6 ^ 16256;
                    } else {
                        int i6 = i + 4;
                        byte b7 = b6 ^ (bArr[i5] << 21);
                        if (b7 < 0) {
                            b2 = -2080896 ^ b7;
                        } else {
                            i5 = i + 5;
                            byte b8 = bArr[i6];
                            byte b9 = (b7 ^ (b8 << 28)) ^ 266354560;
                            if (b8 < 0) {
                                i6 = i + 6;
                                if (bArr[i5] < 0) {
                                    i5 = i + 7;
                                    if (bArr[i6] < 0) {
                                        i6 = i + 8;
                                        if (bArr[i5] < 0) {
                                            i5 = i + 9;
                                            if (bArr[i6] < 0) {
                                                int i7 = i + 10;
                                                if (bArr[i5] >= 0) {
                                                    byte b10 = b9;
                                                    i4 = i7;
                                                    b2 = b10;
                                                }
                                            }
                                        }
                                    }
                                }
                                b2 = b9;
                            }
                            b3 = b9;
                        }
                        i4 = i6;
                    }
                    i4 = i5;
                }
                this.pos = i4;
                return b2;
            }
        }
        return (int) OooOoOO();
    }

    public final long OooOoOO() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.pos == this.bufferSize) {
                OooOoo(1);
            }
            byte[] bArr = this.buffer;
            int i2 = this.pos;
            this.pos = i2 + 1;
            byte b2 = bArr[i2];
            j |= ((long) (b2 & Byte.MAX_VALUE)) << i;
            if ((b2 & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final void OooOoo(int i) {
        if (OooOooo(i)) {
            return;
        }
        if (i > (this.eyd3OXAZgV - this.totalBytesRetired) - this.pos) {
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public final void OooOoo0() {
        int i = this.bufferSize + this.bufferSizeAfterLimit;
        this.bufferSize = i;
        int i2 = this.totalBytesRetired + i;
        int i3 = this.currentLimit;
        if (i2 > i3) {
            int i4 = i2 - i3;
            this.bufferSizeAfterLimit = i4;
            this.bufferSize = i - i4;
            return;
        }
        this.bufferSizeAfterLimit = 0;
    }

    public final void OooOooO(int i) {
        int i2 = this.bufferSize;
        int i3 = this.pos;
        if (i <= i2 - i3 && i >= 0) {
            this.pos = i3 + i;
        } else if (i >= 0) {
            int i4 = this.totalBytesRetired;
            int i5 = i4 + i3;
            int i6 = i5 + i;
            int i7 = this.currentLimit;
            if (i6 <= i7) {
                this.totalBytesRetired = i5;
                int i8 = i2 - i3;
                this.bufferSize = 0;
                this.pos = 0;
                while (i8 < i) {
                    try {
                        long j = (long) (i - i8);
                        long skip = this.input.skip(j);
                        int i9 = (skip > 0 ? 1 : (skip == 0 ? 0 : -1));
                        if (i9 < 0 || skip > j) {
                            throw new IllegalStateException(this.input.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                        } else if (i9 == 0) {
                            break;
                        } else {
                            i8 += (int) skip;
                        }
                    } catch (InvalidProtocolBufferException e) {
                        e.setThrownFromInputStream();
                        throw e;
                    } catch (Throwable th) {
                        this.totalBytesRetired += i8;
                        OooOoo0();
                        throw th;
                    }
                }
                this.totalBytesRetired += i8;
                OooOoo0();
                if (i8 < i) {
                    int i10 = this.bufferSize;
                    int i11 = i10 - this.pos;
                    this.pos = i10;
                    OooOoo(1);
                    while (true) {
                        int i12 = i - i11;
                        int i13 = this.bufferSize;
                        if (i12 > i13) {
                            i11 += i13;
                            this.pos = i13;
                            OooOoo(1);
                        } else {
                            this.pos = i12;
                            return;
                        }
                    }
                }
            } else {
                OooOooO((i7 - i4) - i3);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        } else {
            throw InvalidProtocolBufferException.negativeSize();
        }
    }

    public final boolean OooOooo(int i) {
        int i2 = this.pos;
        int i3 = i2 + i;
        int i4 = this.bufferSize;
        if (i3 > i4) {
            int i5 = this.totalBytesRetired;
            int i6 = this.eyd3OXAZgV;
            if (i > (i6 - i5) - i2 || i5 + i2 + i > this.currentLimit) {
                return false;
            }
            if (i2 > 0) {
                if (i4 > i2) {
                    byte[] bArr = this.buffer;
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.totalBytesRetired += i2;
                this.bufferSize -= i2;
                this.pos = 0;
            }
            InputStream inputStream = this.input;
            byte[] bArr2 = this.buffer;
            int i7 = this.bufferSize;
            try {
                int read = inputStream.read(bArr2, i7, Math.min(bArr2.length - i7, (i6 - this.totalBytesRetired) - i7));
                if (read == 0 || read < -1 || read > this.buffer.length) {
                    throw new IllegalStateException(this.input.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                } else if (read <= 0) {
                    return false;
                } else {
                    this.bufferSize += read;
                    OooOoo0();
                    if (this.bufferSize >= i) {
                        return true;
                    }
                    return OooOooo(i);
                }
            } catch (InvalidProtocolBufferException e) {
                e.setThrownFromInputStream();
                throw e;
            }
        } else {
            throw new IllegalStateException(OooOOO0.SJowARcXwM("refillBuffer() called when ", i, " bytes were already available in buffer"));
        }
    }

    public final boolean OyIbF7L6XB() {
        return OooOoO() != 0;
    }

    public final int SJowARcXwM(int i) {
        if (i >= 0) {
            int i2 = this.totalBytesRetired + this.pos + i;
            if (i2 >= 0) {
                int i3 = this.currentLimit;
                if (i2 <= i3) {
                    this.currentLimit = i2;
                    OooOoo0();
                    return i3;
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.parseFailure();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public final void cWbN6pumKk(int i) {
        this.currentLimit = i;
        OooOoo0();
    }
}
