package oOOO0O0O.o0OO0O0;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

public final class SJowARcXwM extends Writer {
    private final Wja3o2vx62 _context;
    private OutputStream _out;
    private byte[] _outBuffer;
    private final int _outBufferEnd;
    private int _outPtr;
    private int _surrogate;

    public SJowARcXwM(Wja3o2vx62 wja3o2vx62, OutputStream outputStream) {
        this._context = wja3o2vx62;
        this._out = outputStream;
        if (wja3o2vx62.SJowARcXwM == null) {
            byte[] HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(1);
            wja3o2vx62.SJowARcXwM = HISPj7KHQ7;
            this._outBuffer = HISPj7KHQ7;
            this._outBufferEnd = HISPj7KHQ7.length - 4;
            this._outPtr = 0;
            return;
        }
        throw new IllegalStateException("Trying to call same allocXxx() method second time");
    }

    public static String DxDJysLV5r(int i) {
        StringBuilder sb;
        String str;
        StringBuilder sb2;
        if (i > 1114111) {
            sb = new StringBuilder("Illegal character point (0x");
            sb.append(Integer.toHexString(i));
            str = ") to output; max is 0x10FFFF as per RFC 4627";
        } else if (i >= 55296) {
            sb2 = i <= 56319 ? new StringBuilder("Unmatched first part of surrogate pair (0x") : new StringBuilder("Unmatched second part of surrogate pair (0x");
            sb2.append(Integer.toHexString(i));
            sb2.append(")");
            return sb2.toString();
        } else {
            sb = new StringBuilder("Illegal character point (0x");
            sb.append(Integer.toHexString(i));
            str = ") to output";
        }
        sb2.append(str);
        return sb2.toString();
    }

    public static void eyd3OXAZgV(int i) {
        throw new IOException(DxDJysLV5r(i));
    }

    public final int Wja3o2vx62(int i) {
        int i2 = this._surrogate;
        this._surrogate = 0;
        if (i < 56320 || i > 57343) {
            throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(i2) + ", second 0x" + Integer.toHexString(i) + "; illegal combination");
        }
        return (i - 56320) + ((i2 - 55296) << 10) + 65536;
    }

    public final Writer append(char c) {
        write((int) c);
        return this;
    }

    public final void close() {
        OutputStream outputStream = this._out;
        if (outputStream != null) {
            int i = this._outPtr;
            if (i > 0) {
                outputStream.write(this._outBuffer, 0, i);
                this._outPtr = 0;
            }
            OutputStream outputStream2 = this._out;
            this._out = null;
            byte[] bArr = this._outBuffer;
            if (bArr != null) {
                this._outBuffer = null;
                Wja3o2vx62 wja3o2vx62 = this._context;
                byte[] bArr2 = wja3o2vx62.SJowARcXwM;
                if (bArr == bArr2 || bArr.length > bArr2.length) {
                    wja3o2vx62.SJowARcXwM = null;
                    wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7[1] = bArr;
                } else {
                    throw new IllegalArgumentException("Trying to release buffer not owned by the context");
                }
            }
            outputStream2.close();
            int i2 = this._surrogate;
            this._surrogate = 0;
            if (i2 > 0) {
                eyd3OXAZgV(i2);
                throw null;
            }
        }
    }

    public final void flush() {
        OutputStream outputStream = this._out;
        if (outputStream != null) {
            int i = this._outPtr;
            if (i > 0) {
                outputStream.write(this._outBuffer, 0, i);
                this._outPtr = 0;
            }
            this._out.flush();
        }
    }

    public final void write(int i) {
        int i2;
        if (this._surrogate > 0) {
            i = Wja3o2vx62(i);
        } else if (i >= 55296 && i <= 57343) {
            if (i <= 56319) {
                this._surrogate = i;
                return;
            } else {
                eyd3OXAZgV(i);
                throw null;
            }
        }
        int i3 = this._outPtr;
        if (i3 >= this._outBufferEnd) {
            this._out.write(this._outBuffer, 0, i3);
            this._outPtr = 0;
        }
        if (i < 128) {
            byte[] bArr = this._outBuffer;
            int i4 = this._outPtr;
            this._outPtr = i4 + 1;
            bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) i))));
            return;
        }
        int i5 = this._outPtr;
        if (i < 2048) {
            byte[] bArr2 = this._outBuffer;
            int i6 = i5 + 1;
            bArr2[i5] = (byte) ((byte) ((byte) ((byte) ((byte) ((i >> 6) | PsExtractor.AUDIO_STREAM)))));
            i2 = i5 + 2;
            bArr2[i6] = (byte) ((byte) ((byte) ((byte) ((byte) ((i & 63) | 128)))));
        } else if (i <= 65535) {
            byte[] bArr3 = this._outBuffer;
            bArr3[i5] = (byte) ((byte) ((byte) ((byte) ((byte) ((i >> 12) | 224)))));
            bArr3[i5 + 1] = (byte) ((byte) ((byte) ((byte) ((byte) (((i >> 6) & 63) | 128)))));
            bArr3[i5 + 2] = (byte) ((byte) ((byte) ((byte) ((byte) ((i & 63) | 128)))));
            i2 = i5 + 3;
        } else if (i <= 1114111) {
            byte[] bArr4 = this._outBuffer;
            bArr4[i5] = (byte) ((byte) ((byte) ((byte) ((byte) ((i >> 18) | PsExtractor.VIDEO_STREAM_MASK)))));
            bArr4[i5 + 1] = (byte) ((byte) ((byte) ((byte) ((byte) (((i >> 12) & 63) | 128)))));
            int i7 = i5 + 3;
            bArr4[i5 + 2] = (byte) ((byte) ((byte) ((byte) ((byte) (((i >> 6) & 63) | 128)))));
            i2 = i5 + 4;
            bArr4[i7] = (byte) ((byte) ((byte) ((byte) ((byte) ((i & 63) | 128)))));
        } else {
            eyd3OXAZgV(i);
            throw null;
        }
        this._outPtr = i2;
    }

    /* renamed from: append  reason: collision with other method in class */
    public final Appendable m255append(char c) {
        write((int) c);
        return this;
    }

    public final void write(String str) {
        write(str, 0, str.length());
    }

    public final void write(String str, int i, int i2) {
        int i3;
        if (i2 >= 2) {
            if (this._surrogate > 0) {
                i2--;
                write(Wja3o2vx62(str.charAt(i)));
                i++;
            }
            int i4 = this._outPtr;
            byte[] bArr = this._outBuffer;
            int i5 = this._outBufferEnd;
            int i6 = i2 + r10;
            while (r10 < i6) {
                if (i4 >= i5) {
                    this._out.write(bArr, 0, i4);
                    i4 = 0;
                }
                int i7 = r10 + 1;
                char charAt = str.charAt(r10);
                if (charAt < 128) {
                    int i8 = i4 + 1;
                    bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) charAt))));
                    int i9 = i6 - i7;
                    int i10 = i5 - i8;
                    int i11 = i9 > i10 ? i10 : i9;
                    r10 = i7;
                    i4 = i8;
                    while (true) {
                        if (r10 >= i11 + i7) {
                            continue;
                            break;
                        }
                        int i12 = r10 + 1;
                        charAt = str.charAt(r10);
                        if (charAt >= 128) {
                            i7 = i12;
                            break;
                        }
                        bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) charAt))));
                        i4++;
                        r10 = i12;
                    }
                }
                if (charAt < 2048) {
                    int i13 = i4 + 1;
                    bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) ((charAt >> 6) | PsExtractor.AUDIO_STREAM)))));
                    i3 = i4 + 2;
                    bArr[i13] = (byte) ((byte) ((byte) ((byte) ((byte) ((charAt & '?') | 128)))));
                } else if (charAt < 55296 || charAt > 57343) {
                    bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) ((charAt >> 12) | 224)))));
                    bArr[i4 + 1] = (byte) ((byte) ((byte) ((byte) ((byte) (((charAt >> 6) & 63) | 128)))));
                    bArr[i4 + 2] = (byte) ((byte) ((byte) ((byte) ((byte) ((charAt & '?') | 128)))));
                    i3 = i4 + 3;
                } else if (charAt <= 56319) {
                    this._surrogate = charAt;
                    if (i7 >= i6) {
                        break;
                    }
                    r10 = i7 + 1;
                    int Wja3o2vx62 = Wja3o2vx62(str.charAt(i7));
                    if (Wja3o2vx62 <= 1114111) {
                        bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) ((Wja3o2vx62 >> 18) | PsExtractor.VIDEO_STREAM_MASK)))));
                        bArr[i4 + 1] = (byte) ((byte) ((byte) ((byte) ((byte) (((Wja3o2vx62 >> 12) & 63) | 128)))));
                        int i14 = i4 + 3;
                        bArr[i4 + 2] = (byte) ((byte) ((byte) ((byte) ((byte) (((Wja3o2vx62 >> 6) & 63) | 128)))));
                        i4 += 4;
                        bArr[i14] = (byte) ((byte) ((byte) ((byte) ((byte) ((Wja3o2vx62 & 63) | 128)))));
                    } else {
                        this._outPtr = i4;
                        eyd3OXAZgV(Wja3o2vx62);
                        throw null;
                    }
                } else {
                    this._outPtr = i4;
                    eyd3OXAZgV(charAt);
                    throw null;
                }
                r10 = i7;
            }
            this._outPtr = i4;
        } else if (i2 == 1) {
            write((int) str.charAt(i));
        }
    }

    public final void write(char[] cArr) {
        write(cArr, 0, cArr.length);
    }

    public final void write(char[] cArr, int i, int i2) {
        int i3;
        if (i2 >= 2) {
            if (this._surrogate > 0) {
                i2--;
                write(Wja3o2vx62(cArr[i]));
                i++;
            }
            int i4 = this._outPtr;
            byte[] bArr = this._outBuffer;
            int i5 = this._outBufferEnd;
            int i6 = i2 + r10;
            while (r10 < i6) {
                if (i4 >= i5) {
                    this._out.write(bArr, 0, i4);
                    i4 = 0;
                }
                int i7 = r10 + 1;
                char c = cArr[r10];
                if (c < 128) {
                    int i8 = i4 + 1;
                    bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) c))));
                    int i9 = i6 - i7;
                    int i10 = i5 - i8;
                    int i11 = i9 > i10 ? i10 : i9;
                    r10 = i7;
                    i4 = i8;
                    while (true) {
                        if (r10 >= i11 + i7) {
                            continue;
                            break;
                        }
                        int i12 = r10 + 1;
                        c = cArr[r10];
                        if (c >= 128) {
                            i7 = i12;
                            break;
                        }
                        bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) c))));
                        i4++;
                        r10 = i12;
                    }
                }
                if (c < 2048) {
                    int i13 = i4 + 1;
                    bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) ((c >> 6) | PsExtractor.AUDIO_STREAM)))));
                    i3 = i4 + 2;
                    bArr[i13] = (byte) ((byte) ((byte) ((byte) ((byte) ((c & '?') | 128)))));
                } else if (c < 55296 || c > 57343) {
                    bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) ((c >> 12) | 224)))));
                    bArr[i4 + 1] = (byte) ((byte) ((byte) ((byte) ((byte) (((c >> 6) & 63) | 128)))));
                    bArr[i4 + 2] = (byte) ((byte) ((byte) ((byte) ((byte) ((c & '?') | 128)))));
                    i3 = i4 + 3;
                } else if (c <= 56319) {
                    this._surrogate = c;
                    if (i7 >= i6) {
                        break;
                    }
                    r10 = i7 + 1;
                    int Wja3o2vx62 = Wja3o2vx62(cArr[i7]);
                    if (Wja3o2vx62 <= 1114111) {
                        bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) ((Wja3o2vx62 >> 18) | PsExtractor.VIDEO_STREAM_MASK)))));
                        bArr[i4 + 1] = (byte) ((byte) ((byte) ((byte) ((byte) (((Wja3o2vx62 >> 12) & 63) | 128)))));
                        int i14 = i4 + 3;
                        bArr[i4 + 2] = (byte) ((byte) ((byte) ((byte) ((byte) (((Wja3o2vx62 >> 6) & 63) | 128)))));
                        i4 += 4;
                        bArr[i14] = (byte) ((byte) ((byte) ((byte) ((byte) ((Wja3o2vx62 & 63) | 128)))));
                    } else {
                        this._outPtr = i4;
                        eyd3OXAZgV(Wja3o2vx62);
                        throw null;
                    }
                } else {
                    this._outPtr = i4;
                    eyd3OXAZgV(c);
                    throw null;
                }
                r10 = i7;
            }
            this._outPtr = i4;
        } else if (i2 == 1) {
            write((int) cArr[i]);
        }
    }
}
