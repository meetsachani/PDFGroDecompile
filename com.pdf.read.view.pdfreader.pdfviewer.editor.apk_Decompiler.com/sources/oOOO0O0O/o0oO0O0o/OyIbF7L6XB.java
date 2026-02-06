package oOOO0O0O.o0OO0O0O;

import com.fasterxml.jackson.core.JsonGenerator$Feature;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.Writer;
import oOOO0O0O.o0OO0O0.HISPj7KHQ7;
import oOOO0O0O.o0OO0O0.R7N8DF4OVS;
import oOOO0O0O.o0OO0O0.Wja3o2vx62;
import oOOO0O0O.o0OOooO0.C4492BsUTWEAMAI;
import oOOO0O0O.o0OoOoO.C4738R7N8DF4OVS;
import oOOO0O0O.o0OoOoO.C4740cWbN6pumKk;

public final class OyIbF7L6XB extends Wja3o2vx62 {
    public static final char[] o000OoO = HISPj7KHQ7.DxDJysLV5r();
    public int o000;
    public C4740cWbN6pumKk o0000oO0;
    public char[] o0000oOO;
    public char[] o0000oOo;
    public final int o0000oo0;
    public int o0000ooO;
    public final Writer o000O000;

    public OyIbF7L6XB(Wja3o2vx62 wja3o2vx62, int i, Writer writer) {
        super(wja3o2vx62, i);
        this.o000O000 = writer;
        if (wja3o2vx62.Wja3o2vx62 == null) {
            char[] Wja3o2vx62 = wja3o2vx62.HISPj7KHQ7.Wja3o2vx62(1, 0);
            wja3o2vx62.Wja3o2vx62 = Wja3o2vx62;
            this.o0000oOo = Wja3o2vx62;
            this.o0000oo0 = Wja3o2vx62.length;
            return;
        }
        throw new IllegalStateException("Trying to call same allocXxx() method second time");
    }

    public final void DxDJysLV5r() {
        if (this.o0000OOo.Wja3o2vx62()) {
            C4738R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            if (r7n8df4ovs != null) {
                r7n8df4ovs.writeEndArray(this, this.o0000OOo.HISPj7KHQ7 + 1);
            } else {
                if (this.o000 >= this.o0000oo0) {
                    OoooOoO();
                }
                char[] cArr = this.o0000oOo;
                int i = this.o000;
                this.o000 = i + 1;
                cArr[i] = (char) ((char) ((char) ((char) 93)));
            }
            this.o0000OOo = this.o0000OOo.cWbN6pumKk;
            return;
        }
        Wja3o2vx62("Current context not an ARRAY but ".concat(this.o0000OOo.HISPj7KHQ7()));
        throw null;
    }

    public final void OooO0O0(String str) {
        int BsUTWEAMAI = this.o0000OOo.BsUTWEAMAI(str);
        if (BsUTWEAMAI != 4) {
            boolean z = BsUTWEAMAI == 1;
            C4738R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            boolean z2 = this.o0000Oo0;
            int i = this.o0000oo0;
            if (r7n8df4ovs != null) {
                if (z) {
                    r7n8df4ovs.writeObjectEntrySeparator(this);
                } else {
                    r7n8df4ovs.beforeObjectEntries(this);
                }
                if (z2) {
                    o000000(str);
                    return;
                }
                if (this.o000 >= i) {
                    OoooOoO();
                }
                char[] cArr = this.o0000oOo;
                int i2 = this.o000;
                this.o000 = i2 + 1;
                char c = (char) ((char) ((char) ((char) 34)));
                cArr[i2] = c;
                o000000(str);
                if (this.o000 >= i) {
                    OoooOoO();
                }
                char[] cArr2 = this.o0000oOo;
                int i3 = this.o000;
                this.o000 = i3 + 1;
                cArr2[i3] = c;
                return;
            }
            if (this.o000 + 1 >= i) {
                OoooOoO();
            }
            if (z) {
                char[] cArr3 = this.o0000oOo;
                int i4 = this.o000;
                this.o000 = i4 + 1;
                cArr3[i4] = (char) ((char) ((char) ((char) 44)));
            }
            if (z2) {
                o000000(str);
                return;
            }
            char[] cArr4 = this.o0000oOo;
            int i5 = this.o000;
            this.o000 = i5 + 1;
            char c2 = (char) ((char) ((char) ((char) 34)));
            cArr4[i5] = c2;
            o000000(str);
            if (this.o000 >= i) {
                OoooOoO();
            }
            char[] cArr5 = this.o0000oOo;
            int i6 = this.o000;
            this.o000 = i6 + 1;
            cArr5[i6] = c2;
            return;
        }
        Wja3o2vx62("Can not write a field name, expecting a value");
        throw null;
    }

    public final void OooO0oo() {
        o0Oo0oo("write a null");
        o0O0O00();
    }

    public final void OooOOO(double d) {
        if (this.o0000OO || (OoooO00(JsonGenerator$Feature.QUOTE_NON_NUMERIC_NUMBERS) && (Double.isNaN(d) || Double.isInfinite(d)))) {
            Oooo0o(String.valueOf(d));
            return;
        }
        o0Oo0oo("write a number");
        OooOo0o(String.valueOf(d));
    }

    public final void OooOOOo(long j) {
        o0Oo0oo("write a number");
        boolean z = this.o0000OO;
        int i = this.o0000oo0;
        if (z) {
            if (this.o000 + 23 >= i) {
                OoooOoO();
            }
            char[] cArr = this.o0000oOo;
            int i2 = this.o000;
            int i3 = i2 + 1;
            this.o000 = i3;
            char c = (char) ((char) ((char) ((char) 34)));
            cArr[i2] = c;
            int R7N8DF4OVS = R7N8DF4OVS.R7N8DF4OVS(j, cArr, i3);
            char[] cArr2 = this.o0000oOo;
            this.o000 = R7N8DF4OVS + 1;
            cArr2[R7N8DF4OVS] = c;
            return;
        }
        if (this.o000 + 21 >= i) {
            OoooOoO();
        }
        this.o000 = R7N8DF4OVS.R7N8DF4OVS(j, this.o0000oOo, this.o000);
    }

    public final void OooOOoo(char c) {
        if (this.o000 >= this.o0000oo0) {
            OoooOoO();
        }
        char[] cArr = this.o0000oOo;
        int i = this.o000;
        this.o000 = i + 1;
        cArr[i] = (char) ((char) ((char) ((char) c)));
    }

    public final void OooOo0o(String str) {
        int length = str.length();
        int i = this.o000;
        int i2 = this.o0000oo0;
        int i3 = i2 - i;
        if (i3 == 0) {
            OoooOoO();
            i3 = i2 - this.o000;
        }
        if (i3 >= length) {
            str.getChars(0, length, this.o0000oOo, this.o000);
            this.o000 += length;
            return;
        }
        int i4 = this.o000;
        int i5 = i2 - i4;
        str.getChars(0, i5, this.o0000oOo, i4);
        this.o000 += i5;
        OoooOoO();
        int length2 = str.length() - i5;
        while (length2 > i2) {
            int i6 = i5 + i2;
            str.getChars(i5, i6, this.o0000oOo, 0);
            this.o0000ooO = 0;
            this.o000 = i2;
            OoooOoO();
            length2 -= i2;
            i5 = i6;
        }
        str.getChars(i5, i5 + length2, this.o0000oOo, 0);
        this.o0000ooO = 0;
        this.o000 = length2;
    }

    public final void OooOoOO(C4740cWbN6pumKk cwbn6pumkk) {
        OooOo0o(cwbn6pumkk.getValue());
    }

    public final void Oooo000(char[] cArr, int i) {
        if (i < 32) {
            if (i > this.o0000oo0 - this.o000) {
                OoooOoO();
            }
            System.arraycopy(cArr, 0, this.o0000oOo, this.o000, i);
            this.o000 += i;
            return;
        }
        OoooOoO();
        this.o000O000.write(cArr, 0, i);
    }

    public final void Oooo00O() {
        o0Oo0oo("start an array");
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
        if (this.o000 >= this.o0000oo0) {
            OoooOoO();
        }
        char[] cArr = this.o0000oOo;
        int i = this.o000;
        this.o000 = i + 1;
        cArr[i] = (char) ((char) ((char) ((char) 91)));
    }

    public final void Oooo0o(String str) {
        o0Oo0oo("write a string");
        if (str == null) {
            o0O0O00();
            return;
        }
        int i = this.o000;
        int i2 = this.o0000oo0;
        if (i >= i2) {
            OoooOoO();
        }
        char[] cArr = this.o0000oOo;
        int i3 = this.o000;
        this.o000 = i3 + 1;
        char c = (char) ((char) ((char) ((char) 34)));
        cArr[i3] = c;
        o000000(str);
        if (this.o000 >= i2) {
            OoooOoO();
        }
        char[] cArr2 = this.o0000oOo;
        int i4 = this.o000;
        this.o000 = i4 + 1;
        cArr2[i4] = c;
    }

    public final void Oooo0o0() {
        o0Oo0oo("start an object");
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
        if (this.o000 >= this.o0000oo0) {
            OoooOoO();
        }
        char[] cArr = this.o0000oOo;
        int i = this.o000;
        this.o000 = i + 1;
        cArr[i] = (char) ((char) ((char) ((char) Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE)));
    }

    public final void OoooOoO() {
        int i = this.o000;
        int i2 = this.o0000ooO;
        int i3 = i - i2;
        if (i3 > 0) {
            this.o0000ooO = 0;
            this.o000 = 0;
            this.o000O000.write(this.o0000oOo, i2, i3);
        }
    }

    public final void OyIbF7L6XB() {
        if (this.o0000OOo.eyd3OXAZgV()) {
            C4738R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
            if (r7n8df4ovs != null) {
                r7n8df4ovs.writeEndObject(this, this.o0000OOo.HISPj7KHQ7 + 1);
            } else {
                if (this.o000 >= this.o0000oo0) {
                    OoooOoO();
                }
                char[] cArr = this.o0000oOo;
                int i = this.o000;
                this.o000 = i + 1;
                cArr[i] = (char) ((char) ((char) ((char) Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE)));
            }
            this.o0000OOo = this.o0000OOo.cWbN6pumKk;
            return;
        }
        Wja3o2vx62("Current context not an object but ".concat(this.o0000OOo.HISPj7KHQ7()));
        throw null;
    }

    public final void close() {
        if (this.o0000oOo != null && OoooO00(JsonGenerator$Feature.AUTO_CLOSE_JSON_CONTENT)) {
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
        OoooOoO();
        this.o0000ooO = 0;
        this.o000 = 0;
        Wja3o2vx62 wja3o2vx62 = this.o0000OoO;
        Writer writer = this.o000O000;
        if (writer != null) {
            if (wja3o2vx62.DxDJysLV5r || OoooO00(JsonGenerator$Feature.AUTO_CLOSE_TARGET)) {
                writer.close();
            } else if (OoooO00(JsonGenerator$Feature.FLUSH_PASSED_TO_STREAM)) {
                writer.flush();
            }
        }
        char[] cArr = this.o0000oOo;
        if (cArr != null) {
            this.o0000oOo = null;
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
        int i;
        o0Oo0oo("write a boolean value");
        if (this.o000 + 5 >= this.o0000oo0) {
            OoooOoO();
        }
        int i2 = this.o000;
        char[] cArr = this.o0000oOo;
        if (z) {
            cArr[i2] = (char) ((char) ((char) ((char) 116)));
            cArr[i2 + 1] = (char) ((char) ((char) ((char) 114)));
            cArr[i2 + 2] = (char) ((char) ((char) ((char) 117)));
            i = i2 + 3;
            cArr[i] = (char) ((char) ((char) ((char) 101)));
        } else {
            cArr[i2] = (char) ((char) ((char) ((char) 102)));
            cArr[i2 + 1] = (char) ((char) ((char) ((char) 97)));
            cArr[i2 + 2] = (char) ((char) ((char) ((char) 108)));
            cArr[i2 + 3] = (char) ((char) ((char) ((char) 115)));
            i = i2 + 4;
            cArr[i] = (char) ((char) ((char) ((char) 101)));
        }
        this.o000 = i + 1;
    }

    public final void flush() {
        OoooOoO();
        Writer writer = this.o000O000;
        if (writer != null && OoooO00(JsonGenerator$Feature.FLUSH_PASSED_TO_STREAM)) {
            writer.flush();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v1, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v17, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v18, resolved type: char} */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x01e0, code lost:
        r5 = r6.o0000ooO;
        r4 = r4 - r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x01e3, code lost:
        if (r4 <= 0) goto L_0x01e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x01e5, code lost:
        r12.write(r3, r5, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x01e8, code lost:
        r3 = r6.o0000oOo;
        r4 = r6.o000;
        r6.o000 = r4 + 1;
        r3 = r3[r4];
        o0OOO0o(r3, r0[r3]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00ba, code lost:
        r13 = r1;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x011a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x00ba A[EDGE_INSN: B:140:0x00ba->B:42:0x00ba ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x011b A[LOOP:0: B:3:0x0018->B:67:0x011b, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o000000(java.lang.String r20) {
        /*
            r19 = this;
            r6 = r19
            r7 = r20
            int r0 = r20.length()
            r10 = 0
            java.io.Writer r12 = r6.o000O000
            r13 = 1
            int r14 = r6.o0000oo0
            if (r0 <= r14) goto L_0x0120
            r19.OoooOoO()
            int r15 = r20.length()
            r0 = r10
        L_0x0018:
            int r1 = r0 + r14
            if (r1 <= r15) goto L_0x0020
            int r1 = r15 - r0
            r5 = r1
            goto L_0x0021
        L_0x0020:
            r5 = r14
        L_0x0021:
            int r4 = r0 + r5
            char[] r1 = r6.o0000oOo
            r7.getChars(r0, r4, r1, r10)
            com.fasterxml.jackson.core.io.CharacterEscapes r0 = r6.o0000Oo
            if (r0 == 0) goto L_0x009c
            int[] r3 = r6.o0000o0O
            int r0 = r6.o0000o0
            if (r0 >= r13) goto L_0x0036
            r2 = 65535(0xffff, float:9.1834E-41)
            goto L_0x0037
        L_0x0036:
            r2 = r0
        L_0x0037:
            int r0 = r3.length
            int r1 = r2 + 1
            int r1 = java.lang.Math.min(r0, r1)
            com.fasterxml.jackson.core.io.CharacterEscapes r0 = r6.o0000Oo
            r8 = r10
            r9 = r8
            r16 = r9
        L_0x0044:
            if (r8 >= r5) goto L_0x0070
        L_0x0046:
            char[] r11 = r6.o0000oOo
            char r11 = r11[r8]
            if (r11 >= r1) goto L_0x0051
            r16 = r3[r11]
            if (r16 == 0) goto L_0x0061
            goto L_0x0065
        L_0x0051:
            if (r11 <= r2) goto L_0x0056
            r16 = -1
            goto L_0x0065
        L_0x0056:
            oOOO0O0O.o0OoOoO.cWbN6pumKk r13 = r0.getEscapeSequence(r11)
            r6.o0000oO0 = r13
            if (r13 == 0) goto L_0x0061
            r16 = -2
            goto L_0x0065
        L_0x0061:
            int r8 = r8 + 1
            if (r8 < r5) goto L_0x0096
        L_0x0065:
            int r13 = r8 - r9
            if (r13 <= 0) goto L_0x0072
            char[] r10 = r6.o0000oOo
            r12.write(r10, r9, r13)
            if (r8 < r5) goto L_0x0072
        L_0x0070:
            r5 = r4
            goto L_0x0099
        L_0x0072:
            int r8 = r8 + 1
            char[] r9 = r6.o0000oOo
            r10 = r0
            r0 = r19
            r13 = r1
            r1 = r9
            r17 = r2
            r2 = r8
            r18 = r3
            r3 = r5
            r9 = r4
            r4 = r11
            r11 = r5
            r5 = r16
            int r0 = r0.o00ooo(r1, r2, r3, r4, r5)
            r4 = r9
            r5 = r11
            r1 = r13
            r2 = r17
            r3 = r18
            r13 = 1
            r9 = r0
            r0 = r10
            r10 = 0
            goto L_0x0044
        L_0x0096:
            r11 = r5
            r13 = 1
            goto L_0x0046
        L_0x0099:
            r8 = r5
            goto L_0x0118
        L_0x009c:
            r11 = r5
            r5 = r4
            int r8 = r6.o0000o0
            if (r8 == 0) goto L_0x00e7
            int[] r9 = r6.o0000o0O
            int r0 = r9.length
            int r1 = r8 + 1
            int r10 = java.lang.Math.min(r0, r1)
            r0 = 0
            r1 = 0
            r2 = 0
        L_0x00ae:
            if (r0 >= r11) goto L_0x0099
        L_0x00b0:
            char[] r3 = r6.o0000oOo
            char r4 = r3[r0]
            if (r4 >= r10) goto L_0x00bc
            r1 = r9[r4]
            if (r1 == 0) goto L_0x00c0
        L_0x00ba:
            r13 = r1
            goto L_0x00c5
        L_0x00bc:
            if (r4 <= r8) goto L_0x00c0
            r13 = -1
            goto L_0x00c5
        L_0x00c0:
            int r0 = r0 + 1
            if (r0 < r11) goto L_0x00b0
            goto L_0x00ba
        L_0x00c5:
            int r1 = r0 - r2
            if (r1 <= 0) goto L_0x00cf
            r12.write(r3, r2, r1)
            if (r0 < r11) goto L_0x00cf
            goto L_0x0099
        L_0x00cf:
            int r16 = r0 + 1
            char[] r1 = r6.o0000oOo
            r0 = r19
            r2 = r16
            r3 = r11
            r17 = r8
            r8 = r5
            r5 = r13
            int r2 = r0.o00ooo(r1, r2, r3, r4, r5)
            r5 = r8
            r1 = r13
            r0 = r16
            r8 = r17
            goto L_0x00ae
        L_0x00e7:
            r8 = r5
            int[] r9 = r6.o0000o0O
            int r10 = r9.length
            r0 = 0
            r1 = 0
        L_0x00ed:
            if (r0 >= r11) goto L_0x0118
        L_0x00ef:
            char[] r2 = r6.o0000oOo
            char r4 = r2[r0]
            if (r4 >= r10) goto L_0x00fa
            r3 = r9[r4]
            if (r3 == 0) goto L_0x00fa
            goto L_0x00fe
        L_0x00fa:
            int r0 = r0 + 1
            if (r0 < r11) goto L_0x00ef
        L_0x00fe:
            int r3 = r0 - r1
            if (r3 <= 0) goto L_0x0108
            r12.write(r2, r1, r3)
            if (r0 < r11) goto L_0x0108
            goto L_0x0118
        L_0x0108:
            int r13 = r0 + 1
            char[] r1 = r6.o0000oOo
            r5 = r9[r4]
            r0 = r19
            r2 = r13
            r3 = r11
            int r1 = r0.o00ooo(r1, r2, r3, r4, r5)
            r0 = r13
            goto L_0x00ed
        L_0x0118:
            if (r8 < r15) goto L_0x011b
            return
        L_0x011b:
            r0 = r8
            r10 = 0
            r13 = 1
            goto L_0x0018
        L_0x0120:
            int r1 = r6.o000
            int r1 = r1 + r0
            if (r1 <= r14) goto L_0x0128
            r19.OoooOoO()
        L_0x0128:
            char[] r1 = r6.o0000oOo
            int r2 = r6.o000
            r3 = 0
            r7.getChars(r3, r0, r1, r2)
            com.fasterxml.jackson.core.io.CharacterEscapes r1 = r6.o0000Oo
            if (r1 == 0) goto L_0x018b
            int r1 = r6.o000
            int r1 = r1 + r0
            int[] r0 = r6.o0000o0O
            int r2 = r6.o0000o0
            r3 = 1
            if (r2 >= r3) goto L_0x0142
            r9 = 65535(0xffff, float:9.1834E-41)
            goto L_0x0143
        L_0x0142:
            r9 = r2
        L_0x0143:
            int r2 = r0.length
            int r3 = r9 + 1
            int r2 = java.lang.Math.min(r2, r3)
            com.fasterxml.jackson.core.io.CharacterEscapes r3 = r6.o0000Oo
        L_0x014c:
            int r4 = r6.o000
            if (r4 >= r1) goto L_0x01fe
        L_0x0150:
            char[] r4 = r6.o0000oOo
            int r5 = r6.o000
            char r4 = r4[r5]
            if (r4 >= r2) goto L_0x015f
            r5 = r0[r4]
            if (r5 == 0) goto L_0x015d
            goto L_0x016c
        L_0x015d:
            r8 = 1
            goto L_0x0182
        L_0x015f:
            if (r4 <= r9) goto L_0x0163
            r5 = -1
            goto L_0x016c
        L_0x0163:
            oOOO0O0O.o0OoOoO.cWbN6pumKk r5 = r3.getEscapeSequence(r4)
            r6.o0000oO0 = r5
            if (r5 == 0) goto L_0x015d
            r5 = -2
        L_0x016c:
            int r7 = r6.o000
            int r8 = r6.o0000ooO
            int r7 = r7 - r8
            if (r7 <= 0) goto L_0x0178
            char[] r10 = r6.o0000oOo
            r12.write(r10, r8, r7)
        L_0x0178:
            int r7 = r6.o000
            r8 = 1
            int r7 = r7 + r8
            r6.o000 = r7
            r6.o0OOO0o(r4, r5)
            goto L_0x014c
        L_0x0182:
            int r4 = r6.o000
            int r4 = r4 + r8
            r6.o000 = r4
            if (r4 < r1) goto L_0x0150
            goto L_0x01fe
        L_0x018b:
            int r1 = r6.o0000o0
            if (r1 == 0) goto L_0x01ca
            int r2 = r6.o000
            int r2 = r2 + r0
            int[] r0 = r6.o0000o0O
            int r3 = r0.length
            int r4 = r1 + 1
            int r3 = java.lang.Math.min(r3, r4)
        L_0x019b:
            int r4 = r6.o000
            if (r4 >= r2) goto L_0x01fe
        L_0x019f:
            char[] r4 = r6.o0000oOo
            int r5 = r6.o000
            char r7 = r4[r5]
            if (r7 >= r3) goto L_0x01ae
            r8 = r0[r7]
            if (r8 == 0) goto L_0x01ac
            goto L_0x01b1
        L_0x01ac:
            r9 = 1
            goto L_0x01c3
        L_0x01ae:
            if (r7 <= r1) goto L_0x01ac
            r8 = -1
        L_0x01b1:
            int r9 = r6.o0000ooO
            int r5 = r5 - r9
            if (r5 <= 0) goto L_0x01b9
            r12.write(r4, r9, r5)
        L_0x01b9:
            int r4 = r6.o000
            r9 = 1
            int r4 = r4 + r9
            r6.o000 = r4
            r6.o0OOO0o(r7, r8)
            goto L_0x019b
        L_0x01c3:
            int r5 = r5 + 1
            r6.o000 = r5
            if (r5 < r2) goto L_0x019f
            goto L_0x01fe
        L_0x01ca:
            int r1 = r6.o000
            int r1 = r1 + r0
            int[] r0 = r6.o0000o0O
            int r2 = r0.length
        L_0x01d0:
            int r3 = r6.o000
            if (r3 >= r1) goto L_0x01fe
        L_0x01d4:
            char[] r3 = r6.o0000oOo
            int r4 = r6.o000
            char r5 = r3[r4]
            if (r5 >= r2) goto L_0x01f8
            r5 = r0[r5]
            if (r5 == 0) goto L_0x01f8
            int r5 = r6.o0000ooO
            int r4 = r4 - r5
            if (r4 <= 0) goto L_0x01e8
            r12.write(r3, r5, r4)
        L_0x01e8:
            char[] r3 = r6.o0000oOo
            int r4 = r6.o000
            int r5 = r4 + 1
            r6.o000 = r5
            char r3 = r3[r4]
            r4 = r0[r3]
            r6.o0OOO0o(r3, r4)
            goto L_0x01d0
        L_0x01f8:
            int r4 = r4 + 1
            r6.o000 = r4
            if (r4 < r1) goto L_0x01d4
        L_0x01fe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0O0O.OyIbF7L6XB.o000000(java.lang.String):void");
    }

    public final char[] o000oOoO() {
        char[] cArr = new char[14];
        char c = (char) ((char) ((char) ((char) 92)));
        cArr[0] = c;
        cArr[2] = c;
        char c2 = (char) ((char) ((char) ((char) 117)));
        cArr[3] = c2;
        char c3 = (char) ((char) ((char) ((char) 48)));
        cArr[4] = c3;
        cArr[5] = c3;
        cArr[8] = c;
        cArr[9] = c2;
        this.o0000oOO = cArr;
        return cArr;
    }

    public final int o00ooo(char[] cArr, int i, int i2, char c, int i3) {
        String str;
        int i4;
        Writer writer = this.o000O000;
        if (i3 >= 0) {
            if (i <= 1 || i >= i2) {
                char[] cArr2 = this.o0000oOO;
                if (cArr2 == null) {
                    cArr2 = o000oOoO();
                }
                cArr2[1] = (char) ((char) ((char) ((char) ((char) i3))));
                writer.write(cArr2, 0, 2);
                return i;
            }
            int i5 = i - 2;
            cArr[i5] = (char) ((char) ((char) ((char) 92)));
            cArr[i - 1] = (char) ((char) ((char) ((char) ((char) i3))));
            return i5;
        } else if (i3 != -2) {
            char[] cArr3 = o000OoO;
            if (i <= 5 || i >= i2) {
                char[] cArr4 = this.o0000oOO;
                if (cArr4 == null) {
                    cArr4 = o000oOoO();
                }
                this.o0000ooO = this.o000;
                if (c > 255) {
                    int i6 = c >> 8;
                    cArr4[10] = (char) ((char) ((char) ((char) cArr3[(i6 & 255) >> 4])));
                    cArr4[11] = (char) ((char) ((char) ((char) cArr3[i6 & 15])));
                    cArr4[12] = (char) ((char) ((char) ((char) cArr3[(c & 255) >> 4])));
                    cArr4[13] = (char) ((char) ((char) ((char) cArr3[c & 15])));
                    writer.write(cArr4, 8, 6);
                    return i;
                }
                cArr4[6] = (char) ((char) ((char) ((char) cArr3[c >> 4])));
                cArr4[7] = (char) ((char) ((char) ((char) cArr3[c & 15])));
                writer.write(cArr4, 2, 6);
                return i;
            }
            cArr[i - 6] = (char) ((char) ((char) ((char) 92)));
            int i7 = i - 4;
            cArr[i - 5] = (char) ((char) ((char) ((char) 117)));
            if (c > 255) {
                int i8 = c >> 8;
                int i9 = i - 3;
                cArr[i7] = (char) ((char) ((char) ((char) cArr3[(i8 & 255) >> 4])));
                i4 = i - 2;
                cArr[i9] = (char) ((char) ((char) ((char) cArr3[i8 & 15])));
                c = (char) (c & 255);
            } else {
                int i10 = i - 3;
                char c2 = (char) ((char) ((char) ((char) 48)));
                cArr[i7] = c2;
                i4 = i - 2;
                cArr[i10] = c2;
            }
            cArr[i4] = (char) ((char) ((char) ((char) cArr3[c >> 4])));
            cArr[i4 + 1] = (char) ((char) ((char) ((char) cArr3[c & 15])));
            return i4 - 4;
        } else {
            C4740cWbN6pumKk cwbn6pumkk = this.o0000oO0;
            if (cwbn6pumkk == null) {
                str = this.o0000Oo.getEscapeSequence(c).getValue();
            } else {
                str = cwbn6pumkk.getValue();
                this.o0000oO0 = null;
            }
            int length = str.length();
            if (i < length || i >= i2) {
                writer.write(str);
                return i;
            }
            int i11 = i - length;
            str.getChars(0, length, cArr, i11);
            return i11;
        }
    }

    public final void o0O0O00() {
        if (this.o000 + 4 >= this.o0000oo0) {
            OoooOoO();
        }
        int i = this.o000;
        char[] cArr = this.o0000oOo;
        cArr[i] = (char) ((char) ((char) ((char) 110)));
        cArr[i + 1] = (char) ((char) ((char) ((char) 117)));
        char c = (char) ((char) ((char) ((char) 108)));
        cArr[i + 2] = c;
        cArr[i + 3] = c;
        this.o000 = i + 4;
    }

    public final void o0OOO0o(char c, int i) {
        String str;
        int i2;
        Writer writer = this.o000O000;
        if (i >= 0) {
            int i3 = this.o000;
            if (i3 >= 2) {
                int i4 = i3 - 2;
                this.o0000ooO = i4;
                char[] cArr = this.o0000oOo;
                cArr[i4] = (char) ((char) ((char) ((char) 92)));
                cArr[i3 - 1] = (char) ((char) ((char) ((char) ((char) i))));
                return;
            }
            char[] cArr2 = this.o0000oOO;
            if (cArr2 == null) {
                cArr2 = o000oOoO();
            }
            this.o0000ooO = this.o000;
            cArr2[1] = (char) ((char) ((char) ((char) ((char) i))));
            writer.write(cArr2, 0, 2);
        } else if (i != -2) {
            int i5 = this.o000;
            char[] cArr3 = o000OoO;
            if (i5 >= 6) {
                char[] cArr4 = this.o0000oOo;
                int i6 = i5 - 6;
                this.o0000ooO = i6;
                cArr4[i6] = (char) ((char) ((char) ((char) 92)));
                cArr4[i5 - 5] = (char) ((char) ((char) ((char) 117)));
                if (c > 255) {
                    int i7 = c >> 8;
                    cArr4[i5 - 4] = (char) ((char) ((char) ((char) cArr3[(i7 & 255) >> 4])));
                    i2 = i5 - 3;
                    cArr4[i2] = (char) ((char) ((char) ((char) cArr3[i7 & 15])));
                    c = (char) (c & 255);
                } else {
                    char c2 = (char) ((char) ((char) ((char) 48)));
                    cArr4[i5 - 4] = c2;
                    i2 = i5 - 3;
                    cArr4[i2] = c2;
                }
                cArr4[i2 + 1] = (char) ((char) ((char) ((char) cArr3[c >> 4])));
                cArr4[i2 + 2] = (char) ((char) ((char) ((char) cArr3[c & 15])));
                return;
            }
            char[] cArr5 = this.o0000oOO;
            if (cArr5 == null) {
                cArr5 = o000oOoO();
            }
            this.o0000ooO = this.o000;
            if (c > 255) {
                int i8 = c >> 8;
                cArr5[10] = (char) ((char) ((char) ((char) cArr3[(i8 & 255) >> 4])));
                cArr5[11] = (char) ((char) ((char) ((char) cArr3[i8 & 15])));
                cArr5[12] = (char) ((char) ((char) ((char) cArr3[(c & 255) >> 4])));
                cArr5[13] = (char) ((char) ((char) ((char) cArr3[c & 15])));
                writer.write(cArr5, 8, 6);
                return;
            }
            cArr5[6] = (char) ((char) ((char) ((char) cArr3[c >> 4])));
            cArr5[7] = (char) ((char) ((char) ((char) cArr3[c & 15])));
            writer.write(cArr5, 2, 6);
        } else {
            C4740cWbN6pumKk cwbn6pumkk = this.o0000oO0;
            if (cwbn6pumkk == null) {
                str = this.o0000Oo.getEscapeSequence(c).getValue();
            } else {
                str = cwbn6pumkk.getValue();
                this.o0000oO0 = null;
            }
            int length = str.length();
            int i9 = this.o000;
            if (i9 >= length) {
                int i10 = i9 - length;
                this.o0000ooO = i10;
                str.getChars(0, length, this.o0000oOo, i10);
                return;
            }
            this.o0000ooO = i9;
            writer.write(str);
        }
    }

    public final void o0Oo0oo(String str) {
        int i;
        C4740cWbN6pumKk cwbn6pumkk;
        if (this.o0000OO0 != null) {
            int R7N8DF4OVS = this.o0000OOo.R7N8DF4OVS();
            if (R7N8DF4OVS == 5) {
                Wja3o2vx62("Can not " + str + ", expecting field name");
                throw null;
            } else if (R7N8DF4OVS != 0) {
                if (R7N8DF4OVS == 1) {
                    this.o0000OO0.writeArrayValueSeparator(this);
                } else if (R7N8DF4OVS == 2) {
                    this.o0000OO0.writeObjectFieldValueSeparator(this);
                } else if (R7N8DF4OVS == 3) {
                    this.o0000OO0.writeRootValueSeparator(this);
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
            int R7N8DF4OVS2 = this.o0000OOo.R7N8DF4OVS();
            if (R7N8DF4OVS2 != 5) {
                if (R7N8DF4OVS2 == 1) {
                    i = 44;
                } else if (R7N8DF4OVS2 == 2) {
                    i = 58;
                } else if (R7N8DF4OVS2 == 3 && (cwbn6pumkk = this.o0000o0o) != null) {
                    OooOo0o(cwbn6pumkk.getValue());
                    return;
                } else {
                    return;
                }
                if (this.o000 >= this.o0000oo0) {
                    OoooOoO();
                }
                char[] cArr = this.o0000oOo;
                int i2 = this.o000;
                cArr[i2] = (char) ((char) ((char) ((char) i)));
                this.o000 = i2 + 1;
                return;
            }
            Wja3o2vx62("Can not " + str + ", expecting field name");
            throw null;
        }
    }
}
