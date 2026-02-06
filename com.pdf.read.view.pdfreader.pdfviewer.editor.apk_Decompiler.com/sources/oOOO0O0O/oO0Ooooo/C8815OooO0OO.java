package oOOO0O0O.oO0oooOo;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.oOOO0.C9185HISPj7KHQ7;
import org.bouncycastle.asn1.ASN1Exception;

/* renamed from: oOOO0O0O.oO0oooOo.OooO0OO  reason: case insensitive filesystem */
public final class C8815OooO0OO extends FilterInputStream {
    private final boolean lazyEvaluate;
    private final int limit;
    private final byte[][] tmpBuffers;

    public C8815OooO0OO(InputStream inputStream, int i, boolean z) {
        this(inputStream, i, z, new byte[11][]);
    }

    public static byte[] DxDJysLV5r(o00oO0O o00oo0o, byte[][] bArr) {
        int DxDJysLV5r = o00oo0o.DxDJysLV5r();
        if (DxDJysLV5r >= bArr.length) {
            return o00oo0o.OooO0O0();
        }
        byte[] bArr2 = bArr[DxDJysLV5r];
        if (bArr2 == null) {
            bArr2 = new byte[DxDJysLV5r];
            bArr[DxDJysLV5r] = bArr2;
        }
        o00oo0o.OyIbF7L6XB(bArr2);
        return bArr2;
    }

    public static int OooO0O0(InputStream inputStream, int i, boolean z) {
        int read = inputStream.read();
        if ((read >>> 7) == 0) {
            return read;
        }
        if (128 == read) {
            return -1;
        }
        if (read < 0) {
            throw new EOFException("EOF found when length expected");
        } else if (255 != read) {
            int i2 = read & 127;
            int i3 = 0;
            int i4 = 0;
            do {
                int read2 = inputStream.read();
                if (read2 < 0) {
                    throw new EOFException("EOF found reading length");
                } else if ((i3 >>> 23) == 0) {
                    i3 = (i3 << 8) + read2;
                    i4++;
                } else {
                    throw new IOException("long form definite-length more than 31 bits");
                }
            } while (i4 < i2);
            if (i3 < i || z) {
                return i3;
            }
            throw new IOException(C8900eyd3OXAZgV.eyd3OXAZgV(i3, i, "corrupted stream - out of bounds length found: ", " >= "));
        } else {
            throw new IOException("invalid long form definite-length 0xFF");
        }
    }

    public static int OooOOO(InputStream inputStream, int i) {
        int i2 = i & 31;
        if (i2 != 31) {
            return i2;
        }
        int read = inputStream.read();
        if (read >= 31) {
            int i3 = read & 127;
            if (i3 != 0) {
                while ((read & 128) != 0) {
                    if ((i3 >>> 24) == 0) {
                        int i4 = i3 << 7;
                        int read2 = inputStream.read();
                        if (read2 >= 0) {
                            int i5 = read2;
                            i3 = i4 | (read2 & 127);
                            read = i5;
                        } else {
                            throw new EOFException("EOF found inside tag value.");
                        }
                    } else {
                        throw new IOException("Tag number more than 31 bits");
                    }
                }
                return i3;
            }
            throw new IOException("corrupted stream - invalid high tag number found");
        } else if (read < 0) {
            throw new EOFException("EOF found inside tag value.");
        } else {
            throw new IOException("corrupted stream - high tag number < 31 found");
        }
    }

    public static C8825OooOOO0 eyd3OXAZgV(int i, o00oO0O o00oo0o, byte[][] bArr) {
        switch (i) {
            case 1:
                return C8809BsUTWEAMAI.OooOO0O(DxDJysLV5r(o00oo0o, bArr));
            case 2:
                return new C8816OooO0Oo(o00oo0o.OooO0O0());
            case 3:
                return C8878eyd3OXAZgV.OooOO0O(o00oo0o.OooO0O0());
            case 4:
                return new C8821OooOO0(o00oo0o.OooO0O0());
            case 5:
                if (o00oo0o.OooO0O0().length == 0) {
                    return C8854OoooO.o0000OO0;
                }
                throw new IllegalStateException("malformed NULL encoding encountered");
            case 6:
                return C8812OooO.OooOO0O(true, DxDJysLV5r(o00oo0o, bArr));
            case 7:
                return new C8819OooO0oO(new C8814OooO0O0(o00oo0o.OooO0O0()));
            case 10:
                return C8873OyIbF7L6XB.OooOO0O(true, DxDJysLV5r(o00oo0o, bArr));
            case 12:
                return new C8866OooooO0(o00oo0o.OooO0O0());
            case 13:
                return new C8824OooOOO(o00oo0o.OooO0O0());
            case 18:
                return new C8858OoooOO0(o00oo0o.OooO0O0());
            case 19:
                return new C8861OoooOo0(o00oo0o.OooO0O0());
            case 20:
                return new C8864Ooooo00(o00oo0o.OooO0O0());
            case 21:
                return new C8868OooooOo(o00oo0o.OooO0O0());
            case 22:
                return new C8857OoooO0O(o00oo0o.OooO0O0());
            case 23:
                return new C8832OooOo0(o00oo0o.OooO0O0());
            case 24:
                return new C8813OooO00o(o00oo0o.OooO0O0());
            case 25:
                return new C8814OooO0O0(o00oo0o.OooO0O0());
            case 26:
                return new C8870Oooooo0(o00oo0o.OooO0O0());
            case 27:
                return new C8843Oooo(o00oo0o.OooO0O0());
            case 28:
                return new C8834OooOo0O(o00oo0o.OooO0O0());
            case 30:
                int DxDJysLV5r = o00oo0o.DxDJysLV5r();
                if ((DxDJysLV5r & 1) == 0) {
                    int i2 = DxDJysLV5r / 2;
                    char[] cArr = new char[i2];
                    byte[] bArr2 = new byte[8];
                    int i3 = 0;
                    int i4 = 0;
                    while (DxDJysLV5r >= 8) {
                        if (C9185HISPj7KHQ7.Wja3o2vx62(o00oo0o, bArr2, 0, 8) == 8) {
                            cArr[i4] = (char) ((bArr2[0] << 8) | (bArr2[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                            cArr[i4 + 1] = (char) ((bArr2[2] << 8) | (bArr2[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                            cArr[i4 + 2] = (char) ((bArr2[4] << 8) | (bArr2[5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                            cArr[i4 + 3] = (char) ((bArr2[6] << 8) | (bArr2[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                            i4 += 4;
                            DxDJysLV5r -= 8;
                        } else {
                            throw new EOFException("EOF encountered in middle of BMPString");
                        }
                    }
                    if (DxDJysLV5r > 0) {
                        if (C9185HISPj7KHQ7.Wja3o2vx62(o00oo0o, bArr2, 0, DxDJysLV5r) == DxDJysLV5r) {
                            do {
                                int i5 = i3 + 1;
                                i3 += 2;
                                cArr[i4] = (char) ((bArr2[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (bArr2[i3] << 8));
                                i4++;
                            } while (i3 < DxDJysLV5r);
                        } else {
                            throw new EOFException("EOF encountered in middle of BMPString");
                        }
                    }
                    if (o00oo0o.DxDJysLV5r() == 0 && i2 == i4) {
                        return new C8851Oooo0o0(cArr);
                    }
                    throw new IllegalStateException();
                }
                throw new IOException("malformed BMPString encoding encountered");
            default:
                throw new IOException(OooOOO0.SJowARcXwM("unknown tag ", i, " encountered"));
        }
    }

    public final C8825OooOOO0 OooO0oo() {
        int read = read();
        if (read > 0) {
            int OooOOO = OooOOO(this, read);
            int OooO0O0 = OooO0O0(this, this.limit, false);
            if (OooO0O0 >= 0) {
                try {
                    return Wja3o2vx62(read, OooOOO, OooO0O0);
                } catch (IllegalArgumentException e) {
                    throw new ASN1Exception("corrupted stream detected", e);
                }
            } else if ((read & 32) != 0) {
                C8828OooOOo oooOOo = new C8828OooOOo(new o0ooOOo(this, this.limit), this.limit, this.tmpBuffers);
                int i = read & PsExtractor.AUDIO_STREAM;
                if (i != 0) {
                    return oooOOo.eyd3OXAZgV(i, OooOOO);
                }
                if (OooOOO == 3) {
                    return C8836OooOoO.eyd3OXAZgV(oooOOo);
                }
                if (OooOOO == 4) {
                    return C8839OooOoo.eyd3OXAZgV(oooOOo);
                }
                if (OooOOO == 8) {
                    return C8853Oooo0oo.eyd3OXAZgV(oooOOo);
                }
                if (OooOOO == 16) {
                    return new C8827OooOOOo(oooOOo.BsUTWEAMAI());
                }
                if (OooOOO == 17) {
                    return new C8829OooOOo0(oooOOo.BsUTWEAMAI(), false);
                }
                throw new IOException("unknown BER object encountered");
            } else {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
        } else if (read != 0) {
            return null;
        } else {
            throw new IOException("unexpected end-of-contents marker");
        }
    }

    public final C8875SJowARcXwM OooOOOo() {
        C8825OooOOO0 OooO0oo = OooO0oo();
        if (OooO0oo == null) {
            return new C8875SJowARcXwM(0);
        }
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        do {
            sJowARcXwM.HISPj7KHQ7(OooO0oo);
            OooO0oo = OooO0oo();
        } while (OooO0oo != null);
        return sJowARcXwM;
    }

    public final C8875SJowARcXwM OooOOoo(o00oO0O o00oo0o) {
        int DxDJysLV5r = o00oo0o.DxDJysLV5r();
        return DxDJysLV5r < 1 ? new C8875SJowARcXwM(0) : new C8815OooO0OO(o00oo0o, DxDJysLV5r, this.lazyEvaluate, this.tmpBuffers).OooOOOo();
    }

    public final int OyIbF7L6XB() {
        return this.limit;
    }

    public final C8825OooOOO0 Wja3o2vx62(int i, int i2, int i3) {
        o00oO0O o00oo0o = new o00oO0O(this, i3, this.limit);
        if ((i & 224) == 0) {
            return eyd3OXAZgV(i2, o00oo0o, this.tmpBuffers);
        }
        int i4 = i & PsExtractor.AUDIO_STREAM;
        if (i4 == 0) {
            int i5 = 0;
            if (i2 == 3) {
                C8875SJowARcXwM OooOOoo = OooOOoo(o00oo0o);
                int DxDJysLV5r = OooOOoo.DxDJysLV5r();
                C8878eyd3OXAZgV[] eyd3oxazgvArr = new C8878eyd3OXAZgV[DxDJysLV5r];
                while (i5 != DxDJysLV5r) {
                    C8877cWbN6pumKk eyd3OXAZgV = OooOOoo.eyd3OXAZgV(i5);
                    if (eyd3OXAZgV instanceof C8878eyd3OXAZgV) {
                        eyd3oxazgvArr[i5] = (C8878eyd3OXAZgV) eyd3OXAZgV;
                        i5++;
                    } else {
                        throw new ASN1Exception("unknown object encountered in constructed BIT STRING: " + eyd3OXAZgV.getClass());
                    }
                }
                return new C8837OooOoO0(eyd3oxazgvArr);
            } else if (i2 == 4) {
                C8875SJowARcXwM OooOOoo2 = OooOOoo(o00oo0o);
                int DxDJysLV5r2 = OooOOoo2.DxDJysLV5r();
                C8821OooOO0[] oooOO0Arr = new C8821OooOO0[DxDJysLV5r2];
                while (i5 != DxDJysLV5r2) {
                    C8877cWbN6pumKk eyd3OXAZgV2 = OooOOoo2.eyd3OXAZgV(i5);
                    if (eyd3OXAZgV2 instanceof C8821OooOO0) {
                        oooOO0Arr[i5] = (C8821OooOO0) eyd3OXAZgV2;
                        i5++;
                    } else {
                        throw new ASN1Exception("unknown object encountered in constructed OCTET STRING: " + eyd3OXAZgV2.getClass());
                    }
                }
                return new C8840OooOoo0(C8840OooOoo0.OooOOO0(oooOO0Arr), oooOO0Arr);
            } else if (i2 == 8) {
                o00O0O HISPj7KHQ7 = o0OoOo0.HISPj7KHQ7(OooOOoo(o00oo0o));
                HISPj7KHQ7.getClass();
                return new C8852Oooo0oO(HISPj7KHQ7, 1);
            } else if (i2 == 16) {
                return o00oo0o.DxDJysLV5r() < 1 ? o0OoOo0.HISPj7KHQ7 : this.lazyEvaluate ? new o0OOO0o(o00oo0o.OooO0O0()) : o0OoOo0.HISPj7KHQ7(OooOOoo(o00oo0o));
            } else {
                if (i2 == 17) {
                    C8875SJowARcXwM OooOOoo3 = OooOOoo(o00oo0o);
                    o00O0O o00o0o = o0OoOo0.HISPj7KHQ7;
                    return OooOOoo3.DxDJysLV5r() < 1 ? o0OoOo0.Wja3o2vx62 : new o00Ooo(OooOOoo3);
                }
                throw new IOException(OooOOO0.SJowARcXwM("unknown tag ", i2, " encountered"));
            }
        } else if ((i & 32) != 0) {
            return C8833OooOo00.OooOO0O(i4, i2, OooOOoo(o00oo0o));
        } else {
            C8833OooOo00 oooOo00 = new C8833OooOo00(4, i4, i2, new C8821OooOO0(o00oo0o.OooO0O0()));
            return i4 != 64 ? oooOo00 : new C8811HISPj7KHQ7(oooOo00);
        }
    }

    public C8815OooO0OO(InputStream inputStream, int i, boolean z, byte[][] bArr) {
        super(inputStream);
        this.limit = i;
        this.lazyEvaluate = z;
        this.tmpBuffers = bArr;
    }

    public C8815OooO0OO(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length, false);
    }

    public C8815OooO0OO(byte[] bArr, int i) {
        this(new ByteArrayInputStream(bArr), bArr.length, true);
    }
}
