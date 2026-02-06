package b;

import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import oOOO0O0O.o00oo000.C3243Wja3o2vx62;
import oOOO0O0O.o00oo000.C3244eyd3OXAZgV;
import oOOO0O0O.o00oo000.DxDJysLV5r;
import oOOO0O0O.o00oo000.OooO00o;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o00oo000.OooO0o;

public final class HISPj7KHQ7 implements DxDJysLV5r, e, Cloneable, ByteChannel {
    private static final byte[] c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public long o0000OO;
    public OooO00o o0000OO0;

    public final void DxDJysLV5r(int i) {
        OooO00o OooO0O0 = OooO0O0();
        int i2 = OooO0O0.eyd3OXAZgV;
        OooO0O0.eyd3OXAZgV = i2 + 1;
        OooO0O0.HISPj7KHQ7[i2] = (byte) ((byte) ((byte) ((byte) ((byte) i))));
        this.o0000OO++;
    }

    public final OooO00o OooO0O0() {
        OooO00o oooO00o = this.o0000OO0;
        if (oooO00o == null) {
            OooO00o DxDJysLV5r = OooO0O0.DxDJysLV5r();
            this.o0000OO0 = DxDJysLV5r;
            DxDJysLV5r.cWbN6pumKk = DxDJysLV5r;
            DxDJysLV5r.R7N8DF4OVS = DxDJysLV5r;
            return DxDJysLV5r;
        }
        OooO00o oooO00o2 = oooO00o.cWbN6pumKk;
        if (oooO00o2.eyd3OXAZgV + 1 <= 8192 && oooO00o2.BsUTWEAMAI) {
            return oooO00o2;
        }
        OooO00o DxDJysLV5r2 = OooO0O0.DxDJysLV5r();
        oooO00o2.Wja3o2vx62(DxDJysLV5r2);
        return DxDJysLV5r2;
    }

    public final byte OooO0oo() {
        long j = this.o0000OO;
        if (j != 0) {
            OooO00o oooO00o = this.o0000OO0;
            int i = oooO00o.Wja3o2vx62;
            int i2 = oooO00o.eyd3OXAZgV;
            int i3 = i + 1;
            byte b2 = oooO00o.HISPj7KHQ7[i];
            this.o0000OO = j - 1;
            if (i3 == i2) {
                this.o0000OO0 = oooO00o.DxDJysLV5r();
                OooO0O0.R7N8DF4OVS(oooO00o);
            } else {
                oooO00o.Wja3o2vx62 = i3;
            }
            return b2;
        }
        throw new IllegalStateException("size == 0");
    }

    public final void OooOOO(long j) {
        while (j > 0) {
            OooO00o oooO00o = this.o0000OO0;
            if (oooO00o != null) {
                int min = (int) Math.min(j, (long) (oooO00o.eyd3OXAZgV - oooO00o.Wja3o2vx62));
                long j2 = (long) min;
                this.o0000OO -= j2;
                j -= j2;
                OooO00o oooO00o2 = this.o0000OO0;
                int i = oooO00o2.Wja3o2vx62 + min;
                oooO00o2.Wja3o2vx62 = i;
                if (i == oooO00o2.eyd3OXAZgV) {
                    this.o0000OO0 = oooO00o2.DxDJysLV5r();
                    OooO0O0.R7N8DF4OVS(oooO00o2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public final void OooOoO0(HISPj7KHQ7 hISPj7KHQ7, long j) {
        OooO00o oooO00o;
        if (hISPj7KHQ7 == null) {
            throw new IllegalArgumentException("source == null");
        } else if (hISPj7KHQ7 != this) {
            OooO0o.HISPj7KHQ7(hISPj7KHQ7.o0000OO, 0, j);
            while (j > 0) {
                OooO00o oooO00o2 = hISPj7KHQ7.o0000OO0;
                int i = oooO00o2.eyd3OXAZgV - oooO00o2.Wja3o2vx62;
                int i2 = 0;
                if (j < ((long) i)) {
                    OooO00o oooO00o3 = this.o0000OO0;
                    OooO00o oooO00o4 = oooO00o3 != null ? oooO00o3.cWbN6pumKk : null;
                    if (oooO00o4 != null && oooO00o4.BsUTWEAMAI) {
                        if ((((long) oooO00o4.eyd3OXAZgV) + j) - ((long) (oooO00o4.DxDJysLV5r ? 0 : oooO00o4.Wja3o2vx62)) <= 8192) {
                            oooO00o2.eyd3OXAZgV(oooO00o4, (int) j);
                            hISPj7KHQ7.o0000OO -= j;
                            this.o0000OO += j;
                            return;
                        }
                    }
                    int i3 = (int) j;
                    if (i3 <= 0 || i3 > i) {
                        throw new IllegalArgumentException();
                    }
                    if (i3 >= 1024) {
                        oooO00o = oooO00o2.HISPj7KHQ7();
                    } else {
                        oooO00o = OooO0O0.DxDJysLV5r();
                        System.arraycopy(oooO00o2.HISPj7KHQ7, oooO00o2.Wja3o2vx62, oooO00o.HISPj7KHQ7, 0, i3);
                    }
                    oooO00o.eyd3OXAZgV = oooO00o.Wja3o2vx62 + i3;
                    oooO00o2.Wja3o2vx62 += i3;
                    oooO00o2.cWbN6pumKk.Wja3o2vx62(oooO00o);
                    hISPj7KHQ7.o0000OO0 = oooO00o;
                }
                OooO00o oooO00o5 = hISPj7KHQ7.o0000OO0;
                long j2 = (long) (oooO00o5.eyd3OXAZgV - oooO00o5.Wja3o2vx62);
                hISPj7KHQ7.o0000OO0 = oooO00o5.DxDJysLV5r();
                OooO00o oooO00o6 = this.o0000OO0;
                if (oooO00o6 == null) {
                    this.o0000OO0 = oooO00o5;
                    oooO00o5.cWbN6pumKk = oooO00o5;
                    oooO00o5.R7N8DF4OVS = oooO00o5;
                } else {
                    oooO00o6.cWbN6pumKk.Wja3o2vx62(oooO00o5);
                    OooO00o oooO00o7 = oooO00o5.cWbN6pumKk;
                    if (oooO00o7 == oooO00o5) {
                        throw new IllegalStateException();
                    } else if (oooO00o7.BsUTWEAMAI) {
                        int i4 = oooO00o5.eyd3OXAZgV - oooO00o5.Wja3o2vx62;
                        int i5 = oooO00o7.eyd3OXAZgV;
                        if (!oooO00o7.DxDJysLV5r) {
                            i2 = oooO00o7.Wja3o2vx62;
                        }
                        if (i4 <= (8192 - i5) + i2) {
                            oooO00o5.eyd3OXAZgV(oooO00o7, i4);
                            oooO00o5.DxDJysLV5r();
                            OooO0O0.R7N8DF4OVS(oooO00o5);
                        }
                    }
                }
                hISPj7KHQ7.o0000OO -= j2;
                this.o0000OO += j2;
                j -= j2;
            }
        } else {
            throw new IllegalArgumentException("source == this");
        }
    }

    public final void OyIbF7L6XB(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = (long) i2;
            OooO0o.HISPj7KHQ7((long) bArr.length, (long) i, j);
            int i3 = i2 + i;
            while (i < i3) {
                OooO00o OooO0O0 = OooO0O0();
                int min = Math.min(i3 - i, 8192 - OooO0O0.eyd3OXAZgV);
                System.arraycopy(bArr, i, OooO0O0.HISPj7KHQ7, OooO0O0.eyd3OXAZgV, min);
                i += min;
                OooO0O0.eyd3OXAZgV += min;
            }
            this.o0000OO += j;
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    public final int Wja3o2vx62(byte[] bArr, int i, int i2) {
        OooO0o.HISPj7KHQ7((long) bArr.length, (long) i, (long) i2);
        OooO00o oooO00o = this.o0000OO0;
        if (oooO00o == null) {
            return -1;
        }
        int min = Math.min(i2, oooO00o.eyd3OXAZgV - oooO00o.Wja3o2vx62);
        System.arraycopy(oooO00o.HISPj7KHQ7, oooO00o.Wja3o2vx62, bArr, i, min);
        int i3 = oooO00o.Wja3o2vx62 + min;
        oooO00o.Wja3o2vx62 = i3;
        this.o0000OO -= (long) min;
        if (i3 == oooO00o.eyd3OXAZgV) {
            this.o0000OO0 = oooO00o.DxDJysLV5r();
            OooO0O0.R7N8DF4OVS(oooO00o);
        }
        return min;
    }

    public final OutputStream c() {
        return new C3243Wja3o2vx62(this, 0);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, b.HISPj7KHQ7] */
    public final Object clone() {
        ? obj = new Object();
        if (this.o0000OO != 0) {
            OooO00o HISPj7KHQ7 = this.o0000OO0.HISPj7KHQ7();
            obj.o0000OO0 = HISPj7KHQ7;
            HISPj7KHQ7.cWbN6pumKk = HISPj7KHQ7;
            HISPj7KHQ7.R7N8DF4OVS = HISPj7KHQ7;
            OooO00o oooO00o = this.o0000OO0;
            while (true) {
                oooO00o = oooO00o.R7N8DF4OVS;
                if (oooO00o == this.o0000OO0) {
                    break;
                }
                obj.o0000OO0.cWbN6pumKk.Wja3o2vx62(oooO00o.HISPj7KHQ7());
            }
            obj.o0000OO = this.o0000OO;
        }
        return obj;
    }

    public final void close() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HISPj7KHQ7)) {
            return false;
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        long j = this.o0000OO;
        if (j != hISPj7KHQ7.o0000OO) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        OooO00o oooO00o = this.o0000OO0;
        OooO00o oooO00o2 = hISPj7KHQ7.o0000OO0;
        int i = oooO00o.Wja3o2vx62;
        int i2 = oooO00o2.Wja3o2vx62;
        while (j2 < this.o0000OO) {
            long min = (long) Math.min(oooO00o.eyd3OXAZgV - i, oooO00o2.eyd3OXAZgV - i2);
            int i3 = 0;
            while (((long) i3) < min) {
                if (oooO00o.HISPj7KHQ7[i] != oooO00o2.HISPj7KHQ7[i2]) {
                    return false;
                }
                i3++;
                i++;
                i2++;
            }
            if (i == oooO00o.eyd3OXAZgV) {
                oooO00o = oooO00o.R7N8DF4OVS;
                i = oooO00o.Wja3o2vx62;
            }
            if (i2 == oooO00o2.eyd3OXAZgV) {
                oooO00o2 = oooO00o2.R7N8DF4OVS;
                i2 = oooO00o2.Wja3o2vx62;
            }
            j2 += min;
        }
        return true;
    }

    public final String eyd3OXAZgV(long j) {
        Charset charset = OooO0o.HISPj7KHQ7;
        OooO0o.HISPj7KHQ7(this.o0000OO, 0, j);
        if (charset != null) {
            int i = (j > 2147483647L ? 1 : (j == 2147483647L ? 0 : -1));
            if (i > 0) {
                throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
            } else if (j == 0) {
                return "";
            } else {
                OooO00o oooO00o = this.o0000OO0;
                int i2 = oooO00o.Wja3o2vx62;
                if (((long) i2) + j > ((long) oooO00o.eyd3OXAZgV)) {
                    OooO0o.HISPj7KHQ7(this.o0000OO, 0, j);
                    if (i <= 0) {
                        int i3 = (int) j;
                        byte[] bArr = new byte[i3];
                        int i4 = 0;
                        while (i4 < i3) {
                            int Wja3o2vx62 = Wja3o2vx62(bArr, i4, i3 - i4);
                            if (Wja3o2vx62 != -1) {
                                i4 += Wja3o2vx62;
                            } else {
                                throw new EOFException();
                            }
                        }
                        return new String(bArr, charset);
                    }
                    throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
                }
                String str = new String(oooO00o.HISPj7KHQ7, i2, (int) j, charset);
                int i5 = (int) (((long) oooO00o.Wja3o2vx62) + j);
                oooO00o.Wja3o2vx62 = i5;
                this.o0000OO -= j;
                if (i5 == oooO00o.eyd3OXAZgV) {
                    this.o0000OO0 = oooO00o.DxDJysLV5r();
                    OooO0O0.R7N8DF4OVS(oooO00o);
                }
                return str;
            }
        } else {
            throw new IllegalArgumentException("charset == null");
        }
    }

    public final void flush() {
    }

    public final InputStream g() {
        return new C3244eyd3OXAZgV(this, 0);
    }

    public final int hashCode() {
        OooO00o oooO00o = this.o0000OO0;
        if (oooO00o == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = oooO00o.eyd3OXAZgV;
            for (int i3 = oooO00o.Wja3o2vx62; i3 < i2; i3++) {
                i = (i * 31) + oooO00o.HISPj7KHQ7[i3];
            }
            oooO00o = oooO00o.R7N8DF4OVS;
        } while (oooO00o != this.o0000OO0);
        return i;
    }

    public final boolean isOpen() {
        return true;
    }

    public final long o00000OO(HISPj7KHQ7 hISPj7KHQ7, long j) {
        if (hISPj7KHQ7 == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j >= 0) {
            long j2 = this.o0000OO;
            if (j2 == 0) {
                return -1;
            }
            if (j > j2) {
                j = j2;
            }
            hISPj7KHQ7.OooOoO0(this, j);
            return j;
        } else {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
    }

    public final int read(ByteBuffer byteBuffer) {
        OooO00o oooO00o = this.o0000OO0;
        if (oooO00o == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), oooO00o.eyd3OXAZgV - oooO00o.Wja3o2vx62);
        byteBuffer.put(oooO00o.HISPj7KHQ7, oooO00o.Wja3o2vx62, min);
        int i = oooO00o.Wja3o2vx62 + min;
        oooO00o.Wja3o2vx62 = i;
        this.o0000OO -= (long) min;
        if (i == oooO00o.eyd3OXAZgV) {
            this.o0000OO0 = oooO00o.DxDJysLV5r();
            OooO0O0.R7N8DF4OVS(oooO00o);
        }
        return min;
    }

    public final String toString() {
        long j = this.o0000OO;
        if (j <= 2147483647L) {
            int i = (int) j;
            return (i == 0 ? f.f3150b : new q(this, i)).toString();
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.o0000OO);
    }

    public final int write(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i = remaining;
            while (i > 0) {
                OooO00o OooO0O0 = OooO0O0();
                int min = Math.min(i, 8192 - OooO0O0.eyd3OXAZgV);
                byteBuffer.get(OooO0O0.HISPj7KHQ7, OooO0O0.eyd3OXAZgV, min);
                i -= min;
                OooO0O0.eyd3OXAZgV += min;
            }
            this.o0000OO += (long) remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }
}
