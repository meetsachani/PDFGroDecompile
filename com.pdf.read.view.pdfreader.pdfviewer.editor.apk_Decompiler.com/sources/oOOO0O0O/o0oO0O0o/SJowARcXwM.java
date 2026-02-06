package oOOO0O0O.o0OO0O0O;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser$Feature;
import com.fasterxml.jackson.core.JsonToken;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import oOOO0O0O.o0OO00o.C3960Wja3o2vx62;
import oOOO0O0O.o0OO0O0.HISPj7KHQ7;
import oOOO0O0O.o0OO0OoO.Wja3o2vx62;
import oOOO0O0O.o0OOooO0.C4493DxDJysLV5r;
import oOOO0O0O.o0OOooO0.C4495Wja3o2vx62;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;

public final class SJowARcXwM extends C3960Wja3o2vx62 {
    private static final int[] _icUTF8 = HISPj7KHQ7.OyIbF7L6XB();
    public static final int[] o000O = HISPj7KHQ7.cWbN6pumKk();
    private int _quad1;
    public InputStream o000O0O0;
    public final boolean o000O0Oo;
    public int[] o000O0o0 = new int[16];
    public final Wja3o2vx62 o000O0oO;
    public boolean o000O0oo;
    public byte[] o000OO0O;

    public SJowARcXwM(oOOO0O0O.o0OO0O0.Wja3o2vx62 wja3o2vx62, int i, InputStream inputStream, Wja3o2vx62 wja3o2vx622, byte[] bArr, int i2, int i3, boolean z) {
        super(wja3o2vx62, i);
        this.o000O0O0 = inputStream;
        this.o000O0oO = wja3o2vx622;
        this.o000OO0O = bArr;
        this.o0000o0 = i2;
        this.o0000OoO = i3;
        this.o0000Oo = i2;
        this.o0000OOo = (long) (-i2);
        this.o000O0Oo = z;
    }

    public static int[] o000O0o0(int i, int[] iArr) {
        return iArr == null ? new int[i] : Arrays.copyOf(iArr, iArr.length + i);
    }

    public static final int o000O0oo(int i, int i2) {
        return i2 == 4 ? i : i | (-1 << (i2 << 3));
    }

    public final String DxDJysLV5r() {
        int i;
        JsonToken jsonToken = this.o0000OO;
        JsonToken jsonToken2 = JsonToken.VALUE_STRING;
        C4493DxDJysLV5r dxDJysLV5r = this.o000O0o;
        if (jsonToken == jsonToken2) {
            if (this.o000O0oo) {
                this.o000O0oo = false;
                int i2 = this.o0000o0;
                if (i2 >= this.o0000OoO) {
                    o00ooo();
                    i2 = this.o0000o0;
                }
                char[] R7N8DF4OVS = dxDJysLV5r.R7N8DF4OVS();
                int[] iArr = _icUTF8;
                int min = Math.min(this.o0000OoO, R7N8DF4OVS.length + i2);
                byte[] bArr = this.o000OO0O;
                int i3 = 0;
                while (true) {
                    if (i2 >= min) {
                        break;
                    }
                    byte b2 = bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                    if (iArr[b2] == 0) {
                        i2++;
                        R7N8DF4OVS[i] = (char) ((char) ((char) ((char) ((char) b2))));
                        i3 = i + 1;
                    } else if (b2 == 34) {
                        this.o0000o0 = i2 + 1;
                        return dxDJysLV5r.OooO(i);
                    }
                }
                this.o0000o0 = i2;
                int[] iArr2 = _icUTF8;
                byte[] bArr2 = this.o000OO0O;
                while (true) {
                    int i4 = this.o0000o0;
                    if (i4 >= this.o0000OoO) {
                        o00ooo();
                        i4 = this.o0000o0;
                    }
                    if (i >= R7N8DF4OVS.length) {
                        R7N8DF4OVS = dxDJysLV5r.OyIbF7L6XB();
                        i = 0;
                    }
                    int min2 = Math.min(this.o0000OoO, (R7N8DF4OVS.length - i) + i4);
                    while (true) {
                        if (i4 >= min2) {
                            this.o0000o0 = i4;
                            break;
                        }
                        int i5 = i4 + 1;
                        int i6 = bArr2[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        int i7 = iArr2[i6];
                        if (i7 != 0) {
                            this.o0000o0 = i5;
                            if (i6 == 34) {
                                dxDJysLV5r.OooOO0(i);
                                return dxDJysLV5r.BsUTWEAMAI();
                            }
                            if (i7 == 1) {
                                i6 = o0000oO();
                            } else if (i7 == 2) {
                                i6 = o0000O0(i6);
                            } else if (i7 == 3) {
                                i6 = this.o0000OoO - i5 >= 2 ? o000OO(i6) : o0000O0O(i6);
                            } else if (i7 == 4) {
                                int o0000O = o0000O(i6);
                                int i8 = i + 1;
                                R7N8DF4OVS[i] = (char) ((char) ((char) ((char) ((char) ((o0000O >> 10) | 55296)))));
                                if (i8 >= R7N8DF4OVS.length) {
                                    R7N8DF4OVS = dxDJysLV5r.OyIbF7L6XB();
                                    i = 0;
                                } else {
                                    i = i8;
                                }
                                i6 = (o0000O & IronSourceError.ERROR_RV_SHOW_CALLED_WRONG_STATE) | 56320;
                            } else if (i6 < 32) {
                                Oooo00O(i6, "string value");
                            } else {
                                o0000o0(i6);
                                throw null;
                            }
                            if (i >= R7N8DF4OVS.length) {
                                R7N8DF4OVS = dxDJysLV5r.OyIbF7L6XB();
                                i = 0;
                            }
                            R7N8DF4OVS[i] = (char) ((char) ((char) ((char) ((char) i6))));
                            i++;
                        } else {
                            R7N8DF4OVS[i] = (char) ((char) ((char) ((char) ((char) i6))));
                            i++;
                            i4 = i5;
                        }
                    }
                }
            } else {
                return dxDJysLV5r.BsUTWEAMAI();
            }
        } else if (jsonToken == null) {
            return null;
        } else {
            int id = jsonToken.id();
            return id != 5 ? (id == 6 || id == 7 || id == 8) ? dxDJysLV5r.BsUTWEAMAI() : jsonToken.asString() : this.o000OoO.BsUTWEAMAI;
        }
    }

    public final void Oooo0o0() {
        if (this.o000O0O0 != null) {
            if (this.o0000o0o.DxDJysLV5r || JsonParser$Feature.AUTO_CLOSE_SOURCE.enabledIn(this.o0000OO0)) {
                this.o000O0O0.close();
            }
            this.o000O0O0 = null;
        }
    }

    public final void OoooO00() {
        byte[] bArr;
        super.OoooO00();
        this.o000O0oO.OooO0oO();
        if (this.o000O0Oo && (bArr = this.o000OO0O) != null) {
            this.o000OO0O = C4495Wja3o2vx62.o0000OO0;
            this.o0000o0o.HISPj7KHQ7(bArr);
        }
    }

    public final boolean OoooOoO() {
        byte[] bArr;
        int length;
        int i = this.o0000OoO;
        this.o0000OOo += (long) i;
        this.o0000Oo -= i;
        InputStream inputStream = this.o000O0O0;
        if (inputStream == null || (length = bArr.length) == 0) {
            return false;
        }
        int read = inputStream.read((bArr = this.o000OO0O), 0, length);
        if (read > 0) {
            this.o0000o0 = 0;
            this.o0000OoO = read;
            return true;
        }
        Oooo0o0();
        if (read == 0) {
            throw new IOException("InputStream.read() returned 0 characters when trying to read " + this.o000OO0O.length + " bytes");
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v35, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v32, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v33, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v34, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v35, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v109, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v181, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v182, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v183, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v185, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v187, resolved type: byte} */
    /* JADX WARNING: Code restructure failed: missing block: B:345:0x0697, code lost:
        if (r2 == 35) goto L_0x0699;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:347:0x069b, code lost:
        r0 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:357:0x06ba, code lost:
        if (r0 == 35) goto L_0x06bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:362:0x06ca, code lost:
        if (r2 == 9) goto L_0x06cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:370:0x06e5, code lost:
        if (r2 == 35) goto L_0x0699;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:379:0x06fc, code lost:
        if (r0 == 35) goto L_0x06fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:381:0x0700, code lost:
        r2 = true;
        r6.o0000o0++;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b6, code lost:
        if (r0 != 35) goto L_0x00fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00c1, code lost:
        if (r0 == 9) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00d7, code lost:
        if (r0 != 35) goto L_0x00fe;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.fasterxml.jackson.core.JsonToken OyIbF7L6XB() {
        /*
            r19 = this;
            r6 = r19
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0000OO
            com.fasterxml.jackson.core.JsonToken r1 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
            r2 = 0
            if (r0 != r1) goto L_0x002f
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0000o
            r6.o0000o = r2
            com.fasterxml.jackson.core.JsonToken r1 = com.fasterxml.jackson.core.JsonToken.START_ARRAY
            if (r0 != r1) goto L_0x001c
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r1 = r6.o000OoO
            int r2 = r6.o000O0O
            int r3 = r6.o000Ooo
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r1 = r1.BsUTWEAMAI(r2, r3)
            goto L_0x002a
        L_0x001c:
            com.fasterxml.jackson.core.JsonToken r1 = com.fasterxml.jackson.core.JsonToken.START_OBJECT
            if (r0 != r1) goto L_0x002c
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r1 = r6.o000OoO
            int r2 = r6.o000O0O
            int r3 = r6.o000Ooo
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r1 = r1.R7N8DF4OVS(r2, r3)
        L_0x002a:
            r6.o000OoO = r1
        L_0x002c:
            r6.o0000OO = r0
            return r0
        L_0x002f:
            r7 = 0
            r6.o0000oO0 = r7
            boolean r0 = r6.o000O0oo
            r8 = 32
            r4 = 3
            r9 = 34
            r5 = 4
            r10 = 2
            r11 = 1
            if (r0 == 0) goto L_0x008b
            r6.o000O0oo = r7
            int[] r0 = _icUTF8
            byte[] r1 = r6.o000OO0O
        L_0x0044:
            int r3 = r6.o0000o0
            int r12 = r6.o0000OoO
            if (r3 < r12) goto L_0x0051
            r19.o00ooo()
            int r3 = r6.o0000o0
            int r12 = r6.o0000OoO
        L_0x0051:
            if (r3 >= r12) goto L_0x0088
            int r13 = r3 + 1
            byte r3 = r1[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r14 = r0[r3]
            if (r14 == 0) goto L_0x0086
            r6.o0000o0 = r13
            if (r3 != r9) goto L_0x0062
            goto L_0x008b
        L_0x0062:
            if (r14 == r11) goto L_0x0082
            if (r14 == r10) goto L_0x007e
            if (r14 == r4) goto L_0x007a
            if (r14 == r5) goto L_0x0076
            if (r3 >= r8) goto L_0x0072
            java.lang.String r12 = "string value"
            r6.Oooo00O(r3, r12)
            goto L_0x0044
        L_0x0072:
            r6.o0000o0(r3)
            throw r2
        L_0x0076:
            r19.o000OoO()
            goto L_0x0044
        L_0x007a:
            r19.o000O000()
            goto L_0x0044
        L_0x007e:
            r19.o000()
            goto L_0x0044
        L_0x0082:
            r19.o0000oO()
            goto L_0x0044
        L_0x0086:
            r3 = r13
            goto L_0x0051
        L_0x0088:
            r6.o0000o0 = r3
            goto L_0x0044
        L_0x008b:
            int r0 = r6.o0000o0
            int r1 = r6.o0000OoO
            r12 = 9
            r3 = 13
            r13 = 10
            r14 = 47
            r15 = 35
            if (r0 < r1) goto L_0x00a6
            boolean r0 = r19.OoooOoO()
            if (r0 != 0) goto L_0x00a6
            r19.OooOOO()
            r0 = -1
            goto L_0x00fe
        L_0x00a6:
            byte[] r0 = r6.o000OO0O
            int r1 = r6.o0000o0
            int r7 = r1 + 1
            r6.o0000o0 = r7
            byte r0 = r0[r1]
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 <= r8) goto L_0x00b9
            if (r0 == r14) goto L_0x00d9
            if (r0 != r15) goto L_0x00fe
            goto L_0x00d9
        L_0x00b9:
            if (r0 == r8) goto L_0x00c3
            if (r0 != r13) goto L_0x00be
            goto L_0x00e7
        L_0x00be:
            if (r0 != r3) goto L_0x00c1
            goto L_0x00f3
        L_0x00c1:
            if (r0 != r12) goto L_0x00fa
        L_0x00c3:
            int r0 = r6.o0000o0
            int r1 = r6.o0000OoO
            if (r0 >= r1) goto L_0x00de
            byte[] r1 = r6.o000OO0O
            int r7 = r0 + 1
            r6.o0000o0 = r7
            byte r0 = r1[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 <= r8) goto L_0x00e3
            if (r0 == r14) goto L_0x00d9
            if (r0 != r15) goto L_0x00fe
        L_0x00d9:
            int r0 = r6.o0000o0
            int r0 = r0 - r11
            r6.o0000o0 = r0
        L_0x00de:
            int r0 = r19.o000Ooo()
            goto L_0x00fe
        L_0x00e3:
            if (r0 == r8) goto L_0x00c3
            if (r0 != r13) goto L_0x00f1
        L_0x00e7:
            int r0 = r6.o0000Oo0
            int r0 = r0 + r11
            r6.o0000Oo0 = r0
            int r0 = r6.o0000o0
            r6.o0000Oo = r0
            goto L_0x00c3
        L_0x00f1:
            if (r0 != r3) goto L_0x00f7
        L_0x00f3:
            r19.o0000oOO()
            goto L_0x00c3
        L_0x00f7:
            if (r0 != r12) goto L_0x00fa
            goto L_0x00c3
        L_0x00fa:
            r6.Oooo000(r0)
            throw r2
        L_0x00fe:
            if (r0 >= 0) goto L_0x0106
            r19.close()
            r6.o0000OO = r2
            return r2
        L_0x0106:
            r1 = 125(0x7d, float:1.75E-43)
            r7 = 93
            if (r0 != r7) goto L_0x0126
            r19.o000O0O()
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r3 = r6.o000OoO
            boolean r3 = r3.Wja3o2vx62()
            if (r3 == 0) goto L_0x0122
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r6.o000OoO
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r0.SJowARcXwM
            r6.o000OoO = r0
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.END_ARRAY
            r6.o0000OO = r0
            return r0
        L_0x0122:
            r6.o000oOoO(r1, r0)
            throw r2
        L_0x0126:
            if (r0 != r1) goto L_0x0142
            r19.o000O0O()
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r1 = r6.o000OoO
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 == 0) goto L_0x013e
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r6.o000OoO
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r0.SJowARcXwM
            r6.o000OoO = r0
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.END_OBJECT
            r6.o0000OO = r0
            return r0
        L_0x013e:
            r6.o000oOoO(r7, r0)
            throw r2
        L_0x0142:
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r1 = r6.o000OoO
            int r7 = r1.HISPj7KHQ7
            int r7 = r7 + 1
            r1.HISPj7KHQ7 = r7
            int r1 = r1.Wja3o2vx62
            if (r1 == 0) goto L_0x01aa
            if (r7 <= 0) goto L_0x01aa
            r1 = 44
            if (r0 != r1) goto L_0x018d
        L_0x0154:
            int r0 = r6.o0000o0
            int r1 = r6.o0000OoO
            if (r0 >= r1) goto L_0x016f
            byte[] r1 = r6.o000OO0O
            int r7 = r0 + 1
            r6.o0000o0 = r7
            byte r1 = r1[r0]
            r1 = r1 & 255(0xff, float:3.57E-43)
            if (r1 <= r8) goto L_0x0174
            if (r1 == r14) goto L_0x016d
            if (r1 != r15) goto L_0x016b
            goto L_0x016d
        L_0x016b:
            r0 = r1
            goto L_0x01aa
        L_0x016d:
            r6.o0000o0 = r0
        L_0x016f:
            int r0 = r19.o000O0o()
            goto L_0x01aa
        L_0x0174:
            if (r1 == r8) goto L_0x0154
            if (r1 != r13) goto L_0x0180
            int r0 = r6.o0000Oo0
            int r0 = r0 + r11
            r6.o0000Oo0 = r0
            r6.o0000Oo = r7
            goto L_0x0154
        L_0x0180:
            if (r1 != r3) goto L_0x0186
            r19.o0000oOO()
            goto L_0x0154
        L_0x0186:
            if (r1 != r12) goto L_0x0189
            goto L_0x0154
        L_0x0189:
            r6.Oooo000(r1)
            throw r2
        L_0x018d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "was expecting comma to separate "
            r1.<init>(r3)
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r3 = r6.o000OoO
            java.lang.String r3 = r3.HISPj7KHQ7()
            r1.append(r3)
            java.lang.String r3 = " entries"
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r6.OooOoOO(r0, r1)
            throw r2
        L_0x01aa:
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r1 = r6.o000OoO
            boolean r1 = r1.eyd3OXAZgV()
            java.lang.String r7 = "false"
            java.lang.String r13 = "null"
            java.lang.String r3 = "true"
            r12 = 123(0x7b, float:1.72E-43)
            r15 = 116(0x74, float:1.63E-43)
            r14 = 110(0x6e, float:1.54E-43)
            r8 = 102(0x66, float:1.43E-43)
            r10 = 91
            r4 = 45
            if (r1 != 0) goto L_0x021e
            r19.o000O0O()
            if (r0 != r9) goto L_0x01ce
            r6.o000O0oo = r11
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_STRING
            goto L_0x021b
        L_0x01ce:
            if (r0 == r4) goto L_0x0217
            if (r0 == r10) goto L_0x0208
            if (r0 == r8) goto L_0x0202
            if (r0 == r14) goto L_0x01fc
            if (r0 == r15) goto L_0x01f6
            if (r0 == r12) goto L_0x01e7
            switch(r0) {
                case 48: goto L_0x01e2;
                case 49: goto L_0x01e2;
                case 50: goto L_0x01e2;
                case 51: goto L_0x01e2;
                case 52: goto L_0x01e2;
                case 53: goto L_0x01e2;
                case 54: goto L_0x01e2;
                case 55: goto L_0x01e2;
                case 56: goto L_0x01e2;
                case 57: goto L_0x01e2;
                default: goto L_0x01dd;
            }
        L_0x01dd:
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0000OO(r0)
            goto L_0x021b
        L_0x01e2:
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0000OoO(r0)
            goto L_0x021b
        L_0x01e7:
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r6.o000OoO
            int r1 = r6.o000O0O
            int r2 = r6.o000Ooo
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r0.R7N8DF4OVS(r1, r2)
            r6.o000OoO = r0
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.START_OBJECT
            goto L_0x021b
        L_0x01f6:
            r6.o0000OOO(r11, r3)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_TRUE
            goto L_0x021b
        L_0x01fc:
            r6.o0000OOO(r11, r13)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_NULL
            goto L_0x021b
        L_0x0202:
            r6.o0000OOO(r11, r7)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_FALSE
            goto L_0x021b
        L_0x0208:
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r6.o000OoO
            int r1 = r6.o000O0O
            int r2 = r6.o000Ooo
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r0.BsUTWEAMAI(r1, r2)
            r6.o000OoO = r0
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.START_ARRAY
            goto L_0x021b
        L_0x0217:
            com.fasterxml.jackson.core.JsonToken r0 = r19.o0000Oo0()
        L_0x021b:
            r6.o0000OO = r0
            return r0
        L_0x021e:
            int r1 = r6.o0000o0
            int[] r17 = o000O
            java.lang.String r18 = ""
            if (r0 == r9) goto L_0x03a0
            int r1 = r6.o0000OO0
            java.lang.String r4 = " in field name"
            oOOO0O0O.o0OO0OoO.Wja3o2vx62 r12 = r6.o000O0oO
            r15 = 39
            if (r0 != r15) goto L_0x031c
            com.fasterxml.jackson.core.JsonParser$Feature r14 = com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_SINGLE_QUOTES
            boolean r14 = r14.enabledIn(r1)
            if (r14 == 0) goto L_0x031c
            int r0 = r6.o0000o0
            int r1 = r6.o0000OoO
            if (r0 < r1) goto L_0x024b
            boolean r0 = r19.OoooOoO()
            if (r0 == 0) goto L_0x0245
            goto L_0x024b
        L_0x0245:
            java.lang.String r0 = ": was expecting closing ''' for name"
            r6.OooOo0o(r0)
            throw r2
        L_0x024b:
            byte[] r0 = r6.o000OO0O
            int r1 = r6.o0000o0
            int r14 = r1 + 1
            r6.o0000o0 = r14
            byte r0 = r0[r1]
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 != r15) goto L_0x025b
            goto L_0x0383
        L_0x025b:
            int[] r1 = r6.o000O0o0
            r8 = 0
            r10 = 0
            r14 = 0
        L_0x0260:
            if (r0 != r15) goto L_0x0282
            if (r14 <= 0) goto L_0x0276
            int r0 = r1.length
            if (r8 < r0) goto L_0x026e
            int r0 = r1.length
            int[] r1 = o000O0o0(r0, r1)
            r6.o000O0o0 = r1
        L_0x026e:
            int r0 = o000O0oo(r10, r14)
            r1[r8] = r0
            int r8 = r8 + 1
        L_0x0276:
            java.lang.String r0 = r12.OooO0Oo(r8, r1)
            if (r0 != 0) goto L_0x0381
            java.lang.String r0 = r6.o000O00O(r8, r14, r1)
            goto L_0x0381
        L_0x0282:
            if (r0 == r9) goto L_0x02e1
            r16 = r17[r0]
            if (r16 == 0) goto L_0x02e1
            r15 = 92
            if (r0 == r15) goto L_0x0292
            java.lang.String r15 = "name"
            r6.Oooo00O(r0, r15)
            goto L_0x0296
        L_0x0292:
            char r0 = r19.o0000oO()
        L_0x0296:
            r15 = 127(0x7f, float:1.78E-43)
            if (r0 <= r15) goto L_0x02e1
            if (r14 < r5) goto L_0x02ac
            int r14 = r1.length
            if (r8 < r14) goto L_0x02a6
            int r14 = r1.length
            int[] r1 = o000O0o0(r14, r1)
            r6.o000O0o0 = r1
        L_0x02a6:
            r1[r8] = r10
            int r8 = r8 + 1
            r10 = 0
            r14 = 0
        L_0x02ac:
            int r10 = r10 << 8
            r15 = 2048(0x800, float:2.87E-42)
            if (r0 >= r15) goto L_0x02ba
            int r15 = r0 >> 6
            r15 = r15 | 192(0xc0, float:2.69E-43)
            r10 = r10 | r15
            int r14 = r14 + 1
            goto L_0x02dd
        L_0x02ba:
            int r15 = r0 >> 12
            r15 = r15 | 224(0xe0, float:3.14E-43)
            r10 = r10 | r15
            int r14 = r14 + 1
            if (r14 < r5) goto L_0x02d3
            int r14 = r1.length
            if (r8 < r14) goto L_0x02cd
            int r14 = r1.length
            int[] r1 = o000O0o0(r14, r1)
            r6.o000O0o0 = r1
        L_0x02cd:
            r1[r8] = r10
            int r8 = r8 + 1
            r10 = 0
            r14 = 0
        L_0x02d3:
            int r10 = r10 << 8
            int r15 = r0 >> 6
            r15 = r15 & 63
            r15 = r15 | 128(0x80, float:1.794E-43)
            r10 = r10 | r15
            int r14 = r14 + r11
        L_0x02dd:
            r0 = r0 & 63
            r0 = r0 | 128(0x80, float:1.794E-43)
        L_0x02e1:
            if (r14 >= r5) goto L_0x02ea
            int r14 = r14 + 1
            int r10 = r10 << 8
            r0 = r0 | r10
            r10 = r0
            goto L_0x02fa
        L_0x02ea:
            int r14 = r1.length
            if (r8 < r14) goto L_0x02f4
            int r14 = r1.length
            int[] r1 = o000O0o0(r14, r1)
            r6.o000O0o0 = r1
        L_0x02f4:
            r1[r8] = r10
            int r8 = r8 + 1
            r10 = r0
            r14 = r11
        L_0x02fa:
            int r0 = r6.o0000o0
            int r15 = r6.o0000OoO
            if (r0 < r15) goto L_0x030b
            boolean r0 = r19.OoooOoO()
            if (r0 == 0) goto L_0x0307
            goto L_0x030b
        L_0x0307:
            r6.OooOo0o(r4)
            throw r2
        L_0x030b:
            byte[] r0 = r6.o000OO0O
            int r15 = r6.o0000o0
            int r11 = r15 + 1
            r6.o0000o0 = r11
            byte r0 = r0[r15]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r11 = 1
            r15 = 39
            goto L_0x0260
        L_0x031c:
            com.fasterxml.jackson.core.JsonParser$Feature r8 = com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_UNQUOTED_FIELD_NAMES
            boolean r1 = r8.enabledIn(r1)
            if (r1 == 0) goto L_0x0395
            int[] r1 = oOOO0O0O.o0OO0O0.HISPj7KHQ7.OooO00o()
            r8 = r1[r0]
            if (r8 != 0) goto L_0x038f
            int[] r8 = r6.o000O0o0
            r10 = 0
            r11 = 0
            r14 = 0
        L_0x0331:
            if (r10 >= r5) goto L_0x033a
            int r10 = r10 + 1
            int r14 = r14 << 8
            r0 = r0 | r14
            r14 = r0
            goto L_0x034a
        L_0x033a:
            int r10 = r8.length
            if (r11 < r10) goto L_0x0344
            int r10 = r8.length
            int[] r8 = o000O0o0(r10, r8)
            r6.o000O0o0 = r8
        L_0x0344:
            r8[r11] = r14
            int r11 = r11 + 1
            r14 = r0
            r10 = 1
        L_0x034a:
            int r0 = r6.o0000o0
            int r15 = r6.o0000OoO
            if (r0 < r15) goto L_0x035b
            boolean r0 = r19.OoooOoO()
            if (r0 == 0) goto L_0x0357
            goto L_0x035b
        L_0x0357:
            r6.OooOo0o(r4)
            throw r2
        L_0x035b:
            byte[] r0 = r6.o000OO0O
            int r15 = r6.o0000o0
            byte r0 = r0[r15]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r16 = r1[r0]
            if (r16 == 0) goto L_0x038a
            if (r10 <= 0) goto L_0x0377
            int r0 = r8.length
            if (r11 < r0) goto L_0x0373
            int r0 = r8.length
            int[] r8 = o000O0o0(r0, r8)
            r6.o000O0o0 = r8
        L_0x0373:
            r8[r11] = r14
            int r11 = r11 + 1
        L_0x0377:
            java.lang.String r0 = r12.OooO0Oo(r11, r8)
            if (r0 != 0) goto L_0x0381
            java.lang.String r0 = r6.o000O00O(r11, r10, r8)
        L_0x0381:
            r18 = r0
        L_0x0383:
            r10 = r3
            r0 = r18
            r11 = 45
            goto L_0x0666
        L_0x038a:
            int r15 = r15 + 1
            r6.o0000o0 = r15
            goto L_0x0331
        L_0x038f:
            java.lang.String r1 = "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name"
            r6.OooOoOO(r0, r1)
            throw r2
        L_0x0395:
            int r0 = r6.o00000o0(r0)
            char r0 = (char) r0
            java.lang.String r1 = "was expecting double-quote to start field name"
            r6.OooOoOO(r0, r1)
            throw r2
        L_0x03a0:
            int r0 = r1 + 13
            int r4 = r6.o0000OoO
            if (r0 <= r4) goto L_0x03db
            if (r1 < r4) goto L_0x03b5
            boolean r0 = r19.OoooOoO()
            if (r0 == 0) goto L_0x03af
            goto L_0x03b5
        L_0x03af:
            java.lang.String r0 = ": was expecting closing '\"' for name"
            r6.OooOo0o(r0)
            throw r2
        L_0x03b5:
            byte[] r0 = r6.o000OO0O
            int r1 = r6.o0000o0
            int r2 = r1 + 1
            r6.o0000o0 = r2
            byte r0 = r0[r1]
            r4 = r0 & 255(0xff, float:3.57E-43)
            if (r4 != r9) goto L_0x03c7
            r10 = r3
            r11 = 45
            goto L_0x03d7
        L_0x03c7:
            int[] r5 = r6.o000O0o0
            r2 = 0
            r8 = 0
            r1 = 0
            r0 = r19
            r10 = r3
            r3 = r4
            r11 = 45
            r4 = r8
            java.lang.String r18 = r0.o000O(r1, r2, r3, r4, r5)
        L_0x03d7:
            r0 = r18
            goto L_0x0666
        L_0x03db:
            r10 = r3
            r11 = 45
            byte[] r2 = r6.o000OO0O
            int r3 = r1 + 1
            r6.o0000o0 = r3
            byte r4 = r2[r1]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r8 = r17[r4]
            if (r8 != 0) goto L_0x0653
            int r8 = r1 + 2
            r6.o0000o0 = r8
            byte r3 = r2[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r12 = r17[r3]
            if (r12 != 0) goto L_0x063b
            int r4 = r4 << 8
            r3 = r3 | r4
            int r4 = r1 + 3
            r6.o0000o0 = r4
            byte r8 = r2[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r12 = r17[r8]
            if (r12 != 0) goto L_0x0627
            int r3 = r3 << 8
            r3 = r3 | r8
            int r8 = r1 + 4
            r6.o0000o0 = r8
            byte r4 = r2[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r12 = r17[r4]
            if (r12 != 0) goto L_0x0613
            int r3 = r3 << 8
            r3 = r3 | r4
            int r4 = r1 + 5
            r6.o0000o0 = r4
            byte r8 = r2[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r12 = r17[r8]
            if (r12 != 0) goto L_0x05fc
            r6._quad1 = r3
            int r12 = r1 + 6
            r6.o0000o0 = r12
            byte r4 = r2[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r14 = r17[r4]
            r15 = 0
            if (r14 == 0) goto L_0x044f
            if (r4 != r9) goto L_0x043e
            r5 = 1
            java.lang.String r0 = r6.o000O0Oo(r3, r8, r5)
        L_0x043b:
            r18 = r0
            goto L_0x03d7
        L_0x043e:
            r5 = 1
            int[] r12 = r6.o000O0o0
            r12[r15] = r3
            r1 = 1
            r0 = r19
            r2 = r8
            r3 = r4
            r4 = r5
            r5 = r12
            java.lang.String r0 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x043b
        L_0x044f:
            int r8 = r8 << 8
            r4 = r4 | r8
            int r8 = r1 + 7
            r6.o0000o0 = r8
            byte r12 = r2[r12]
            r12 = r12 & 255(0xff, float:3.57E-43)
            r14 = r17[r12]
            if (r14 == 0) goto L_0x0477
            if (r12 != r9) goto L_0x0466
            r5 = 2
        L_0x0461:
            java.lang.String r0 = r6.o000O0Oo(r3, r4, r5)
            goto L_0x043b
        L_0x0466:
            r5 = 2
            int[] r8 = r6.o000O0o0
            r8[r15] = r3
            r1 = 1
            r0 = r19
            r2 = r4
            r3 = r12
            r4 = r5
            r5 = r8
            java.lang.String r0 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x043b
        L_0x0477:
            int r4 = r4 << 8
            r4 = r4 | r12
            int r12 = r1 + 8
            r6.o0000o0 = r12
            byte r8 = r2[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r14 = r17[r8]
            if (r14 == 0) goto L_0x049b
            if (r8 != r9) goto L_0x048a
            r5 = 3
            goto L_0x0461
        L_0x048a:
            r5 = 3
            int[] r12 = r6.o000O0o0
            r12[r15] = r3
            r1 = 1
            r0 = r19
            r2 = r4
            r3 = r8
            r4 = r5
            r5 = r12
            java.lang.String r0 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x043b
        L_0x049b:
            int r4 = r4 << 8
            r4 = r4 | r8
            int r8 = r1 + 9
            r6.o0000o0 = r8
            byte r12 = r2[r12]
            r12 = r12 & 255(0xff, float:3.57E-43)
            r14 = r17[r12]
            if (r14 == 0) goto L_0x04be
            if (r12 != r9) goto L_0x04ad
            goto L_0x0461
        L_0x04ad:
            int[] r8 = r6.o000O0o0
            r8[r15] = r3
            r1 = 1
            r0 = r19
            r2 = r4
            r3 = r12
            r4 = r5
            r5 = r8
            java.lang.String r0 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x043b
        L_0x04be:
            int r14 = r1 + 10
            r6.o0000o0 = r14
            byte r8 = r2[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r15 = r17[r8]
            if (r15 == 0) goto L_0x04e0
            if (r8 != r9) goto L_0x04d3
            r0 = 1
            java.lang.String r1 = r6.o000OO0O(r3, r4, r12, r0)
            goto L_0x05f8
        L_0x04d3:
            r5 = 1
            r0 = r19
            r1 = r3
            r2 = r4
            r3 = r12
            r4 = r8
        L_0x04da:
            java.lang.String r1 = r0.o000OO00(r1, r2, r3, r4, r5)
            goto L_0x05f8
        L_0x04e0:
            int r12 = r12 << 8
            r8 = r8 | r12
            int r12 = r1 + 11
            r6.o0000o0 = r12
            byte r14 = r2[r14]
            r14 = r14 & 255(0xff, float:3.57E-43)
            r15 = r17[r14]
            if (r15 == 0) goto L_0x0500
            if (r14 != r9) goto L_0x04f8
            r0 = 2
        L_0x04f2:
            java.lang.String r1 = r6.o000OO0O(r3, r4, r8, r0)
            goto L_0x05f8
        L_0x04f8:
            r5 = 2
            r0 = r19
            r1 = r3
            r2 = r4
            r3 = r8
            r4 = r14
            goto L_0x04da
        L_0x0500:
            int r8 = r8 << 8
            r8 = r8 | r14
            int r1 = r1 + 12
            r6.o0000o0 = r1
            byte r12 = r2[r12]
            r12 = r12 & 255(0xff, float:3.57E-43)
            r14 = r17[r12]
            if (r14 == 0) goto L_0x051b
            if (r12 != r9) goto L_0x0513
            r0 = 3
            goto L_0x04f2
        L_0x0513:
            r5 = 3
        L_0x0514:
            r0 = r19
            r1 = r3
            r2 = r4
            r3 = r8
            r4 = r12
            goto L_0x04da
        L_0x051b:
            int r8 = r8 << 8
            r8 = r8 | r12
            r6.o0000o0 = r0
            byte r0 = r2[r1]
            r12 = r0 & 255(0xff, float:3.57E-43)
            r0 = r17[r12]
            if (r0 == 0) goto L_0x0532
            if (r12 != r9) goto L_0x0530
            java.lang.String r1 = r6.o000OO0O(r3, r4, r8, r5)
            goto L_0x05f8
        L_0x0530:
            r5 = 4
            goto L_0x0514
        L_0x0532:
            int[] r0 = r6.o000O0o0
            r1 = 0
            r0[r1] = r3
            r1 = 1
            r0[r1] = r4
            r1 = 2
            r0[r1] = r8
            r3 = r12
            r1 = 3
        L_0x053f:
            int r0 = r6.o0000o0
            int r4 = r0 + 4
            int r8 = r6.o0000OoO
            if (r4 > r8) goto L_0x05ec
            int r8 = r0 + 1
            r6.o0000o0 = r8
            byte r12 = r2[r0]
            r12 = r12 & 255(0xff, float:3.57E-43)
            r14 = r17[r12]
            if (r14 == 0) goto L_0x056b
            if (r12 != r9) goto L_0x055f
            int[] r0 = r6.o000O0o0
            r2 = 1
            java.lang.String r0 = r6.o000O0O0(r0, r1, r3, r2)
        L_0x055c:
            r1 = r0
            goto L_0x05f8
        L_0x055f:
            int[] r5 = r6.o000O0o0
            r4 = 1
            r0 = r19
            r2 = r3
            r3 = r12
            java.lang.String r0 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x055c
        L_0x056b:
            int r3 = r3 << 8
            r3 = r3 | r12
            int r12 = r0 + 2
            r6.o0000o0 = r12
            byte r8 = r2[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r14 = r17[r8]
            if (r14 == 0) goto L_0x0590
            if (r8 != r9) goto L_0x0584
            int[] r0 = r6.o000O0o0
            r2 = 2
            java.lang.String r0 = r6.o000O0O0(r0, r1, r3, r2)
            goto L_0x055c
        L_0x0584:
            int[] r5 = r6.o000O0o0
            r4 = 2
            r0 = r19
            r2 = r3
            r3 = r8
            java.lang.String r0 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x055c
        L_0x0590:
            int r3 = r3 << 8
            r3 = r3 | r8
            int r0 = r0 + 3
            r6.o0000o0 = r0
            byte r8 = r2[r12]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r12 = r17[r8]
            if (r12 == 0) goto L_0x05b5
            if (r8 != r9) goto L_0x05a9
            int[] r0 = r6.o000O0o0
            r2 = 3
            java.lang.String r0 = r6.o000O0O0(r0, r1, r3, r2)
            goto L_0x055c
        L_0x05a9:
            int[] r5 = r6.o000O0o0
            r4 = 3
            r0 = r19
            r2 = r3
            r3 = r8
            java.lang.String r0 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x055c
        L_0x05b5:
            int r3 = r3 << 8
            r3 = r3 | r8
            r6.o0000o0 = r4
            byte r0 = r2[r0]
            r4 = r0 & 255(0xff, float:3.57E-43)
            r0 = r17[r4]
            if (r0 == 0) goto L_0x05d8
            if (r4 != r9) goto L_0x05cb
            int[] r0 = r6.o000O0o0
            java.lang.String r0 = r6.o000O0O0(r0, r1, r3, r5)
            goto L_0x055c
        L_0x05cb:
            int[] r5 = r6.o000O0o0
            r8 = 4
            r0 = r19
            r2 = r3
            r3 = r4
            r4 = r8
            java.lang.String r0 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x055c
        L_0x05d8:
            int[] r0 = r6.o000O0o0
            int r8 = r0.length
            if (r1 < r8) goto L_0x05e3
            int[] r0 = o000O0o0(r1, r0)
            r6.o000O0o0 = r0
        L_0x05e3:
            int[] r0 = r6.o000O0o0
            r0[r1] = r3
            int r1 = r1 + 1
            r3 = r4
            goto L_0x053f
        L_0x05ec:
            int[] r5 = r6.o000O0o0
            r2 = 0
            r4 = 0
            r0 = r19
            java.lang.String r0 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x055c
        L_0x05f8:
            r18 = r1
            goto L_0x03d7
        L_0x05fc:
            if (r8 != r9) goto L_0x0604
        L_0x05fe:
            java.lang.String r18 = r6.o000O0(r3, r5)
            goto L_0x03d7
        L_0x0604:
            int[] r12 = r6.o000O0o0
            r1 = 0
            r0 = r19
            r2 = r3
            r3 = r8
            r4 = r5
            r5 = r12
            java.lang.String r18 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x03d7
        L_0x0613:
            if (r4 != r9) goto L_0x0617
            r5 = 3
            goto L_0x05fe
        L_0x0617:
            r5 = 3
            int[] r8 = r6.o000O0o0
            r1 = 0
            r0 = r19
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r8
            java.lang.String r18 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x03d7
        L_0x0627:
            if (r8 != r9) goto L_0x062b
            r5 = 2
            goto L_0x05fe
        L_0x062b:
            r5 = 2
            int[] r12 = r6.o000O0o0
            r1 = 0
            r0 = r19
            r2 = r3
            r3 = r8
            r4 = r5
            r5 = r12
            java.lang.String r18 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x03d7
        L_0x063b:
            if (r3 != r9) goto L_0x0644
            r5 = 1
            java.lang.String r18 = r6.o000O0(r4, r5)
            goto L_0x03d7
        L_0x0644:
            r5 = 1
            int[] r8 = r6.o000O0o0
            r1 = 0
            r0 = r19
            r2 = r4
            r4 = r5
            r5 = r8
            java.lang.String r18 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x03d7
        L_0x0653:
            if (r4 != r9) goto L_0x0657
            goto L_0x03d7
        L_0x0657:
            int[] r5 = r6.o000O0o0
            r1 = 0
            r0 = r19
            r8 = 0
            r2 = r8
            r3 = r4
            r4 = r8
            java.lang.String r18 = r0.o000O(r1, r2, r3, r4, r5)
            goto L_0x03d7
        L_0x0666:
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r1 = r6.o000OoO
            r1.cWbN6pumKk(r0)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
            r6.o0000OO = r0
            int r0 = r6.o0000o0
            int r1 = r0 + 4
            int r2 = r6.o0000OoO
            if (r1 < r2) goto L_0x067f
            r1 = 0
            int r0 = r6.o0000oOo(r1)
            r2 = 1
            goto L_0x0712
        L_0x067f:
            byte[] r1 = r6.o000OO0O
            byte r2 = r1[r0]
            r3 = 58
            if (r2 != r3) goto L_0x06c3
            int r2 = r0 + 1
            r6.o0000o0 = r2
            byte r2 = r1[r2]
            r4 = 32
            if (r2 <= r4) goto L_0x06a6
            r3 = 47
            if (r2 == r3) goto L_0x0699
            r0 = 35
            if (r2 != r0) goto L_0x069b
        L_0x0699:
            r0 = 1
            goto L_0x069e
        L_0x069b:
            r0 = r2
            goto L_0x0700
        L_0x069e:
            int r1 = r6.o0000oOo(r0)
            r2 = r0
            r0 = r1
            goto L_0x0712
        L_0x06a6:
            if (r2 == r4) goto L_0x06ac
            r3 = 9
            if (r2 != r3) goto L_0x06bc
        L_0x06ac:
            r2 = 2
            int r0 = r0 + r2
            r6.o0000o0 = r0
            byte r0 = r1[r0]
            if (r0 <= r4) goto L_0x06bc
            r1 = 47
            if (r0 == r1) goto L_0x06bc
            r1 = 35
            if (r0 != r1) goto L_0x0700
        L_0x06bc:
            r5 = 1
            int r0 = r6.o0000oOo(r5)
            r2 = r5
            goto L_0x0712
        L_0x06c3:
            r4 = 32
            r5 = 1
            if (r2 == r4) goto L_0x06cc
            r4 = 9
            if (r2 != r4) goto L_0x06d1
        L_0x06cc:
            int r0 = r0 + r5
            r6.o0000o0 = r0
            byte r2 = r1[r0]
        L_0x06d1:
            if (r2 != r3) goto L_0x070c
            int r0 = r6.o0000o0
            int r2 = r0 + 1
            r6.o0000o0 = r2
            byte r2 = r1[r2]
            r3 = 32
            if (r2 <= r3) goto L_0x06e8
            r4 = 47
            if (r2 == r4) goto L_0x0699
            r0 = 35
            if (r2 != r0) goto L_0x069b
            goto L_0x0699
        L_0x06e8:
            if (r2 == r3) goto L_0x06ee
            r4 = 9
            if (r2 != r4) goto L_0x06fe
        L_0x06ee:
            r2 = 2
            int r0 = r0 + r2
            r6.o0000o0 = r0
            byte r0 = r1[r0]
            if (r0 <= r3) goto L_0x06fe
            r1 = 47
            if (r0 == r1) goto L_0x06fe
            r1 = 35
            if (r0 != r1) goto L_0x0700
        L_0x06fe:
            r2 = 1
            goto L_0x0707
        L_0x0700:
            int r1 = r6.o0000o0
            r2 = 1
            int r1 = r1 + r2
            r6.o0000o0 = r1
            goto L_0x0712
        L_0x0707:
            int r0 = r6.o0000oOo(r2)
            goto L_0x0712
        L_0x070c:
            r0 = 0
            r2 = 1
            int r0 = r6.o0000oOo(r0)
        L_0x0712:
            r19.o000O0O()
            if (r0 != r9) goto L_0x0720
            r6.o000O0oo = r2
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_STRING
            r6.o0000o = r0
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0000OO
            return r0
        L_0x0720:
            if (r0 == r11) goto L_0x075e
            r1 = 91
            if (r0 == r1) goto L_0x075b
            r1 = 102(0x66, float:1.43E-43)
            if (r0 == r1) goto L_0x0754
            r1 = 110(0x6e, float:1.54E-43)
            if (r0 == r1) goto L_0x074d
            r1 = 116(0x74, float:1.63E-43)
            if (r0 == r1) goto L_0x0746
            r1 = 123(0x7b, float:1.72E-43)
            if (r0 == r1) goto L_0x0743
            switch(r0) {
                case 48: goto L_0x073e;
                case 49: goto L_0x073e;
                case 50: goto L_0x073e;
                case 51: goto L_0x073e;
                case 52: goto L_0x073e;
                case 53: goto L_0x073e;
                case 54: goto L_0x073e;
                case 55: goto L_0x073e;
                case 56: goto L_0x073e;
                case 57: goto L_0x073e;
                default: goto L_0x0739;
            }
        L_0x0739:
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0000OO(r0)
            goto L_0x0762
        L_0x073e:
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0000OoO(r0)
            goto L_0x0762
        L_0x0743:
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.START_OBJECT
            goto L_0x0762
        L_0x0746:
            r0 = 1
            r6.o0000OOO(r0, r10)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_TRUE
            goto L_0x0762
        L_0x074d:
            r0 = 1
            r6.o0000OOO(r0, r13)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_NULL
            goto L_0x0762
        L_0x0754:
            r0 = 1
            r6.o0000OOO(r0, r7)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_FALSE
            goto L_0x0762
        L_0x075b:
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.START_ARRAY
            goto L_0x0762
        L_0x075e:
            com.fasterxml.jackson.core.JsonToken r0 = r19.o0000Oo0()
        L_0x0762:
            r6.o0000o = r0
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0000OO
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0O0O.SJowARcXwM.OyIbF7L6XB():com.fasterxml.jackson.core.JsonToken");
    }

    public final JsonLocation Wja3o2vx62() {
        return new JsonLocation(this.o0000o0o.R7N8DF4OVS, this.o0000OOo + ((long) this.o0000o0), -1, this.o0000Oo0, (this.o0000o0 - this.o0000Oo) + 1);
    }

    public final void o000() {
        if (this.o0000o0 >= this.o0000OoO) {
            o00ooo();
        }
        byte[] bArr = this.o000OO0O;
        int i = this.o0000o0;
        int i2 = i + 1;
        this.o0000o0 = i2;
        byte b2 = bArr[i];
        if ((b2 & 192) != 128) {
            o0000o(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i2);
            throw null;
        }
    }

    public final int o00000o0(int i) {
        int i2;
        char c;
        int i3 = i & 255;
        if (i3 <= 127) {
            return i3;
        }
        if ((i & 224) == 192) {
            i2 = i & 31;
            c = 1;
        } else if ((i & PsExtractor.VIDEO_STREAM_MASK) == 224) {
            i2 = i & 15;
            c = 2;
        } else if ((i & 248) == 240) {
            i2 = i & 7;
            c = 3;
        } else {
            o0000o0O(i & 255);
            throw null;
        }
        int o000O0oO2 = o000O0oO();
        if ((o000O0oO2 & PsExtractor.AUDIO_STREAM) == 128) {
            int i4 = (i2 << 6) | (o000O0oO2 & 63);
            if (c > 1) {
                int o000O0oO3 = o000O0oO();
                if ((o000O0oO3 & PsExtractor.AUDIO_STREAM) == 128) {
                    i4 = (i4 << 6) | (o000O0oO3 & 63);
                    if (c > 2) {
                        int o000O0oO4 = o000O0oO();
                        if ((o000O0oO4 & PsExtractor.AUDIO_STREAM) == 128) {
                            return (o000O0oO4 & 63) | (i4 << 6);
                        }
                        o0000o0o(o000O0oO4 & 255);
                        throw null;
                    }
                } else {
                    o0000o0o(o000O0oO3 & 255);
                    throw null;
                }
            }
            return i4;
        }
        o0000o0o(o000O0oO2 & 255);
        throw null;
    }

    public final int o0000O(int i) {
        if (this.o0000o0 >= this.o0000OoO) {
            o00ooo();
        }
        byte[] bArr = this.o000OO0O;
        int i2 = this.o0000o0;
        int i3 = i2 + 1;
        this.o0000o0 = i3;
        byte b2 = bArr[i2];
        if ((b2 & 192) == 128) {
            if (i3 >= this.o0000OoO) {
                o00ooo();
            }
            byte[] bArr2 = this.o000OO0O;
            int i4 = this.o0000o0;
            int i5 = i4 + 1;
            this.o0000o0 = i5;
            byte b3 = bArr2[i4];
            if ((b3 & 192) == 128) {
                if (i5 >= this.o0000OoO) {
                    o00ooo();
                }
                byte[] bArr3 = this.o000OO0O;
                int i6 = this.o0000o0;
                int i7 = i6 + 1;
                this.o0000o0 = i7;
                byte b4 = bArr3[i6];
                if ((b4 & 192) == 128) {
                    return (((((((i & 7) << 6) | (b2 & 63)) << 6) | (b3 & 63)) << 6) | (b4 & 63)) - PublisherCallbacks.NORMAL_FLOW;
                }
                o0000o(b4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i7);
                throw null;
            }
            o0000o(b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i5);
            throw null;
        }
        o0000o(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i3);
        throw null;
    }

    public final int o0000O0(int i) {
        if (this.o0000o0 >= this.o0000OoO) {
            o00ooo();
        }
        byte[] bArr = this.o000OO0O;
        int i2 = this.o0000o0;
        int i3 = i2 + 1;
        this.o0000o0 = i3;
        byte b2 = bArr[i2];
        if ((b2 & 192) == 128) {
            return ((i & 31) << 6) | (b2 & 63);
        }
        o0000o(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i3);
        throw null;
    }

    public final int o0000O0O(int i) {
        if (this.o0000o0 >= this.o0000OoO) {
            o00ooo();
        }
        byte[] bArr = this.o000OO0O;
        int i2 = this.o0000o0;
        int i3 = i2 + 1;
        this.o0000o0 = i3;
        byte b2 = bArr[i2];
        if ((b2 & 192) == 128) {
            if (i3 >= this.o0000OoO) {
                o00ooo();
            }
            byte[] bArr2 = this.o000OO0O;
            int i4 = this.o0000o0;
            int i5 = i4 + 1;
            this.o0000o0 = i5;
            byte b3 = bArr2[i4];
            if ((b3 & 192) == 128) {
                return ((((i & 15) << 6) | (b2 & 63)) << 6) | (b3 & 63);
            }
            o0000o(b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i5);
            throw null;
        }
        o0000o(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i3);
        throw null;
    }

    public final JsonToken o0000OO(int i) {
        String str;
        int i2 = this.o0000OO0;
        if (i == 39) {
            if (JsonParser$Feature.ALLOW_SINGLE_QUOTES.enabledIn(i2)) {
                C4493DxDJysLV5r dxDJysLV5r = this.o000O0o;
                char[] R7N8DF4OVS = dxDJysLV5r.R7N8DF4OVS();
                int[] iArr = _icUTF8;
                byte[] bArr = this.o000OO0O;
                int i3 = 0;
                while (true) {
                    if (this.o0000o0 >= this.o0000OoO) {
                        o00ooo();
                    }
                    if (i3 >= R7N8DF4OVS.length) {
                        R7N8DF4OVS = dxDJysLV5r.OyIbF7L6XB();
                        i3 = 0;
                    }
                    int i4 = this.o0000OoO;
                    int length = (R7N8DF4OVS.length - i3) + this.o0000o0;
                    if (length < i4) {
                        i4 = length;
                    }
                    while (true) {
                        int i5 = this.o0000o0;
                        if (i5 >= i4) {
                            break;
                        }
                        int i6 = i5 + 1;
                        this.o0000o0 = i6;
                        int i7 = bArr[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        if (i7 != 39 && iArr[i7] == 0) {
                            R7N8DF4OVS[i3] = (char) ((char) ((char) ((char) ((char) i7))));
                            i3++;
                        } else if (i7 == 39) {
                            dxDJysLV5r.OooOO0(i3);
                            return JsonToken.VALUE_STRING;
                        } else {
                            int i8 = iArr[i7];
                            if (i8 != 1) {
                                if (i8 == 2) {
                                    i7 = o0000O0(i7);
                                } else if (i8 == 3) {
                                    i7 = this.o0000OoO - i6 >= 2 ? o000OO(i7) : o0000O0O(i7);
                                } else if (i8 != 4) {
                                    if (i7 < 32) {
                                        Oooo00O(i7, "string value");
                                    }
                                    o0000o0(i7);
                                    throw null;
                                } else {
                                    int o0000O = o0000O(i7);
                                    int i9 = i3 + 1;
                                    R7N8DF4OVS[i3] = (char) ((char) ((char) ((char) ((char) ((o0000O >> 10) | 55296)))));
                                    if (i9 >= R7N8DF4OVS.length) {
                                        R7N8DF4OVS = dxDJysLV5r.OyIbF7L6XB();
                                        i3 = 0;
                                    } else {
                                        i3 = i9;
                                    }
                                    i7 = 56320 | (o0000O & IronSourceError.ERROR_RV_SHOW_CALLED_WRONG_STATE);
                                }
                            } else if (i7 != 39) {
                                i7 = o0000oO();
                            }
                            if (i3 >= R7N8DF4OVS.length) {
                                R7N8DF4OVS = dxDJysLV5r.OyIbF7L6XB();
                                i3 = 0;
                            }
                            R7N8DF4OVS[i3] = (char) ((char) ((char) ((char) ((char) i7))));
                            i3++;
                        }
                    }
                }
            }
        } else if (i != 43) {
            if (i == 73) {
                o0000OOO(1, "Infinity");
                if (JsonParser$Feature.ALLOW_NON_NUMERIC_NUMBERS.enabledIn(i2)) {
                    return o0O0O00("Infinity", Double.POSITIVE_INFINITY);
                }
                str = "Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow";
            } else if (i == 78) {
                o0000OOO(1, "NaN");
                if (JsonParser$Feature.ALLOW_NON_NUMERIC_NUMBERS.enabledIn(i2)) {
                    return o0O0O00("NaN", Double.NaN);
                }
                str = "Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow";
            } else if (i == 93 || i == 125) {
                OooOoOO(i, "expected a value");
                throw null;
            }
            OooOOoo(str);
            throw null;
        } else if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
            byte[] bArr2 = this.o000OO0O;
            int i10 = this.o0000o0;
            this.o0000o0 = i10 + 1;
            return o0000OO0(bArr2[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, false);
        } else {
            OooOo0o(" in a value");
            throw null;
        }
        if (Character.isJavaIdentifierStart(i)) {
            o0000oO0("" + ((char) i), "('true', 'false' or 'null')");
            throw null;
        }
        OooOoOO(i, "expected a valid value (number, String, array, object, 'true', 'false' or 'null')");
        throw null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, byte], vars: [r4v0 ?, r4v1 ?, r4v4 ?]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    public final com.fasterxml.jackson.core.JsonToken o0000OO0(
/*
Method generation error in method: oOOO0O0O.o0OO0O0O.SJowARcXwM.o0000OO0(int, boolean):com.fasterxml.jackson.core.JsonToken, dex: classes2.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v0 ?
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:157)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:129)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:313)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
    	at java.util.ArrayList.forEach(ArrayList.java:1259)
    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
    
*/

    public final void o0000OOO(int i, String str) {
        int i2;
        byte b2;
        int length = str.length();
        if (this.o0000o0 + length >= this.o0000OoO) {
            int length2 = str.length();
            do {
                if ((this.o0000o0 < this.o0000OoO || OoooOoO()) && this.o000OO0O[this.o0000o0] == str.charAt(i)) {
                    i2 = this.o0000o0 + 1;
                    this.o0000o0 = i2;
                    i++;
                } else {
                    o0000oO0(str.substring(0, i), "'null', 'true', 'false' or NaN");
                    throw null;
                }
            } while (i < length2);
            if ((i2 < this.o0000OoO || OoooOoO()) && (b2 = this.o000OO0O[this.o0000o0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >= 48 && b2 != 93 && b2 != 125 && Character.isJavaIdentifierPart((char) o00000o0(b2))) {
                o0000oO0(str.substring(0, i), "'null', 'true', 'false' or NaN");
                throw null;
            }
            return;
        }
        while (this.o000OO0O[this.o0000o0] == str.charAt(i)) {
            int i3 = this.o0000o0 + 1;
            this.o0000o0 = i3;
            i++;
            if (i >= length) {
                byte b3 = this.o000OO0O[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (b3 >= 48 && b3 != 93 && b3 != 125 && Character.isJavaIdentifierPart((char) o00000o0(b3))) {
                    o0000oO0(str.substring(0, i), "'null', 'true', 'false' or NaN");
                    throw null;
                }
                return;
            }
        }
        o0000oO0(str.substring(0, i), "'null', 'true', 'false' or NaN");
        throw null;
    }

    public final JsonToken o0000OOo(char[] cArr, int i, int i2, boolean z, int i3) {
        boolean z2;
        C4493DxDJysLV5r dxDJysLV5r = this.o000O0o;
        if (i2 == 46) {
            cArr[i] = (char) ((char) ((char) ((char) ((char) i2))));
            i++;
            int i4 = 0;
            while (true) {
                if (this.o0000o0 >= this.o0000OoO && !OoooOoO()) {
                    z2 = true;
                    break;
                }
                byte[] bArr = this.o000OO0O;
                int i5 = this.o0000o0;
                this.o0000o0 = i5 + 1;
                i2 = bArr[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (i2 < 48 || i2 > 57) {
                    z2 = false;
                } else {
                    i4++;
                    if (i >= cArr.length) {
                        cArr = dxDJysLV5r.OyIbF7L6XB();
                        i = 0;
                    }
                    cArr[i] = (char) ((char) ((char) ((char) ((char) i2))));
                    i++;
                }
            }
            z2 = false;
            if (i4 == 0) {
                o0Oo0oo(i2, "Decimal point not followed by a digit");
                throw null;
            }
        } else {
            z2 = false;
        }
        if (r13 == 101 || r13 == 69) {
            if (i >= cArr.length) {
                cArr = dxDJysLV5r.OyIbF7L6XB();
                i = 0;
            }
            int i6 = i + 1;
            cArr[i] = (char) ((char) ((char) ((char) ((char) r13))));
            if (this.o0000o0 >= this.o0000OoO) {
                o00ooo();
            }
            byte[] bArr2 = this.o000OO0O;
            int i7 = this.o0000o0;
            this.o0000o0 = i7 + 1;
            byte b2 = bArr2[i7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (b2 == 45 || b2 == 43) {
                if (i6 >= cArr.length) {
                    cArr = dxDJysLV5r.OyIbF7L6XB();
                    i6 = 0;
                }
                cArr[i6] = (char) ((char) ((char) ((char) ((char) b2))));
                if (this.o0000o0 >= this.o0000OoO) {
                    o00ooo();
                }
                byte[] bArr3 = this.o000OO0O;
                int i8 = this.o0000o0;
                this.o0000o0 = i8 + 1;
                i6++;
                b2 = bArr3[i8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            }
            r13 = b2;
            int i9 = 0;
            while (true) {
                if (r13 > 57 || r13 < 48) {
                    break;
                }
                i9++;
                if (i6 >= cArr.length) {
                    cArr = dxDJysLV5r.OyIbF7L6XB();
                    i6 = 0;
                }
                int i10 = i6 + 1;
                cArr[i6] = (char) ((char) ((char) ((char) ((char) r13))));
                if (this.o0000o0 >= this.o0000OoO && !OoooOoO()) {
                    z2 = true;
                    i6 = i10;
                    break;
                }
                byte[] bArr4 = this.o000OO0O;
                int i11 = this.o0000o0;
                this.o0000o0 = i11 + 1;
                r13 = bArr4[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                i6 = i10;
            }
            if (i9 != 0) {
                i = i6;
            } else {
                o0Oo0oo(r13, "Exponent indicator not followed by a digit");
                throw null;
            }
        }
        if (!z2) {
            this.o0000o0--;
            if (this.o000OoO.DxDJysLV5r()) {
                o000O00(r13);
            }
        }
        dxDJysLV5r.OooOO0(i);
        this.o000O000 = z;
        this.o0000o0O = i3;
        this.o0000oO0 = 0;
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    public final JsonToken o0000Oo(char[] cArr, int i, boolean z, int i2) {
        C4493DxDJysLV5r dxDJysLV5r;
        int i3;
        byte b2;
        char[] cArr2 = cArr;
        int i4 = i;
        int i5 = i2;
        while (true) {
            int i6 = this.o0000o0;
            int i7 = this.o0000OoO;
            dxDJysLV5r = this.o000O0o;
            if (i6 < i7 || OoooOoO()) {
                byte[] bArr = this.o000OO0O;
                i3 = this.o0000o0;
                this.o0000o0 = i3 + 1;
                b2 = bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (b2 <= 57 && b2 >= 48) {
                    if (i4 >= cArr2.length) {
                        i4 = 0;
                        cArr2 = dxDJysLV5r.OyIbF7L6XB();
                    }
                    cArr2[i4] = (char) ((char) ((char) ((char) ((char) b2))));
                    i5++;
                    i4++;
                }
            } else {
                dxDJysLV5r.OooOO0(i4);
                return o000000(i5, z);
            }
        }
        if (b2 == 46 || b2 == 101 || b2 == 69) {
            return o0000OOo(cArr2, i4, b2, z, i5);
        }
        this.o0000o0 = i3;
        dxDJysLV5r.OooOO0(i4);
        if (this.o000OoO.DxDJysLV5r()) {
            byte[] bArr2 = this.o000OO0O;
            int i8 = this.o0000o0;
            this.o0000o0 = i8 + 1;
            o000O00(bArr2[i8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        }
        return o000000(i5, z);
    }

    public final JsonToken o0000Oo0() {
        int i;
        byte b2;
        C4493DxDJysLV5r dxDJysLV5r = this.o000O0o;
        char[] R7N8DF4OVS = dxDJysLV5r.R7N8DF4OVS();
        R7N8DF4OVS[0] = (char) ((char) ((char) ((char) 45)));
        if (this.o0000o0 >= this.o0000OoO) {
            o00ooo();
        }
        byte[] bArr = this.o000OO0O;
        int i2 = this.o0000o0;
        this.o0000o0 = i2 + 1;
        int i3 = bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (i3 < 48 || i3 > 57) {
            return o0000OO0(i3, true);
        }
        if (i3 == 48) {
            i3 = o000Oo0();
        }
        R7N8DF4OVS[1] = (char) ((char) ((char) ((char) ((char) i3))));
        int i4 = 2;
        int length = (this.o0000o0 + R7N8DF4OVS.length) - 2;
        int i5 = this.o0000OoO;
        if (length > i5) {
            length = i5;
        }
        int i6 = 1;
        while (true) {
            i = this.o0000o0;
            if (i >= length) {
                return o0000Oo(R7N8DF4OVS, i4, true, i6);
            }
            byte[] bArr2 = this.o000OO0O;
            this.o0000o0 = i + 1;
            b2 = bArr2[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (b2 >= 48 && b2 <= 57) {
                i6++;
                R7N8DF4OVS[i4] = (char) ((char) ((char) ((char) ((char) b2))));
                i4++;
            }
        }
        if (b2 == 46 || b2 == 101 || b2 == 69) {
            return o0000OOo(R7N8DF4OVS, i4, b2, true, i6);
        }
        this.o0000o0 = i;
        dxDJysLV5r.OooOO0(i4);
        if (this.o000OoO.DxDJysLV5r()) {
            o000O00(b2);
        }
        return o000000(i6, true);
    }

    public final JsonToken o0000OoO(int i) {
        int i2;
        byte b2;
        C4493DxDJysLV5r dxDJysLV5r = this.o000O0o;
        char[] R7N8DF4OVS = dxDJysLV5r.R7N8DF4OVS();
        if (i == 48) {
            i = o000Oo0();
        }
        R7N8DF4OVS[0] = (char) ((char) ((char) ((char) ((char) i))));
        int i3 = 1;
        int length = (this.o0000o0 + R7N8DF4OVS.length) - 1;
        int i4 = this.o0000OoO;
        if (length > i4) {
            length = i4;
        }
        int i5 = 1;
        while (true) {
            i2 = this.o0000o0;
            if (i2 >= length) {
                return o0000Oo(R7N8DF4OVS, i3, false, i5);
            }
            byte[] bArr = this.o000OO0O;
            this.o0000o0 = i2 + 1;
            b2 = bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (b2 >= 48 && b2 <= 57) {
                i5++;
                R7N8DF4OVS[i3] = (char) ((char) ((char) ((char) ((char) b2))));
                i3++;
            }
        }
        if (b2 == 46 || b2 == 101 || b2 == 69) {
            return o0000OOo(R7N8DF4OVS, i3, b2, false, i5);
        }
        this.o0000o0 = i2;
        dxDJysLV5r.OooOO0(i3);
        if (this.o000OoO.DxDJysLV5r()) {
            o000O00(b2);
        }
        return o000000(i5, false);
    }

    public final void o0000o(int i, int i2) {
        this.o0000o0 = i2;
        o0000o0o(i);
        throw null;
    }

    public final void o0000o0(int i) {
        if (i < 32) {
            Oooo000(i);
            throw null;
        } else {
            o0000o0O(i);
            throw null;
        }
    }

    public final void o0000o0O(int i) {
        OooOOoo("Invalid UTF-8 start byte 0x" + Integer.toHexString(i));
        throw null;
    }

    public final void o0000o0o(int i) {
        OooOOoo("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i));
        throw null;
    }

    public final char o0000oO() {
        if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
            byte[] bArr = this.o000OO0O;
            int i = this.o0000o0;
            this.o0000o0 = i + 1;
            byte b2 = bArr[i];
            if (b2 == 34 || b2 == 47 || b2 == 92) {
                return (char) b2;
            }
            if (b2 == 98) {
                return 8;
            }
            if (b2 == 102) {
                return 12;
            }
            if (b2 == 110) {
                return 10;
            }
            if (b2 == 114) {
                return 13;
            }
            if (b2 == 116) {
                return 9;
            }
            if (b2 != 117) {
                char o00000o0 = (char) o00000o0(b2);
                OooOOOo(o00000o0);
                return o00000o0;
            }
            int i2 = 0;
            int i3 = 0;
            while (i2 < 4) {
                if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
                    byte[] bArr2 = this.o000OO0O;
                    int i4 = this.o0000o0;
                    this.o0000o0 = i4 + 1;
                    byte b3 = bArr2[i4];
                    int Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(b3);
                    if (Wja3o2vx62 >= 0) {
                        i3 = (i3 << 4) | Wja3o2vx62;
                        i2++;
                    } else {
                        OooOoOO(b3, "expected a hex-digit for character escape sequence");
                        throw null;
                    }
                } else {
                    OooOo0o(" in character escape sequence");
                    throw null;
                }
            }
            return (char) i3;
        }
        OooOo0o(" in character escape sequence");
        throw null;
    }

    public final void o0000oO0(String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        while (true) {
            if (this.o0000o0 >= this.o0000OoO && !OoooOoO()) {
                break;
            }
            byte[] bArr = this.o000OO0O;
            int i = this.o0000o0;
            this.o0000o0 = i + 1;
            char o00000o0 = (char) o00000o0(bArr[i]);
            if (!Character.isJavaIdentifierPart(o00000o0)) {
                break;
            }
            sb.append(o00000o0);
        }
        OooOOoo("Unrecognized token '" + sb.toString() + "': was expecting " + str2);
        throw null;
    }

    public final void o0000oOO() {
        if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
            byte[] bArr = this.o000OO0O;
            int i = this.o0000o0;
            if (bArr[i] == 10) {
                this.o0000o0 = i + 1;
            }
        }
        this.o0000Oo0++;
        this.o0000Oo = this.o0000o0;
    }

    public final int o0000oOo(boolean z) {
        while (true) {
            if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
                byte[] bArr = this.o000OO0O;
                int i = this.o0000o0;
                int i2 = i + 1;
                this.o0000o0 = i2;
                byte b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (b2 > 32) {
                    if (b2 == 47) {
                        o0000oo0();
                    } else if (b2 == 35 && JsonParser$Feature.ALLOW_YAML_COMMENTS.enabledIn(this.o0000OO0)) {
                        o0000ooO();
                    } else if (z) {
                        return b2;
                    } else {
                        if (b2 == 58) {
                            z = true;
                        } else if (b2 < 32) {
                            Oooo000(b2);
                            throw null;
                        } else {
                            OooOoOO(b2, "was expecting a colon to separate field name and value");
                            throw null;
                        }
                    }
                } else if (b2 == 32) {
                    continue;
                } else if (b2 == 10) {
                    this.o0000Oo0++;
                    this.o0000Oo = i2;
                } else if (b2 == 13) {
                    o0000oOO();
                } else if (b2 != 9) {
                    Oooo000(b2);
                    throw null;
                }
            } else {
                throw new JsonParseException((C4736DxDJysLV5r) this, "Unexpected end-of-input within/between " + this.o000OoO.HISPj7KHQ7() + " entries");
            }
        }
    }

    public final void o0000oo0() {
        if (!JsonParser$Feature.ALLOW_COMMENTS.enabledIn(this.o0000OO0)) {
            OooOoOO(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
            throw null;
        } else if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
            byte[] bArr = this.o000OO0O;
            int i = this.o0000o0;
            this.o0000o0 = i + 1;
            byte b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (b2 == 47) {
                o0000ooO();
            } else if (b2 == 42) {
                int[] R7N8DF4OVS = HISPj7KHQ7.R7N8DF4OVS();
                while (true) {
                    if (this.o0000o0 >= this.o0000OoO && !OoooOoO()) {
                        break;
                    }
                    byte[] bArr2 = this.o000OO0O;
                    int i2 = this.o0000o0;
                    int i3 = i2 + 1;
                    this.o0000o0 = i3;
                    byte b3 = bArr2[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                    int i4 = R7N8DF4OVS[b3];
                    if (i4 != 0) {
                        if (i4 == 10) {
                            this.o0000Oo0++;
                            this.o0000Oo = i3;
                        } else if (i4 != 13) {
                            if (i4 == 42) {
                                if (i3 >= this.o0000OoO && !OoooOoO()) {
                                    break;
                                }
                                byte[] bArr3 = this.o000OO0O;
                                int i5 = this.o0000o0;
                                if (bArr3[i5] == 47) {
                                    this.o0000o0 = i5 + 1;
                                    return;
                                }
                            } else if (i4 == 2) {
                                o000();
                            } else if (i4 == 3) {
                                o000O000();
                            } else if (i4 == 4) {
                                o000OoO();
                            } else {
                                o0000o0(b3);
                                throw null;
                            }
                        } else {
                            o0000oOO();
                        }
                    }
                }
                OooOo0o(" in a comment");
                throw null;
            } else {
                OooOoOO(b2, "was expecting either '*' or '/' for a comment");
                throw null;
            }
        } else {
            OooOo0o(" in a comment");
            throw null;
        }
    }

    public final void o0000ooO() {
        int[] R7N8DF4OVS = HISPj7KHQ7.R7N8DF4OVS();
        while (true) {
            if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
                byte[] bArr = this.o000OO0O;
                int i = this.o0000o0;
                int i2 = i + 1;
                this.o0000o0 = i2;
                byte b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                int i3 = R7N8DF4OVS[b2];
                if (i3 != 0) {
                    if (i3 == 10) {
                        this.o0000Oo0++;
                        this.o0000Oo = i2;
                        return;
                    } else if (i3 == 13) {
                        o0000oOO();
                        return;
                    } else if (i3 == 42) {
                        continue;
                    } else if (i3 == 2) {
                        o000();
                    } else if (i3 == 3) {
                        o000O000();
                    } else if (i3 == 4) {
                        o000OoO();
                    } else if (i3 < 0) {
                        o0000o0(b2);
                        throw null;
                    }
                }
            } else {
                return;
            }
        }
    }

    public final String o000O(int i, int i2, int i3, int i4, int[] iArr) {
        while (true) {
            if (o000O[i3] != 0) {
                if (i3 == 34) {
                    if (r8 > 0) {
                        if (i >= iArr.length) {
                            iArr = o000O0o0(iArr.length, iArr);
                            this.o000O0o0 = iArr;
                        }
                        iArr[i] = o000O0oo(r6, r8);
                        i++;
                    }
                    String OooO0Oo = this.o000O0oO.OooO0Oo(i, iArr);
                    return OooO0Oo == null ? o000O00O(i, r8, iArr) : OooO0Oo;
                }
                if (i3 != 92) {
                    Oooo00O(i3, "name");
                } else {
                    i3 = o0000oO();
                }
                if (i3 > 127) {
                    int i5 = 0;
                    if (r8 >= 4) {
                        if (i >= iArr.length) {
                            iArr = o000O0o0(iArr.length, iArr);
                            this.o000O0o0 = iArr;
                        }
                        iArr[i] = r6;
                        i++;
                        r6 = 0;
                        r8 = 0;
                    }
                    int i6 = r6 << 8;
                    if (i3 < 2048) {
                        r6 = i6 | (i3 >> 6) | PsExtractor.AUDIO_STREAM;
                        r8++;
                    } else {
                        int i7 = i6 | (i3 >> 12) | 224;
                        int i8 = r8 + 1;
                        if (i8 >= 4) {
                            if (i >= iArr.length) {
                                iArr = o000O0o0(iArr.length, iArr);
                                this.o000O0o0 = iArr;
                            }
                            iArr[i] = i7;
                            i++;
                            i8 = 0;
                        } else {
                            i5 = i7;
                        }
                        r6 = (i5 << 8) | ((i3 >> 6) & 63) | 128;
                        r8 = i8 + 1;
                    }
                    i3 = (i3 & 63) | 128;
                }
            }
            if (r8 < 4) {
                i4 = r8 + 1;
                i2 = (r6 << 8) | i3;
            } else {
                if (i >= iArr.length) {
                    iArr = o000O0o0(iArr.length, iArr);
                    this.o000O0o0 = iArr;
                }
                iArr[i] = r6;
                i++;
                i2 = i3;
                i4 = 1;
            }
            if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
                byte[] bArr = this.o000OO0O;
                int i9 = this.o0000o0;
                this.o0000o0 = i9 + 1;
                i3 = bArr[i9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            } else {
                OooOo0o(" in field name");
                throw null;
            }
        }
    }

    public final String o000O0(int i, int i2) {
        int o000O0oo2 = o000O0oo(i, i2);
        String OooO00o = this.o000O0oO.OooO00o(o000O0oo2);
        if (OooO00o != null) {
            return OooO00o;
        }
        int[] iArr = this.o000O0o0;
        iArr[0] = o000O0oo2;
        return o000O00O(1, i2, iArr);
    }

    public final void o000O00(int i) {
        int i2 = this.o0000o0 + 1;
        this.o0000o0 = i2;
        if (i == 13) {
            o0000oOO();
        } else if (i != 32 && i != 9) {
            if (i == 10) {
                this.o0000Oo0++;
                this.o0000Oo = i2;
                return;
            }
            OooOoOO(i, "Expected space separating root-level values");
            throw null;
        }
    }

    public final void o000O000() {
        if (this.o0000o0 >= this.o0000OoO) {
            o00ooo();
        }
        byte[] bArr = this.o000OO0O;
        int i = this.o0000o0;
        int i2 = i + 1;
        this.o0000o0 = i2;
        byte b2 = bArr[i];
        if ((b2 & 192) == 128) {
            if (i2 >= this.o0000OoO) {
                o00ooo();
            }
            byte[] bArr2 = this.o000OO0O;
            int i3 = this.o0000o0;
            int i4 = i3 + 1;
            this.o0000o0 = i4;
            byte b3 = bArr2[i3];
            if ((b3 & 192) != 128) {
                o0000o(b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i4);
                throw null;
            }
            return;
        }
        o0000o(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i2);
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x00bb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String o000O00O(int r19, int r20, int[] r21) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            int r4 = r1 << 2
            r5 = 4
            int r4 = r4 - r5
            int r4 = r4 + r2
            r7 = 3
            if (r2 >= r5) goto L_0x001c
            int r8 = r1 + -1
            r9 = r3[r8]
            int r10 = 4 - r2
            int r10 = r10 << r7
            int r10 = r9 << r10
            r3[r8] = r10
            goto L_0x001d
        L_0x001c:
            r9 = 0
        L_0x001d:
            oOOO0O0O.o0OOooO0.DxDJysLV5r r8 = r0.o000O0o
            char[] r10 = r8.R7N8DF4OVS()
            r11 = 0
            r12 = 0
        L_0x0025:
            if (r11 >= r4) goto L_0x0104
            int r13 = r11 >> 2
            r13 = r3[r13]
            r14 = r11 & 3
            int r14 = 3 - r14
            int r14 = r14 << r7
            int r13 = r13 >> r14
            r14 = r13 & 255(0xff, float:3.57E-43)
            int r15 = r11 + 1
            r5 = 127(0x7f, float:1.78E-43)
            if (r14 <= r5) goto L_0x00eb
            r5 = r13 & 224(0xe0, float:3.14E-43)
            r6 = 192(0xc0, float:2.69E-43)
            r16 = 0
            if (r5 != r6) goto L_0x0045
            r5 = r13 & 31
            r6 = 1
            goto L_0x0058
        L_0x0045:
            r5 = r13 & 240(0xf0, float:3.36E-43)
            r6 = 224(0xe0, float:3.14E-43)
            if (r5 != r6) goto L_0x004f
            r5 = r13 & 15
            r6 = 2
            goto L_0x0058
        L_0x004f:
            r5 = r13 & 248(0xf8, float:3.48E-43)
            r6 = 240(0xf0, float:3.36E-43)
            if (r5 != r6) goto L_0x00e7
            r5 = r13 & 7
            r6 = 3
        L_0x0058:
            int r13 = r15 + r6
            if (r13 > r4) goto L_0x00e1
            int r13 = r15 >> 2
            r13 = r3[r13]
            r14 = r15 & 3
            r15 = 3
            int r14 = 3 - r14
            int r14 = r14 << r15
            int r13 = r13 >> r14
            int r14 = r11 + 2
            r15 = r13 & 192(0xc0, float:2.69E-43)
            r7 = 128(0x80, float:1.794E-43)
            if (r15 != r7) goto L_0x00dd
            int r5 = r5 << 6
            r13 = r13 & 63
            r5 = r5 | r13
            r13 = 1
            if (r6 <= r13) goto L_0x00b6
            int r13 = r14 >> 2
            r13 = r3[r13]
            r14 = r14 & 3
            r15 = 3
            int r14 = 3 - r14
            int r14 = r14 << r15
            int r13 = r13 >> r14
            int r14 = r11 + 3
            r15 = r13 & 192(0xc0, float:2.69E-43)
            if (r15 != r7) goto L_0x00b2
            r13 = r13 & 63
            int r5 = r5 << 6
            r5 = r5 | r13
            r13 = 2
            if (r6 <= r13) goto L_0x00b6
            int r13 = r14 >> 2
            r13 = r3[r13]
            r14 = r14 & 3
            r17 = 3
            int r14 = 3 - r14
            int r14 = r14 << 3
            int r13 = r13 >> r14
            int r11 = r11 + 4
            r14 = r13 & 192(0xc0, float:2.69E-43)
            if (r14 != r7) goto L_0x00aa
            int r5 = r5 << 6
            r7 = r13 & 63
            r5 = r5 | r7
            r14 = r11
            goto L_0x00b0
        L_0x00aa:
            r1 = r13 & 255(0xff, float:3.57E-43)
            r0.o0000o0o(r1)
            throw r16
        L_0x00b0:
            r7 = 2
            goto L_0x00b9
        L_0x00b2:
            r0.o0000o0o(r13)
            throw r16
        L_0x00b6:
            r17 = 3
            goto L_0x00b0
        L_0x00b9:
            if (r6 <= r7) goto L_0x00da
            r6 = 65536(0x10000, float:9.18355E-41)
            int r5 = r5 - r6
            int r6 = r10.length
            if (r12 < r6) goto L_0x00c5
            char[] r10 = r8.SJowARcXwM()
        L_0x00c5:
            int r6 = r5 >> 10
            r7 = 55296(0xd800, float:7.7486E-41)
            int r6 = r6 + r7
            char r6 = (char) r6
            char r6 = (char) r6
            char r6 = (char) r6
            char r6 = (char) r6
            char r6 = (char) r6
            r10[r12] = r6
            r5 = r5 & 1023(0x3ff, float:1.434E-42)
            r6 = 56320(0xdc00, float:7.8921E-41)
            r5 = r5 | r6
            int r12 = r12 + 1
        L_0x00da:
            r11 = r14
            r14 = r5
            goto L_0x00ee
        L_0x00dd:
            r0.o0000o0o(r13)
            throw r16
        L_0x00e1:
            java.lang.String r1 = " in field name"
            r0.OooOo0o(r1)
            throw r16
        L_0x00e7:
            r0.o0000o0O(r14)
            throw r16
        L_0x00eb:
            r17 = r7
            r11 = r15
        L_0x00ee:
            int r5 = r10.length
            if (r12 < r5) goto L_0x00f6
            char[] r5 = r8.SJowARcXwM()
            r10 = r5
        L_0x00f6:
            char r5 = (char) r14
            char r5 = (char) r5
            char r5 = (char) r5
            char r5 = (char) r5
            char r5 = (char) r5
            r10[r12] = r5
            int r12 = r12 + 1
            r7 = r17
            r5 = 4
            goto L_0x0025
        L_0x0104:
            java.lang.String r4 = new java.lang.String
            r5 = 0
            r4.<init>(r10, r5, r12)
            r5 = 4
            if (r2 >= r5) goto L_0x0111
            int r2 = r1 + -1
            r3[r2] = r9
        L_0x0111:
            oOOO0O0O.o0OO0OoO.Wja3o2vx62 r2 = r0.o000O0oO
            java.lang.String r1 = r2.R7N8DF4OVS(r4, r3, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0O0O.SJowARcXwM.o000O00O(int, int, int[]):java.lang.String");
    }

    public final void o000O0O() {
        this.o000O0O = this.o0000Oo0;
        this.o000Ooo = this.o0000o0 - this.o0000Oo;
    }

    public final String o000O0O0(int[] iArr, int i, int i2, int i3) {
        if (i >= iArr.length) {
            iArr = o000O0o0(iArr.length, iArr);
            this.o000O0o0 = iArr;
        }
        int i4 = i + 1;
        iArr[i] = o000O0oo(i2, i3);
        String OooO0Oo = this.o000O0oO.OooO0Oo(i4, iArr);
        return OooO0Oo == null ? o000O00O(i4, i3, iArr) : OooO0Oo;
    }

    public final String o000O0Oo(int i, int i2, int i3) {
        int o000O0oo2 = o000O0oo(i2, i3);
        String OooO0O0 = this.o000O0oO.OooO0O0(i, o000O0oo2);
        if (OooO0O0 != null) {
            return OooO0O0;
        }
        int[] iArr = this.o000O0o0;
        iArr[0] = i;
        iArr[1] = o000O0oo2;
        return o000O00O(2, i3, iArr);
    }

    public final int o000O0o() {
        byte b2;
        while (true) {
            if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
                byte[] bArr = this.o000OO0O;
                int i = this.o0000o0;
                int i2 = i + 1;
                this.o0000o0 = i2;
                b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (b2 > 32) {
                    if (b2 == 47) {
                        o0000oo0();
                    } else if (b2 != 35 || !JsonParser$Feature.ALLOW_YAML_COMMENTS.enabledIn(this.o0000OO0)) {
                        return b2;
                    } else {
                        o0000ooO();
                    }
                } else if (b2 == 32) {
                    continue;
                } else if (b2 == 10) {
                    this.o0000Oo0++;
                    this.o0000Oo = i2;
                } else if (b2 == 13) {
                    o0000oOO();
                } else if (b2 != 9) {
                    Oooo000(b2);
                    throw null;
                }
            } else {
                throw new JsonParseException((C4736DxDJysLV5r) this, "Unexpected end-of-input within/between " + this.o000OoO.HISPj7KHQ7() + " entries");
            }
        }
        return b2;
    }

    public final int o000O0oO() {
        if (this.o0000o0 >= this.o0000OoO) {
            o00ooo();
        }
        byte[] bArr = this.o000OO0O;
        int i = this.o0000o0;
        this.o0000o0 = i + 1;
        return bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final int o000OO(int i) {
        byte[] bArr = this.o000OO0O;
        int i2 = this.o0000o0;
        int i3 = i2 + 1;
        this.o0000o0 = i3;
        byte b2 = bArr[i2];
        if ((b2 & 192) == 128) {
            int i4 = i2 + 2;
            this.o0000o0 = i4;
            byte b3 = bArr[i3];
            if ((b3 & 192) == 128) {
                return ((((i & 15) << 6) | (b2 & 63)) << 6) | (b3 & 63);
            }
            o0000o(b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i4);
            throw null;
        }
        o0000o(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i3);
        throw null;
    }

    public final String o000OO00(int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.o000O0o0;
        iArr[0] = i;
        iArr[1] = i2;
        return o000O(2, i3, i4, i5, iArr);
    }

    public final String o000OO0O(int i, int i2, int i3, int i4) {
        int o000O0oo2 = o000O0oo(i3, i4);
        String OooO0OO = this.o000O0oO.OooO0OO(i, i2, o000O0oo2);
        if (OooO0OO != null) {
            return OooO0OO;
        }
        int[] iArr = this.o000O0o0;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = o000O0oo(o000O0oo2, i4);
        return o000O00O(3, i4, iArr);
    }

    public final int o000Oo0() {
        byte b2;
        if ((this.o0000o0 >= this.o0000OoO && !OoooOoO()) || (b2 = this.o000OO0O[this.o0000o0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) < 48 || b2 > 57) {
            return 48;
        }
        if (JsonParser$Feature.ALLOW_NUMERIC_LEADING_ZEROS.enabledIn(this.o0000OO0)) {
            this.o0000o0++;
            if (b2 == 48) {
                do {
                    if (this.o0000o0 >= this.o0000OoO && !OoooOoO()) {
                        break;
                    }
                    byte[] bArr = this.o000OO0O;
                    int i = this.o0000o0;
                    b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                    if (b2 < 48 || b2 > 57) {
                        return 48;
                    }
                    this.o0000o0 = i + 1;
                } while (b2 == 48);
            }
            return b2;
        }
        OooOOoo("Invalid numeric value: Leading zeroes not allowed");
        throw null;
    }

    public final void o000OoO() {
        if (this.o0000o0 >= this.o0000OoO) {
            o00ooo();
        }
        byte[] bArr = this.o000OO0O;
        int i = this.o0000o0;
        int i2 = i + 1;
        this.o0000o0 = i2;
        byte b2 = bArr[i];
        if ((b2 & 192) == 128) {
            if (i2 >= this.o0000OoO) {
                o00ooo();
            }
            byte[] bArr2 = this.o000OO0O;
            int i3 = this.o0000o0;
            int i4 = i3 + 1;
            this.o0000o0 = i4;
            byte b3 = bArr2[i3];
            if ((b3 & 192) == 128) {
                if (i4 >= this.o0000OoO) {
                    o00ooo();
                }
                byte[] bArr3 = this.o000OO0O;
                int i5 = this.o0000o0;
                int i6 = i5 + 1;
                this.o0000o0 = i6;
                byte b4 = bArr3[i5];
                if ((b4 & 192) != 128) {
                    o0000o(b4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i6);
                    throw null;
                }
                return;
            }
            o0000o(b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i4);
            throw null;
        }
        o0000o(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i2);
        throw null;
    }

    public final int o000Ooo() {
        byte b2;
        while (true) {
            if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
                byte[] bArr = this.o000OO0O;
                int i = this.o0000o0;
                int i2 = i + 1;
                this.o0000o0 = i2;
                b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (b2 > 32) {
                    if (b2 == 47) {
                        o0000oo0();
                    } else if (b2 != 35 || !JsonParser$Feature.ALLOW_YAML_COMMENTS.enabledIn(this.o0000OO0)) {
                        return b2;
                    } else {
                        o0000ooO();
                    }
                } else if (b2 == 32) {
                    continue;
                } else if (b2 == 10) {
                    this.o0000Oo0++;
                    this.o0000Oo = i2;
                } else if (b2 == 13) {
                    o0000oOO();
                } else if (b2 != 9) {
                    Oooo000(b2);
                    throw null;
                }
            } else {
                OooOOO();
                return -1;
            }
        }
        return b2;
    }
}
