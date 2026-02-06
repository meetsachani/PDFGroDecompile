package oOOO0O0O.o0OO0O0;

import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class cWbN6pumKk extends Reader {
    public byte[] o0000OO;
    public final boolean o0000OO0;
    public int o0000OOO;
    public int o0000OOo;
    public InputStream o0000Oo;
    public final Wja3o2vx62 o0000Oo0;
    public int o0000OoO;
    public char[] o0000o;
    public final boolean o0000o0;
    public int o0000o0O;
    public char o0000o0o = ((char) ((char) ((char) ((char) 0))));

    public cWbN6pumKk(Wja3o2vx62 wja3o2vx62, InputStream inputStream, byte[] bArr, int i, int i2, boolean z) {
        boolean z2 = false;
        this.o0000Oo0 = wja3o2vx62;
        this.o0000Oo = inputStream;
        this.o0000OO = bArr;
        this.o0000o0O = i;
        this.o0000OoO = i2;
        this.o0000OO0 = z;
        this.o0000o0 = inputStream != null ? true : z2;
    }

    public final void close() {
        InputStream inputStream = this.o0000Oo;
        if (inputStream != null) {
            this.o0000Oo = null;
            byte[] bArr = this.o0000OO;
            if (bArr != null) {
                this.o0000OO = null;
                this.o0000Oo0.HISPj7KHQ7(bArr);
            }
            inputStream.close();
        }
    }

    public final int read() {
        if (this.o0000o == null) {
            this.o0000o = new char[1];
        }
        if (read(this.o0000o, 0, 1) < 1) {
            return -1;
        }
        return this.o0000o[0];
    }

    public final int read(char[] cArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        byte b2;
        int i6;
        int i7;
        int i8;
        byte[] bArr;
        byte[] bArr2;
        char[] cArr2 = cArr;
        int i9 = i;
        int i10 = i2;
        byte[] bArr3 = this.o0000OO;
        int i11 = -1;
        if (bArr3 == null) {
            return -1;
        }
        if (i10 < 1) {
            return i10;
        }
        if (i9 < 0 || (i3 = i9 + i10) > cArr2.length) {
            StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i9, i10, "read(buf,", ",", "), cbuf[");
            BsUTWEAMAI.append(cArr2.length);
            BsUTWEAMAI.append(d9.i.e);
            throw new ArrayIndexOutOfBoundsException(BsUTWEAMAI.toString());
        }
        char c = this.o0000o0o;
        if (c != 0) {
            i4 = i9 + 1;
            cArr2[i9] = (char) ((char) ((char) ((char) c)));
            this.o0000o0o = (char) ((char) ((char) ((char) 0)));
        } else {
            int i12 = this.o0000OoO;
            int i13 = this.o0000o0O;
            int i14 = i12 - i13;
            if (i14 < 4) {
                this.o0000OOO = (i12 - i14) + this.o0000OOO;
                Wja3o2vx62 wja3o2vx62 = this.o0000Oo0;
                boolean z = this.o0000o0;
                if (i14 <= 0) {
                    this.o0000o0O = 0;
                    InputStream inputStream = this.o0000Oo;
                    i14 = inputStream == null ? -1 : inputStream.read(bArr3);
                    if (i14 < 1) {
                        this.o0000OoO = 0;
                        if (i14 < 0) {
                            if (z && (bArr2 = this.o0000OO) != null) {
                                this.o0000OO = null;
                                wja3o2vx62.HISPj7KHQ7(bArr2);
                            }
                            return -1;
                        }
                        throw new IOException("Strange I/O stream, returned 0 bytes on read");
                    }
                } else if (i13 > 0) {
                    System.arraycopy(bArr3, i13, bArr3, 0, i14);
                    this.o0000o0O = 0;
                }
                this.o0000OoO = i14;
                while (true) {
                    int i15 = this.o0000OoO;
                    if (i15 >= 4) {
                        break;
                    }
                    InputStream inputStream2 = this.o0000Oo;
                    if (inputStream2 == null) {
                        i8 = i11;
                    } else {
                        byte[] bArr4 = this.o0000OO;
                        i8 = inputStream2.read(bArr4, i15, bArr4.length - i15);
                    }
                    if (i8 >= 1) {
                        this.o0000OoO += i8;
                        i11 = -1;
                    } else if (i8 < 0) {
                        if (z && (bArr = this.o0000OO) != null) {
                            this.o0000OO = null;
                            wja3o2vx62.HISPj7KHQ7(bArr);
                        }
                        int i16 = this.o0000OoO;
                        int i17 = this.o0000OOO;
                        StringBuilder BsUTWEAMAI2 = C8900eyd3OXAZgV.BsUTWEAMAI(i16, this.o0000OOo, "Unexpected EOF in the middle of a 4-byte UTF-32 char: got ", ", needed 4, at char #", ", byte #");
                        BsUTWEAMAI2.append(i17 + i16);
                        BsUTWEAMAI2.append(")");
                        throw new CharConversionException(BsUTWEAMAI2.toString());
                    } else {
                        throw new IOException("Strange I/O stream, returned 0 bytes on read");
                    }
                }
            }
            i4 = i9;
        }
        while (true) {
            if (i4 >= i3) {
                break;
            }
            int i18 = this.o0000o0O;
            if (this.o0000OO0) {
                byte[] bArr5 = this.o0000OO;
                byte b3 = bArr5[i18];
                byte b4 = bArr5[i18 + 1];
                byte b5 = bArr5[i18 + 2];
                i6 = bArr5[i18 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                b2 = (b3 << 24) | ((b4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
                i5 = (b5 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
            } else {
                byte[] bArr6 = this.o0000OO;
                byte b6 = bArr6[i18];
                byte b7 = bArr6[i18 + 1];
                byte b8 = bArr6[i18 + 2];
                i6 = bArr6[i18 + 3] << 24;
                b2 = (b6 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((b7 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
                i5 = (b8 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
            }
            byte b9 = i6 | b2 | i5;
            int i19 = i18 + 4;
            this.o0000o0O = i19;
            if (b9 > 65535) {
                if (b9 <= 1114111) {
                    int i20 = b9 - PublisherCallbacks.NORMAL_FLOW;
                    i7 = i4 + 1;
                    cArr2[i4] = (char) ((char) ((char) ((char) ((char) ((i20 >> 10) + 55296)))));
                    b9 = 56320 | (i20 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    if (i7 >= i3) {
                        this.o0000o0o = (char) ((char) ((char) ((char) ((char) b9))));
                        break;
                    }
                    i4 = i7;
                } else {
                    int i21 = i4 - i9;
                    String str = "(above " + Integer.toHexString(1114111) + ") ";
                    int i22 = this.o0000OOO;
                    int i23 = this.o0000o0O;
                    int i24 = this.o0000OOo;
                    throw new CharConversionException("Invalid UTF-32 character 0x" + Integer.toHexString(b9) + str + " at char #" + (i24 + i21) + ", byte #" + ((i22 + i23) - 1) + ")");
                }
            }
            i7 = i4 + 1;
            cArr2[i4] = (char) ((char) ((char) ((char) ((char) b9))));
            if (i19 >= this.o0000OoO) {
                break;
            }
            i4 = i7;
        }
        i4 = i7;
        int i25 = i4 - i9;
        this.o0000OOo += i25;
        return i25;
    }
}
