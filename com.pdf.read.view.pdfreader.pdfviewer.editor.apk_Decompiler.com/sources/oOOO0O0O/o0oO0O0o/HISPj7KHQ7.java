package oOOO0O0O.o0OO0O0O;

import java.io.CharConversionException;
import java.io.InputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OO0O0.Wja3o2vx62;

public final class HISPj7KHQ7 {
    public final byte[] BsUTWEAMAI;
    public final InputStream DxDJysLV5r;
    public boolean HISPj7KHQ7 = true;
    public int Wja3o2vx62;
    private final boolean _bufferRecyclable;
    private int _inputEnd;
    private int _inputPtr;
    public final Wja3o2vx62 eyd3OXAZgV;

    public HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, InputStream inputStream) {
        this.eyd3OXAZgV = wja3o2vx62;
        this.DxDJysLV5r = inputStream;
        if (wja3o2vx62.BsUTWEAMAI == null) {
            byte[] HISPj7KHQ72 = wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(0);
            wja3o2vx62.BsUTWEAMAI = HISPj7KHQ72;
            this.BsUTWEAMAI = HISPj7KHQ72;
            this._inputPtr = 0;
            this._inputEnd = 0;
            this._bufferRecyclable = true;
            return;
        }
        throw new IllegalStateException("Trying to call same allocXxx() method second time");
    }

    public static void eyd3OXAZgV(String str) {
        throw new CharConversionException(C2371HISPj7KHQ7.OooOOO0("Unsupported UCS-4 endianness (", str, ") detected").toString());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: oOOO0O0O.o0OO0O0.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: java.io.InputStreamReader} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: oOOO0O0O.o0OO0O0.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v19, resolved type: oOOO0O0O.o0OO0O0.cWbN6pumKk} */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0097, code lost:
        if ((r7 & 255) == 0) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0099, code lost:
        r0.HISPj7KHQ7 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00d9, code lost:
        if ((r2 & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 0) goto L_0x0099;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x012c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0OO00o.C3960Wja3o2vx62 HISPj7KHQ7(int r17, oOOO0O0O.o0OO0OoO.Wja3o2vx62 r18, oOOO0O0O.o0OO0OoO.DxDJysLV5r r19, int r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r20
            r2 = 4
            boolean r3 = r0.Wja3o2vx62(r2)
            r5 = 16
            r6 = 0
            r7 = 8
            r8 = 2
            r9 = 1
            java.lang.String r10 = "Internal error"
            byte[] r11 = r0.BsUTWEAMAI
            if (r3 == 0) goto L_0x00bb
            int r3 = r0._inputPtr
            byte r12 = r11[r3]
            int r13 = r3 + 1
            byte r13 = r11[r13]
            int r14 = r3 + 2
            byte r15 = r11[r14]
            int r4 = r3 + 3
            byte r2 = r11[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 24
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << r5
            r12 = r12 | r13
            r13 = r15 & 255(0xff, float:3.57E-43)
            int r13 = r13 << r7
            r12 = r12 | r13
            r2 = r2 | r12
            r12 = 0
            r13 = -16842752(0xfffffffffeff0000, float:-1.6947657E38)
            java.lang.String r15 = "3412"
            if (r2 == r13) goto L_0x00b7
            r13 = -131072(0xfffffffffffe0000, float:NaN)
            if (r2 == r13) goto L_0x00b0
            r13 = 65279(0xfeff, float:9.1475E-41)
            if (r2 == r13) goto L_0x00a7
            java.lang.String r3 = "2143"
            r5 = 65534(0xfffe, float:9.1833E-41)
            if (r2 == r5) goto L_0x00a3
            int r7 = r2 >>> 16
            if (r7 != r13) goto L_0x0056
            r0._inputPtr = r14
            r0.Wja3o2vx62 = r8
        L_0x0052:
            r0.HISPj7KHQ7 = r9
            goto L_0x00dc
        L_0x0056:
            if (r7 != r5) goto L_0x0060
            r0._inputPtr = r14
            r0.Wja3o2vx62 = r8
        L_0x005c:
            r0.HISPj7KHQ7 = r6
            goto L_0x00dc
        L_0x0060:
            int r5 = r2 >>> 8
            r13 = 15711167(0xefbbbf, float:2.2016034E-38)
            if (r5 != r13) goto L_0x006c
            r0._inputPtr = r4
            r0.Wja3o2vx62 = r9
            goto L_0x0052
        L_0x006c:
            int r4 = r2 >> 8
            if (r4 != 0) goto L_0x0074
            r0.HISPj7KHQ7 = r9
        L_0x0072:
            r2 = 4
            goto L_0x007d
        L_0x0074:
            r4 = 16777215(0xffffff, float:2.3509886E-38)
            r4 = r4 & r2
            if (r4 != 0) goto L_0x0080
            r0.HISPj7KHQ7 = r6
            goto L_0x0072
        L_0x007d:
            r0.Wja3o2vx62 = r2
            goto L_0x00dc
        L_0x0080:
            r4 = -16711681(0xffffffffff00ffff, float:-1.714704E38)
            r4 = r4 & r2
            if (r4 == 0) goto L_0x009f
            r4 = -65281(0xffffffffffff00ff, float:NaN)
            r2 = r2 & r4
            if (r2 == 0) goto L_0x009e
            r2 = 65280(0xff00, float:9.1477E-41)
            r2 = r2 & r7
            if (r2 != 0) goto L_0x0095
        L_0x0092:
            r0.HISPj7KHQ7 = r9
            goto L_0x009b
        L_0x0095:
            r2 = r7 & 255(0xff, float:3.57E-43)
            if (r2 != 0) goto L_0x00ff
        L_0x0099:
            r0.HISPj7KHQ7 = r6
        L_0x009b:
            r0.Wja3o2vx62 = r8
            goto L_0x00dc
        L_0x009e:
            r15 = r3
        L_0x009f:
            eyd3OXAZgV(r15)
            throw r12
        L_0x00a3:
            eyd3OXAZgV(r3)
            throw r12
        L_0x00a7:
            r0.HISPj7KHQ7 = r9
            r2 = 4
            int r3 = r3 + r2
            r0._inputPtr = r3
            r0.Wja3o2vx62 = r2
            goto L_0x00dc
        L_0x00b0:
            r2 = 4
            int r3 = r3 + r2
            r0._inputPtr = r3
            r0.Wja3o2vx62 = r2
            goto L_0x005c
        L_0x00b7:
            eyd3OXAZgV(r15)
            throw r12
        L_0x00bb:
            boolean r2 = r0.Wja3o2vx62(r8)
            if (r2 == 0) goto L_0x00ff
            int r2 = r0._inputPtr
            byte r3 = r11[r2]
            int r2 = r2 + r9
            byte r2 = r11[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = r3 & 255(0xff, float:3.57E-43)
            r4 = 8
            int r3 = r3 << r4
            r2 = r2 | r3
            r3 = 65280(0xff00, float:9.1477E-41)
            r3 = r3 & r2
            if (r3 != 0) goto L_0x00d7
            goto L_0x0092
        L_0x00d7:
            r2 = r2 & 255(0xff, float:3.57E-43)
            if (r2 != 0) goto L_0x00ff
            goto L_0x0099
        L_0x00dc:
            int r2 = r0.Wja3o2vx62
            r3 = 4
            if (r2 == r3) goto L_0x00f5
            if (r2 == r9) goto L_0x00ff
            if (r2 != r8) goto L_0x00ef
            boolean r2 = r0.HISPj7KHQ7
            if (r2 == 0) goto L_0x00ec
            com.fasterxml.jackson.core.JsonEncoding r2 = com.fasterxml.jackson.core.JsonEncoding.UTF16_BE
            goto L_0x0101
        L_0x00ec:
            com.fasterxml.jackson.core.JsonEncoding r2 = com.fasterxml.jackson.core.JsonEncoding.UTF16_LE
            goto L_0x0101
        L_0x00ef:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r10)
            throw r1
        L_0x00f5:
            boolean r2 = r0.HISPj7KHQ7
            if (r2 == 0) goto L_0x00fc
            com.fasterxml.jackson.core.JsonEncoding r2 = com.fasterxml.jackson.core.JsonEncoding.UTF32_BE
            goto L_0x0101
        L_0x00fc:
            com.fasterxml.jackson.core.JsonEncoding r2 = com.fasterxml.jackson.core.JsonEncoding.UTF32_LE
            goto L_0x0101
        L_0x00ff:
            com.fasterxml.jackson.core.JsonEncoding r2 = com.fasterxml.jackson.core.JsonEncoding.UTF8
        L_0x0101:
            oOOO0O0O.o0OO0O0.Wja3o2vx62 r12 = r0.eyd3OXAZgV
            r12.eyd3OXAZgV = r2
            com.fasterxml.jackson.core.JsonEncoding r3 = com.fasterxml.jackson.core.JsonEncoding.UTF8
            if (r2 != r3) goto L_0x012c
            com.fasterxml.jackson.core.JsonFactory$Feature r2 = com.fasterxml.jackson.core.JsonFactory.Feature.CANONICALIZE_FIELD_NAMES
            boolean r2 = r2.enabledIn(r1)
            if (r2 == 0) goto L_0x012c
            r2 = r18
            oOOO0O0O.o0OO0OoO.Wja3o2vx62 r5 = r2.OooO0o0(r1)
            oOOO0O0O.o0OO0O0O.SJowARcXwM r10 = new oOOO0O0O.o0OO0O0O.SJowARcXwM
            int r7 = r0._inputPtr
            int r8 = r0._inputEnd
            boolean r9 = r0._bufferRecyclable
            java.io.InputStream r4 = r0.DxDJysLV5r
            byte[] r6 = r0.BsUTWEAMAI
            oOOO0O0O.o0OO0O0.Wja3o2vx62 r2 = r0.eyd3OXAZgV
            r1 = r10
            r3 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
        L_0x012c:
            oOOO0O0O.o0OO0O0O.R7N8DF4OVS r2 = new oOOO0O0O.o0OO0O0O.R7N8DF4OVS
            com.fasterxml.jackson.core.JsonEncoding r3 = r12.eyd3OXAZgV
            int r4 = r3.bits()
            r5 = 8
            if (r4 == r5) goto L_0x015c
            r5 = 16
            if (r4 == r5) goto L_0x015c
            r3 = 32
            if (r4 != r3) goto L_0x0156
            oOOO0O0O.o0OO0O0.cWbN6pumKk r10 = new oOOO0O0O.o0OO0O0.cWbN6pumKk
            int r7 = r0._inputPtr
            int r8 = r0._inputEnd
            com.fasterxml.jackson.core.JsonEncoding r3 = r12.eyd3OXAZgV
            boolean r9 = r3.isBigEndian()
            java.io.InputStream r5 = r0.DxDJysLV5r
            byte[] r6 = r0.BsUTWEAMAI
            r3 = r10
            r4 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            goto L_0x0184
        L_0x0156:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r10)
            throw r1
        L_0x015c:
            java.io.InputStream r6 = r0.DxDJysLV5r
            if (r6 != 0) goto L_0x016a
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream
            int r4 = r0._inputPtr
            int r5 = r0._inputEnd
            r6.<init>(r11, r4, r5)
            goto L_0x017b
        L_0x016a:
            int r8 = r0._inputPtr
            int r9 = r0._inputEnd
            if (r8 >= r9) goto L_0x017b
            oOOO0O0O.o0OO0O0.DxDJysLV5r r10 = new oOOO0O0O.o0OO0O0.DxDJysLV5r
            oOOO0O0O.o0OO0O0.Wja3o2vx62 r5 = r0.eyd3OXAZgV
            byte[] r7 = r0.BsUTWEAMAI
            r4 = r10
            r4.<init>(r5, r6, r7, r8, r9)
            r6 = r10
        L_0x017b:
            java.io.InputStreamReader r10 = new java.io.InputStreamReader
            java.lang.String r3 = r3.getJavaName()
            r10.<init>(r6, r3)
        L_0x0184:
            oOOO0O0O.o0OO0OoO.DxDJysLV5r r1 = r19.cWbN6pumKk(r20)
            r3 = r17
            r2.<init>(r12, r3, r10, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0O0O.HISPj7KHQ7.HISPj7KHQ7(int, oOOO0O0O.o0OO0OoO.Wja3o2vx62, oOOO0O0O.o0OO0OoO.DxDJysLV5r, int):oOOO0O0O.o0OO00o.Wja3o2vx62");
    }

    public final boolean Wja3o2vx62(int i) {
        int i2;
        int i3 = this._inputEnd - this._inputPtr;
        while (i3 < i) {
            InputStream inputStream = this.DxDJysLV5r;
            if (inputStream == null) {
                i2 = -1;
            } else {
                int i4 = this._inputEnd;
                byte[] bArr = this.BsUTWEAMAI;
                i2 = inputStream.read(bArr, i4, bArr.length - i4);
            }
            if (i2 < 1) {
                return false;
            }
            this._inputEnd += i2;
            i3 += i2;
        }
        return true;
    }

    public HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, byte[] bArr, int i, int i2) {
        this.eyd3OXAZgV = wja3o2vx62;
        this.DxDJysLV5r = null;
        this.BsUTWEAMAI = bArr;
        this._inputPtr = i;
        this._inputEnd = i2 + i;
        this._bufferRecyclable = false;
    }
}
