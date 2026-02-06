package oOOO0O0O.oO0oooOO;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.ironsource.dc;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oo000.C3244eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oOo00oo0.C9909HISPj7KHQ7;
import okio.ByteString;

/* renamed from: oOOO0O0O.oO0oooOO.OooOoOO  reason: case insensitive filesystem */
public final class C8794OooOoOO implements C8770OooO0O0 {
    public final C8803OyIbF7L6XB o0000OO = new Object();
    public final Oooo000 o0000OO0;
    public boolean o0000OOO;

    /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public C8794OooOoOO(Oooo000 oooo000) {
        C8255OooO0o0.OooOOO0(oooo000, "source");
        this.o0000OO0 = oooo000;
    }

    public final String DxDJysLV5r(long j) {
        OoooO0(j);
        C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
        oyIbF7L6XB.getClass();
        return oyIbF7L6XB.OooOoOO(j, eyd3OXAZgV.HISPj7KHQ7);
    }

    public final C8803OyIbF7L6XB HISPj7KHQ7() {
        return this.o0000OO;
    }

    public final long OooO0o(C8769OooO00o oooO00o) {
        C8803OyIbF7L6XB oyIbF7L6XB;
        long j = 0;
        while (true) {
            Oooo000 oooo000 = this.o0000OO0;
            oyIbF7L6XB = this.o0000OO;
            if (oooo000.read(oyIbF7L6XB, 8192) == -1) {
                break;
            }
            long DxDJysLV5r = oyIbF7L6XB.DxDJysLV5r();
            if (DxDJysLV5r > 0) {
                j += DxDJysLV5r;
                oooO00o.write(oyIbF7L6XB, DxDJysLV5r);
            }
        }
        if (oyIbF7L6XB.o000oOoO() <= 0) {
            return j;
        }
        long o000oOoO = j + oyIbF7L6XB.o000oOoO();
        oooO00o.write(oyIbF7L6XB, oyIbF7L6XB.o000oOoO());
        return o000oOoO;
    }

    public final int OooOO0o(C8790OooOo0O oooOo0O) {
        C8255OooO0o0.OooOOO0(oooOo0O, SDKConstants.PARAM_GAME_REQUESTS_OPTIONS);
        if (!this.o0000OOO) {
            while (true) {
                C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
                int DxDJysLV5r = C9909HISPj7KHQ7.DxDJysLV5r(oyIbF7L6XB, oooOo0O, true);
                if (DxDJysLV5r == -2) {
                    if (this.o0000OO0.read(oyIbF7L6XB, 8192) == -1) {
                        break;
                    }
                } else if (DxDJysLV5r != -1) {
                    oyIbF7L6XB.skip((long) oooOo0O.HISPj7KHQ7()[DxDJysLV5r].size());
                    return DxDJysLV5r;
                }
            }
            return -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final long OooOOo0(ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "targetBytes");
        if (!this.o0000OOO) {
            long j = 0;
            while (true) {
                C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
                long OooOOOo = oyIbF7L6XB.OooOOOo(j, byteString);
                if (OooOOOo != -1) {
                    return OooOOOo;
                }
                long o000oOoO = oyIbF7L6XB.o000oOoO();
                if (this.o0000OO0.read(oyIbF7L6XB, 8192) == -1) {
                    return -1;
                }
                j = Math.max(j, o000oOoO);
            }
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    /* JADX WARNING: type inference failed for: r0v9, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public final String OooOo0(long j) {
        long j2 = j;
        if (j2 >= 0) {
            long j3 = j2 == Long.MAX_VALUE ? Long.MAX_VALUE : j2 + 1;
            long Wja3o2vx62 = Wja3o2vx62((byte) 10, 0, j3);
            int i = (Wja3o2vx62 > -1 ? 1 : (Wja3o2vx62 == -1 ? 0 : -1));
            C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
            if (i != 0) {
                return C9909HISPj7KHQ7.eyd3OXAZgV(oyIbF7L6XB, Wja3o2vx62);
            }
            if (j3 < Long.MAX_VALUE && request(j3) && oyIbF7L6XB.OooO0O0(j3 - 1) == 13 && request(1 + j3) && oyIbF7L6XB.OooO0O0(j3) == 10) {
                return C9909HISPj7KHQ7.eyd3OXAZgV(oyIbF7L6XB, j3);
            }
            ? obj = new Object();
            oyIbF7L6XB.OyIbF7L6XB(0, obj, Math.min((long) 32, oyIbF7L6XB.o000oOoO()));
            throw new EOFException("\\n not found: limit=" + Math.min(oyIbF7L6XB.o000oOoO(), j2) + " content=" + obj.o0ooOOo().hex() + 8230);
        }
        throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j2, "limit < 0: ").toString());
    }

    public final boolean OooOoo0(long j, ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "bytes");
        int size = byteString.size();
        if (!this.o0000OOO) {
            if (size >= 0 && byteString.size() >= size) {
                int i = 0;
                while (i < size) {
                    long j2 = (long) i;
                    if (request(1 + j2) && this.o0000OO.OooO0O0(j2) == byteString.getByte(i)) {
                        i++;
                    }
                }
                return true;
            }
            return false;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final byte[] Oooo0(long j) {
        OoooO0(j);
        return this.o0000OO.Oooo0(j);
    }

    public final String Oooo00o() {
        return OooOo0(Long.MAX_VALUE);
    }

    public final void Oooo0OO(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8803OyIbF7L6XB oyIbF7L6XB2 = this.o0000OO;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
        try {
            OoooO0(j);
            oyIbF7L6XB2.Oooo0OO(oyIbF7L6XB, j);
        } catch (EOFException e) {
            oyIbF7L6XB.Ooooo0o(oyIbF7L6XB2);
            throw e;
        }
    }

    public final long Oooo0oO() {
        OoooO0(8);
        return this.o0000OO.Oooo0oO();
    }

    public final void OoooO0(long j) {
        if (!request(j)) {
            throw new EOFException();
        }
    }

    public final ByteString OoooOOO(long j) {
        OoooO0(j);
        return this.o0000OO.OoooOOO(j);
    }

    public final byte[] OooooOO() {
        Oooo000 oooo000 = this.o0000OO0;
        C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
        oyIbF7L6XB.Ooooo0o(oooo000);
        return oyIbF7L6XB.OooooOO();
    }

    public final boolean Oooooo0() {
        if (!this.o0000OOO) {
            C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
            return oyIbF7L6XB.Oooooo0() && this.o0000OO0.read(oyIbF7L6XB, 8192) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final long Wja3o2vx62(byte b2, long j, long j2) {
        if (!this.o0000OOO) {
            long j3 = 0;
            if (0 <= j2) {
                while (j3 < j2) {
                    long OooO0oo = this.o0000OO.OooO0oo(b2, j3, j2);
                    if (OooO0oo != -1) {
                        return OooO0oo;
                    }
                    C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
                    long o000oOoO = oyIbF7L6XB.o000oOoO();
                    if (o000oOoO >= j2 || this.o0000OO0.read(oyIbF7L6XB, 8192) == -1) {
                        return -1;
                    }
                    j3 = Math.max(j3, o000oOoO);
                }
                return -1;
            }
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j2, "fromIndex=0 toIndex=").toString());
        }
        throw new IllegalStateException("closed".toString());
    }

    public final void close() {
        if (!this.o0000OOO) {
            this.o0000OOO = true;
            this.o0000OO0.close();
            this.o0000OO.Wja3o2vx62();
        }
    }

    public final short eyd3OXAZgV() {
        OoooO0(2);
        return this.o0000OO.OooOo0o();
    }

    public final boolean isOpen() {
        return !this.o0000OOO;
    }

    public final long o00000oO() {
        C8803OyIbF7L6XB oyIbF7L6XB;
        OoooO0(1);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean request = request((long) i2);
            oyIbF7L6XB = this.o0000OO;
            if (!request) {
                break;
            }
            byte OooO0O0 = oyIbF7L6XB.OooO0O0((long) i);
            if ((OooO0O0 >= 48 && OooO0O0 <= 57) || ((OooO0O0 >= 97 && OooO0O0 <= 102) || (OooO0O0 >= 65 && OooO0O0 <= 70))) {
                i = i2;
            } else if (i == 0) {
                C8253OooO0Oo.OooOO0o(16);
                C8253OooO0Oo.OooOO0o(16);
                String num = Integer.toString(OooO0O0, 16);
                C8255OooO0o0.OooOO0o(num, "toString(this, checkRadix(radix))");
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(num));
            }
        }
        return oyIbF7L6XB.o00000oO();
    }

    public final InputStream o0000O00() {
        return new C3244eyd3OXAZgV(this, 3);
    }

    public final String o00oO0o(Charset charset) {
        C8255OooO0o0.OooOOO0(charset, dc.M);
        Oooo000 oooo000 = this.o0000OO0;
        C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
        oyIbF7L6XB.Ooooo0o(oooo000);
        return oyIbF7L6XB.o00oO0o(charset);
    }

    public final long o0OoOo0() {
        C8803OyIbF7L6XB oyIbF7L6XB;
        int i;
        OoooO0(1);
        long j = 0;
        while (true) {
            long j2 = j + 1;
            boolean request = request(j2);
            oyIbF7L6XB = this.o0000OO;
            if (!request) {
                break;
            }
            byte OooO0O0 = oyIbF7L6XB.OooO0O0(j);
            if ((OooO0O0 >= 48 && OooO0O0 <= 57) || (j == 0 && OooO0O0 == 45)) {
                j = j2;
            } else if (i == 0) {
                C8253OooO0Oo.OooOO0o(16);
                C8253OooO0Oo.OooOO0o(16);
                String num = Integer.toString(OooO0O0, 16);
                C8255OooO0o0.OooOO0o(num, "toString(this, checkRadix(radix))");
                throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(num));
            }
        }
        return oyIbF7L6XB.o0OoOo0();
    }

    public final ByteString o0ooOOo() {
        Oooo000 oooo000 = this.o0000OO0;
        C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
        oyIbF7L6XB.Ooooo0o(oooo000);
        return oyIbF7L6XB.o0ooOOo();
    }

    public final int oo0o0Oo() {
        OoooO0(4);
        return this.o0000OO.oo0o0Oo();
    }

    public final C8794OooOoOO peek() {
        return SJowARcXwM.OooO0Oo(new C8793OooOoO0(this));
    }

    public final int read(ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(byteBuffer, "sink");
        C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
        if (oyIbF7L6XB.o000oOoO() == 0 && this.o0000OO0.read(oyIbF7L6XB, 8192) == -1) {
            return -1;
        }
        return oyIbF7L6XB.read(byteBuffer);
    }

    public final byte readByte() {
        OoooO0(1);
        return this.o0000OO.readByte();
    }

    public final void readFully(byte[] bArr) {
        C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
        C8255OooO0o0.OooOOO0(bArr, "sink");
        try {
            OoooO0((long) bArr.length);
            oyIbF7L6XB.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (oyIbF7L6XB.o000oOoO() > 0) {
                int read = oyIbF7L6XB.read(bArr, i, (int) oyIbF7L6XB.o000oOoO());
                if (read != -1) {
                    i += read;
                } else {
                    throw new AssertionError();
                }
            }
            throw e;
        }
    }

    public final int readInt() {
        OoooO0(4);
        return this.o0000OO.readInt();
    }

    public final long readLong() {
        OoooO0(8);
        return this.o0000OO.readLong();
    }

    public final short readShort() {
        OoooO0(2);
        return this.o0000OO.readShort();
    }

    public final boolean request(long j) {
        C8803OyIbF7L6XB oyIbF7L6XB;
        if (j < 0) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: ").toString());
        } else if (!this.o0000OOO) {
            do {
                oyIbF7L6XB = this.o0000OO;
                if (oyIbF7L6XB.o000oOoO() >= j) {
                    return true;
                }
            } while (this.o0000OO0.read(oyIbF7L6XB, 8192) != -1);
            return false;
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    public final void skip(long j) {
        if (!this.o0000OOO) {
            while (j > 0) {
                C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
                if (oyIbF7L6XB.o000oOoO() == 0 && this.o0000OO0.read(oyIbF7L6XB, 8192) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, oyIbF7L6XB.o000oOoO());
                oyIbF7L6XB.skip(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final Oooo0 timeout() {
        return this.o0000OO0.timeout();
    }

    public final String toString() {
        return "buffer(" + this.o0000OO0 + ')';
    }

    public final long read(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: ").toString());
        } else if (!this.o0000OOO) {
            C8803OyIbF7L6XB oyIbF7L6XB2 = this.o0000OO;
            if (oyIbF7L6XB2.o000oOoO() == 0 && this.o0000OO0.read(oyIbF7L6XB2, 8192) == -1) {
                return -1;
            }
            return oyIbF7L6XB2.read(oyIbF7L6XB, Math.min(j, oyIbF7L6XB2.o000oOoO()));
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }
}
