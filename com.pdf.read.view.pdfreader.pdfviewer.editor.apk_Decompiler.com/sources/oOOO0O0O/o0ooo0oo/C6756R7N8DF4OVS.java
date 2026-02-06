package oOOO0O0O.o0ooO0OO;

import com.ironsource.x4;
import java.io.OutputStream;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r;

/* renamed from: oOOO0O0O.o0ooO0OO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C6756R7N8DF4OVS extends OutputStream {
    private static byte[][] byteCache = new byte[0][];
    private static int byteCacheSize;
    private static final byte[] bytes = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    private static final char[] chars = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    private static final DecimalFormatSymbols dfs = new DecimalFormatSymbols(Locale.US);
    public byte[] o0000OO;
    public int o0000OO0;

    public C6756R7N8DF4OVS() {
        this(128);
    }

    public static String OooOOO(double d, C6756R7N8DF4OVS r7n8df4ovs) {
        boolean z;
        byte[] bArr;
        double d2 = d;
        C6756R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        if (Math.abs(d) >= 1.5E-5d) {
            int i = 1;
            if (d2 < 0.0d) {
                d2 = -d2;
                z = true;
            } else {
                z = false;
            }
            int i2 = (d2 > 1.0d ? 1 : (d2 == 1.0d ? 0 : -1));
            int i3 = DefaultOggSeeker.MATCH_BYTE_RANGE;
            if (i2 < 0) {
                double d3 = d2 + 5.0E-6d;
                if (d3 >= 1.0d) {
                    if (z) {
                        if (r7n8df4ovs2 == null) {
                            return x4.f;
                        }
                        r7n8df4ovs2.OooO0oo(45);
                        r7n8df4ovs2.OooO0oo(49);
                        return null;
                    } else if (r7n8df4ovs2 == null) {
                        return "1";
                    } else {
                        r7n8df4ovs2.OooO0oo(49);
                        return null;
                    }
                } else if (r7n8df4ovs2 != null) {
                    int i4 = (int) (d3 * 100000.0d);
                    if (z) {
                        r7n8df4ovs2.OooO0oo(45);
                    }
                    r7n8df4ovs2.OooO0oo(48);
                    r7n8df4ovs2.OooO0oo(46);
                    r7n8df4ovs2.OooO0oo((byte) ((i4 / 10000) + 48));
                    if (i4 % 10000 != 0) {
                        r7n8df4ovs2.OooO0oo((byte) (((i4 / 1000) % 10) + 48));
                        if (i4 % 1000 != 0) {
                            r7n8df4ovs2.OooO0oo((byte) (((i4 / 100) % 10) + 48));
                            if (i4 % 100 != 0) {
                                r7n8df4ovs2.OooO0oo((byte) (((i4 / 10) % 10) + 48));
                                int i5 = i4 % 10;
                                if (i5 != 0) {
                                    r7n8df4ovs2.OooO0oo((byte) (i5 + 48));
                                }
                            }
                        }
                    }
                    return null;
                } else {
                    int i6 = (int) (d3 * ((double) DefaultOggSeeker.MATCH_BYTE_RANGE));
                    StringBuilder sb = new StringBuilder();
                    if (z) {
                        sb.append('-');
                    }
                    sb.append("0.");
                    while (true) {
                        i3 /= 10;
                        if (i6 >= i3) {
                            break;
                        }
                        sb.append('0');
                    }
                    sb.append(i6);
                    int length = sb.length() - 1;
                    while (sb.charAt(length) == '0') {
                        length--;
                    }
                    sb.setLength(length + 1);
                    return sb.toString();
                }
            } else if (d2 <= 32767.0d) {
                int i7 = (int) ((d2 + 0.005d) * 100.0d);
                int i8 = byteCacheSize;
                if (i7 >= i8 || (bArr = byteCache[i7]) == null) {
                    if (r7n8df4ovs2 != null) {
                        if (i7 < i8) {
                            int i9 = i7 >= 1000000 ? 5 : i7 >= 100000 ? 4 : i7 >= 10000 ? 3 : i7 >= 1000 ? 2 : i7 >= 100 ? 1 : 0;
                            int i10 = i7 % 100;
                            if (i10 != 0) {
                                i9 += 2;
                            }
                            int i11 = i7 % 10;
                            if (i11 != 0) {
                                i9++;
                            }
                            byte[] bArr2 = new byte[i9];
                            if (i7 >= 1000000) {
                                bArr2[0] = bytes[i7 / 1000000];
                            } else {
                                i = 0;
                            }
                            if (i7 >= 100000) {
                                bArr2[i] = bytes[(i7 / DefaultOggSeeker.MATCH_BYTE_RANGE) % 10];
                                i++;
                            }
                            if (i7 >= 10000) {
                                bArr2[i] = bytes[(i7 / 10000) % 10];
                                i++;
                            }
                            if (i7 >= 1000) {
                                bArr2[i] = bytes[(i7 / 1000) % 10];
                                i++;
                            }
                            if (i7 >= 100) {
                                bArr2[i] = bytes[(i7 / 100) % 10];
                                i++;
                            }
                            if (i10 != 0) {
                                int i12 = i + 1;
                                bArr2[i] = 46;
                                int i13 = i + 2;
                                byte[] bArr3 = bytes;
                                bArr2[i12] = bArr3[(i7 / 10) % 10];
                                if (i11 != 0) {
                                    bArr2[i13] = bArr3[i11];
                                }
                            }
                            byteCache[i7] = bArr2;
                        }
                        if (z) {
                            r7n8df4ovs2.OooO0oo(45);
                        }
                        if (i7 >= 1000000) {
                            r7n8df4ovs2.OooO0oo(bytes[i7 / 1000000]);
                        }
                        if (i7 >= 100000) {
                            r7n8df4ovs2.OooO0oo(bytes[(i7 / DefaultOggSeeker.MATCH_BYTE_RANGE) % 10]);
                        }
                        if (i7 >= 10000) {
                            r7n8df4ovs2.OooO0oo(bytes[(i7 / 10000) % 10]);
                        }
                        if (i7 >= 1000) {
                            r7n8df4ovs2.OooO0oo(bytes[(i7 / 1000) % 10]);
                        }
                        if (i7 >= 100) {
                            r7n8df4ovs2.OooO0oo(bytes[(i7 / 100) % 10]);
                        }
                        if (i7 % 100 == 0) {
                            return null;
                        }
                        r7n8df4ovs2.OooO0oo(46);
                        byte[] bArr4 = bytes;
                        r7n8df4ovs2.OooO0oo(bArr4[(i7 / 10) % 10]);
                        int i14 = i7 % 10;
                        if (i14 == 0) {
                            return null;
                        }
                        r7n8df4ovs2.OooO0oo(bArr4[i14]);
                        return null;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    if (z) {
                        sb2.append('-');
                    }
                    if (i7 >= 1000000) {
                        sb2.append(chars[i7 / 1000000]);
                    }
                    if (i7 >= 100000) {
                        sb2.append(chars[(i7 / DefaultOggSeeker.MATCH_BYTE_RANGE) % 10]);
                    }
                    if (i7 >= 10000) {
                        sb2.append(chars[(i7 / 10000) % 10]);
                    }
                    if (i7 >= 1000) {
                        sb2.append(chars[(i7 / 1000) % 10]);
                    }
                    if (i7 >= 100) {
                        sb2.append(chars[(i7 / 100) % 10]);
                    }
                    if (i7 % 100 != 0) {
                        sb2.append('.');
                        char[] cArr = chars;
                        sb2.append(cArr[(i7 / 10) % 10]);
                        int i15 = i7 % 10;
                        if (i15 != 0) {
                            sb2.append(cArr[i15]);
                        }
                    }
                    return sb2.toString();
                } else if (r7n8df4ovs2 != null) {
                    if (z) {
                        r7n8df4ovs2.OooO0oo(45);
                    }
                    r7n8df4ovs2.OyIbF7L6XB(byteCache[i7]);
                    return null;
                } else {
                    String DxDJysLV5r = C6752Oooooo0.DxDJysLV5r((String) null, bArr);
                    return z ? "-".concat(DxDJysLV5r) : DxDJysLV5r;
                }
            } else {
                long j = (long) (d2 + 0.5d);
                if (!z) {
                    return Long.toString(j);
                }
                return "-" + Long.toString(j);
            }
        } else if (r7n8df4ovs2 == null) {
            return "0";
        } else {
            r7n8df4ovs2.OooO0oo(48);
            return null;
        }
    }

    public final void DxDJysLV5r(String str) {
        if (str != null) {
            byte[] R7N8DF4OVS = C6636DxDJysLV5r.R7N8DF4OVS(str);
            eyd3OXAZgV(0, R7N8DF4OVS.length, R7N8DF4OVS);
        }
    }

    public final void OooO0O0(byte b2) {
        byte[] bArr = bytes;
        OooO0oo(bArr[(b2 >> 4) & 15]);
        OooO0oo(bArr[b2 & 15]);
    }

    public final void OooO0oo(int i) {
        int i2 = this.o0000OO0 + 1;
        byte[] bArr = this.o0000OO;
        if (i2 > bArr.length) {
            byte[] bArr2 = new byte[Math.max(bArr.length << 1, i2)];
            System.arraycopy(this.o0000OO, 0, bArr2, 0, this.o0000OO0);
            this.o0000OO = bArr2;
        }
        this.o0000OO[this.o0000OO0] = (byte) i;
        this.o0000OO0 = i2;
    }

    public final byte[] OooOOOo() {
        int i = this.o0000OO0;
        byte[] bArr = new byte[i];
        System.arraycopy(this.o0000OO, 0, bArr, 0, i);
        return bArr;
    }

    public final void OyIbF7L6XB(byte[] bArr) {
        eyd3OXAZgV(0, bArr.length, bArr);
    }

    public final void Wja3o2vx62(double d) {
        DxDJysLV5r(OooOOO(d, this));
    }

    public final void eyd3OXAZgV(int i, int i2, byte[] bArr) {
        int i3;
        if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) <= bArr.length && i3 >= 0 && i2 != 0) {
            int i4 = this.o0000OO0 + i2;
            byte[] bArr2 = this.o0000OO;
            if (i4 > bArr2.length) {
                byte[] bArr3 = new byte[Math.max(bArr2.length << 1, i4)];
                System.arraycopy(this.o0000OO, 0, bArr3, 0, this.o0000OO0);
                this.o0000OO = bArr3;
            }
            System.arraycopy(bArr, i, this.o0000OO, this.o0000OO0, i2);
            this.o0000OO0 = i4;
        }
    }

    public final String toString() {
        return new String(this.o0000OO, 0, this.o0000OO0);
    }

    public final void write(int i) {
        OooO0oo((byte) i);
    }

    public C6756R7N8DF4OVS(int i) {
        this.o0000OO = new byte[(i < 1 ? 128 : i)];
    }

    public final void write(byte[] bArr, int i, int i2) {
        eyd3OXAZgV(i, i2, bArr);
    }
}
