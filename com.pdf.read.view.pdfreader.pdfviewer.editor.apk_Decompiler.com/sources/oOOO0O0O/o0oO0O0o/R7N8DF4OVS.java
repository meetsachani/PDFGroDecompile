package oOOO0O0O.o0OO0O0O;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser$Feature;
import com.fasterxml.jackson.core.JsonToken;
import java.io.IOException;
import java.io.Reader;
import oOOO0O0O.o0OO00o.C3960Wja3o2vx62;
import oOOO0O0O.o0OO0O0.HISPj7KHQ7;
import oOOO0O0O.o0OO0O0.Wja3o2vx62;
import oOOO0O0O.o0OO0OoO.DxDJysLV5r;
import oOOO0O0O.o0OOooO0.C4493DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;

public final class R7N8DF4OVS extends C3960Wja3o2vx62 {
    public static final int[] o000O = HISPj7KHQ7.cWbN6pumKk();
    public char[] o000O0O0;
    public final boolean o000O0Oo;
    public Reader o000O0o0;
    public final DxDJysLV5r o000O0oO;
    public boolean o000O0oo;
    public final int o000OO0O;

    public R7N8DF4OVS(Wja3o2vx62 wja3o2vx62, int i, Reader reader, DxDJysLV5r dxDJysLV5r) {
        super(wja3o2vx62, i);
        this.o000O0o0 = reader;
        if (wja3o2vx62.cWbN6pumKk == null) {
            char[] Wja3o2vx62 = wja3o2vx62.HISPj7KHQ7.Wja3o2vx62(0, 0);
            wja3o2vx62.cWbN6pumKk = Wja3o2vx62;
            this.o000O0O0 = Wja3o2vx62;
            this.o0000o0 = 0;
            this.o0000OoO = 0;
            this.o000O0oO = dxDJysLV5r;
            this.o000OO0O = dxDJysLV5r.BsUTWEAMAI();
            this.o000O0Oo = true;
            return;
        }
        throw new IllegalStateException("Trying to call same allocXxx() method second time");
    }

    public final String DxDJysLV5r() {
        JsonToken jsonToken = this.o0000OO;
        JsonToken jsonToken2 = JsonToken.VALUE_STRING;
        C4493DxDJysLV5r dxDJysLV5r = this.o000O0o;
        if (jsonToken == jsonToken2) {
            if (this.o000O0oo) {
                this.o000O0oo = false;
                int i = this.o0000o0;
                int i2 = this.o0000OoO;
                int[] iArr = o000O;
                if (i < i2) {
                    int length = iArr.length;
                    while (true) {
                        char[] cArr = this.o000O0O0;
                        char c = cArr[i];
                        if (c >= length || iArr[c] == 0) {
                            i++;
                            if (i >= i2) {
                                break;
                            }
                        } else if (c == '\"') {
                            int i3 = this.o0000o0;
                            dxDJysLV5r.OooO0oO(i3, cArr, i - i3);
                            this.o0000o0 = i + 1;
                        }
                    }
                }
                char[] cArr2 = this.o000O0O0;
                int i4 = this.o0000o0;
                dxDJysLV5r.OooO0o(i4, cArr2, i - i4);
                this.o0000o0 = i;
                char[] OooO00o = dxDJysLV5r.OooO00o();
                int OooO0O0 = dxDJysLV5r.OooO0O0();
                int length2 = iArr.length;
                while (true) {
                    if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
                        char[] cArr3 = this.o000O0O0;
                        int i5 = this.o0000o0;
                        this.o0000o0 = i5 + 1;
                        char c2 = cArr3[i5];
                        if (c2 < length2 && iArr[c2] != 0) {
                            if (c2 == '\"') {
                                dxDJysLV5r.OooOO0(OooO0O0);
                                break;
                            } else if (c2 == '\\') {
                                c2 = o00000o0();
                            } else if (c2 < ' ') {
                                Oooo00O(c2, "string value");
                            }
                        }
                        if (OooO0O0 >= OooO00o.length) {
                            OooO00o = dxDJysLV5r.OyIbF7L6XB();
                            OooO0O0 = 0;
                        }
                        OooO00o[OooO0O0] = (char) ((char) ((char) ((char) c2)));
                        OooO0O0++;
                    } else {
                        OooOo0o(": was expecting closing quote for a string value");
                        throw null;
                    }
                }
            }
            return dxDJysLV5r.BsUTWEAMAI();
        } else if (jsonToken == null) {
            return null;
        } else {
            int id = jsonToken.id();
            return id != 5 ? (id == 6 || id == 7 || id == 8) ? dxDJysLV5r.BsUTWEAMAI() : jsonToken.asString() : this.o000OoO.BsUTWEAMAI;
        }
    }

    public final void Oooo0o0() {
        if (this.o000O0o0 != null) {
            if (this.o0000o0o.DxDJysLV5r || JsonParser$Feature.AUTO_CLOSE_SOURCE.enabledIn(this.o0000OO0)) {
                this.o000O0o0.close();
            }
            this.o000O0o0 = null;
        }
    }

    public final void OoooO00() {
        char[] cArr;
        DxDJysLV5r dxDJysLV5r;
        super.OoooO00();
        DxDJysLV5r dxDJysLV5r2 = this.o000O0oO;
        if (dxDJysLV5r2.eyd3OXAZgV && (dxDJysLV5r = dxDJysLV5r2.SJowARcXwM) != null && dxDJysLV5r2.Wja3o2vx62) {
            int i = dxDJysLV5r2.OyIbF7L6XB;
            if (i > 12000) {
                synchronized (dxDJysLV5r) {
                    dxDJysLV5r.R7N8DF4OVS(256);
                    dxDJysLV5r.eyd3OXAZgV = false;
                }
            } else if (i > dxDJysLV5r.OyIbF7L6XB) {
                synchronized (dxDJysLV5r) {
                    dxDJysLV5r.OooO0O0 = dxDJysLV5r2.OooO0O0;
                    dxDJysLV5r.HISPj7KHQ7 = dxDJysLV5r2.HISPj7KHQ7;
                    dxDJysLV5r.OyIbF7L6XB = dxDJysLV5r2.OyIbF7L6XB;
                    dxDJysLV5r.OooO00o = dxDJysLV5r2.OooO00o;
                    dxDJysLV5r.BsUTWEAMAI = dxDJysLV5r2.BsUTWEAMAI;
                    dxDJysLV5r.R7N8DF4OVS = dxDJysLV5r2.R7N8DF4OVS;
                    dxDJysLV5r.eyd3OXAZgV = false;
                }
            }
            dxDJysLV5r2.eyd3OXAZgV = false;
        }
        if (this.o000O0Oo && (cArr = this.o000O0O0) != null) {
            this.o000O0O0 = null;
            Wja3o2vx62 wja3o2vx62 = this.o0000o0o;
            char[] cArr2 = wja3o2vx62.cWbN6pumKk;
            if (cArr == cArr2 || cArr.length > cArr2.length) {
                wja3o2vx62.cWbN6pumKk = null;
                wja3o2vx62.HISPj7KHQ7.Wja3o2vx62[0] = cArr;
                return;
            }
            throw new IllegalArgumentException("Trying to release buffer not owned by the context");
        }
    }

    public final boolean OoooOoO() {
        int i = this.o0000OoO;
        this.o0000OOo += (long) i;
        this.o0000Oo -= i;
        Reader reader = this.o000O0o0;
        if (reader != null) {
            char[] cArr = this.o000O0O0;
            int read = reader.read(cArr, 0, cArr.length);
            if (read > 0) {
                this.o0000o0 = 0;
                this.o0000OoO = read;
                return true;
            }
            Oooo0o0();
            if (read == 0) {
                throw new IOException("Reader returned 0 characters when trying to read " + this.o0000OoO);
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:177:0x0300, code lost:
        if (r7 != '#') goto L_0x035a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x031c, code lost:
        if (r7 != '#') goto L_0x035a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x0340, code lost:
        if (r7 != '#') goto L_0x035a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x0357, code lost:
        if (r7 != '#') goto L_0x035a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x035a, code lost:
        r6.o0000o0++;
        r1 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:389:0x05f1, code lost:
        if (r1 == '.') goto L_0x0614;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a7, code lost:
        if (r1 == '#') goto L_0x00c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:391:0x05f5, code lost:
        if (r1 == 'e') goto L_0x0614;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:393:0x05f9, code lost:
        if (r1 != 'E') goto L_0x05fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:394:0x05fc, code lost:
        r6.o0000o0 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:395:0x0604, code lost:
        if (r6.o000OoO.DxDJysLV5r() == false) goto L_0x0609;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:396:0x0606, code lost:
        o0000o0(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:397:0x0609, code lost:
        r11.OooO0oO(r3, r6.o000O0O0, r4 - r3);
        r0 = o000000(r5, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:398:0x0614, code lost:
        r6.o0000o0 = r7;
        r0 = o0000O0O(r1, r3, r7, r5, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00b2, code lost:
        if (r1 == 9) goto L_0x00b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00c6, code lost:
        if (r1 == '#') goto L_0x00c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00e2, code lost:
        o0000OOO();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00e9, code lost:
        Oooo000(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00ec, code lost:
        throw null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:286:0x0476  */
    /* JADX WARNING: Removed duplicated region for block: B:447:0x047b A[SYNTHETIC] */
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
            r0 = 0
            r6.o0000oO0 = r0
            boolean r1 = r6.o000O0oo
            java.lang.String r3 = "string value"
            r4 = 92
            java.lang.String r5 = ": was expecting closing quote for a string value"
            r7 = 34
            r8 = 32
            if (r1 == 0) goto L_0x007d
            r6.o000O0oo = r0
            int r1 = r6.o0000o0
            int r9 = r6.o0000OoO
            char[] r10 = r6.o000O0O0
        L_0x0048:
            if (r1 < r9) goto L_0x005b
            r6.o0000o0 = r1
            boolean r1 = r19.OoooOoO()
            if (r1 == 0) goto L_0x0057
            int r1 = r6.o0000o0
            int r9 = r6.o0000OoO
            goto L_0x005b
        L_0x0057:
            r6.OooOo0o(r5)
            throw r2
        L_0x005b:
            int r11 = r1 + 1
            char r1 = r10[r1]
            if (r1 > r4) goto L_0x007b
            if (r1 != r4) goto L_0x006d
            r6.o0000o0 = r11
            r19.o00000o0()
            int r1 = r6.o0000o0
            int r9 = r6.o0000OoO
            goto L_0x0048
        L_0x006d:
            if (r1 > r7) goto L_0x007b
            if (r1 != r7) goto L_0x0074
            r6.o0000o0 = r11
            goto L_0x007d
        L_0x0074:
            if (r1 >= r8) goto L_0x007b
            r6.o0000o0 = r11
            r6.Oooo00O(r1, r3)
        L_0x007b:
            r1 = r11
            goto L_0x0048
        L_0x007d:
            int r1 = r6.o0000o0
            int r9 = r6.o0000OoO
            r10 = 1
            r11 = 10
            r12 = 13
            r13 = 9
            r14 = 47
            r15 = 35
            if (r1 < r9) goto L_0x0099
            boolean r1 = r19.OoooOoO()
            if (r1 != 0) goto L_0x0099
            r19.OooOOO()
            r1 = -1
            goto L_0x00ed
        L_0x0099:
            char[] r1 = r6.o000O0O0
            int r9 = r6.o0000o0
            int r4 = r9 + 1
            r6.o0000o0 = r4
            char r1 = r1[r9]
            if (r1 <= r8) goto L_0x00aa
            if (r1 == r14) goto L_0x00c8
            if (r1 != r15) goto L_0x00ed
            goto L_0x00c8
        L_0x00aa:
            if (r1 == r8) goto L_0x00b4
            if (r1 != r11) goto L_0x00af
            goto L_0x00d6
        L_0x00af:
            if (r1 != r12) goto L_0x00b2
            goto L_0x00e2
        L_0x00b2:
            if (r1 != r13) goto L_0x00e9
        L_0x00b4:
            int r1 = r6.o0000o0
            int r4 = r6.o0000OoO
            if (r1 >= r4) goto L_0x00cd
            char[] r4 = r6.o000O0O0
            int r9 = r1 + 1
            r6.o0000o0 = r9
            char r1 = r4[r1]
            if (r1 <= r8) goto L_0x00d2
            if (r1 == r14) goto L_0x00c8
            if (r1 != r15) goto L_0x00ed
        L_0x00c8:
            int r1 = r6.o0000o0
            int r1 = r1 - r10
            r6.o0000o0 = r1
        L_0x00cd:
            int r1 = r19.o0000OoO()
            goto L_0x00ed
        L_0x00d2:
            if (r1 == r8) goto L_0x00b4
            if (r1 != r11) goto L_0x00e0
        L_0x00d6:
            int r1 = r6.o0000Oo0
            int r1 = r1 + r10
            r6.o0000Oo0 = r1
            int r1 = r6.o0000o0
            r6.o0000Oo = r1
            goto L_0x00b4
        L_0x00e0:
            if (r1 != r12) goto L_0x00e6
        L_0x00e2:
            r19.o0000OOO()
            goto L_0x00b4
        L_0x00e6:
            if (r1 != r13) goto L_0x00e9
            goto L_0x00b4
        L_0x00e9:
            r6.Oooo000(r1)
            throw r2
        L_0x00ed:
            if (r1 >= 0) goto L_0x00f5
            r19.close()
            r6.o0000OO = r2
            return r2
        L_0x00f5:
            r4 = 125(0x7d, float:1.75E-43)
            r9 = 93
            if (r1 != r9) goto L_0x011d
            int r0 = r6.o0000o0
            int r3 = r6.o0000Oo0
            r6.o000O0O = r3
            int r3 = r6.o0000Oo
            int r0 = r0 - r3
            r6.o000Ooo = r0
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r6.o000OoO
            boolean r0 = r0.Wja3o2vx62()
            if (r0 == 0) goto L_0x0119
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r6.o000OoO
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r0.SJowARcXwM
            r6.o000OoO = r0
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.END_ARRAY
            r6.o0000OO = r0
            return r0
        L_0x0119:
            r6.o000oOoO(r4, r1)
            throw r2
        L_0x011d:
            if (r1 != r4) goto L_0x0141
            int r0 = r6.o0000o0
            int r3 = r6.o0000Oo0
            r6.o000O0O = r3
            int r3 = r6.o0000Oo
            int r0 = r0 - r3
            r6.o000Ooo = r0
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r6.o000OoO
            boolean r0 = r0.eyd3OXAZgV()
            if (r0 == 0) goto L_0x013d
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r6.o000OoO
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r0.SJowARcXwM
            r6.o000OoO = r0
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.END_OBJECT
            r6.o0000OO = r0
            return r0
        L_0x013d:
            r6.o000oOoO(r9, r1)
            throw r2
        L_0x0141:
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r4 = r6.o000OoO
            int r9 = r4.HISPj7KHQ7
            int r9 = r9 + r10
            r4.HISPj7KHQ7 = r9
            int r4 = r4.Wja3o2vx62
            if (r4 == 0) goto L_0x01a6
            if (r9 <= 0) goto L_0x01a6
            r4 = 44
            if (r1 != r4) goto L_0x0189
        L_0x0152:
            int r1 = r6.o0000o0
            int r4 = r6.o0000OoO
            if (r1 >= r4) goto L_0x016b
            char[] r4 = r6.o000O0O0
            int r9 = r1 + 1
            r6.o0000o0 = r9
            char r4 = r4[r1]
            if (r4 <= r8) goto L_0x0170
            if (r4 == r14) goto L_0x0169
            if (r4 != r15) goto L_0x0167
            goto L_0x0169
        L_0x0167:
            r1 = r4
            goto L_0x01a6
        L_0x0169:
            r6.o0000o0 = r1
        L_0x016b:
            int r1 = r19.o0000OO()
            goto L_0x01a6
        L_0x0170:
            if (r4 >= r8) goto L_0x0152
            if (r4 != r11) goto L_0x017c
            int r1 = r6.o0000Oo0
            int r1 = r1 + r10
            r6.o0000Oo0 = r1
            r6.o0000Oo = r9
            goto L_0x0152
        L_0x017c:
            if (r4 != r12) goto L_0x0182
            r19.o0000OOO()
            goto L_0x0152
        L_0x0182:
            if (r4 != r13) goto L_0x0185
            goto L_0x0152
        L_0x0185:
            r6.Oooo000(r4)
            throw r2
        L_0x0189:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "was expecting comma to separate "
            r0.<init>(r3)
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r3 = r6.o000OoO
            java.lang.String r3 = r3.HISPj7KHQ7()
            r0.append(r3)
            java.lang.String r3 = " entries"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r6.OooOoOO(r1, r0)
            throw r2
        L_0x01a6:
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r4 = r6.o000OoO
            boolean r9 = r4.eyd3OXAZgV()
            r4 = 39
            oOOO0O0O.o0OOooO0.DxDJysLV5r r11 = r6.o000O0o
            if (r9 == 0) goto L_0x038c
            int r12 = r6.o0000o0
            oOOO0O0O.o0OO0OoO.DxDJysLV5r r2 = r6.o000O0oO
            int[] r13 = o000O
            int r15 = r6.o000OO0O
            if (r1 != r7) goto L_0x01ee
        L_0x01bc:
            int r1 = r6.o0000OoO
            if (r12 >= r1) goto L_0x01e4
            char[] r1 = r6.o000O0O0
            char r14 = r1[r12]
            int r8 = r13.length
            if (r14 >= r8) goto L_0x01da
            r8 = r13[r14]
            if (r8 == 0) goto L_0x01da
            if (r14 != r7) goto L_0x01e4
            int r8 = r6.o0000o0
            int r13 = r12 + 1
            r6.o0000o0 = r13
            int r12 = r12 - r8
            java.lang.String r1 = r2.DxDJysLV5r(r8, r12, r1, r15)
            goto L_0x02d1
        L_0x01da:
            int r15 = r15 * 33
            int r15 = r15 + r14
            int r12 = r12 + 1
            r8 = 32
            r14 = 47
            goto L_0x01bc
        L_0x01e4:
            int r1 = r6.o0000o0
            r6.o0000o0 = r12
            java.lang.String r1 = r6.o000OO(r1, r15, r7)
            goto L_0x02d1
        L_0x01ee:
            int r8 = r6.o0000OO0
            if (r1 != r4) goto L_0x0230
            com.fasterxml.jackson.core.JsonParser$Feature r12 = com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_SINGLE_QUOTES
            boolean r12 = r12.enabledIn(r8)
            if (r12 == 0) goto L_0x0230
            int r1 = r6.o0000o0
            int r8 = r6.o0000OoO
            if (r1 >= r8) goto L_0x0226
            int r12 = r13.length
        L_0x0201:
            char[] r14 = r6.o000O0O0
            char r7 = r14[r1]
            if (r7 != r4) goto L_0x0214
            int r7 = r6.o0000o0
            int r8 = r1 + 1
            r6.o0000o0 = r8
            int r1 = r1 - r7
            java.lang.String r1 = r2.DxDJysLV5r(r7, r1, r14, r15)
            goto L_0x02d1
        L_0x0214:
            if (r7 >= r12) goto L_0x021b
            r14 = r13[r7]
            if (r14 == 0) goto L_0x021b
            goto L_0x0226
        L_0x021b:
            int r15 = r15 * 33
            int r15 = r15 + r7
            int r1 = r1 + 1
            if (r1 < r8) goto L_0x0223
            goto L_0x0226
        L_0x0223:
            r7 = 34
            goto L_0x0201
        L_0x0226:
            int r2 = r6.o0000o0
            r6.o0000o0 = r1
            java.lang.String r1 = r6.o000OO(r2, r15, r4)
            goto L_0x02d1
        L_0x0230:
            com.fasterxml.jackson.core.JsonParser$Feature r7 = com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_UNQUOTED_FIELD_NAMES
            boolean r7 = r7.enabledIn(r8)
            if (r7 == 0) goto L_0x0385
            int[] r7 = oOOO0O0O.o0OO0O0.HISPj7KHQ7.SJowARcXwM()
            int r8 = r7.length
            if (r1 >= r8) goto L_0x0247
            r12 = r7[r1]
            if (r12 != 0) goto L_0x0245
            r12 = r10
            goto L_0x024c
        L_0x0245:
            r12 = r0
            goto L_0x024c
        L_0x0247:
            char r12 = (char) r1
            boolean r12 = java.lang.Character.isJavaIdentifierPart(r12)
        L_0x024c:
            if (r12 == 0) goto L_0x037e
            int r1 = r6.o0000o0
            int r12 = r6.o0000OoO
            if (r1 >= r12) goto L_0x0284
        L_0x0254:
            char[] r13 = r6.o000O0O0
            char r14 = r13[r1]
            if (r14 >= r8) goto L_0x0269
            r18 = r7[r14]
            if (r18 == 0) goto L_0x027d
            int r7 = r6.o0000o0
            int r7 = r7 - r10
            r6.o0000o0 = r1
            int r1 = r1 - r7
            java.lang.String r1 = r2.DxDJysLV5r(r7, r1, r13, r15)
            goto L_0x02d1
        L_0x0269:
            char r13 = (char) r14
            boolean r13 = java.lang.Character.isJavaIdentifierPart(r13)
            if (r13 != 0) goto L_0x027d
            int r7 = r6.o0000o0
            int r7 = r7 - r10
            r6.o0000o0 = r1
            char[] r8 = r6.o000O0O0
            int r1 = r1 - r7
            java.lang.String r1 = r2.DxDJysLV5r(r7, r1, r8, r15)
            goto L_0x02d1
        L_0x027d:
            int r15 = r15 * 33
            int r15 = r15 + r14
            int r1 = r1 + 1
            if (r1 < r12) goto L_0x0254
        L_0x0284:
            int r8 = r6.o0000o0
            r6.o0000o0 = r1
            int r8 = r8 - r10
            char[] r12 = r6.o000O0O0
            int r1 = r1 - r8
            r11.OooO0oO(r8, r12, r1)
            char[] r1 = r11.OooO00o()
            int r8 = r11.OooO0O0()
            int r12 = r7.length
        L_0x0298:
            int r13 = r6.o0000o0
            int r14 = r6.o0000OoO
            if (r13 < r14) goto L_0x02a5
            boolean r13 = r19.OoooOoO()
            if (r13 != 0) goto L_0x02a5
            goto L_0x02be
        L_0x02a5:
            char[] r13 = r6.o000O0O0
            int r14 = r6.o0000o0
            char r13 = r13[r14]
            if (r13 > r12) goto L_0x02b8
            r14 = r7[r13]
            if (r14 == 0) goto L_0x02b2
            goto L_0x02be
        L_0x02b2:
            r16 = 47
            r17 = 35
            goto L_0x0365
        L_0x02b8:
            boolean r14 = java.lang.Character.isJavaIdentifierPart(r13)
            if (r14 != 0) goto L_0x0361
        L_0x02be:
            r11.OooOO0(r8)
            char[] r1 = r11.OooO0OO()
            int r7 = r11.OooO0Oo()
            int r8 = r11.OooOO0O()
            java.lang.String r1 = r2.DxDJysLV5r(r7, r8, r1, r15)
        L_0x02d1:
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r2 = r6.o000OoO
            r2.cWbN6pumKk(r1)
            com.fasterxml.jackson.core.JsonToken r1 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
            r6.o0000OO = r1
            int r1 = r6.o0000o0
            int r2 = r1 + 4
            int r7 = r6.o0000OoO
            if (r2 < r7) goto L_0x02e8
        L_0x02e2:
            int r1 = r6.o0000OOo(r0)
            goto L_0x038c
        L_0x02e8:
            char[] r2 = r6.o000O0O0
            char r7 = r2[r1]
            r8 = 58
            if (r7 != r8) goto L_0x031f
            int r7 = r1 + 1
            r6.o0000o0 = r7
            char r7 = r2[r7]
            r12 = 32
            if (r7 <= r12) goto L_0x0308
            r8 = 47
            if (r7 == r8) goto L_0x0302
            r1 = 35
            if (r7 != r1) goto L_0x035a
        L_0x0302:
            int r1 = r6.o0000OOo(r10)
            goto L_0x038c
        L_0x0308:
            if (r7 == r12) goto L_0x030e
            r8 = 9
            if (r7 != r8) goto L_0x0302
        L_0x030e:
            int r1 = r1 + 2
            r6.o0000o0 = r1
            char r7 = r2[r1]
            if (r7 <= r12) goto L_0x0302
            r1 = 47
            if (r7 == r1) goto L_0x0302
            r1 = 35
            if (r7 != r1) goto L_0x035a
            goto L_0x0302
        L_0x031f:
            r12 = 32
            if (r7 == r12) goto L_0x0327
            r12 = 9
            if (r7 != r12) goto L_0x032c
        L_0x0327:
            int r1 = r1 + r10
            r6.o0000o0 = r1
            char r7 = r2[r1]
        L_0x032c:
            if (r7 != r8) goto L_0x02e2
            int r1 = r6.o0000o0
            int r7 = r1 + 1
            r6.o0000o0 = r7
            char r7 = r2[r7]
            r8 = 32
            if (r7 <= r8) goto L_0x0343
            r12 = 47
            if (r7 == r12) goto L_0x0302
            r1 = 35
            if (r7 != r1) goto L_0x035a
            goto L_0x0302
        L_0x0343:
            if (r7 == r8) goto L_0x0349
            r14 = 9
            if (r7 != r14) goto L_0x0302
        L_0x0349:
            int r1 = r1 + 2
            r6.o0000o0 = r1
            char r7 = r2[r1]
            if (r7 <= r8) goto L_0x0302
            r1 = 47
            if (r7 == r1) goto L_0x0302
            r1 = 35
            if (r7 != r1) goto L_0x035a
            goto L_0x0302
        L_0x035a:
            int r1 = r6.o0000o0
            int r1 = r1 + r10
            r6.o0000o0 = r1
            r1 = r7
            goto L_0x038c
        L_0x0361:
            r14 = 9
            goto L_0x02b2
        L_0x0365:
            int r14 = r6.o0000o0
            int r14 = r14 + r10
            r6.o0000o0 = r14
            int r15 = r15 * 33
            int r15 = r15 + r13
            int r14 = r8 + 1
            r1[r8] = r13
            int r8 = r1.length
            if (r14 < r8) goto L_0x037b
            char[] r1 = r11.OyIbF7L6XB()
            r8 = r0
            goto L_0x0298
        L_0x037b:
            r8 = r14
            goto L_0x0298
        L_0x037e:
            java.lang.String r0 = "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name"
            r6.OooOoOO(r1, r0)
            r0 = 0
            throw r0
        L_0x0385:
            r0 = 0
            java.lang.String r2 = "was expecting double-quote to start field name"
            r6.OooOoOO(r1, r2)
            throw r0
        L_0x038c:
            int r2 = r6.o0000o0
            int r7 = r6.o0000Oo0
            r6.o000O0O = r7
            int r8 = r6.o0000Oo
            int r8 = r2 - r8
            r6.o000Ooo = r8
            r12 = 34
            if (r1 == r12) goto L_0x0629
            r14 = 57
            r15 = 45
            r12 = 48
            if (r1 == r15) goto L_0x05c2
            r15 = 91
            if (r1 == r15) goto L_0x05b4
            r15 = 93
            if (r1 == r15) goto L_0x05ad
            r15 = 102(0x66, float:1.43E-43)
            if (r1 == r15) goto L_0x056f
            r15 = 110(0x6e, float:1.54E-43)
            r13 = 117(0x75, float:1.64E-43)
            if (r1 == r15) goto L_0x053d
            r15 = 116(0x74, float:1.63E-43)
            if (r1 == r15) goto L_0x0509
            r13 = 123(0x7b, float:1.72E-43)
            if (r1 == r13) goto L_0x04fb
            r13 = 125(0x7d, float:1.75E-43)
            if (r1 == r13) goto L_0x05ad
            switch(r1) {
                case 48: goto L_0x04a6;
                case 49: goto L_0x04a6;
                case 50: goto L_0x04a6;
                case 51: goto L_0x04a6;
                case 52: goto L_0x04a6;
                case 53: goto L_0x04a6;
                case 54: goto L_0x04a6;
                case 55: goto L_0x04a6;
                case 56: goto L_0x04a6;
                case 57: goto L_0x04a6;
                default: goto L_0x03c5;
            }
        L_0x03c5:
            int r7 = r6.o0000OO0
            if (r1 == r4) goto L_0x0428
            r3 = 43
            if (r1 == r3) goto L_0x0406
            r0 = 73
            if (r1 == r0) goto L_0x03ef
            r0 = 78
            if (r1 == r0) goto L_0x03d7
            goto L_0x0483
        L_0x03d7:
            java.lang.String r0 = "NaN"
            r6.o0000O0(r10, r0)
            com.fasterxml.jackson.core.JsonParser$Feature r1 = com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r1.enabledIn(r7)
            if (r1 == 0) goto L_0x03ec
            r1 = 9221120237041090560(0x7ff8000000000000, double:NaN)
        L_0x03e6:
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0O0O00(r0, r1)
            goto L_0x062d
        L_0x03ec:
            java.lang.String r0 = "Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            goto L_0x0401
        L_0x03ef:
            java.lang.String r0 = "Infinity"
            r6.o0000O0(r10, r0)
            com.fasterxml.jackson.core.JsonParser$Feature r1 = com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r1.enabledIn(r7)
            if (r1 == 0) goto L_0x03ff
            r1 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            goto L_0x03e6
        L_0x03ff:
            java.lang.String r0 = "Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
        L_0x0401:
            r6.OooOOoo(r0)
            r1 = 0
            throw r1
        L_0x0406:
            r1 = 0
            int r3 = r6.o0000OoO
            if (r2 < r3) goto L_0x0418
            boolean r2 = r19.OoooOoO()
            if (r2 == 0) goto L_0x0412
            goto L_0x0418
        L_0x0412:
            java.lang.String r0 = " in a value"
            r6.OooOo0o(r0)
            throw r1
        L_0x0418:
            char[] r1 = r6.o000O0O0
            int r2 = r6.o0000o0
            int r3 = r2 + 1
            r6.o0000o0 = r3
            char r1 = r1[r2]
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0000oO(r1, r0)
            goto L_0x062d
        L_0x0428:
            com.fasterxml.jackson.core.JsonParser$Feature r2 = com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_SINGLE_QUOTES
            boolean r2 = r2.enabledIn(r7)
            if (r2 == 0) goto L_0x0483
            char[] r1 = r11.R7N8DF4OVS()
            int r2 = r11.OooO0O0()
        L_0x0438:
            int r7 = r6.o0000o0
            int r8 = r6.o0000OoO
            if (r7 < r8) goto L_0x044a
            boolean r7 = r19.OoooOoO()
            if (r7 == 0) goto L_0x0445
            goto L_0x044a
        L_0x0445:
            r6.OooOo0o(r5)
            r0 = 0
            throw r0
        L_0x044a:
            char[] r7 = r6.o000O0O0
            int r8 = r6.o0000o0
            int r12 = r8 + 1
            r6.o0000o0 = r12
            char r7 = r7[r8]
            r8 = 92
            if (r7 > r8) goto L_0x045e
            if (r7 != r8) goto L_0x0461
            char r7 = r19.o00000o0()
        L_0x045e:
            r12 = 32
            goto L_0x0473
        L_0x0461:
            if (r7 > r4) goto L_0x045e
            if (r7 != r4) goto L_0x046c
            r11.OooOO0(r2)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_STRING
            goto L_0x062d
        L_0x046c:
            r12 = 32
            if (r7 >= r12) goto L_0x0473
            r6.Oooo00O(r7, r3)
        L_0x0473:
            int r13 = r1.length
            if (r2 < r13) goto L_0x047b
            char[] r1 = r11.OyIbF7L6XB()
            r2 = r0
        L_0x047b:
            char r7 = (char) r7
            char r7 = (char) r7
            char r7 = (char) r7
            char r7 = (char) r7
            r1[r2] = r7
            int r2 = r2 + r10
            goto L_0x0438
        L_0x0483:
            boolean r0 = java.lang.Character.isJavaIdentifierStart(r1)
            if (r0 == 0) goto L_0x049f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = ""
            r0.<init>(r2)
            char r1 = (char) r1
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "('true', 'false' or 'null')"
            r6.o0000OO0(r0, r1)
            r0 = 0
            throw r0
        L_0x049f:
            r0 = 0
            java.lang.String r2 = "expected a valid value (number, String, array, object, 'true', 'false' or 'null')"
            r6.OooOoOO(r1, r2)
            throw r0
        L_0x04a6:
            int r3 = r2 + -1
            int r4 = r6.o0000OoO
            if (r1 != r12) goto L_0x04b2
        L_0x04ac:
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0000O(r3, r0)
            goto L_0x062d
        L_0x04b2:
            if (r2 < r4) goto L_0x04b7
            r6.o0000o0 = r3
            goto L_0x04ac
        L_0x04b7:
            char[] r1 = r6.o000O0O0
            int r5 = r2 + 1
            char r1 = r1[r2]
            if (r1 < r12) goto L_0x04c1
            if (r1 <= r14) goto L_0x04c4
        L_0x04c1:
            r4 = 46
            goto L_0x04c8
        L_0x04c4:
            int r10 = r10 + 1
            r2 = r5
            goto L_0x04b2
        L_0x04c8:
            if (r1 == r4) goto L_0x04ec
            r4 = 101(0x65, float:1.42E-43)
            if (r1 == r4) goto L_0x04ec
            r4 = 69
            if (r1 != r4) goto L_0x04d3
            goto L_0x04ec
        L_0x04d3:
            r6.o0000o0 = r2
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r4 = r6.o000OoO
            boolean r4 = r4.DxDJysLV5r()
            if (r4 == 0) goto L_0x04e0
            r6.o0000o0(r1)
        L_0x04e0:
            char[] r1 = r6.o000O0O0
            int r2 = r2 - r3
            r11.OooO0oO(r3, r1, r2)
            com.fasterxml.jackson.core.JsonToken r0 = r6.o000000(r10, r0)
            goto L_0x062d
        L_0x04ec:
            r6.o0000o0 = r5
            r7 = 0
            r0 = r19
            r2 = r3
            r3 = r5
            r4 = r10
            r5 = r7
            com.fasterxml.jackson.core.JsonToken r0 = r0.o0000O0O(r1, r2, r3, r4, r5)
            goto L_0x062d
        L_0x04fb:
            if (r9 != 0) goto L_0x0505
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r6.o000OoO
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r0.R7N8DF4OVS(r7, r8)
            r6.o000OoO = r0
        L_0x0505:
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.START_OBJECT
            goto L_0x062d
        L_0x0509:
            int r0 = r2 + 3
            int r1 = r6.o0000OoO
            if (r0 >= r1) goto L_0x0534
            char[] r1 = r6.o000O0O0
            char r3 = r1[r2]
            r4 = 114(0x72, float:1.6E-43)
            if (r3 != r4) goto L_0x0534
            int r3 = r2 + 1
            char r3 = r1[r3]
            if (r3 != r13) goto L_0x0534
            int r2 = r2 + 2
            char r2 = r1[r2]
            r3 = 101(0x65, float:1.42E-43)
            if (r2 != r3) goto L_0x0534
            char r1 = r1[r0]
            if (r1 < r12) goto L_0x0531
            r2 = 93
            if (r1 == r2) goto L_0x0531
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 != r2) goto L_0x0534
        L_0x0531:
            r6.o0000o0 = r0
            goto L_0x0539
        L_0x0534:
            java.lang.String r0 = "true"
            r6.o0000O0(r10, r0)
        L_0x0539:
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_TRUE
            goto L_0x062d
        L_0x053d:
            int r0 = r2 + 3
            int r1 = r6.o0000OoO
            if (r0 >= r1) goto L_0x0566
            char[] r1 = r6.o000O0O0
            char r3 = r1[r2]
            if (r3 != r13) goto L_0x0566
            int r3 = r2 + 1
            char r3 = r1[r3]
            r4 = 108(0x6c, float:1.51E-43)
            if (r3 != r4) goto L_0x0566
            int r2 = r2 + 2
            char r2 = r1[r2]
            if (r2 != r4) goto L_0x0566
            char r1 = r1[r0]
            if (r1 < r12) goto L_0x0563
            r2 = 93
            if (r1 == r2) goto L_0x0563
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 != r2) goto L_0x0566
        L_0x0563:
            r6.o0000o0 = r0
            goto L_0x056b
        L_0x0566:
            java.lang.String r0 = "null"
            r6.o0000O0(r10, r0)
        L_0x056b:
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_NULL
            goto L_0x062d
        L_0x056f:
            int r0 = r2 + 4
            int r1 = r6.o0000OoO
            if (r0 >= r1) goto L_0x05a4
            char[] r1 = r6.o000O0O0
            char r3 = r1[r2]
            r4 = 97
            if (r3 != r4) goto L_0x05a4
            int r3 = r2 + 1
            char r3 = r1[r3]
            r4 = 108(0x6c, float:1.51E-43)
            if (r3 != r4) goto L_0x05a4
            int r3 = r2 + 2
            char r3 = r1[r3]
            r4 = 115(0x73, float:1.61E-43)
            if (r3 != r4) goto L_0x05a4
            int r2 = r2 + 3
            char r2 = r1[r2]
            r3 = 101(0x65, float:1.42E-43)
            if (r2 != r3) goto L_0x05a4
            char r1 = r1[r0]
            if (r1 < r12) goto L_0x05a1
            r2 = 93
            if (r1 == r2) goto L_0x05a1
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 != r2) goto L_0x05a4
        L_0x05a1:
            r6.o0000o0 = r0
            goto L_0x05a9
        L_0x05a4:
            java.lang.String r0 = "false"
            r6.o0000O0(r10, r0)
        L_0x05a9:
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_FALSE
            goto L_0x062d
        L_0x05ad:
            java.lang.String r0 = "expected a value"
            r6.OooOoOO(r1, r0)
            r0 = 0
            throw r0
        L_0x05b4:
            if (r9 != 0) goto L_0x05be
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r6.o000OoO
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r0.BsUTWEAMAI(r7, r8)
            r6.o000OoO = r0
        L_0x05be:
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.START_ARRAY
            goto L_0x062d
        L_0x05c2:
            int r3 = r2 + -1
            int r0 = r6.o0000OoO
            if (r2 < r0) goto L_0x05ce
        L_0x05c8:
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0000O(r3, r10)
            goto L_0x062d
        L_0x05ce:
            char[] r1 = r6.o000O0O0
            int r4 = r2 + 1
            char r1 = r1[r2]
            if (r1 > r14) goto L_0x0622
            if (r1 >= r12) goto L_0x05d9
            goto L_0x0622
        L_0x05d9:
            if (r1 != r12) goto L_0x05dc
            goto L_0x05c8
        L_0x05dc:
            r5 = r10
        L_0x05dd:
            if (r4 < r0) goto L_0x05e0
            goto L_0x05c8
        L_0x05e0:
            char[] r1 = r6.o000O0O0
            int r7 = r4 + 1
            char r1 = r1[r4]
            if (r1 < r12) goto L_0x05ea
            if (r1 <= r14) goto L_0x05ed
        L_0x05ea:
            r0 = 46
            goto L_0x05f1
        L_0x05ed:
            int r5 = r5 + 1
            r4 = r7
            goto L_0x05dd
        L_0x05f1:
            if (r1 == r0) goto L_0x0614
            r0 = 101(0x65, float:1.42E-43)
            if (r1 == r0) goto L_0x0614
            r0 = 69
            if (r1 != r0) goto L_0x05fc
            goto L_0x0614
        L_0x05fc:
            r6.o0000o0 = r4
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r6.o000OoO
            boolean r0 = r0.DxDJysLV5r()
            if (r0 == 0) goto L_0x0609
            r6.o0000o0(r1)
        L_0x0609:
            char[] r0 = r6.o000O0O0
            int r4 = r4 - r3
            r11.OooO0oO(r3, r0, r4)
            com.fasterxml.jackson.core.JsonToken r0 = r6.o000000(r5, r10)
            goto L_0x062d
        L_0x0614:
            r6.o0000o0 = r7
            r8 = 1
            r0 = r19
            r2 = r3
            r3 = r7
            r4 = r5
            r5 = r8
            com.fasterxml.jackson.core.JsonToken r0 = r0.o0000O0O(r1, r2, r3, r4, r5)
            goto L_0x062d
        L_0x0622:
            r6.o0000o0 = r4
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0000oO(r1, r10)
            goto L_0x062d
        L_0x0629:
            r6.o000O0oo = r10
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_STRING
        L_0x062d:
            if (r9 == 0) goto L_0x0634
            r6.o0000o = r0
            com.fasterxml.jackson.core.JsonToken r0 = r6.o0000OO
            return r0
        L_0x0634:
            r6.o0000OO = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0O0O.R7N8DF4OVS.OyIbF7L6XB():com.fasterxml.jackson.core.JsonToken");
    }

    public final JsonLocation Wja3o2vx62() {
        int i = this.o0000o0;
        int i2 = this.o0000Oo;
        return new JsonLocation(this.o0000o0o.R7N8DF4OVS, -1, ((long) this.o0000o0) + this.o0000OOo, this.o0000Oo0, (i - i2) + 1);
    }

    public final char o00000o0() {
        if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
            char[] cArr = this.o000O0O0;
            int i = this.o0000o0;
            this.o0000o0 = i + 1;
            char c = cArr[i];
            if (c == '\"' || c == '/' || c == '\\') {
                return c;
            }
            if (c == 'b') {
                return 8;
            }
            if (c == 'f') {
                return 12;
            }
            if (c == 'n') {
                return 10;
            }
            if (c == 'r') {
                return 13;
            }
            if (c == 't') {
                return 9;
            }
            if (c != 'u') {
                OooOOOo(c);
                return c;
            }
            int i2 = 0;
            int i3 = 0;
            while (i2 < 4) {
                if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
                    char[] cArr2 = this.o000O0O0;
                    int i4 = this.o0000o0;
                    this.o0000o0 = i4 + 1;
                    char c2 = cArr2[i4];
                    int Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(c2);
                    if (Wja3o2vx62 >= 0) {
                        i3 = (i3 << 4) | Wja3o2vx62;
                        i2++;
                    } else {
                        OooOoOO(c2, "expected a hex-digit for character escape sequence");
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

    public final JsonToken o0000O(int i, boolean z) {
        int i2;
        char c;
        boolean z2;
        int i3;
        int i4;
        char c2;
        int i5;
        char o0000o0O;
        char c3;
        boolean z3 = z;
        this.o0000o0 = z3 ? i + 1 : i;
        C4493DxDJysLV5r dxDJysLV5r = this.o000O0o;
        char[] R7N8DF4OVS = dxDJysLV5r.R7N8DF4OVS();
        if (z3) {
            R7N8DF4OVS[0] = (char) ((char) ((char) ((char) 45)));
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i6 = this.o0000o0;
        if (i6 < this.o0000OoO) {
            char[] cArr = this.o000O0O0;
            this.o0000o0 = i6 + 1;
            c = cArr[i6];
        } else {
            c = o0000o0O("No digit following minus sign");
        }
        if (c == '0') {
            int i7 = this.o0000o0;
            int i8 = this.o0000OoO;
            if ((i7 >= i8 || ((c3 = this.o000O0O0[i7]) >= '0' && c3 <= '9')) && ((i7 < i8 || OoooOoO()) && (c = this.o000O0O0[this.o0000o0]) >= '0' && c <= '9')) {
                if (JsonParser$Feature.ALLOW_NUMERIC_LEADING_ZEROS.enabledIn(this.o0000OO0)) {
                    this.o0000o0++;
                    if (c == '0') {
                        while (true) {
                            if (this.o0000o0 >= this.o0000OoO && !OoooOoO()) {
                                break;
                            }
                            char[] cArr2 = this.o000O0O0;
                            int i9 = this.o0000o0;
                            c = cArr2[i9];
                            if (c < '0' || c > '9') {
                                break;
                            }
                            this.o0000o0 = i9 + 1;
                            if (c != '0') {
                                break;
                            }
                        }
                    }
                } else {
                    OooOOoo("Invalid numeric value: Leading zeroes not allowed");
                    throw null;
                }
            }
            c = '0';
        }
        int i10 = 0;
        while (true) {
            if (c >= '0' && c <= '9') {
                i10++;
                if (i2 >= R7N8DF4OVS.length) {
                    R7N8DF4OVS = dxDJysLV5r.OyIbF7L6XB();
                    i2 = 0;
                }
                int i11 = i2 + 1;
                R7N8DF4OVS[i2] = (char) ((char) ((char) ((char) c)));
                if (this.o0000o0 >= this.o0000OoO && !OoooOoO()) {
                    c = 0;
                    i2 = i11;
                    z2 = true;
                    break;
                }
                char[] cArr3 = this.o000O0O0;
                int i12 = this.o0000o0;
                this.o0000o0 = i12 + 1;
                c = cArr3[i12];
                i2 = i11;
            } else {
                z2 = false;
            }
        }
        z2 = false;
        if (i10 == 0) {
            return o0000oO(c, z3);
        }
        if (c == '.') {
            R7N8DF4OVS[i2] = (char) ((char) ((char) ((char) c)));
            int i13 = i2 + 1;
            i3 = 0;
            while (true) {
                if (this.o0000o0 >= this.o0000OoO && !OoooOoO()) {
                    z2 = true;
                    break;
                }
                char[] cArr4 = this.o000O0O0;
                int i14 = this.o0000o0;
                this.o0000o0 = i14 + 1;
                c = cArr4[i14];
                if (c < '0' || c > '9') {
                    break;
                }
                i3++;
                if (i2 >= R7N8DF4OVS.length) {
                    R7N8DF4OVS = dxDJysLV5r.OyIbF7L6XB();
                    i2 = 0;
                }
                R7N8DF4OVS[i2] = (char) ((char) ((char) ((char) c)));
                i13 = i2 + 1;
            }
            if (i3 == 0) {
                o0Oo0oo(c, "Decimal point not followed by a digit");
                throw null;
            }
        } else {
            i3 = 0;
        }
        if (c == 'e' || c == 'E') {
            if (i2 >= R7N8DF4OVS.length) {
                R7N8DF4OVS = dxDJysLV5r.OyIbF7L6XB();
                i2 = 0;
            }
            int i15 = i2 + 1;
            R7N8DF4OVS[i2] = (char) ((char) ((char) ((char) c)));
            int i16 = this.o0000o0;
            if (i16 < this.o0000OoO) {
                char[] cArr5 = this.o000O0O0;
                this.o0000o0 = i16 + 1;
                c2 = cArr5[i16];
            } else {
                c2 = o0000o0O("expected a digit for number exponent");
            }
            if (c2 == '-' || c2 == '+') {
                if (i15 >= R7N8DF4OVS.length) {
                    R7N8DF4OVS = dxDJysLV5r.OyIbF7L6XB();
                    i15 = 0;
                }
                R7N8DF4OVS[i15] = (char) ((char) ((char) ((char) c2)));
                int i17 = this.o0000o0;
                if (i17 < this.o0000OoO) {
                    char[] cArr6 = this.o000O0O0;
                    this.o0000o0 = i17 + 1;
                    o0000o0O = cArr6[i17];
                } else {
                    o0000o0O = o0000o0O("expected a digit for number exponent");
                }
                c2 = o0000o0O;
                i15++;
            }
            char c4 = c2;
            i4 = 0;
            while (true) {
                if (c <= '9' && c >= '0') {
                    i4++;
                    if (i15 >= R7N8DF4OVS.length) {
                        R7N8DF4OVS = dxDJysLV5r.OyIbF7L6XB();
                        i15 = 0;
                    }
                    i5 = i15 + 1;
                    R7N8DF4OVS[i15] = (char) ((char) ((char) ((char) c)));
                    if (this.o0000o0 >= this.o0000OoO && !OoooOoO()) {
                        z2 = true;
                        break;
                    }
                    char[] cArr7 = this.o000O0O0;
                    int i18 = this.o0000o0;
                    this.o0000o0 = i18 + 1;
                    c4 = cArr7[i18];
                    i15 = i5;
                } else {
                    i5 = i15;
                }
            }
            i5 = i15;
            if (i4 == 0) {
                o0Oo0oo(c, "Exponent indicator not followed by a digit");
                throw null;
            }
        } else {
            i4 = 0;
        }
        if (!z2) {
            this.o0000o0--;
            if (this.o000OoO.DxDJysLV5r()) {
                o0000o0(c);
            }
        }
        dxDJysLV5r.OooOO0(i2);
        if (i3 < 1 && i4 < 1) {
            return o000000(i10, z3);
        }
        this.o000O000 = z3;
        this.o0000o0O = i10;
        this.o0000oO0 = 0;
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    public final void o0000O0(int i, String str) {
        int i2;
        char c;
        int length = str.length();
        do {
            if (this.o0000o0 >= this.o0000OoO && !OoooOoO()) {
                o0000OO0(str.substring(0, i), "'null', 'true', 'false' or NaN");
                throw null;
            } else if (this.o000O0O0[this.o0000o0] == str.charAt(i)) {
                i2 = this.o0000o0 + 1;
                this.o0000o0 = i2;
                i++;
            } else {
                o0000OO0(str.substring(0, i), "'null', 'true', 'false' or NaN");
                throw null;
            }
        } while (i < length);
        if ((i2 < this.o0000OoO || OoooOoO()) && (c = this.o000O0O0[this.o0000o0]) >= '0' && c != ']' && c != '}' && Character.isJavaIdentifierPart(c)) {
            o0000OO0(str.substring(0, i), "'null', 'true', 'false' or NaN");
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0034, code lost:
        if (r9 == 'E') goto L_0x0036;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.fasterxml.jackson.core.JsonToken o0000O0O(int r9, int r10, int r11, int r12, boolean r13) {
        /*
            r8 = this;
            int r0 = r8.o0000OoO
            r1 = 0
            r2 = 46
            r3 = 57
            r4 = 48
            r5 = 0
            if (r9 != r2) goto L_0x002e
            r9 = r5
        L_0x000d:
            if (r11 < r0) goto L_0x0014
            com.fasterxml.jackson.core.JsonToken r9 = r8.o0000O(r10, r13)
            return r9
        L_0x0014:
            char[] r2 = r8.o000O0O0
            int r6 = r11 + 1
            char r11 = r2[r11]
            if (r11 < r4) goto L_0x0023
            if (r11 <= r3) goto L_0x001f
            goto L_0x0023
        L_0x001f:
            int r9 = r9 + 1
            r11 = r6
            goto L_0x000d
        L_0x0023:
            if (r9 == 0) goto L_0x0028
            r9 = r11
            r11 = r6
            goto L_0x002e
        L_0x0028:
            java.lang.String r9 = "Decimal point not followed by a digit"
            r8.o0Oo0oo(r11, r9)
            throw r1
        L_0x002e:
            r2 = 101(0x65, float:1.42E-43)
            if (r9 == r2) goto L_0x0036
            r2 = 69
            if (r9 != r2) goto L_0x006c
        L_0x0036:
            if (r11 < r0) goto L_0x003f
        L_0x0038:
            r8.o0000o0 = r10
            com.fasterxml.jackson.core.JsonToken r9 = r8.o0000O(r10, r13)
            return r9
        L_0x003f:
            char[] r9 = r8.o000O0O0
            int r2 = r11 + 1
            char r6 = r9[r11]
            r7 = 45
            if (r6 == r7) goto L_0x0052
            r7 = 43
            if (r6 != r7) goto L_0x004e
            goto L_0x0052
        L_0x004e:
            r11 = r2
            r2 = r5
            r9 = r6
            goto L_0x005a
        L_0x0052:
            if (r2 < r0) goto L_0x0055
            goto L_0x0038
        L_0x0055:
            int r11 = r11 + 2
            char r9 = r9[r2]
            r2 = r5
        L_0x005a:
            if (r9 > r3) goto L_0x006a
            if (r9 < r4) goto L_0x006a
            int r2 = r2 + 1
            if (r11 < r0) goto L_0x0063
            goto L_0x0038
        L_0x0063:
            char[] r9 = r8.o000O0O0
            char r9 = r9[r11]
            int r11 = r11 + 1
            goto L_0x005a
        L_0x006a:
            if (r2 == 0) goto L_0x008c
        L_0x006c:
            int r11 = r11 + -1
            r8.o0000o0 = r11
            oOOO0O0O.o0OO0O0O.eyd3OXAZgV r0 = r8.o000OoO
            boolean r0 = r0.DxDJysLV5r()
            if (r0 == 0) goto L_0x007b
            r8.o0000o0(r9)
        L_0x007b:
            char[] r9 = r8.o000O0O0
            int r11 = r11 - r10
            oOOO0O0O.o0OOooO0.DxDJysLV5r r0 = r8.o000O0o
            r0.OooO0oO(r10, r9, r11)
            r8.o000O000 = r13
            r8.o0000o0O = r12
            r8.o0000oO0 = r5
            com.fasterxml.jackson.core.JsonToken r9 = com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT
            return r9
        L_0x008c:
            java.lang.String r10 = "Exponent indicator not followed by a digit"
            r8.o0Oo0oo(r9, r10)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0O0O.R7N8DF4OVS.o0000O0O(int, int, int, int, boolean):com.fasterxml.jackson.core.JsonToken");
    }

    public final int o0000OO() {
        char c;
        while (true) {
            if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
                char[] cArr = this.o000O0O0;
                int i = this.o0000o0;
                int i2 = i + 1;
                this.o0000o0 = i2;
                c = cArr[i];
                if (c > ' ') {
                    if (c == '/') {
                        o0000Oo0();
                    } else if (c != '#' || !JsonParser$Feature.ALLOW_YAML_COMMENTS.enabledIn(this.o0000OO0)) {
                        return c;
                    } else {
                        o0000Oo();
                    }
                } else if (c >= ' ') {
                    continue;
                } else if (c == 10) {
                    this.o0000Oo0++;
                    this.o0000Oo = i2;
                } else if (c == 13) {
                    o0000OOO();
                } else if (c != 9) {
                    Oooo000(c);
                    throw null;
                }
            } else {
                throw new JsonParseException((C4736DxDJysLV5r) this, "Unexpected end-of-input within/between " + this.o000OoO.HISPj7KHQ7() + " entries");
            }
        }
        return c;
    }

    public final void o0000OO0(String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        while (true) {
            if (this.o0000o0 >= this.o0000OoO && !OoooOoO()) {
                break;
            }
            char c = this.o000O0O0[this.o0000o0];
            if (!Character.isJavaIdentifierPart(c)) {
                break;
            }
            this.o0000o0++;
            sb.append(c);
        }
        OooOOoo("Unrecognized token '" + sb.toString() + "': was expecting " + str2);
        throw null;
    }

    public final void o0000OOO() {
        if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
            char[] cArr = this.o000O0O0;
            int i = this.o0000o0;
            if (cArr[i] == 10) {
                this.o0000o0 = i + 1;
            }
        }
        this.o0000Oo0++;
        this.o0000Oo = this.o0000o0;
    }

    public final int o0000OOo(boolean z) {
        while (true) {
            if (this.o0000o0 >= this.o0000OoO) {
                o00ooo();
            }
            char[] cArr = this.o000O0O0;
            int i = this.o0000o0;
            int i2 = i + 1;
            this.o0000o0 = i2;
            char c = cArr[i];
            if (c > ' ') {
                if (c == '/') {
                    o0000Oo0();
                } else if (c == '#' && JsonParser$Feature.ALLOW_YAML_COMMENTS.enabledIn(this.o0000OO0)) {
                    o0000Oo();
                } else if (z) {
                    return c;
                } else {
                    if (c == ':') {
                        z = true;
                    } else if (c < ' ') {
                        Oooo000(c);
                        throw null;
                    } else {
                        OooOoOO(c, "was expecting a colon to separate field name and value");
                        throw null;
                    }
                }
            } else if (c >= ' ') {
                continue;
            } else if (c == 10) {
                this.o0000Oo0++;
                this.o0000Oo = i2;
            } else if (c == 13) {
                o0000OOO();
            } else if (c != 9) {
                Oooo000(c);
                throw null;
            }
        }
    }

    public final void o0000Oo() {
        while (true) {
            if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
                char[] cArr = this.o000O0O0;
                int i = this.o0000o0;
                int i2 = i + 1;
                this.o0000o0 = i2;
                char c = cArr[i];
                if (c < ' ') {
                    if (c == 10) {
                        this.o0000Oo0++;
                        this.o0000Oo = i2;
                        return;
                    } else if (c == 13) {
                        o0000OOO();
                        return;
                    } else if (c != 9) {
                        Oooo000(c);
                        throw null;
                    }
                }
            } else {
                return;
            }
        }
    }

    public final void o0000Oo0() {
        if (!JsonParser$Feature.ALLOW_COMMENTS.enabledIn(this.o0000OO0)) {
            OooOoOO(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
            throw null;
        } else if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
            char[] cArr = this.o000O0O0;
            int i = this.o0000o0;
            this.o0000o0 = i + 1;
            char c = cArr[i];
            if (c == '/') {
                o0000Oo();
            } else if (c == '*') {
                while (true) {
                    if (this.o0000o0 >= this.o0000OoO && !OoooOoO()) {
                        break;
                    }
                    char[] cArr2 = this.o000O0O0;
                    int i2 = this.o0000o0;
                    int i3 = i2 + 1;
                    this.o0000o0 = i3;
                    char c2 = cArr2[i2];
                    if (c2 <= '*') {
                        if (c2 == '*') {
                            if (i3 >= this.o0000OoO && !OoooOoO()) {
                                break;
                            }
                            char[] cArr3 = this.o000O0O0;
                            int i4 = this.o0000o0;
                            if (cArr3[i4] == '/') {
                                this.o0000o0 = i4 + 1;
                                return;
                            }
                        } else if (c2 >= ' ') {
                            continue;
                        } else if (c2 == 10) {
                            this.o0000Oo0++;
                            this.o0000Oo = i3;
                        } else if (c2 == 13) {
                            o0000OOO();
                        } else if (c2 != 9) {
                            Oooo000(c2);
                            throw null;
                        }
                    }
                }
                OooOo0o(" in a comment");
                throw null;
            } else {
                OooOoOO(c, "was expecting either '*' or '/' for a comment");
                throw null;
            }
        } else {
            OooOo0o(" in a comment");
            throw null;
        }
    }

    public final int o0000OoO() {
        char c;
        while (true) {
            if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
                char[] cArr = this.o000O0O0;
                int i = this.o0000o0;
                int i2 = i + 1;
                this.o0000o0 = i2;
                c = cArr[i];
                if (c > ' ') {
                    if (c == '/') {
                        o0000Oo0();
                    } else if (c != '#' || !JsonParser$Feature.ALLOW_YAML_COMMENTS.enabledIn(this.o0000OO0)) {
                        return c;
                    } else {
                        o0000Oo();
                    }
                } else if (c == ' ') {
                    continue;
                } else if (c == 10) {
                    this.o0000Oo0++;
                    this.o0000Oo = i2;
                } else if (c == 13) {
                    o0000OOO();
                } else if (c != 9) {
                    Oooo000(c);
                    throw null;
                }
            } else {
                OooOOO();
                return -1;
            }
        }
        return c;
    }

    public final void o0000o0(int i) {
        int i2 = this.o0000o0 + 1;
        this.o0000o0 = i2;
        if (i == 13) {
            o0000OOO();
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

    public final char o0000o0O(String str) {
        if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
            char[] cArr = this.o000O0O0;
            int i = this.o0000o0;
            this.o0000o0 = i + 1;
            return cArr[i];
        }
        OooOo0o(str);
        throw null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r9v0 ?, r9v1 ?, r9v4 ?]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    public final com.fasterxml.jackson.core.JsonToken o0000oO(
/*
Method generation error in method: oOOO0O0O.o0OO0O0O.R7N8DF4OVS.o0000oO(int, boolean):com.fasterxml.jackson.core.JsonToken, dex: classes2.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ?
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

    public final String o000OO(int i, int i2, int i3) {
        C4493DxDJysLV5r dxDJysLV5r = this.o000O0o;
        dxDJysLV5r.OooO0oO(i, this.o000O0O0, this.o0000o0 - i);
        char[] OooO00o = dxDJysLV5r.OooO00o();
        int OooO0O0 = dxDJysLV5r.OooO0O0();
        while (true) {
            if (this.o0000o0 < this.o0000OoO || OoooOoO()) {
                char[] cArr = this.o000O0O0;
                int i4 = this.o0000o0;
                this.o0000o0 = i4 + 1;
                char c = cArr[i4];
                if (c <= '\\') {
                    if (c == '\\') {
                        c = o00000o0();
                    } else if (c <= i3) {
                        if (c == i3) {
                            dxDJysLV5r.OooOO0(OooO0O0);
                            char[] OooO0OO = dxDJysLV5r.OooO0OO();
                            return this.o000O0oO.DxDJysLV5r(dxDJysLV5r.OooO0Oo(), dxDJysLV5r.OooOO0O(), OooO0OO, i2);
                        } else if (c < ' ') {
                            Oooo00O(c, "name");
                        }
                    }
                }
                i2 = (i2 * 33) + c;
                int i5 = OooO0O0 + 1;
                OooO00o[OooO0O0] = (char) ((char) ((char) ((char) c)));
                if (i5 >= OooO00o.length) {
                    OooO00o = dxDJysLV5r.OyIbF7L6XB();
                    OooO0O0 = 0;
                } else {
                    OooO0O0 = i5;
                }
            } else {
                OooOo0o(": was expecting closing '" + ((char) i3) + "' for name");
                throw null;
            }
        }
    }

    public R7N8DF4OVS(Wja3o2vx62 wja3o2vx62, int i, DxDJysLV5r dxDJysLV5r, char[] cArr, int i2, int i3, boolean z) {
        super(wja3o2vx62, i);
        this.o000O0o0 = null;
        this.o000O0O0 = cArr;
        this.o0000o0 = i2;
        this.o0000OoO = i3;
        this.o000O0oO = dxDJysLV5r;
        this.o000OO0O = dxDJysLV5r.BsUTWEAMAI();
        this.o000O0Oo = z;
    }
}
