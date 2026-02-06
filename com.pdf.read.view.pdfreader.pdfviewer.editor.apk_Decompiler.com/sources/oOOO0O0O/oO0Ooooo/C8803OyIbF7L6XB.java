package oOOO0O0O.oO0oooOO;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.dc;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oo000.C3244eyd3OXAZgV;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.oOo00oo0.C9909HISPj7KHQ7;
import oOOO0O0O.oOo00oo0.C9911Wja3o2vx62;
import okhttp3.internal.connection.RealConnection;
import okio.ByteString;
import okio.SegmentedByteString;

/* renamed from: oOOO0O0O.oO0oooOO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C8803OyIbF7L6XB implements C8770OooO0O0, C8769OooO00o, Cloneable, ByteChannel {
    public C8796OooOoo0 o0000OO0;
    private long size;

    public final long DxDJysLV5r() {
        long j = this.size;
        if (j == 0) {
            return 0;
        }
        C8796OooOoo0 oooOoo0 = this.o0000OO0;
        C8255OooO0o0.OooOO0(oooOoo0);
        C8796OooOoo0 oooOoo02 = oooOoo0.cWbN6pumKk;
        C8255OooO0o0.OooOO0(oooOoo02);
        int i = oooOoo02.eyd3OXAZgV;
        if (i < 8192 && oooOoo02.BsUTWEAMAI) {
            j -= (long) (i - oooOoo02.Wja3o2vx62);
        }
        return j;
    }

    public final C8803OyIbF7L6XB HISPj7KHQ7() {
        return this;
    }

    public final byte OooO0O0(long j) {
        C8806Wja3o2vx62.Wja3o2vx62(this.size, j, 1);
        C8796OooOoo0 oooOoo0 = this.o0000OO0;
        if (oooOoo0 != null) {
            long j2 = this.size;
            if (j2 - j < j) {
                while (j2 > j) {
                    oooOoo0 = oooOoo0.cWbN6pumKk;
                    C8255OooO0o0.OooOO0(oooOoo0);
                    j2 -= (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
                }
                return oooOoo0.HISPj7KHQ7[(int) ((((long) oooOoo0.Wja3o2vx62) + j) - j2)];
            }
            long j3 = 0;
            while (true) {
                int i = oooOoo0.eyd3OXAZgV;
                int i2 = oooOoo0.Wja3o2vx62;
                long j4 = ((long) (i - i2)) + j3;
                if (j4 <= j) {
                    oooOoo0 = oooOoo0.R7N8DF4OVS;
                    C8255OooO0o0.OooOO0(oooOoo0);
                    j3 = j4;
                } else {
                    return oooOoo0.HISPj7KHQ7[(int) ((((long) i2) + j) - j3)];
                }
            }
        } else {
            C8255OooO0o0.OooOO0((Object) null);
            throw null;
        }
    }

    public final long OooO0o(C8769OooO00o oooO00o) {
        long j = this.size;
        if (j > 0) {
            oooO00o.write(this, j);
        }
        return j;
    }

    public final C8769OooO00o OooO0o0() {
        return this;
    }

    public final long OooO0oo(byte b2, long j, long j2) {
        C8796OooOoo0 oooOoo0;
        long j3 = 0;
        if (0 > j || j > j2) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.size);
            OooOOO0.OooOOo(sb, " fromIndex=", j, " toIndex=");
            sb.append(j2);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j4 = this.size;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (oooOoo0 = this.o0000OO0) == null) {
            return -1;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                oooOoo0 = oooOoo0.cWbN6pumKk;
                C8255OooO0o0.OooOO0(oooOoo0);
                j4 -= (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
            }
            while (j4 < j2) {
                int min = (int) Math.min((long) oooOoo0.eyd3OXAZgV, (((long) oooOoo0.Wja3o2vx62) + j2) - j4);
                for (int i = (int) ((((long) oooOoo0.Wja3o2vx62) + j) - j4); i < min; i++) {
                    if (oooOoo0.HISPj7KHQ7[i] == b2) {
                        return ((long) (i - oooOoo0.Wja3o2vx62)) + j4;
                    }
                }
                j4 += (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
                oooOoo0 = oooOoo0.R7N8DF4OVS;
                C8255OooO0o0.OooOO0(oooOoo0);
                j = j4;
            }
            return -1;
        }
        while (true) {
            long j5 = ((long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62)) + j3;
            if (j5 > j) {
                break;
            }
            oooOoo0 = oooOoo0.R7N8DF4OVS;
            C8255OooO0o0.OooOO0(oooOoo0);
            j3 = j5;
        }
        while (j3 < j2) {
            int min2 = (int) Math.min((long) oooOoo0.eyd3OXAZgV, (((long) oooOoo0.Wja3o2vx62) + j2) - j3);
            for (int i2 = (int) ((((long) oooOoo0.Wja3o2vx62) + j) - j3); i2 < min2; i2++) {
                if (oooOoo0.HISPj7KHQ7[i2] == b2) {
                    return ((long) (i2 - oooOoo0.Wja3o2vx62)) + j3;
                }
            }
            j3 += (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
            oooOoo0 = oooOoo0.R7N8DF4OVS;
            C8255OooO0o0.OooOO0(oooOoo0);
            j = j3;
        }
        return -1;
    }

    public final int OooOO0o(C8790OooOo0O oooOo0O) {
        C8255OooO0o0.OooOOO0(oooOo0O, SDKConstants.PARAM_GAME_REQUESTS_OPTIONS);
        int DxDJysLV5r = C9909HISPj7KHQ7.DxDJysLV5r(this, oooOo0O, false);
        if (DxDJysLV5r == -1) {
            return -1;
        }
        skip((long) oooOo0O.HISPj7KHQ7()[DxDJysLV5r].size());
        return DxDJysLV5r;
    }

    public final long OooOOO(long j, ByteString byteString) {
        long j2 = j;
        C8255OooO0o0.OooOOO0(byteString, "bytes");
        if (byteString.size() > 0) {
            long j3 = 0;
            if (j2 >= 0) {
                C8796OooOoo0 oooOoo0 = this.o0000OO0;
                if (oooOoo0 != null) {
                    long j4 = this.size;
                    if (j4 - j2 < j2) {
                        while (j4 > j2) {
                            oooOoo0 = oooOoo0.cWbN6pumKk;
                            C8255OooO0o0.OooOO0(oooOoo0);
                            j4 -= (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
                        }
                        byte[] internalArray$okio = byteString.internalArray$okio();
                        byte b2 = internalArray$okio[0];
                        int size2 = byteString.size();
                        long j5 = (this.size - ((long) size2)) + 1;
                        while (j4 < j5) {
                            int min = (int) Math.min((long) oooOoo0.eyd3OXAZgV, (((long) oooOoo0.Wja3o2vx62) + j5) - j4);
                            for (int i = (int) ((((long) oooOoo0.Wja3o2vx62) + j2) - j4); i < min; i++) {
                                if (oooOoo0.HISPj7KHQ7[i] == b2 && C9909HISPj7KHQ7.Wja3o2vx62(oooOoo0, i + 1, internalArray$okio, size2)) {
                                    return ((long) (i - oooOoo0.Wja3o2vx62)) + j4;
                                }
                            }
                            j4 += (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
                            oooOoo0 = oooOoo0.R7N8DF4OVS;
                            C8255OooO0o0.OooOO0(oooOoo0);
                            j2 = j4;
                        }
                    } else {
                        while (true) {
                            long j6 = ((long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62)) + j3;
                            if (j6 > j2) {
                                break;
                            }
                            oooOoo0 = oooOoo0.R7N8DF4OVS;
                            C8255OooO0o0.OooOO0(oooOoo0);
                            j3 = j6;
                        }
                        byte[] internalArray$okio2 = byteString.internalArray$okio();
                        byte b3 = internalArray$okio2[0];
                        int size3 = byteString.size();
                        long j7 = (this.size - ((long) size3)) + 1;
                        while (j3 < j7) {
                            int min2 = (int) Math.min((long) oooOoo0.eyd3OXAZgV, (((long) oooOoo0.Wja3o2vx62) + j7) - j3);
                            for (int i2 = (int) ((((long) oooOoo0.Wja3o2vx62) + j2) - j3); i2 < min2; i2++) {
                                if (oooOoo0.HISPj7KHQ7[i2] == b3 && C9909HISPj7KHQ7.Wja3o2vx62(oooOoo0, i2 + 1, internalArray$okio2, size3)) {
                                    return ((long) (i2 - oooOoo0.Wja3o2vx62)) + j3;
                                }
                            }
                            j3 += (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
                            oooOoo0 = oooOoo0.R7N8DF4OVS;
                            C8255OooO0o0.OooOO0(oooOoo0);
                            j2 = j3;
                        }
                    }
                }
                return -1;
            }
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j2, "fromIndex < 0: ").toString());
        }
        throw new IllegalArgumentException("bytes is empty".toString());
    }

    public final long OooOOOo(long j, ByteString byteString) {
        int i;
        int i2;
        int i3;
        int i4;
        C8255OooO0o0.OooOOO0(byteString, "targetBytes");
        long j2 = 0;
        if (j >= 0) {
            C8796OooOoo0 oooOoo0 = this.o0000OO0;
            if (oooOoo0 == null) {
                return -1;
            }
            long j3 = this.size;
            if (j3 - j < j) {
                while (j3 > j) {
                    oooOoo0 = oooOoo0.cWbN6pumKk;
                    C8255OooO0o0.OooOO0(oooOoo0);
                    j3 -= (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
                }
                if (byteString.size() == 2) {
                    byte b2 = byteString.getByte(0);
                    byte b3 = byteString.getByte(1);
                    while (j3 < this.size) {
                        i3 = (int) ((((long) oooOoo0.Wja3o2vx62) + j) - j3);
                        int i5 = oooOoo0.eyd3OXAZgV;
                        while (i3 < i5) {
                            byte b4 = oooOoo0.HISPj7KHQ7[i3];
                            if (b4 == b2 || b4 == b3) {
                                i4 = oooOoo0.Wja3o2vx62;
                            } else {
                                i3++;
                            }
                        }
                        j3 += (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
                        oooOoo0 = oooOoo0.R7N8DF4OVS;
                        C8255OooO0o0.OooOO0(oooOoo0);
                        j = j3;
                    }
                    return -1;
                }
                byte[] internalArray$okio = byteString.internalArray$okio();
                while (j3 < this.size) {
                    int i6 = (int) ((((long) oooOoo0.Wja3o2vx62) + j) - j3);
                    int i7 = oooOoo0.eyd3OXAZgV;
                    while (i3 < i7) {
                        byte b5 = oooOoo0.HISPj7KHQ7[i3];
                        int length = internalArray$okio.length;
                        int i8 = 0;
                        while (i8 < length) {
                            if (b5 == internalArray$okio[i8]) {
                                i4 = oooOoo0.Wja3o2vx62;
                            } else {
                                i8++;
                            }
                        }
                        i6 = i3 + 1;
                    }
                    j3 += (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
                    oooOoo0 = oooOoo0.R7N8DF4OVS;
                    C8255OooO0o0.OooOO0(oooOoo0);
                    j = j3;
                }
                return -1;
                return ((long) (i3 - i4)) + j3;
            }
            while (true) {
                long j4 = ((long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62)) + j2;
                if (j4 > j) {
                    break;
                }
                oooOoo0 = oooOoo0.R7N8DF4OVS;
                C8255OooO0o0.OooOO0(oooOoo0);
                j2 = j4;
            }
            if (byteString.size() == 2) {
                byte b6 = byteString.getByte(0);
                byte b7 = byteString.getByte(1);
                while (j2 < this.size) {
                    i = (int) ((((long) oooOoo0.Wja3o2vx62) + j) - j2);
                    int i9 = oooOoo0.eyd3OXAZgV;
                    while (i < i9) {
                        byte b8 = oooOoo0.HISPj7KHQ7[i];
                        if (b8 == b6 || b8 == b7) {
                            i2 = oooOoo0.Wja3o2vx62;
                        } else {
                            i++;
                        }
                    }
                    j2 += (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
                    oooOoo0 = oooOoo0.R7N8DF4OVS;
                    C8255OooO0o0.OooOO0(oooOoo0);
                    j = j2;
                }
                return -1;
            }
            byte[] internalArray$okio2 = byteString.internalArray$okio();
            while (j2 < this.size) {
                int i10 = (int) ((((long) oooOoo0.Wja3o2vx62) + j) - j2);
                int i11 = oooOoo0.eyd3OXAZgV;
                while (i < i11) {
                    byte b9 = oooOoo0.HISPj7KHQ7[i];
                    int length2 = internalArray$okio2.length;
                    int i12 = 0;
                    while (i12 < length2) {
                        if (b9 == internalArray$okio2[i12]) {
                            i2 = oooOoo0.Wja3o2vx62;
                        } else {
                            i12++;
                        }
                    }
                    i10 = i + 1;
                }
                j2 += (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
                oooOoo0 = oooOoo0.R7N8DF4OVS;
                C8255OooO0o0.OooOO0(oooOoo0);
                j = j2;
            }
            return -1;
            return ((long) (i - i2)) + j2;
        }
        throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "fromIndex < 0: ").toString());
    }

    public final C8769OooO00o OooOOo() {
        return this;
    }

    public final long OooOOo0(ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "targetBytes");
        return OooOOOo(0, byteString);
    }

    public final C8805SJowARcXwM OooOOoo(C8805SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "unsafeCursor");
        int i = C9909HISPj7KHQ7.HISPj7KHQ7;
        C8805SJowARcXwM cWbN6pumKk = C8806Wja3o2vx62.cWbN6pumKk(sJowARcXwM);
        if (cWbN6pumKk.o0000OO0 == null) {
            cWbN6pumKk.o0000OO0 = this;
            cWbN6pumKk.o0000OO = true;
            return cWbN6pumKk;
        }
        throw new IllegalStateException("already attached to a buffer".toString());
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public final String OooOo0(long j) {
        if (j >= 0) {
            long j2 = Long.MAX_VALUE;
            if (j != Long.MAX_VALUE) {
                j2 = j + 1;
            }
            long OooO0oo = OooO0oo((byte) 10, 0, j2);
            if (OooO0oo != -1) {
                return C9909HISPj7KHQ7.eyd3OXAZgV(this, OooO0oo);
            }
            if (j2 < this.size && OooO0O0(j2 - 1) == 13 && OooO0O0(j2) == 10) {
                return C9909HISPj7KHQ7.eyd3OXAZgV(this, j2);
            }
            ? obj = new Object();
            OyIbF7L6XB(0, obj, Math.min((long) 32, this.size));
            throw new EOFException("\\n not found: limit=" + Math.min(this.size, j) + " content=" + obj.OoooOOO(obj.size).hex() + 8230);
        }
        throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "limit < 0: ").toString());
    }

    public final short OooOo0o() {
        short readShort = readShort();
        return (short) (((readShort & 255) << 8) | ((65280 & readShort) >>> 8));
    }

    public final /* bridge */ /* synthetic */ C8769OooO00o OooOoO(String str) {
        o0000OOo(str);
        return this;
    }

    public final String OooOoOO(long j, Charset charset) {
        C8255OooO0o0.OooOOO0(charset, dc.M);
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount: ").toString());
        } else if (this.size < j) {
            throw new EOFException();
        } else if (i == 0) {
            return "";
        } else {
            C8796OooOoo0 oooOoo0 = this.o0000OO0;
            C8255OooO0o0.OooOO0(oooOoo0);
            int i2 = oooOoo0.Wja3o2vx62;
            if (((long) i2) + j > ((long) oooOoo0.eyd3OXAZgV)) {
                return new String(Oooo0(j), charset);
            }
            int i3 = (int) j;
            String str = new String(oooOoo0.HISPj7KHQ7, i2, i3, charset);
            int i4 = oooOoo0.Wja3o2vx62 + i3;
            oooOoo0.Wja3o2vx62 = i4;
            this.size -= j;
            if (i4 == oooOoo0.eyd3OXAZgV) {
                this.o0000OO0 = oooOoo0.HISPj7KHQ7();
                C8795OooOoo.HISPj7KHQ7(oooOoo0);
            }
            return str;
        }
    }

    public final boolean OooOoo0(long j, ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "bytes");
        int size2 = byteString.size();
        if (j < 0 || size2 < 0 || this.size - j < ((long) size2) || byteString.size() < size2) {
            return false;
        }
        for (int i = 0; i < size2; i++) {
            if (OooO0O0(((long) i) + j) != byteString.getByte(i)) {
                return false;
            }
        }
        return true;
    }

    public final byte[] Oooo0(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount: ").toString());
        } else if (this.size >= j) {
            byte[] bArr = new byte[((int) j)];
            readFully(bArr);
            return bArr;
        } else {
            throw new EOFException();
        }
    }

    public final String Oooo00o() {
        return OooOo0(Long.MAX_VALUE);
    }

    public final void Oooo0OO(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
        long j2 = this.size;
        if (j2 >= j) {
            oyIbF7L6XB.write(this, j);
        } else {
            oyIbF7L6XB.write(this, j2);
            throw new EOFException();
        }
    }

    public final int Oooo0o() {
        byte b2;
        int i;
        byte b3;
        if (this.size != 0) {
            byte OooO0O0 = OooO0O0(0);
            int i2 = 1;
            if ((OooO0O0 & 128) == 0) {
                b3 = OooO0O0 & Byte.MAX_VALUE;
                b2 = 0;
                i = 1;
            } else if ((OooO0O0 & 224) == 192) {
                b3 = OooO0O0 & 31;
                i = 2;
                b2 = 128;
            } else if ((OooO0O0 & 240) == 224) {
                b3 = OooO0O0 & 15;
                i = 3;
                b2 = PublisherCallbacks.NORMAL_FLOW;
            } else if ((OooO0O0 & 248) == 240) {
                b3 = OooO0O0 & 7;
                i = 4;
                b2 = PublisherCallbacks.NORMAL_FLOW;
            } else {
                skip(1);
                return 65533;
            }
            long j = (long) i;
            if (this.size >= j) {
                while (i2 < i) {
                    long j2 = (long) i2;
                    byte OooO0O02 = OooO0O0(j2);
                    if ((OooO0O02 & 192) == 128) {
                        b3 = (b3 << 6) | (OooO0O02 & 63);
                        i2++;
                    } else {
                        skip(j2);
                        return 65533;
                    }
                }
                skip(j);
                if (b3 > 1114111) {
                    return 65533;
                }
                if ((55296 > b3 || b3 >= 57344) && b3 >= b2) {
                    return b3;
                }
                return 65533;
            }
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "size < ", ": ");
            OooOO0.append(this.size);
            OooOO0.append(" (to read code point prefixed 0x");
            OooOO0.append(C8806Wja3o2vx62.OyIbF7L6XB(OooO0O0));
            OooOO0.append(')');
            throw new EOFException(OooOO0.toString());
        }
        throw new EOFException();
    }

    public final String Oooo0o0() {
        return OooOoOO(this.size, eyd3OXAZgV.HISPj7KHQ7);
    }

    public final long Oooo0oO() {
        long readLong = readLong();
        return ((readLong & 255) << 56) | ((-72057594037927936L & readLong) >>> 56) | ((71776119061217280L & readLong) >>> 40) | ((280375465082880L & readLong) >>> 24) | ((1095216660480L & readLong) >>> 8) | ((4278190080L & readLong) << 8) | ((16711680 & readLong) << 24) | ((65280 & readLong) << 40);
    }

    public final /* bridge */ /* synthetic */ C8769OooO00o OoooO(long j) {
        o0000oO(j);
        return this;
    }

    public final void OoooO0(long j) {
        if (this.size < j) {
            throw new EOFException();
        }
    }

    public final void OoooO00(long j) {
        this.size = j;
    }

    public final ByteString OoooOOO(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount: ").toString());
        } else if (this.size < j) {
            throw new EOFException();
        } else if (j < 4096) {
            return new ByteString(Oooo0(j));
        } else {
            ByteString o00ooo = o00ooo((int) j);
            skip(j);
            return o00ooo;
        }
    }

    public final ByteString OoooOoO() {
        long j = this.size;
        if (j <= 2147483647L) {
            return o00ooo((int) j);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.size).toString());
    }

    public final long Ooooo0o(Oooo000 oooo000) {
        C8255OooO0o0.OooOOO0(oooo000, "source");
        long j = 0;
        while (true) {
            long read = oooo000.read(this, 8192);
            if (read == -1) {
                return j;
            }
            j += read;
        }
    }

    public final byte[] OooooOO() {
        return Oooo0(this.size);
    }

    public final boolean Oooooo0() {
        return this.size == 0;
    }

    public final void OyIbF7L6XB(long j, C8803OyIbF7L6XB oyIbF7L6XB, long j2) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "out");
        C8806Wja3o2vx62.Wja3o2vx62(this.size, j, j2);
        if (j2 != 0) {
            oyIbF7L6XB.size += j2;
            C8796OooOoo0 oooOoo0 = this.o0000OO0;
            while (true) {
                C8255OooO0o0.OooOO0(oooOoo0);
                long j3 = (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
                if (j < j3) {
                    break;
                }
                j -= j3;
                oooOoo0 = oooOoo0.R7N8DF4OVS;
            }
            while (j2 > 0) {
                C8255OooO0o0.OooOO0(oooOoo0);
                C8796OooOoo0 eyd3OXAZgV = oooOoo0.eyd3OXAZgV();
                int i = eyd3OXAZgV.Wja3o2vx62 + ((int) j);
                eyd3OXAZgV.Wja3o2vx62 = i;
                eyd3OXAZgV.eyd3OXAZgV = Math.min(i + ((int) j2), eyd3OXAZgV.eyd3OXAZgV);
                C8796OooOoo0 oooOoo02 = oyIbF7L6XB.o0000OO0;
                if (oooOoo02 == null) {
                    eyd3OXAZgV.cWbN6pumKk = eyd3OXAZgV;
                    eyd3OXAZgV.R7N8DF4OVS = eyd3OXAZgV;
                    oyIbF7L6XB.o0000OO0 = eyd3OXAZgV;
                } else {
                    C8796OooOoo0 oooOoo03 = oooOoo02.cWbN6pumKk;
                    C8255OooO0o0.OooOO0(oooOoo03);
                    oooOoo03.Wja3o2vx62(eyd3OXAZgV);
                }
                j2 -= (long) (eyd3OXAZgV.eyd3OXAZgV - eyd3OXAZgV.Wja3o2vx62);
                oooOoo0 = oooOoo0.R7N8DF4OVS;
                j = 0;
            }
        }
    }

    public final void Wja3o2vx62() {
        skip(this.size);
    }

    public final void close() {
    }

    /* JADX WARNING: type inference failed for: r19v0, types: [java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            if (r0 != r1) goto L_0x0009
        L_0x0006:
            r2 = 1
            goto L_0x0078
        L_0x0009:
            boolean r3 = r1 instanceof oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB
            if (r3 != 0) goto L_0x0010
        L_0x000d:
            r2 = 0
            goto L_0x0078
        L_0x0010:
            long r5 = r0.size
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r1 = (oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB) r1
            long r7 = r1.size
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 == 0) goto L_0x001b
            goto L_0x000d
        L_0x001b:
            r7 = 0
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 != 0) goto L_0x0022
            goto L_0x0006
        L_0x0022:
            oOOO0O0O.oO0oooOO.OooOoo0 r3 = r0.o0000OO0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)
            oOOO0O0O.oO0oooOO.OooOoo0 r1 = r1.o0000OO0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            int r5 = r3.Wja3o2vx62
            int r6 = r1.Wja3o2vx62
            r9 = r7
        L_0x0031:
            long r11 = r0.size
            int r11 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r11 >= 0) goto L_0x0006
            int r11 = r3.eyd3OXAZgV
            int r11 = r11 - r5
            int r12 = r1.eyd3OXAZgV
            int r12 = r12 - r6
            int r11 = java.lang.Math.min(r11, r12)
            long r11 = (long) r11
            r13 = r7
        L_0x0043:
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r15 >= 0) goto L_0x005d
            int r15 = r5 + 1
            byte[] r2 = r3.HISPj7KHQ7
            byte r2 = r2[r5]
            int r5 = r6 + 1
            byte[] r4 = r1.HISPj7KHQ7
            byte r4 = r4[r6]
            if (r2 == r4) goto L_0x0056
            goto L_0x000d
        L_0x0056:
            r16 = 1
            long r13 = r13 + r16
            r6 = r5
            r5 = r15
            goto L_0x0043
        L_0x005d:
            int r2 = r3.eyd3OXAZgV
            if (r5 != r2) goto L_0x006a
            oOOO0O0O.oO0oooOO.OooOoo0 r2 = r3.R7N8DF4OVS
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
            int r3 = r2.Wja3o2vx62
            r5 = r3
            r3 = r2
        L_0x006a:
            int r2 = r1.eyd3OXAZgV
            if (r6 != r2) goto L_0x0076
            oOOO0O0O.oO0oooOO.OooOoo0 r1 = r1.R7N8DF4OVS
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            int r2 = r1.Wja3o2vx62
            r6 = r2
        L_0x0076:
            long r9 = r9 + r11
            goto L_0x0031
        L_0x0078:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB.equals(java.lang.Object):boolean");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* renamed from: eyd3OXAZgV */
    public final C8803OyIbF7L6XB clone() {
        ? obj = new Object();
        if (this.size != 0) {
            C8796OooOoo0 oooOoo0 = this.o0000OO0;
            C8255OooO0o0.OooOO0(oooOoo0);
            C8796OooOoo0 eyd3OXAZgV = oooOoo0.eyd3OXAZgV();
            obj.o0000OO0 = eyd3OXAZgV;
            eyd3OXAZgV.cWbN6pumKk = eyd3OXAZgV;
            eyd3OXAZgV.R7N8DF4OVS = eyd3OXAZgV;
            for (C8796OooOoo0 oooOoo02 = oooOoo0.R7N8DF4OVS; oooOoo02 != oooOoo0; oooOoo02 = oooOoo02.R7N8DF4OVS) {
                C8796OooOoo0 oooOoo03 = eyd3OXAZgV.cWbN6pumKk;
                C8255OooO0o0.OooOO0(oooOoo03);
                C8255OooO0o0.OooOO0(oooOoo02);
                oooOoo03.Wja3o2vx62(oooOoo02.eyd3OXAZgV());
            }
            obj.size = this.size;
        }
        return obj;
    }

    public final void flush() {
    }

    public final int hashCode() {
        C8796OooOoo0 oooOoo0 = this.o0000OO0;
        if (oooOoo0 == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = oooOoo0.eyd3OXAZgV;
            for (int i3 = oooOoo0.Wja3o2vx62; i3 < i2; i3++) {
                i = (i * 31) + oooOoo0.HISPj7KHQ7[i3];
            }
            oooOoo0 = oooOoo0.R7N8DF4OVS;
            C8255OooO0o0.OooOO0(oooOoo0);
        } while (oooOoo0 != this.o0000OO0);
        return i;
    }

    public final boolean isOpen() {
        return true;
    }

    public final void o000000(byte[] bArr, int i, int i2) {
        C8255OooO0o0.OooOOO0(bArr, "source");
        long j = (long) i2;
        C8806Wja3o2vx62.Wja3o2vx62((long) bArr.length, (long) i, j);
        int i3 = i2 + i;
        while (i < i3) {
            C8796OooOoo0 o0OOO0o = o0OOO0o(1);
            int min = Math.min(i3 - i, 8192 - o0OOO0o.eyd3OXAZgV);
            int i4 = i + min;
            C8179OooO0oO.OooooOO(bArr, o0OOO0o.eyd3OXAZgV, i, o0OOO0o.HISPj7KHQ7, i4);
            o0OOO0o.eyd3OXAZgV += min;
            i = i4;
        }
        this.size += j;
    }

    public final /* bridge */ /* synthetic */ C8769OooO00o o000000O(ByteString byteString) {
        o0Oo0oo(byteString);
        return this;
    }

    public final /* bridge */ /* synthetic */ C8769OooO00o o00000Oo(int i, int i2, byte[] bArr) {
        o000000(bArr, i, i2);
        return this;
    }

    public final void o00000o0(int i) {
        C8796OooOoo0 o0OOO0o = o0OOO0o(1);
        int i2 = o0OOO0o.eyd3OXAZgV;
        o0OOO0o.eyd3OXAZgV = i2 + 1;
        o0OOO0o.HISPj7KHQ7[i2] = (byte) i;
        this.size++;
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0079, code lost:
        if (r7 != r8) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007b, code lost:
        r13.o0000OO0 = r6.HISPj7KHQ7();
        oOOO0O0O.oO0oooOO.C8795OooOoo.HISPj7KHQ7(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0085, code lost:
        r6.Wja3o2vx62 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0087, code lost:
        if (r1 != false) goto L_0x008d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0069 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long o00000oO() {
        /*
            r13 = this;
            long r0 = r13.size
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x0094
            r0 = 0
            r1 = r0
            r4 = r2
        L_0x000b:
            oOOO0O0O.oO0oooOO.OooOoo0 r6 = r13.o0000OO0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)
            int r7 = r6.Wja3o2vx62
            int r8 = r6.eyd3OXAZgV
        L_0x0014:
            if (r7 >= r8) goto L_0x0079
            byte[] r9 = r6.HISPj7KHQ7
            byte r9 = r9[r7]
            r10 = 48
            if (r9 < r10) goto L_0x0025
            r10 = 57
            if (r9 > r10) goto L_0x0025
            int r10 = r9 + -48
            goto L_0x003a
        L_0x0025:
            r10 = 97
            if (r9 < r10) goto L_0x0030
            r10 = 102(0x66, float:1.43E-43)
            if (r9 > r10) goto L_0x0030
            int r10 = r9 + -87
            goto L_0x003a
        L_0x0030:
            r10 = 65
            if (r9 < r10) goto L_0x0065
            r10 = 70
            if (r9 > r10) goto L_0x0065
            int r10 = r9 + -55
        L_0x003a:
            r11 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r11 = r11 & r4
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 != 0) goto L_0x004a
            r9 = 4
            long r4 = r4 << r9
            long r9 = (long) r10
            long r4 = r4 | r9
            int r7 = r7 + 1
            int r0 = r0 + 1
            goto L_0x0014
        L_0x004a:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = new oOOO0O0O.oO0oooOO.OyIbF7L6XB
            r0.<init>()
            r0.o0000O0(r4)
            r0.o00000o0(r9)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r0.Oooo0o0()
            java.lang.String r2 = "Number too large: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L_0x0065:
            if (r0 == 0) goto L_0x0069
            r1 = 1
            goto L_0x0079
        L_0x0069:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = oOOO0O0O.oO0oooOO.C8806Wja3o2vx62.OyIbF7L6XB(r9)
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L_0x0079:
            if (r7 != r8) goto L_0x0085
            oOOO0O0O.oO0oooOO.OooOoo0 r7 = r6.HISPj7KHQ7()
            r13.o0000OO0 = r7
            oOOO0O0O.oO0oooOO.C8795OooOoo.HISPj7KHQ7(r6)
            goto L_0x0087
        L_0x0085:
            r6.Wja3o2vx62 = r7
        L_0x0087:
            if (r1 != 0) goto L_0x008d
            oOOO0O0O.oO0oooOO.OooOoo0 r6 = r13.o0000OO0
            if (r6 != 0) goto L_0x000b
        L_0x008d:
            long r1 = r13.size
            long r6 = (long) r0
            long r1 = r1 - r6
            r13.size = r1
            return r4
        L_0x0094:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB.o00000oO():long");
    }

    public final void o0000O(int i) {
        C8796OooOoo0 o0OOO0o = o0OOO0o(2);
        int i2 = o0OOO0o.eyd3OXAZgV;
        byte[] bArr = o0OOO0o.HISPj7KHQ7;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        o0OOO0o.eyd3OXAZgV = i2 + 2;
        this.size += 2;
    }

    public final void o0000O0(long j) {
        if (j == 0) {
            o00000o0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        C8796OooOoo0 o0OOO0o = o0OOO0o(i);
        int i2 = o0OOO0o.eyd3OXAZgV;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            o0OOO0o.HISPj7KHQ7[i3] = C9909HISPj7KHQ7.HISPj7KHQ7()[(int) (15 & j)];
            j >>>= 4;
        }
        o0OOO0o.eyd3OXAZgV += i;
        this.size += (long) i;
    }

    public final InputStream o0000O00() {
        return new C3244eyd3OXAZgV(this, 2);
    }

    public final void o0000O0O(int i) {
        C8796OooOoo0 o0OOO0o = o0OOO0o(4);
        int i2 = o0OOO0o.eyd3OXAZgV;
        byte[] bArr = o0OOO0o.HISPj7KHQ7;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        o0OOO0o.eyd3OXAZgV = i2 + 4;
        this.size += 4;
    }

    public final void o0000OO(OutputStream outputStream, long j) {
        C8255OooO0o0.OooOOO0(outputStream, "out");
        C8806Wja3o2vx62.Wja3o2vx62(this.size, 0, j);
        C8796OooOoo0 oooOoo0 = this.o0000OO0;
        while (j > 0) {
            C8255OooO0o0.OooOO0(oooOoo0);
            int min = (int) Math.min(j, (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62));
            outputStream.write(oooOoo0.HISPj7KHQ7, oooOoo0.Wja3o2vx62, min);
            int i = oooOoo0.Wja3o2vx62 + min;
            oooOoo0.Wja3o2vx62 = i;
            long j2 = (long) min;
            this.size -= j2;
            j -= j2;
            if (i == oooOoo0.eyd3OXAZgV) {
                C8796OooOoo0 HISPj7KHQ7 = oooOoo0.HISPj7KHQ7();
                this.o0000OO0 = HISPj7KHQ7;
                C8795OooOoo.HISPj7KHQ7(oooOoo0);
                oooOoo0 = HISPj7KHQ7;
            }
        }
    }

    public final void o0000OO0(String str, int i, int i2, Charset charset) {
        C8255OooO0o0.OooOOO0(str, "string");
        C8255OooO0o0.OooOOO0(charset, dc.M);
        if (i < 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "beginIndex < 0: ").toString());
        } else if (i2 < i) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i2, i, "endIndex < beginIndex: ", " < ").toString());
        } else if (i2 > str.length()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i2, "endIndex > string.length: ", " > ");
            OooOO0.append(str.length());
            throw new IllegalArgumentException(OooOO0.toString().toString());
        } else if (charset.equals(eyd3OXAZgV.HISPj7KHQ7)) {
            o0000OOO(i, i2, str);
        } else {
            String substring = str.substring(i, i2);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            byte[] bytes = substring.getBytes(charset);
            C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
            o000000(bytes, 0, bytes.length);
        }
    }

    public final void o0000OOO(int i, int i2, String str) {
        char charAt;
        C8255OooO0o0.OooOOO0(str, "string");
        if (i < 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "beginIndex < 0: ").toString());
        } else if (i2 < i) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i2, i, "endIndex < beginIndex: ", " < ").toString());
        } else if (i2 <= str.length()) {
            while (i < i2) {
                char charAt2 = str.charAt(i);
                if (charAt2 < 128) {
                    C8796OooOoo0 o0OOO0o = o0OOO0o(1);
                    int i3 = o0OOO0o.eyd3OXAZgV - i;
                    int min = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    byte[] bArr = o0OOO0o.HISPj7KHQ7;
                    bArr[i + i3] = (byte) charAt2;
                    while (true) {
                        i = i4;
                        if (i >= min || (charAt = str.charAt(i)) >= 128) {
                            int i5 = o0OOO0o.eyd3OXAZgV;
                            int i6 = (i3 + i) - i5;
                            o0OOO0o.eyd3OXAZgV = i5 + i6;
                            this.size += (long) i6;
                        } else {
                            i4 = i + 1;
                            bArr[i + i3] = (byte) charAt;
                        }
                    }
                    int i52 = o0OOO0o.eyd3OXAZgV;
                    int i62 = (i3 + i) - i52;
                    o0OOO0o.eyd3OXAZgV = i52 + i62;
                    this.size += (long) i62;
                } else {
                    if (charAt2 < 2048) {
                        C8796OooOoo0 o0OOO0o2 = o0OOO0o(2);
                        int i7 = o0OOO0o2.eyd3OXAZgV;
                        byte[] bArr2 = o0OOO0o2.HISPj7KHQ7;
                        bArr2[i7] = (byte) ((charAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                        bArr2[i7 + 1] = (byte) ((charAt2 & '?') | 128);
                        o0OOO0o2.eyd3OXAZgV = i7 + 2;
                        this.size += 2;
                    } else if (charAt2 < 55296 || charAt2 > 57343) {
                        C8796OooOoo0 o0OOO0o3 = o0OOO0o(3);
                        int i8 = o0OOO0o3.eyd3OXAZgV;
                        byte[] bArr3 = o0OOO0o3.HISPj7KHQ7;
                        bArr3[i8] = (byte) ((charAt2 >> 12) | 224);
                        bArr3[i8 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                        bArr3[i8 + 2] = (byte) ((charAt2 & '?') | 128);
                        o0OOO0o3.eyd3OXAZgV = i8 + 3;
                        this.size += 3;
                    } else {
                        int i9 = i + 1;
                        char charAt3 = i9 < i2 ? str.charAt(i9) : 0;
                        if (charAt2 > 56319 || 56320 > charAt3 || charAt3 >= 57344) {
                            o00000o0(63);
                            i = i9;
                        } else {
                            int i10 = (((charAt2 & 1023) << 10) | (charAt3 & 1023)) + 0;
                            C8796OooOoo0 o0OOO0o4 = o0OOO0o(4);
                            int i11 = o0OOO0o4.eyd3OXAZgV;
                            byte[] bArr4 = o0OOO0o4.HISPj7KHQ7;
                            bArr4[i11] = (byte) ((i10 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                            bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                            bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                            bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                            o0OOO0o4.eyd3OXAZgV = i11 + 4;
                            this.size += 4;
                            i += 2;
                        }
                    }
                    i++;
                }
            }
        } else {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i2, "endIndex > string.length: ", " > ");
            OooOO0.append(str.length());
            throw new IllegalArgumentException(OooOO0.toString().toString());
        }
    }

    public final void o0000OOo(String str) {
        C8255OooO0o0.OooOOO0(str, "string");
        o0000OOO(0, str.length(), str);
    }

    public final void o0000Oo0(int i) {
        String str;
        int i2 = i;
        int i3 = 0;
        if (i2 < 128) {
            o00000o0(i);
        } else if (i2 < 2048) {
            C8796OooOoo0 o0OOO0o = o0OOO0o(2);
            int i4 = o0OOO0o.eyd3OXAZgV;
            byte[] bArr = o0OOO0o.HISPj7KHQ7;
            bArr[i4] = (byte) ((i2 >> 6) | PsExtractor.AUDIO_STREAM);
            bArr[1 + i4] = (byte) ((i2 & 63) | 128);
            o0OOO0o.eyd3OXAZgV = i4 + 2;
            this.size += 2;
        } else if (55296 <= i2 && i2 < 57344) {
            o00000o0(63);
        } else if (i2 < 65536) {
            C8796OooOoo0 o0OOO0o2 = o0OOO0o(3);
            int i5 = o0OOO0o2.eyd3OXAZgV;
            byte[] bArr2 = o0OOO0o2.HISPj7KHQ7;
            bArr2[i5] = (byte) ((i2 >> 12) | 224);
            bArr2[1 + i5] = (byte) (((i2 >> 6) & 63) | 128);
            bArr2[2 + i5] = (byte) ((i2 & 63) | 128);
            o0OOO0o2.eyd3OXAZgV = i5 + 3;
            this.size += 3;
        } else if (i2 <= 1114111) {
            C8796OooOoo0 o0OOO0o3 = o0OOO0o(4);
            int i6 = o0OOO0o3.eyd3OXAZgV;
            byte[] bArr3 = o0OOO0o3.HISPj7KHQ7;
            bArr3[i6] = (byte) ((i2 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            bArr3[1 + i6] = (byte) (((i2 >> 12) & 63) | 128);
            bArr3[2 + i6] = (byte) (((i2 >> 6) & 63) | 128);
            bArr3[3 + i6] = (byte) ((i2 & 63) | 128);
            o0OOO0o3.eyd3OXAZgV = i6 + 4;
            this.size += 4;
        } else {
            StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
            if (i2 != 0) {
                char[] cArr = {C9911Wja3o2vx62.Wja3o2vx62()[(i2 >> 28) & 15], C9911Wja3o2vx62.Wja3o2vx62()[(i2 >> 24) & 15], C9911Wja3o2vx62.Wja3o2vx62()[(i2 >> 20) & 15], C9911Wja3o2vx62.Wja3o2vx62()[(i2 >> 16) & 15], C9911Wja3o2vx62.Wja3o2vx62()[(i2 >> 12) & 15], C9911Wja3o2vx62.Wja3o2vx62()[(i2 >> 8) & 15], C9911Wja3o2vx62.Wja3o2vx62()[(i2 >> 4) & 15], C9911Wja3o2vx62.Wja3o2vx62()[i2 & 15]};
                while (i3 < 8 && cArr[i3] == '0') {
                    i3++;
                }
                str = C8337OooOOo0.Ooooooo(i3, cArr, 8);
            } else {
                str = "0";
            }
            sb.append(str);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public final void o0000oO(long j) {
        boolean z;
        byte[] bArr;
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i == 0) {
            o00000o0(48);
            return;
        }
        int i2 = 1;
        if (i < 0) {
            j = -j;
            if (j < 0) {
                o0000OOo("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        if (j >= 100000000) {
            i2 = j < 1000000000000L ? j < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? j < C.NANOS_PER_SECOND ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i2 = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i2 = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i2 = 2;
        }
        if (z) {
            i2++;
        }
        C8796OooOoo0 o0OOO0o = o0OOO0o(i2);
        int i3 = o0OOO0o.eyd3OXAZgV + i2;
        while (true) {
            int i4 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
            bArr = o0OOO0o.HISPj7KHQ7;
            if (i4 == 0) {
                break;
            }
            long j2 = (long) 10;
            i3--;
            bArr[i3] = C9909HISPj7KHQ7.HISPj7KHQ7()[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i3 - 1] = 45;
        }
        o0OOO0o.eyd3OXAZgV += i2;
        this.size += (long) i2;
    }

    public final void o000OO(long j) {
        C8796OooOoo0 o0OOO0o = o0OOO0o(8);
        int i = o0OOO0o.eyd3OXAZgV;
        byte[] bArr = o0OOO0o.HISPj7KHQ7;
        bArr[i] = (byte) ((int) ((j >>> 56) & 255));
        bArr[i + 1] = (byte) ((int) ((j >>> 48) & 255));
        bArr[i + 2] = (byte) ((int) ((j >>> 40) & 255));
        bArr[i + 3] = (byte) ((int) ((j >>> 32) & 255));
        bArr[i + 4] = (byte) ((int) ((j >>> 24) & 255));
        bArr[i + 5] = (byte) ((int) ((j >>> 16) & 255));
        bArr[i + 6] = (byte) ((int) ((j >>> 8) & 255));
        bArr[i + 7] = (byte) ((int) (j & 255));
        o0OOO0o.eyd3OXAZgV = i + 8;
        this.size += 8;
    }

    public final long o000oOoO() {
        return this.size;
    }

    public final String o00oO0o(Charset charset) {
        C8255OooO0o0.OooOOO0(charset, dc.M);
        return OooOoOO(this.size, charset);
    }

    public final ByteString o00ooo(int i) {
        if (i == 0) {
            return ByteString.EMPTY;
        }
        C8806Wja3o2vx62.Wja3o2vx62(this.size, 0, (long) i);
        C8796OooOoo0 oooOoo0 = this.o0000OO0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            C8255OooO0o0.OooOO0(oooOoo0);
            int i5 = oooOoo0.eyd3OXAZgV;
            int i6 = oooOoo0.Wja3o2vx62;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                oooOoo0 = oooOoo0.R7N8DF4OVS;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[(i4 * 2)];
        C8796OooOoo0 oooOoo02 = this.o0000OO0;
        int i7 = 0;
        while (i2 < i) {
            C8255OooO0o0.OooOO0(oooOoo02);
            bArr[i7] = oooOoo02.HISPj7KHQ7;
            i2 += oooOoo02.eyd3OXAZgV - oooOoo02.Wja3o2vx62;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = oooOoo02.Wja3o2vx62;
            oooOoo02.DxDJysLV5r = true;
            i7++;
            oooOoo02 = oooOoo02.R7N8DF4OVS;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    public final void o0O0O00(byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "source");
        o000000(bArr, 0, bArr.length);
    }

    public final C8796OooOoo0 o0OOO0o(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        C8796OooOoo0 oooOoo0 = this.o0000OO0;
        if (oooOoo0 == null) {
            C8796OooOoo0 Wja3o2vx62 = C8795OooOoo.Wja3o2vx62();
            this.o0000OO0 = Wja3o2vx62;
            Wja3o2vx62.cWbN6pumKk = Wja3o2vx62;
            Wja3o2vx62.R7N8DF4OVS = Wja3o2vx62;
            return Wja3o2vx62;
        }
        C8796OooOoo0 oooOoo02 = oooOoo0.cWbN6pumKk;
        C8255OooO0o0.OooOO0(oooOoo02);
        if (oooOoo02.eyd3OXAZgV + i <= 8192 && oooOoo02.BsUTWEAMAI) {
            return oooOoo02;
        }
        C8796OooOoo0 Wja3o2vx622 = C8795OooOoo.Wja3o2vx62();
        oooOoo02.Wja3o2vx62(Wja3o2vx622);
        return Wja3o2vx622;
    }

    public final void o0Oo0oo(ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
    }

    /* JADX WARNING: type inference failed for: r1v14, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0092, code lost:
        if (r2 == false) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0094, code lost:
        r13 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0095, code lost:
        if (r1 >= r13) goto L_0x00c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x009b, code lost:
        if (r3 == 0) goto L_0x00bf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x009d, code lost:
        if (r2 == false) goto L_0x00a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x009f, code lost:
        r1 = "Expected a digit";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a2, code lost:
        r1 = "Expected a digit or '-'";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a4, code lost:
        r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r1, " but was 0x");
        r1.append(oOOO0O0O.oO0oooOO.C8806Wja3o2vx62.OyIbF7L6XB(OooO0O0(0)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00be, code lost:
        throw new java.lang.NumberFormatException(r1.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c4, code lost:
        throw new java.io.EOFException();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c5, code lost:
        if (r2 == false) goto L_0x00c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
        return -r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:?, code lost:
        return r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long o0OoOo0() {
        /*
            r17 = this;
            r0 = r17
            long r1 = r0.size
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x00ca
            r1 = 0
            r5 = -7
            r2 = r1
            r8 = r3
            r6 = r5
            r5 = r2
        L_0x0011:
            oOOO0O0O.oO0oooOO.OooOoo0 r10 = r0.o0000OO0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)
            int r11 = r10.Wja3o2vx62
            int r12 = r10.eyd3OXAZgV
        L_0x001a:
            r13 = 1
            if (r11 >= r12) goto L_0x0074
            byte[] r14 = r10.HISPj7KHQ7
            byte r14 = r14[r11]
            r15 = 48
            if (r14 < r15) goto L_0x0062
            r15 = 57
            if (r14 > r15) goto L_0x0062
            int r13 = 48 - r14
            r15 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r15 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r15 < 0) goto L_0x0042
            if (r15 != 0) goto L_0x003c
            long r3 = (long) r13
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 >= 0) goto L_0x003c
            goto L_0x0042
        L_0x003c:
            r3 = 10
            long r8 = r8 * r3
            long r3 = (long) r13
            long r8 = r8 + r3
            goto L_0x006c
        L_0x0042:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r1 = new oOOO0O0O.oO0oooOO.OyIbF7L6XB
            r1.<init>()
            r1.o0000oO(r8)
            r1.o00000o0(r14)
            if (r2 != 0) goto L_0x0052
            r1.readByte()
        L_0x0052:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.String r1 = r1.Oooo0o0()
            java.lang.String r3 = "Number too large: "
            java.lang.String r1 = r3.concat(r1)
            r2.<init>(r1)
            throw r2
        L_0x0062:
            r3 = 45
            if (r14 != r3) goto L_0x0073
            if (r1 != 0) goto L_0x0073
            r2 = 1
            long r6 = r6 - r2
            r2 = r13
        L_0x006c:
            int r11 = r11 + 1
            int r1 = r1 + 1
            r3 = 0
            goto L_0x001a
        L_0x0073:
            r5 = r13
        L_0x0074:
            if (r11 != r12) goto L_0x0080
            oOOO0O0O.oO0oooOO.OooOoo0 r3 = r10.HISPj7KHQ7()
            r0.o0000OO0 = r3
            oOOO0O0O.oO0oooOO.C8795OooOoo.HISPj7KHQ7(r10)
            goto L_0x0082
        L_0x0080:
            r10.Wja3o2vx62 = r11
        L_0x0082:
            if (r5 != 0) goto L_0x008c
            oOOO0O0O.oO0oooOO.OooOoo0 r3 = r0.o0000OO0
            if (r3 != 0) goto L_0x0089
            goto L_0x008c
        L_0x0089:
            r3 = 0
            goto L_0x0011
        L_0x008c:
            long r3 = r0.size
            long r5 = (long) r1
            long r3 = r3 - r5
            r0.size = r3
            if (r2 == 0) goto L_0x0095
            r13 = 2
        L_0x0095:
            if (r1 >= r13) goto L_0x00c5
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L_0x00bf
            if (r2 == 0) goto L_0x00a2
            java.lang.String r1 = "Expected a digit"
            goto L_0x00a4
        L_0x00a2:
            java.lang.String r1 = "Expected a digit or '-'"
        L_0x00a4:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.String r3 = " but was 0x"
            java.lang.StringBuilder r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r1, r3)
            byte r3 = r0.OooO0O0(r5)
            java.lang.String r3 = oOOO0O0O.oO0oooOO.C8806Wja3o2vx62.OyIbF7L6XB(r3)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x00bf:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        L_0x00c5:
            if (r2 == 0) goto L_0x00c8
            goto L_0x00c9
        L_0x00c8:
            long r8 = -r8
        L_0x00c9:
            return r8
        L_0x00ca:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB.o0OoOo0():long");
    }

    public final /* bridge */ /* synthetic */ C8769OooO00o o0ooOO0(long j) {
        o0000O0(j);
        return this;
    }

    public final ByteString o0ooOOo() {
        return OoooOOO(this.size);
    }

    public final int oo0o0Oo() {
        return C8806Wja3o2vx62.SJowARcXwM(readInt());
    }

    public final C8794OooOoOO peek() {
        return SJowARcXwM.OooO0Oo(new C8793OooOoO0(this));
    }

    public final long read(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
        if (j >= 0) {
            long j2 = this.size;
            if (j2 == 0) {
                return -1;
            }
            if (j > j2) {
                j = j2;
            }
            oyIbF7L6XB.write(this, j);
            return j;
        }
        throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: ").toString());
    }

    public final byte readByte() {
        if (this.size != 0) {
            C8796OooOoo0 oooOoo0 = this.o0000OO0;
            C8255OooO0o0.OooOO0(oooOoo0);
            int i = oooOoo0.Wja3o2vx62;
            int i2 = oooOoo0.eyd3OXAZgV;
            int i3 = i + 1;
            byte b2 = oooOoo0.HISPj7KHQ7[i];
            this.size--;
            if (i3 == i2) {
                this.o0000OO0 = oooOoo0.HISPj7KHQ7();
                C8795OooOoo.HISPj7KHQ7(oooOoo0);
            } else {
                oooOoo0.Wja3o2vx62 = i3;
            }
            return b2;
        }
        throw new EOFException();
    }

    public final void readFully(byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "sink");
        int i = 0;
        while (i < bArr.length) {
            int read = read(bArr, i, bArr.length - i);
            if (read != -1) {
                i += read;
            } else {
                throw new EOFException();
            }
        }
    }

    public final int readInt() {
        if (this.size >= 4) {
            C8796OooOoo0 oooOoo0 = this.o0000OO0;
            C8255OooO0o0.OooOO0(oooOoo0);
            int i = oooOoo0.Wja3o2vx62;
            int i2 = oooOoo0.eyd3OXAZgV;
            if (((long) (i2 - i)) < 4) {
                return ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            }
            byte[] bArr = oooOoo0.HISPj7KHQ7;
            byte b2 = ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
            int i3 = i + 3;
            int i4 = i + 4;
            byte b3 = b2 | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.size -= 4;
            if (i4 == i2) {
                this.o0000OO0 = oooOoo0.HISPj7KHQ7();
                C8795OooOoo.HISPj7KHQ7(oooOoo0);
            } else {
                oooOoo0.Wja3o2vx62 = i4;
            }
            return b3;
        }
        throw new EOFException();
    }

    public final long readLong() {
        if (this.size >= 8) {
            C8796OooOoo0 oooOoo0 = this.o0000OO0;
            C8255OooO0o0.OooOO0(oooOoo0);
            int i = oooOoo0.Wja3o2vx62;
            int i2 = oooOoo0.eyd3OXAZgV;
            if (((long) (i2 - i)) < 8) {
                return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
            }
            byte[] bArr = oooOoo0.HISPj7KHQ7;
            long j = ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40);
            int i3 = i + 7;
            int i4 = i + 8;
            long j2 = j | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8) | (((long) bArr[i3]) & 255);
            this.size -= 8;
            if (i4 == i2) {
                this.o0000OO0 = oooOoo0.HISPj7KHQ7();
                C8795OooOoo.HISPj7KHQ7(oooOoo0);
            } else {
                oooOoo0.Wja3o2vx62 = i4;
            }
            return j2;
        }
        throw new EOFException();
    }

    public final short readShort() {
        if (this.size >= 2) {
            C8796OooOoo0 oooOoo0 = this.o0000OO0;
            C8255OooO0o0.OooOO0(oooOoo0);
            int i = oooOoo0.Wja3o2vx62;
            int i2 = oooOoo0.eyd3OXAZgV;
            if (i2 - i < 2) {
                return (short) (((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
            }
            int i3 = i + 1;
            byte[] bArr = oooOoo0.HISPj7KHQ7;
            int i4 = i + 2;
            byte b2 = (bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
            this.size -= 2;
            if (i4 == i2) {
                this.o0000OO0 = oooOoo0.HISPj7KHQ7();
                C8795OooOoo.HISPj7KHQ7(oooOoo0);
            } else {
                oooOoo0.Wja3o2vx62 = i4;
            }
            return (short) b2;
        }
        throw new EOFException();
    }

    public final boolean request(long j) {
        return this.size >= j;
    }

    public final void skip(long j) {
        while (j > 0) {
            C8796OooOoo0 oooOoo0 = this.o0000OO0;
            if (oooOoo0 != null) {
                int min = (int) Math.min(j, (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62));
                long j2 = (long) min;
                this.size -= j2;
                j -= j2;
                int i = oooOoo0.Wja3o2vx62 + min;
                oooOoo0.Wja3o2vx62 = i;
                if (i == oooOoo0.eyd3OXAZgV) {
                    this.o0000OO0 = oooOoo0.HISPj7KHQ7();
                    C8795OooOoo.HISPj7KHQ7(oooOoo0);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public final Oooo0 timeout() {
        return Oooo0.NONE;
    }

    public final String toString() {
        return OoooOoO().toString();
    }

    public final /* bridge */ /* synthetic */ C8769OooO00o write(byte[] bArr) {
        o0O0O00(bArr);
        return this;
    }

    public final /* bridge */ /* synthetic */ C8769OooO00o writeByte(int i) {
        o00000o0(i);
        return this;
    }

    public final /* bridge */ /* synthetic */ C8769OooO00o writeInt(int i) {
        o0000O0O(i);
        return this;
    }

    public final /* bridge */ /* synthetic */ C8769OooO00o writeShort(int i) {
        o0000O(i);
        return this;
    }

    public final void write(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8796OooOoo0 oooOoo0;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "source");
        if (oyIbF7L6XB != this) {
            C8806Wja3o2vx62.Wja3o2vx62(oyIbF7L6XB.size, 0, j);
            while (j > 0) {
                C8796OooOoo0 oooOoo02 = oyIbF7L6XB.o0000OO0;
                C8255OooO0o0.OooOO0(oooOoo02);
                int i = oooOoo02.eyd3OXAZgV;
                C8796OooOoo0 oooOoo03 = oyIbF7L6XB.o0000OO0;
                C8255OooO0o0.OooOO0(oooOoo03);
                int i2 = (j > ((long) (i - oooOoo03.Wja3o2vx62)) ? 1 : (j == ((long) (i - oooOoo03.Wja3o2vx62)) ? 0 : -1));
                int i3 = 0;
                if (i2 < 0) {
                    C8796OooOoo0 oooOoo04 = this.o0000OO0;
                    C8796OooOoo0 oooOoo05 = oooOoo04 != null ? oooOoo04.cWbN6pumKk : null;
                    if (oooOoo05 != null && oooOoo05.BsUTWEAMAI) {
                        if ((((long) oooOoo05.eyd3OXAZgV) + j) - ((long) (oooOoo05.DxDJysLV5r ? 0 : oooOoo05.Wja3o2vx62)) <= 8192) {
                            C8796OooOoo0 oooOoo06 = oyIbF7L6XB.o0000OO0;
                            C8255OooO0o0.OooOO0(oooOoo06);
                            oooOoo06.DxDJysLV5r(oooOoo05, (int) j);
                            oyIbF7L6XB.size -= j;
                            this.size += j;
                            return;
                        }
                    }
                    C8796OooOoo0 oooOoo07 = oyIbF7L6XB.o0000OO0;
                    C8255OooO0o0.OooOO0(oooOoo07);
                    int i4 = (int) j;
                    if (i4 <= 0 || i4 > oooOoo07.eyd3OXAZgV - oooOoo07.Wja3o2vx62) {
                        throw new IllegalArgumentException("byteCount out of range".toString());
                    }
                    if (i4 >= 1024) {
                        oooOoo0 = oooOoo07.eyd3OXAZgV();
                    } else {
                        oooOoo0 = C8795OooOoo.Wja3o2vx62();
                        int i5 = oooOoo07.Wja3o2vx62;
                        C8179OooO0oO.OooooOO(oooOoo07.HISPj7KHQ7, 0, i5, oooOoo0.HISPj7KHQ7, i5 + i4);
                    }
                    oooOoo0.eyd3OXAZgV = oooOoo0.Wja3o2vx62 + i4;
                    oooOoo07.Wja3o2vx62 += i4;
                    C8796OooOoo0 oooOoo08 = oooOoo07.cWbN6pumKk;
                    C8255OooO0o0.OooOO0(oooOoo08);
                    oooOoo08.Wja3o2vx62(oooOoo0);
                    oyIbF7L6XB.o0000OO0 = oooOoo0;
                }
                C8796OooOoo0 oooOoo09 = oyIbF7L6XB.o0000OO0;
                C8255OooO0o0.OooOO0(oooOoo09);
                long j2 = (long) (oooOoo09.eyd3OXAZgV - oooOoo09.Wja3o2vx62);
                oyIbF7L6XB.o0000OO0 = oooOoo09.HISPj7KHQ7();
                C8796OooOoo0 oooOoo010 = this.o0000OO0;
                if (oooOoo010 == null) {
                    this.o0000OO0 = oooOoo09;
                    oooOoo09.cWbN6pumKk = oooOoo09;
                    oooOoo09.R7N8DF4OVS = oooOoo09;
                } else {
                    C8796OooOoo0 oooOoo011 = oooOoo010.cWbN6pumKk;
                    C8255OooO0o0.OooOO0(oooOoo011);
                    oooOoo011.Wja3o2vx62(oooOoo09);
                    C8796OooOoo0 oooOoo012 = oooOoo09.cWbN6pumKk;
                    if (oooOoo012 != oooOoo09) {
                        C8255OooO0o0.OooOO0(oooOoo012);
                        if (oooOoo012.BsUTWEAMAI) {
                            int i6 = oooOoo09.eyd3OXAZgV - oooOoo09.Wja3o2vx62;
                            C8796OooOoo0 oooOoo013 = oooOoo09.cWbN6pumKk;
                            C8255OooO0o0.OooOO0(oooOoo013);
                            int i7 = 8192 - oooOoo013.eyd3OXAZgV;
                            C8796OooOoo0 oooOoo014 = oooOoo09.cWbN6pumKk;
                            C8255OooO0o0.OooOO0(oooOoo014);
                            if (!oooOoo014.DxDJysLV5r) {
                                C8796OooOoo0 oooOoo015 = oooOoo09.cWbN6pumKk;
                                C8255OooO0o0.OooOO0(oooOoo015);
                                i3 = oooOoo015.Wja3o2vx62;
                            }
                            if (i6 <= i7 + i3) {
                                C8796OooOoo0 oooOoo016 = oooOoo09.cWbN6pumKk;
                                C8255OooO0o0.OooOO0(oooOoo016);
                                oooOoo09.DxDJysLV5r(oooOoo016, i6);
                                oooOoo09.HISPj7KHQ7();
                                C8795OooOoo.HISPj7KHQ7(oooOoo09);
                            }
                        }
                    } else {
                        throw new IllegalStateException("cannot compact".toString());
                    }
                }
                oyIbF7L6XB.size -= j2;
                this.size += j2;
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    public final int read(ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(byteBuffer, "sink");
        C8796OooOoo0 oooOoo0 = this.o0000OO0;
        if (oooOoo0 == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
        byteBuffer.put(oooOoo0.HISPj7KHQ7, oooOoo0.Wja3o2vx62, min);
        int i = oooOoo0.Wja3o2vx62 + min;
        oooOoo0.Wja3o2vx62 = i;
        this.size -= (long) min;
        if (i == oooOoo0.eyd3OXAZgV) {
            this.o0000OO0 = oooOoo0.HISPj7KHQ7();
            C8795OooOoo.HISPj7KHQ7(oooOoo0);
        }
        return min;
    }

    public final int read(byte[] bArr, int i, int i2) {
        C8255OooO0o0.OooOOO0(bArr, "sink");
        C8806Wja3o2vx62.Wja3o2vx62((long) bArr.length, (long) i, (long) i2);
        C8796OooOoo0 oooOoo0 = this.o0000OO0;
        if (oooOoo0 == null) {
            return -1;
        }
        int min = Math.min(i2, oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
        int i3 = oooOoo0.Wja3o2vx62;
        C8179OooO0oO.OooooOO(oooOoo0.HISPj7KHQ7, i, i3, bArr, i3 + min);
        int i4 = oooOoo0.Wja3o2vx62 + min;
        oooOoo0.Wja3o2vx62 = i4;
        this.size -= (long) min;
        if (i4 == oooOoo0.eyd3OXAZgV) {
            this.o0000OO0 = oooOoo0.HISPj7KHQ7();
            C8795OooOoo.HISPj7KHQ7(oooOoo0);
        }
        return min;
    }

    public final int write(ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            C8796OooOoo0 o0OOO0o = o0OOO0o(1);
            int min = Math.min(i, 8192 - o0OOO0o.eyd3OXAZgV);
            byteBuffer.get(o0OOO0o.HISPj7KHQ7, o0OOO0o.eyd3OXAZgV, min);
            i -= min;
            o0OOO0o.eyd3OXAZgV += min;
        }
        this.size += (long) remaining;
        return remaining;
    }
}
