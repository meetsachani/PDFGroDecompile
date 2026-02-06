package oOOO0O0O.o0OO0O0O;

import com.fasterxml.jackson.core.JsonGenerator$Feature;
import com.fasterxml.jackson.core.io.CharacterEscapes;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.OutputStream;
import oOOO0O0O.o0OO0O0.HISPj7KHQ7;
import oOOO0O0O.o0OO0O0.R7N8DF4OVS;
import oOOO0O0O.o0OO0O0.Wja3o2vx62;
import oOOO0O0O.o0OOooO0.C4492BsUTWEAMAI;
import oOOO0O0O.o0OOooO0.C4494HISPj7KHQ7;
import oOOO0O0O.o0OoOoO.C4738R7N8DF4OVS;
import oOOO0O0O.o0OoOoO.C4740cWbN6pumKk;
import okhttp3.internal.http2.Settings;

public final class cWbN6pumKk extends Wja3o2vx62 {
    private static final byte BYTE_0 = 48;
    private static final byte BYTE_BACKSLASH = 92;
    private static final byte BYTE_COLON = 58;
    private static final byte BYTE_COMMA = 44;
    private static final byte BYTE_LBRACKET = 91;
    private static final byte BYTE_LCURLY = 123;
    private static final byte BYTE_QUOTE = 34;
    private static final byte BYTE_RBRACKET = 93;
    private static final byte BYTE_RCURLY = 125;
    private static final byte BYTE_u = 117;
    private static final byte[] FALSE_BYTES = {102, 97, 108, 115, 101};
    private static final byte[] HEX_CHARS = HISPj7KHQ7.eyd3OXAZgV();
    private static final int MAX_BYTES_TO_BUFFER = 512;
    private static final byte[] NULL_BYTES = {110, BYTE_u, 108, 108};
    private static final byte[] TRUE_BYTES = {116, 114, BYTE_u, 101};
    public final int o000;
    public final boolean o0000oO0 = true;
    public char[] o0000oOO;
    public final int o0000oOo;
    public byte[] o0000oo0;
    public final int o0000ooO;
    public final OutputStream o000O000;
    public int o000OoO;

    public cWbN6pumKk(Wja3o2vx62 wja3o2vx62, int i, OutputStream outputStream) {
        super(wja3o2vx62, i);
        this.o000O000 = outputStream;
        if (wja3o2vx62.SJowARcXwM == null) {
            C4494HISPj7KHQ7 hISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7;
            byte[] HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7(1);
            wja3o2vx62.SJowARcXwM = HISPj7KHQ7;
            this.o0000oo0 = HISPj7KHQ7;
            int length = HISPj7KHQ7.length;
            this.o0000ooO = length;
            this.o000 = length >> 3;
            if (wja3o2vx62.Wja3o2vx62 == null) {
                char[] Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62(1, 0);
                wja3o2vx62.Wja3o2vx62 = Wja3o2vx62;
                this.o0000oOO = Wja3o2vx62;
                this.o0000oOo = Wja3o2vx62.length;
                if (OoooO00(JsonGenerator$Feature.ESCAPE_NON_ASCII)) {
                    this.o0000o0 = 127;
                    return;
                }
                return;
            }
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        throw new IllegalStateException("Trying to call same allocXxx() method second time");
    }

    public final void DxDJysLV5r() {
        if (this.o0000OOo.Wja3o2vx62()) {
            C4738R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            if (r7n8df4ovs != null) {
                r7n8df4ovs.writeEndArray(this, this.o0000OOo.HISPj7KHQ7 + 1);
            } else {
                if (this.o000OoO >= this.o0000ooO) {
                    o000oOoO();
                }
                byte[] bArr = this.o0000oo0;
                int i = this.o000OoO;
                this.o000OoO = i + 1;
                bArr[i] = (byte) ((byte) ((byte) ((byte) 93)));
            }
            this.o0000OOo = this.o0000OOo.cWbN6pumKk;
            return;
        }
        Wja3o2vx62("Current context not an ARRAY but ".concat(this.o0000OOo.HISPj7KHQ7()));
        throw null;
    }

    public final void OooO0O0(String str) {
        C4738R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        boolean z = this.o0000Oo0;
        int i = this.o0000oOo;
        int i2 = this.o000;
        int i3 = 0;
        int i4 = this.o0000ooO;
        if (r7n8df4ovs != null) {
            int BsUTWEAMAI = this.o0000OOo.BsUTWEAMAI(str);
            if (BsUTWEAMAI != 4) {
                if (BsUTWEAMAI == 1) {
                    this.o0000OO0.writeObjectEntrySeparator(this);
                } else {
                    this.o0000OO0.beforeObjectEntries(this);
                }
                if (z) {
                    o0000O0O(str, false);
                    return;
                }
                int length = str.length();
                if (length > i) {
                    o0000O0O(str, true);
                    return;
                }
                if (this.o000OoO >= i4) {
                    o000oOoO();
                }
                byte[] bArr = this.o0000oo0;
                int i5 = this.o000OoO;
                this.o000OoO = i5 + 1;
                byte b2 = (byte) ((byte) ((byte) ((byte) 34)));
                bArr[i5] = b2;
                str.getChars(0, length, this.o0000oOO, 0);
                if (length <= i2) {
                    if (this.o000OoO + length > i4) {
                        o000oOoO();
                    }
                    o0000O0(0, this.o0000oOO, length);
                } else {
                    char[] cArr = this.o0000oOO;
                    do {
                        int min = Math.min(i2, length);
                        if (this.o000OoO + min > i4) {
                            o000oOoO();
                        }
                        o0000O0(i3, cArr, min);
                        i3 += min;
                        length -= min;
                    } while (length > 0);
                }
                if (this.o000OoO >= i4) {
                    o000oOoO();
                }
                byte[] bArr2 = this.o0000oo0;
                int i6 = this.o000OoO;
                this.o000OoO = i6 + 1;
                bArr2[i6] = b2;
                return;
            }
            Wja3o2vx62("Can not write a field name, expecting a value");
            throw null;
        }
        int BsUTWEAMAI2 = this.o0000OOo.BsUTWEAMAI(str);
        if (BsUTWEAMAI2 != 4) {
            if (BsUTWEAMAI2 == 1) {
                if (this.o000OoO >= i4) {
                    o000oOoO();
                }
                byte[] bArr3 = this.o0000oo0;
                int i7 = this.o000OoO;
                this.o000OoO = i7 + 1;
                bArr3[i7] = (byte) ((byte) ((byte) ((byte) 44)));
            }
            if (z) {
                o0000O0O(str, false);
                return;
            }
            int length2 = str.length();
            if (length2 > i) {
                o0000O0O(str, true);
                return;
            }
            if (this.o000OoO >= i4) {
                o000oOoO();
            }
            byte[] bArr4 = this.o0000oo0;
            int i8 = this.o000OoO;
            int i9 = i8 + 1;
            this.o000OoO = i9;
            byte b3 = (byte) ((byte) ((byte) ((byte) 34)));
            bArr4[i8] = b3;
            if (length2 <= i2) {
                if (i9 + length2 > i4) {
                    o000oOoO();
                }
                o0000oO(0, length2, str);
            } else {
                do {
                    int min2 = Math.min(i2, length2);
                    if (this.o000OoO + min2 > i4) {
                        o000oOoO();
                    }
                    o0000oO(i3, min2, str);
                    i3 += min2;
                    length2 -= min2;
                } while (length2 > 0);
            }
            if (this.o000OoO >= i4) {
                o000oOoO();
            }
            byte[] bArr5 = this.o0000oo0;
            int i10 = this.o000OoO;
            this.o000OoO = i10 + 1;
            bArr5[i10] = b3;
            return;
        }
        Wja3o2vx62("Can not write a field name, expecting a value");
        throw null;
    }

    public final void OooO0oo() {
        o0OOO0o("write a null");
        o00000o0();
    }

    public final void OooOOO(double d) {
        if (this.o0000OO || ((Double.isNaN(d) || Double.isInfinite(d)) && JsonGenerator$Feature.QUOTE_NON_NUMERIC_NUMBERS.enabledIn(this.o0000OOO))) {
            Oooo0o(String.valueOf(d));
            return;
        }
        o0OOO0o("write a number");
        OooOo0o(String.valueOf(d));
    }

    public final void OooOOOo(long j) {
        o0OOO0o("write a number");
        boolean z = this.o0000OO;
        int i = this.o0000ooO;
        if (z) {
            if (this.o000OoO + 23 >= i) {
                o000oOoO();
            }
            byte[] bArr = this.o0000oo0;
            int i2 = this.o000OoO;
            int i3 = i2 + 1;
            this.o000OoO = i3;
            byte b2 = (byte) ((byte) ((byte) ((byte) 34)));
            bArr[i2] = b2;
            int BsUTWEAMAI = R7N8DF4OVS.BsUTWEAMAI(j, bArr, i3);
            byte[] bArr2 = this.o0000oo0;
            this.o000OoO = BsUTWEAMAI + 1;
            bArr2[BsUTWEAMAI] = b2;
            return;
        }
        if (this.o000OoO + 21 >= i) {
            o000oOoO();
        }
        this.o000OoO = R7N8DF4OVS.BsUTWEAMAI(j, this.o0000oo0, this.o000OoO);
    }

    public final void OooOOoo(char c) {
        if (this.o000OoO + 3 >= this.o0000ooO) {
            o000oOoO();
        }
        byte[] bArr = this.o0000oo0;
        if (c <= 127) {
            int i = this.o000OoO;
            this.o000OoO = i + 1;
            bArr[i] = (byte) ((byte) ((byte) ((byte) ((byte) c))));
        } else if (c < 2048) {
            int i2 = this.o000OoO;
            int i3 = i2 + 1;
            this.o000OoO = i3;
            bArr[i2] = (byte) ((byte) ((byte) ((byte) ((byte) ((c >> 6) | PsExtractor.AUDIO_STREAM)))));
            this.o000OoO = i2 + 2;
            bArr[i3] = (byte) ((byte) ((byte) ((byte) ((byte) ((c & '?') | 128)))));
        } else {
            o00ooo(c, 0, (char[]) null, 0);
        }
    }

    public final void OooOo0o(String str) {
        int length = str.length();
        int i = 0;
        while (length > 0) {
            char[] cArr = this.o0000oOO;
            int length2 = cArr.length;
            if (length < length2) {
                length2 = length;
            }
            int i2 = i + length2;
            str.getChars(i, i2, cArr, 0);
            Oooo000(cArr, length2);
            length -= length2;
            i = i2;
        }
    }

    public final void OooOoOO(C4740cWbN6pumKk cwbn6pumkk) {
        byte[] asUnquotedUTF8 = cwbn6pumkk.asUnquotedUTF8();
        if (asUnquotedUTF8.length > 0) {
            o0Oo0oo(asUnquotedUTF8);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0022, code lost:
        r1 = r2 + 1;
        r2 = r10[r2];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0026, code lost:
        if (r2 >= 2048) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0028, code lost:
        r6 = r9.o000OoO;
        r7 = r6 + 1;
        r9.o000OoO = r7;
        r0[r6] = (byte) ((byte) ((byte) ((byte) ((byte) ((r2 >> 6) | com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor.AUDIO_STREAM)))));
        r9.o000OoO = r6 + 2;
        r0[r7] = (byte) ((byte) ((byte) ((byte) ((byte) ((r2 & '?') | 128)))));
        r2 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0049, code lost:
        r2 = o00ooo(r2, r1, r10, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0072, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0074, code lost:
        if (r0 >= 2048) goto L_0x0098;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0076, code lost:
        r1 = r9.o0000oo0;
        r5 = r9.o000OoO;
        r6 = r5 + 1;
        r9.o000OoO = r6;
        r1[r5] = (byte) ((byte) ((byte) ((byte) ((byte) ((r0 >> 6) | com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor.AUDIO_STREAM)))));
        r9.o000OoO = r5 + 2;
        r1[r6] = (byte) ((byte) ((byte) ((byte) ((byte) ((r0 & '?') | 128)))));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0098, code lost:
        r2 = o00ooo(r0, r2, r10, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001d, code lost:
        if ((r9.o000OoO + 3) < r5) goto L_0x0022;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001f, code lost:
        o000oOoO();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo000(char[] r10, int r11) {
        /*
            r9 = this;
            int r0 = r11 + r11
            int r0 = r0 + r11
            int r1 = r9.o000OoO
            int r1 = r1 + r0
            r2 = 0
            r3 = 2048(0x800, float:2.87E-42)
            r4 = 128(0x80, float:1.794E-43)
            int r5 = r9.o0000ooO
            if (r1 <= r5) goto L_0x006a
            if (r5 >= r0) goto L_0x0067
            byte[] r0 = r9.o0000oo0
        L_0x0013:
            if (r2 >= r11) goto L_0x0066
        L_0x0015:
            char r1 = r10[r2]
            if (r1 < r4) goto L_0x004e
            int r1 = r9.o000OoO
            int r1 = r1 + 3
            if (r1 < r5) goto L_0x0022
            r9.o000oOoO()
        L_0x0022:
            int r1 = r2 + 1
            char r2 = r10[r2]
            if (r2 >= r3) goto L_0x0049
            int r6 = r9.o000OoO
            int r7 = r6 + 1
            r9.o000OoO = r7
            int r8 = r2 >> 6
            r8 = r8 | 192(0xc0, float:2.69E-43)
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            r0[r6] = r8
            int r6 = r6 + 2
            r9.o000OoO = r6
            r2 = r2 & 63
            r2 = r2 | r4
            byte r2 = (byte) r2
            byte r2 = (byte) r2
            byte r2 = (byte) r2
            byte r2 = (byte) r2
            byte r2 = (byte) r2
            r0[r7] = r2
            r2 = r1
            goto L_0x0013
        L_0x0049:
            int r2 = r9.o00ooo(r2, r1, r10, r11)
            goto L_0x0013
        L_0x004e:
            int r6 = r9.o000OoO
            if (r6 < r5) goto L_0x0055
            r9.o000oOoO()
        L_0x0055:
            int r6 = r9.o000OoO
            int r7 = r6 + 1
            r9.o000OoO = r7
            byte r1 = (byte) r1
            byte r1 = (byte) r1
            byte r1 = (byte) r1
            byte r1 = (byte) r1
            byte r1 = (byte) r1
            r0[r6] = r1
            int r2 = r2 + 1
            if (r2 < r11) goto L_0x0015
        L_0x0066:
            return
        L_0x0067:
            r9.o000oOoO()
        L_0x006a:
            if (r2 >= r11) goto L_0x00b0
        L_0x006c:
            char r0 = r10[r2]
            r1 = 127(0x7f, float:1.78E-43)
            if (r0 <= r1) goto L_0x009d
            int r2 = r2 + 1
            if (r0 >= r3) goto L_0x0098
            byte[] r1 = r9.o0000oo0
            int r5 = r9.o000OoO
            int r6 = r5 + 1
            r9.o000OoO = r6
            int r7 = r0 >> 6
            r7 = r7 | 192(0xc0, float:2.69E-43)
            byte r7 = (byte) r7
            byte r7 = (byte) r7
            byte r7 = (byte) r7
            byte r7 = (byte) r7
            byte r7 = (byte) r7
            r1[r5] = r7
            int r5 = r5 + 2
            r9.o000OoO = r5
            r0 = r0 & 63
            r0 = r0 | r4
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            r1[r6] = r0
            goto L_0x006a
        L_0x0098:
            int r2 = r9.o00ooo(r0, r2, r10, r11)
            goto L_0x006a
        L_0x009d:
            byte[] r1 = r9.o0000oo0
            int r5 = r9.o000OoO
            int r6 = r5 + 1
            r9.o000OoO = r6
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            r1[r5] = r0
            int r2 = r2 + 1
            if (r2 < r11) goto L_0x006c
        L_0x00b0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0O0O.cWbN6pumKk.Oooo000(char[], int):void");
    }

    public final void Oooo00O() {
        o0OOO0o("start an array");
        DxDJysLV5r dxDJysLV5r = this.o0000OOo;
        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r.eyd3OXAZgV;
        BsUTWEAMAI bsUTWEAMAI = null;
        if (dxDJysLV5r2 == null) {
            BsUTWEAMAI bsUTWEAMAI2 = dxDJysLV5r.BsUTWEAMAI;
            if (bsUTWEAMAI2 != null) {
                bsUTWEAMAI = new BsUTWEAMAI(bsUTWEAMAI2.o0000Oo0);
            }
            dxDJysLV5r2 = new DxDJysLV5r(1, dxDJysLV5r, bsUTWEAMAI);
            dxDJysLV5r.eyd3OXAZgV = dxDJysLV5r2;
        } else {
            dxDJysLV5r2.Wja3o2vx62 = 1;
            dxDJysLV5r2.HISPj7KHQ7 = -1;
            dxDJysLV5r2.DxDJysLV5r = null;
            dxDJysLV5r2.R7N8DF4OVS = false;
            BsUTWEAMAI bsUTWEAMAI3 = dxDJysLV5r2.BsUTWEAMAI;
            if (bsUTWEAMAI3 != null) {
                bsUTWEAMAI3.o0000OO = null;
                bsUTWEAMAI3.o0000OOO = null;
                bsUTWEAMAI3.o0000OOo = null;
            }
        }
        this.o0000OOo = dxDJysLV5r2;
        C4738R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.writeStartArray(this);
            return;
        }
        if (this.o000OoO >= this.o0000ooO) {
            o000oOoO();
        }
        byte[] bArr = this.o0000oo0;
        int i = this.o000OoO;
        this.o000OoO = i + 1;
        bArr[i] = (byte) ((byte) ((byte) ((byte) 91)));
    }

    public final void Oooo0o(String str) {
        o0OOO0o("write a string");
        if (str == null) {
            o00000o0();
            return;
        }
        int length = str.length();
        if (length > this.o000) {
            o0000O0O(str, true);
            return;
        }
        int i = this.o000OoO + length;
        int i2 = this.o0000ooO;
        if (i >= i2) {
            o000oOoO();
        }
        byte[] bArr = this.o0000oo0;
        int i3 = this.o000OoO;
        this.o000OoO = i3 + 1;
        byte b2 = (byte) ((byte) ((byte) ((byte) 34)));
        bArr[i3] = b2;
        o0000oO(0, length, str);
        if (this.o000OoO >= i2) {
            o000oOoO();
        }
        byte[] bArr2 = this.o0000oo0;
        int i4 = this.o000OoO;
        this.o000OoO = i4 + 1;
        bArr2[i4] = b2;
    }

    public final void Oooo0o0() {
        o0OOO0o("start an object");
        DxDJysLV5r dxDJysLV5r = this.o0000OOo;
        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r.eyd3OXAZgV;
        BsUTWEAMAI bsUTWEAMAI = null;
        if (dxDJysLV5r2 == null) {
            BsUTWEAMAI bsUTWEAMAI2 = dxDJysLV5r.BsUTWEAMAI;
            if (bsUTWEAMAI2 != null) {
                bsUTWEAMAI = new BsUTWEAMAI(bsUTWEAMAI2.o0000Oo0);
            }
            dxDJysLV5r2 = new DxDJysLV5r(2, dxDJysLV5r, bsUTWEAMAI);
            dxDJysLV5r.eyd3OXAZgV = dxDJysLV5r2;
        } else {
            dxDJysLV5r2.Wja3o2vx62 = 2;
            dxDJysLV5r2.HISPj7KHQ7 = -1;
            dxDJysLV5r2.DxDJysLV5r = null;
            dxDJysLV5r2.R7N8DF4OVS = false;
            BsUTWEAMAI bsUTWEAMAI3 = dxDJysLV5r2.BsUTWEAMAI;
            if (bsUTWEAMAI3 != null) {
                bsUTWEAMAI3.o0000OO = null;
                bsUTWEAMAI3.o0000OOO = null;
                bsUTWEAMAI3.o0000OOo = null;
            }
        }
        this.o0000OOo = dxDJysLV5r2;
        C4738R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.writeStartObject(this);
            return;
        }
        if (this.o000OoO >= this.o0000ooO) {
            o000oOoO();
        }
        byte[] bArr = this.o0000oo0;
        int i = this.o000OoO;
        this.o000OoO = i + 1;
        bArr[i] = (byte) ((byte) ((byte) ((byte) Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE)));
    }

    public final int OoooOoO(int i, int i2) {
        byte[] bArr = this.o0000oo0;
        if (i < 55296 || i > 57343) {
            bArr[i2] = (byte) ((byte) ((byte) ((byte) ((byte) ((i >> 12) | 224)))));
            bArr[i2 + 1] = (byte) ((byte) ((byte) ((byte) ((byte) (((i >> 6) & 63) | 128)))));
            bArr[i2 + 2] = (byte) ((byte) ((byte) ((byte) ((byte) ((i & 63) | 128)))));
            return i2 + 3;
        }
        bArr[i2] = (byte) ((byte) ((byte) ((byte) 92)));
        bArr[i2 + 1] = (byte) ((byte) ((byte) ((byte) 117)));
        byte[] bArr2 = HEX_CHARS;
        bArr[i2 + 2] = (byte) ((byte) ((byte) ((byte) bArr2[(i >> 12) & 15])));
        bArr[i2 + 3] = (byte) ((byte) ((byte) ((byte) bArr2[(i >> 8) & 15])));
        int i3 = i2 + 5;
        bArr[i2 + 4] = (byte) ((byte) ((byte) ((byte) bArr2[(i >> 4) & 15])));
        int i4 = i2 + 6;
        bArr[i3] = (byte) ((byte) ((byte) ((byte) bArr2[i & 15])));
        return i4;
    }

    public final void OyIbF7L6XB() {
        if (this.o0000OOo.eyd3OXAZgV()) {
            C4738R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            if (r7n8df4ovs != null) {
                r7n8df4ovs.writeEndObject(this, this.o0000OOo.HISPj7KHQ7 + 1);
            } else {
                if (this.o000OoO >= this.o0000ooO) {
                    o000oOoO();
                }
                byte[] bArr = this.o0000oo0;
                int i = this.o000OoO;
                this.o000OoO = i + 1;
                bArr[i] = (byte) ((byte) ((byte) ((byte) Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE)));
            }
            this.o0000OOo = this.o0000OOo.cWbN6pumKk;
            return;
        }
        Wja3o2vx62("Current context not an object but ".concat(this.o0000OOo.HISPj7KHQ7()));
        throw null;
    }

    public final void close() {
        if (this.o0000oo0 != null && OoooO00(JsonGenerator$Feature.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                DxDJysLV5r dxDJysLV5r = this.o0000OOo;
                if (!dxDJysLV5r.Wja3o2vx62()) {
                    if (!dxDJysLV5r.eyd3OXAZgV()) {
                        break;
                    }
                    OyIbF7L6XB();
                } else {
                    DxDJysLV5r();
                }
            }
        }
        o000oOoO();
        this.o000OoO = 0;
        Wja3o2vx62 wja3o2vx62 = this.o0000OoO;
        OutputStream outputStream = this.o000O000;
        if (outputStream != null) {
            if (wja3o2vx62.DxDJysLV5r || OoooO00(JsonGenerator$Feature.AUTO_CLOSE_TARGET)) {
                outputStream.close();
            } else if (OoooO00(JsonGenerator$Feature.FLUSH_PASSED_TO_STREAM)) {
                outputStream.flush();
            }
        }
        byte[] bArr = this.o0000oo0;
        if (bArr != null && this.o0000oO0) {
            this.o0000oo0 = null;
            byte[] bArr2 = wja3o2vx62.SJowARcXwM;
            if (bArr == bArr2 || bArr.length > bArr2.length) {
                wja3o2vx62.SJowARcXwM = null;
                wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7[1] = bArr;
            } else {
                throw new IllegalArgumentException("Trying to release buffer not owned by the context");
            }
        }
        char[] cArr = this.o0000oOO;
        if (cArr != null) {
            this.o0000oOO = null;
            char[] cArr2 = wja3o2vx62.Wja3o2vx62;
            if (cArr == cArr2 || cArr.length > cArr2.length) {
                wja3o2vx62.Wja3o2vx62 = null;
                wja3o2vx62.HISPj7KHQ7.Wja3o2vx62[1] = cArr;
                return;
            }
            throw new IllegalArgumentException("Trying to release buffer not owned by the context");
        }
    }

    public final void eyd3OXAZgV(boolean z) {
        o0OOO0o("write a boolean value");
        if (this.o000OoO + 5 >= this.o0000ooO) {
            o000oOoO();
        }
        byte[] bArr = z ? TRUE_BYTES : FALSE_BYTES;
        int length = bArr.length;
        System.arraycopy(bArr, 0, this.o0000oo0, this.o000OoO, length);
        this.o000OoO += length;
    }

    public final void flush() {
        o000oOoO();
        OutputStream outputStream = this.o000O000;
        if (outputStream != null && OoooO00(JsonGenerator$Feature.FLUSH_PASSED_TO_STREAM)) {
            outputStream.flush();
        }
    }

    public final int o000000(int i, int i2) {
        int i3;
        byte[] bArr = this.o0000oo0;
        bArr[i2] = (byte) ((byte) ((byte) ((byte) 92)));
        int i4 = i2 + 2;
        bArr[i2 + 1] = (byte) ((byte) ((byte) ((byte) 117)));
        if (i > 255) {
            int i5 = i >> 8;
            int i6 = i2 + 3;
            byte[] bArr2 = HEX_CHARS;
            bArr[i4] = (byte) ((byte) ((byte) ((byte) bArr2[(i5 & 255) >> 4])));
            i3 = i2 + 4;
            bArr[i6] = (byte) ((byte) ((byte) ((byte) bArr2[i5 & 15])));
            i &= 255;
        } else {
            int i7 = i2 + 3;
            byte b2 = (byte) ((byte) ((byte) ((byte) 48)));
            bArr[i4] = b2;
            i3 = i2 + 4;
            bArr[i7] = b2;
        }
        byte[] bArr3 = HEX_CHARS;
        bArr[i3] = (byte) ((byte) ((byte) ((byte) bArr3[i >> 4])));
        bArr[i3 + 1] = (byte) ((byte) ((byte) ((byte) bArr3[i & 15])));
        return i3 + 2;
    }

    public final void o00000o0() {
        if (this.o000OoO + 4 >= this.o0000ooO) {
            o000oOoO();
        }
        System.arraycopy(NULL_BYTES, 0, this.o0000oo0, this.o000OoO, 4);
        this.o000OoO += 4;
    }

    public final void o0000O0(int i, char[] cArr, int i2) {
        C4740cWbN6pumKk cwbn6pumkk;
        int o0O0O00;
        char c;
        int i3 = i2 + i;
        int i4 = this.o000OoO;
        byte[] bArr = this.o0000oo0;
        int[] iArr = this.o0000o0O;
        while (i < i3 && (c = cArr[i]) <= 127 && iArr[c] == 0) {
            bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) c))));
            i++;
            i4++;
        }
        this.o000OoO = i4;
        if (i < i3) {
            CharacterEscapes characterEscapes = this.o0000Oo;
            int i5 = this.o0000ooO;
            if (characterEscapes != null) {
                if (((i3 - i) * 6) + i4 > i5) {
                    o000oOoO();
                }
                int i6 = this.o000OoO;
                byte[] bArr2 = this.o0000oo0;
                int[] iArr2 = this.o0000o0O;
                int i7 = this.o0000o0;
                if (i7 <= 0) {
                    i7 = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
                }
                CharacterEscapes characterEscapes2 = this.o0000Oo;
                while (i < i3) {
                    int i8 = i + 1;
                    char c2 = cArr[i];
                    if (c2 <= 127) {
                        int i9 = iArr2[c2];
                        if (i9 == 0) {
                            bArr2[i6] = (byte) ((byte) ((byte) ((byte) ((byte) c2))));
                            i6++;
                        } else if (i9 > 0) {
                            int i10 = i6 + 1;
                            bArr2[i6] = (byte) ((byte) ((byte) ((byte) 92)));
                            i6 += 2;
                            bArr2[i10] = (byte) ((byte) ((byte) ((byte) ((byte) i9))));
                        } else if (i9 == -2) {
                            cwbn6pumkk = characterEscapes2.getEscapeSequence(c2);
                            if (cwbn6pumkk == null) {
                                Wja3o2vx62("Invalid custom escape definitions; custom escape not found for character code 0x" + Integer.toHexString(c2) + ", although was supposed to have one");
                                throw null;
                            }
                            o0O0O00 = o0O0O00(bArr2, i6, cwbn6pumkk, i3 - i8);
                            i6 = o0O0O00;
                        }
                        i = i8;
                    } else if (c2 <= i7) {
                        cwbn6pumkk = characterEscapes2.getEscapeSequence(c2);
                        if (cwbn6pumkk == null) {
                            if (c2 <= 2047) {
                                int i11 = i6 + 1;
                                bArr2[i6] = (byte) ((byte) ((byte) ((byte) ((byte) ((c2 >> 6) | PsExtractor.AUDIO_STREAM)))));
                                i6 += 2;
                                bArr2[i11] = (byte) ((byte) ((byte) ((byte) ((byte) ((c2 & '?') | 128)))));
                                i = i8;
                            } else {
                                o0O0O00 = OoooOoO(c2, i6);
                                i6 = o0O0O00;
                                i = i8;
                            }
                        }
                        o0O0O00 = o0O0O00(bArr2, i6, cwbn6pumkk, i3 - i8);
                        i6 = o0O0O00;
                        i = i8;
                    }
                    o0O0O00 = o000000(c2, i6);
                    i6 = o0O0O00;
                    i = i8;
                }
                this.o000OoO = i6;
            } else if (this.o0000o0 == 0) {
                if (((i3 - i) * 6) + i4 > i5) {
                    o000oOoO();
                }
                int i12 = this.o000OoO;
                byte[] bArr3 = this.o0000oo0;
                int[] iArr3 = this.o0000o0O;
                while (i < i3) {
                    char c3 = cArr[i];
                    if (c3 <= 127) {
                        int i13 = iArr3[c3];
                        if (i13 == 0) {
                            bArr3[i12] = (byte) ((byte) ((byte) ((byte) ((byte) c3))));
                            i12++;
                        } else if (i13 > 0) {
                            int i14 = i12 + 1;
                            bArr3[i12] = (byte) ((byte) ((byte) ((byte) 92)));
                            i12 += 2;
                            bArr3[i14] = (byte) ((byte) ((byte) ((byte) ((byte) i13))));
                        } else {
                            i12 = o000000(c3, i12);
                        }
                    } else if (c3 <= 2047) {
                        int i15 = i12 + 1;
                        bArr3[i12] = (byte) ((byte) ((byte) ((byte) ((byte) ((c3 >> 6) | PsExtractor.AUDIO_STREAM)))));
                        i12 += 2;
                        bArr3[i15] = (byte) ((byte) ((byte) ((byte) ((byte) ((c3 & '?') | 128)))));
                    } else {
                        i12 = OoooOoO(c3, i12);
                    }
                    i++;
                }
                this.o000OoO = i12;
            } else {
                if (((i3 - i) * 6) + i4 > i5) {
                    o000oOoO();
                }
                int i16 = this.o000OoO;
                byte[] bArr4 = this.o0000oo0;
                int[] iArr4 = this.o0000o0O;
                int i17 = this.o0000o0;
                while (i < i3) {
                    char c4 = cArr[i];
                    if (c4 <= 127) {
                        int i18 = iArr4[c4];
                        if (i18 == 0) {
                            bArr4[i16] = (byte) ((byte) ((byte) ((byte) ((byte) c4))));
                            i16++;
                        } else if (i18 > 0) {
                            int i19 = i16 + 1;
                            bArr4[i16] = (byte) ((byte) ((byte) ((byte) 92)));
                            i16 += 2;
                            bArr4[i19] = (byte) ((byte) ((byte) ((byte) ((byte) i18))));
                        }
                        i++;
                    } else if (c4 <= i17) {
                        if (c4 <= 2047) {
                            int i20 = i16 + 1;
                            bArr4[i16] = (byte) ((byte) ((byte) ((byte) ((byte) ((c4 >> 6) | PsExtractor.AUDIO_STREAM)))));
                            i16 += 2;
                            bArr4[i20] = (byte) ((byte) ((byte) ((byte) ((byte) ((c4 & '?') | 128)))));
                        } else {
                            i16 = OoooOoO(c4, i16);
                        }
                        i++;
                    }
                    i16 = o000000(c4, i16);
                    i++;
                }
                this.o000OoO = i16;
            }
        }
    }

    public final void o0000O0O(String str, boolean z) {
        int i = this.o0000ooO;
        if (z) {
            if (this.o000OoO >= i) {
                o000oOoO();
            }
            byte[] bArr = this.o0000oo0;
            int i2 = this.o000OoO;
            this.o000OoO = i2 + 1;
            bArr[i2] = (byte) ((byte) ((byte) ((byte) 34)));
        }
        int length = str.length();
        int i3 = 0;
        while (length > 0) {
            int min = Math.min(this.o000, length);
            if (this.o000OoO + min > i) {
                o000oOoO();
            }
            o0000oO(i3, min, str);
            i3 += min;
            length -= min;
        }
        if (z) {
            if (this.o000OoO >= i) {
                o000oOoO();
            }
            byte[] bArr2 = this.o0000oo0;
            int i4 = this.o000OoO;
            this.o000OoO = i4 + 1;
            bArr2[i4] = (byte) ((byte) ((byte) ((byte) 34)));
        }
    }

    public final void o0000oO(int i, int i2, String str) {
        C4740cWbN6pumKk cwbn6pumkk;
        int o0O0O00;
        char charAt;
        int i3 = i2 + i;
        int i4 = this.o000OoO;
        byte[] bArr = this.o0000oo0;
        int[] iArr = this.o0000o0O;
        while (i < i3 && (charAt = str.charAt(i)) <= 127 && iArr[charAt] == 0) {
            bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) charAt))));
            i++;
            i4++;
        }
        this.o000OoO = i4;
        if (i < i3) {
            CharacterEscapes characterEscapes = this.o0000Oo;
            int i5 = this.o0000ooO;
            if (characterEscapes != null) {
                if (((i3 - i) * 6) + i4 > i5) {
                    o000oOoO();
                }
                int i6 = this.o000OoO;
                byte[] bArr2 = this.o0000oo0;
                int[] iArr2 = this.o0000o0O;
                int i7 = this.o0000o0;
                if (i7 <= 0) {
                    i7 = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
                }
                CharacterEscapes characterEscapes2 = this.o0000Oo;
                while (i < i3) {
                    int i8 = i + 1;
                    char charAt2 = str.charAt(i);
                    if (charAt2 <= 127) {
                        int i9 = iArr2[charAt2];
                        if (i9 == 0) {
                            bArr2[i6] = (byte) ((byte) ((byte) ((byte) ((byte) charAt2))));
                            i6++;
                        } else if (i9 > 0) {
                            int i10 = i6 + 1;
                            bArr2[i6] = (byte) ((byte) ((byte) ((byte) 92)));
                            i6 += 2;
                            bArr2[i10] = (byte) ((byte) ((byte) ((byte) ((byte) i9))));
                        } else if (i9 == -2) {
                            cwbn6pumkk = characterEscapes2.getEscapeSequence(charAt2);
                            if (cwbn6pumkk == null) {
                                Wja3o2vx62("Invalid custom escape definitions; custom escape not found for character code 0x" + Integer.toHexString(charAt2) + ", although was supposed to have one");
                                throw null;
                            }
                            o0O0O00 = o0O0O00(bArr2, i6, cwbn6pumkk, i3 - i8);
                            i6 = o0O0O00;
                        }
                        i = i8;
                    } else if (charAt2 <= i7) {
                        cwbn6pumkk = characterEscapes2.getEscapeSequence(charAt2);
                        if (cwbn6pumkk == null) {
                            if (charAt2 <= 2047) {
                                int i11 = i6 + 1;
                                bArr2[i6] = (byte) ((byte) ((byte) ((byte) ((byte) ((charAt2 >> 6) | PsExtractor.AUDIO_STREAM)))));
                                i6 += 2;
                                bArr2[i11] = (byte) ((byte) ((byte) ((byte) ((byte) ((charAt2 & '?') | 128)))));
                                i = i8;
                            } else {
                                o0O0O00 = OoooOoO(charAt2, i6);
                                i6 = o0O0O00;
                                i = i8;
                            }
                        }
                        o0O0O00 = o0O0O00(bArr2, i6, cwbn6pumkk, i3 - i8);
                        i6 = o0O0O00;
                        i = i8;
                    }
                    o0O0O00 = o000000(charAt2, i6);
                    i6 = o0O0O00;
                    i = i8;
                }
                this.o000OoO = i6;
            } else if (this.o0000o0 == 0) {
                if (((i3 - i) * 6) + i4 > i5) {
                    o000oOoO();
                }
                int i12 = this.o000OoO;
                byte[] bArr3 = this.o0000oo0;
                int[] iArr3 = this.o0000o0O;
                while (i < i3) {
                    char charAt3 = str.charAt(i);
                    if (charAt3 <= 127) {
                        int i13 = iArr3[charAt3];
                        if (i13 == 0) {
                            bArr3[i12] = (byte) ((byte) ((byte) ((byte) ((byte) charAt3))));
                            i12++;
                        } else if (i13 > 0) {
                            int i14 = i12 + 1;
                            bArr3[i12] = (byte) ((byte) ((byte) ((byte) 92)));
                            i12 += 2;
                            bArr3[i14] = (byte) ((byte) ((byte) ((byte) ((byte) i13))));
                        } else {
                            i12 = o000000(charAt3, i12);
                        }
                    } else if (charAt3 <= 2047) {
                        int i15 = i12 + 1;
                        bArr3[i12] = (byte) ((byte) ((byte) ((byte) ((byte) ((charAt3 >> 6) | PsExtractor.AUDIO_STREAM)))));
                        i12 += 2;
                        bArr3[i15] = (byte) ((byte) ((byte) ((byte) ((byte) ((charAt3 & '?') | 128)))));
                    } else {
                        i12 = OoooOoO(charAt3, i12);
                    }
                    i++;
                }
                this.o000OoO = i12;
            } else {
                if (((i3 - i) * 6) + i4 > i5) {
                    o000oOoO();
                }
                int i16 = this.o000OoO;
                byte[] bArr4 = this.o0000oo0;
                int[] iArr4 = this.o0000o0O;
                int i17 = this.o0000o0;
                while (i < i3) {
                    char charAt4 = str.charAt(i);
                    if (charAt4 <= 127) {
                        int i18 = iArr4[charAt4];
                        if (i18 == 0) {
                            bArr4[i16] = (byte) ((byte) ((byte) ((byte) ((byte) charAt4))));
                            i16++;
                        } else if (i18 > 0) {
                            int i19 = i16 + 1;
                            bArr4[i16] = (byte) ((byte) ((byte) ((byte) 92)));
                            i16 += 2;
                            bArr4[i19] = (byte) ((byte) ((byte) ((byte) ((byte) i18))));
                        }
                        i++;
                    } else if (charAt4 <= i17) {
                        if (charAt4 <= 2047) {
                            int i20 = i16 + 1;
                            bArr4[i16] = (byte) ((byte) ((byte) ((byte) ((byte) ((charAt4 >> 6) | PsExtractor.AUDIO_STREAM)))));
                            i16 += 2;
                            bArr4[i20] = (byte) ((byte) ((byte) ((byte) ((byte) ((charAt4 & '?') | 128)))));
                        } else {
                            i16 = OoooOoO(charAt4, i16);
                        }
                        i++;
                    }
                    i16 = o000000(charAt4, i16);
                    i++;
                }
                this.o000OoO = i16;
            }
        }
    }

    public final void o000oOoO() {
        int i = this.o000OoO;
        if (i > 0) {
            this.o000OoO = 0;
            this.o000O000.write(this.o0000oo0, 0, i);
        }
    }

    public final int o00ooo(int i, int i2, char[] cArr, int i3) {
        if (i < 55296 || i > 57343) {
            byte[] bArr = this.o0000oo0;
            int i4 = this.o000OoO;
            int i5 = i4 + 1;
            this.o000OoO = i5;
            bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) ((i >> 12) | 224)))));
            int i6 = i4 + 2;
            this.o000OoO = i6;
            bArr[i5] = (byte) ((byte) ((byte) ((byte) ((byte) (((i >> 6) & 63) | 128)))));
            this.o000OoO = i4 + 3;
            bArr[i6] = (byte) ((byte) ((byte) ((byte) ((byte) ((i & 63) | 128)))));
            return i2;
        } else if (i2 >= i3 || cArr == null) {
            Wja3o2vx62("Split surrogate on writeRaw() input (last character)");
            throw null;
        } else {
            char c = cArr[i2];
            if (c < 56320 || c > 57343) {
                Wja3o2vx62("Incomplete surrogate pair: first char 0x" + Integer.toHexString(i) + ", second 0x" + Integer.toHexString(c));
                throw null;
            }
            int i7 = (c - 56320) + ((i - 55296) << 10) + 65536;
            if (this.o000OoO + 4 > this.o0000ooO) {
                o000oOoO();
            }
            byte[] bArr2 = this.o0000oo0;
            int i8 = this.o000OoO;
            int i9 = i8 + 1;
            this.o000OoO = i9;
            bArr2[i8] = (byte) ((byte) ((byte) ((byte) ((byte) ((i7 >> 18) | PsExtractor.VIDEO_STREAM_MASK)))));
            int i10 = i8 + 2;
            this.o000OoO = i10;
            bArr2[i9] = (byte) ((byte) ((byte) ((byte) ((byte) (((i7 >> 12) & 63) | 128)))));
            int i11 = i8 + 3;
            this.o000OoO = i11;
            bArr2[i10] = (byte) ((byte) ((byte) ((byte) ((byte) (((i7 >> 6) & 63) | 128)))));
            this.o000OoO = i8 + 4;
            bArr2[i11] = (byte) ((byte) ((byte) ((byte) ((byte) ((i7 & 63) | 128)))));
            return i2 + 1;
        }
    }

    public final int o0O0O00(byte[] bArr, int i, C4740cWbN6pumKk cwbn6pumkk, int i2) {
        byte[] asUnquotedUTF8 = cwbn6pumkk.asUnquotedUTF8();
        int length = asUnquotedUTF8.length;
        if (length > 6) {
            int length2 = asUnquotedUTF8.length;
            int i3 = i + length2;
            int i4 = this.o0000ooO;
            if (i3 > i4) {
                this.o000OoO = i;
                o000oOoO();
                int i5 = this.o000OoO;
                if (length2 > bArr.length) {
                    this.o000O000.write(asUnquotedUTF8, 0, length2);
                    return i5;
                }
                System.arraycopy(asUnquotedUTF8, 0, bArr, i5, length2);
                i = i5 + length2;
            }
            if ((i2 * 6) + i <= i4) {
                return i;
            }
            o000oOoO();
            return this.o000OoO;
        }
        System.arraycopy(asUnquotedUTF8, 0, bArr, i, length);
        return i + length;
    }

    public final void o0OOO0o(String str) {
        int i;
        C4740cWbN6pumKk cwbn6pumkk;
        int R7N8DF4OVS = this.o0000OOo.R7N8DF4OVS();
        if (R7N8DF4OVS != 5) {
            C4738R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            if (r7n8df4ovs == null) {
                if (R7N8DF4OVS == 1) {
                    i = 44;
                } else if (R7N8DF4OVS == 2) {
                    i = 58;
                } else if (R7N8DF4OVS == 3 && (cwbn6pumkk = this.o0000o0o) != null) {
                    byte[] asUnquotedUTF8 = cwbn6pumkk.asUnquotedUTF8();
                    if (asUnquotedUTF8.length > 0) {
                        o0Oo0oo(asUnquotedUTF8);
                        return;
                    }
                    return;
                } else {
                    return;
                }
                if (this.o000OoO >= this.o0000ooO) {
                    o000oOoO();
                }
                byte[] bArr = this.o0000oo0;
                int i2 = this.o000OoO;
                bArr[i2] = (byte) ((byte) ((byte) ((byte) i)));
                this.o000OoO = i2 + 1;
            } else if (R7N8DF4OVS != 0) {
                if (R7N8DF4OVS == 1) {
                    r7n8df4ovs.writeArrayValueSeparator(this);
                } else if (R7N8DF4OVS == 2) {
                    r7n8df4ovs.writeObjectFieldValueSeparator(this);
                } else if (R7N8DF4OVS == 3) {
                    r7n8df4ovs.writeRootValueSeparator(this);
                } else {
                    C4492BsUTWEAMAI.eyd3OXAZgV();
                    throw null;
                }
            } else if (this.o0000OOo.Wja3o2vx62()) {
                this.o0000OO0.beforeArrayValues(this);
            } else if (this.o0000OOo.eyd3OXAZgV()) {
                this.o0000OO0.beforeObjectEntries(this);
            }
        } else {
            Wja3o2vx62("Can not " + str + ", expecting field name");
            throw null;
        }
    }

    public final void o0Oo0oo(byte[] bArr) {
        int length = bArr.length;
        if (this.o000OoO + length > this.o0000ooO) {
            o000oOoO();
            if (length > 512) {
                this.o000O000.write(bArr, 0, length);
                return;
            }
        }
        System.arraycopy(bArr, 0, this.o0000oo0, this.o000OoO, length);
        this.o000OoO += length;
    }
}
