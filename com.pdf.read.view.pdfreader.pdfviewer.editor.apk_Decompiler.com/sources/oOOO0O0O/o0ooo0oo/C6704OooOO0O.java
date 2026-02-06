package oOOO0O0O.o0ooO0OO;

import androidx.media3.common.PlaybackException;
import com.facebook.AuthenticationTokenClaims;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

/* renamed from: oOOO0O0O.o0ooO0OO.OooOO0O  reason: case insensitive filesystem */
public final class C6704OooOO0O extends C6703OooOO0 {
    public static final String[] OooOo0 = {"RESERVED_0", "hstem", "RESERVED_2", "vstem", "vmoveto", "rlineto", "hlineto", "vlineto", "rrcurveto", "RESERVED_9", "callsubr", "return", "escape", "RESERVED_13", "endchar", "RESERVED_15", "RESERVED_16", "RESERVED_17", "hstemhm", "hintmask", "cntrmask", "rmoveto", "hmoveto", "vstemhm", "rcurveline", "rlinecurve", "vvcurveto", "hhcurveto", "shortint", "callgsubr", "vhcurveto", "hvcurveto"};
    public static final String[] OooOo0O = {"RESERVED_0", "RESERVED_1", "RESERVED_2", "and", "or", "not", "RESERVED_6", "RESERVED_7", "RESERVED_8", "abs", "add", AuthenticationTokenClaims.JSON_KEY_SUB, TtmlNode.TAG_DIV, "RESERVED_13", "neg", "eq", "RESERVED_16", "RESERVED_17", "drop", "RESERVED_19", "put", "get", "ifelse", "random", "mul", "RESERVED_25", "sqrt", "dup", "exch", FirebaseAnalytics.Param.INDEX, "roll", "RESERVED_31", "RESERVED_32", "RESERVED_33", "hflex", "flex", "hflex1", "flex1", "RESERVED_REST"};
    public ArrayList[] OooO;
    public ArrayList OooO0o;
    public HashMap OooO0o0;
    public HashSet OooO0oO;
    public HashMap[] OooO0oo;
    public HashMap OooOO0;
    public ArrayList OooOO0O;
    public HashMap OooOO0o;
    public byte[][] OooOOO;
    public ArrayList OooOOO0;
    public byte[] OooOOOO;
    public byte[] OooOOOo;
    public int OooOOo;
    public byte[] OooOOo0;
    public LinkedList OooOOoo;
    public int OooOo00;

    public static byte[] cWbN6pumKk(byte[] bArr, int[] iArr) {
        char length = (char) (iArr.length - 1);
        int i = iArr[iArr.length - 1];
        byte b2 = i < 255 ? 1 : i < 65535 ? 2 : i < 16777215 ? (byte) 3 : 4;
        byte[] bArr2 = new byte[(((length + 1) * b2) + 3 + bArr.length)];
        int i2 = 0;
        bArr2[0] = (byte) ((length >>> 8) & 255);
        bArr2[1] = (byte) (length & 255);
        bArr2[2] = b2;
        int i3 = 3;
        for (int i4 : iArr) {
            int i5 = (i4 - iArr[0]) + 1;
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                        } else {
                            bArr2[i3] = (byte) ((i5 >>> 24) & 255);
                            i3++;
                        }
                    }
                    bArr2[i3] = (byte) ((i5 >>> 16) & 255);
                    i3++;
                }
                bArr2[i3] = (byte) ((i5 >>> 8) & 255);
                i3++;
            }
            bArr2[i3] = (byte) (i5 & 255);
            i3++;
        }
        int length2 = bArr.length;
        while (i2 < length2) {
            bArr2[i3] = bArr[i2];
            i2++;
            i3++;
        }
        return bArr2;
    }

    public final void OooO() {
        for (int i = 0; i < this.eyd3OXAZgV; i++) {
            this.Wja3o2vx62[i] = null;
        }
        this.eyd3OXAZgV = 0;
    }

    public final byte[] OooO00o(int[] iArr, HashMap hashMap, byte b2) {
        int[] iArr2 = new int[iArr.length];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            iArr2[i4] = i2;
            if (hashMap.containsKey(Integer.valueOf(i4))) {
                i2 += iArr[i4 + 1] - iArr[i4];
            } else {
                i3++;
            }
        }
        byte[] bArr = new byte[(i2 + i3)];
        int i5 = 0;
        while (i < iArr.length - 1) {
            int i6 = iArr2[i];
            int i7 = i + 1;
            int i8 = iArr2[i7];
            int i9 = i6 + i5;
            iArr2[i] = i9;
            if (i6 != i8) {
                long j = (long) iArr[i];
                o0000 o0000 = this.DxDJysLV5r;
                o0000.OooO00o(j);
                o0000.readFully(bArr, i9, i8 - i6);
            } else {
                bArr[i9] = b2;
                i5++;
            }
            i = i7;
        }
        int length = iArr.length - 1;
        iArr2[length] = iArr2[length] + i5;
        return cWbN6pumKk(bArr, iArr2);
    }

    public final void OooO0O0(int i) {
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        C6755OyIbF7L6XB oyIbF7L6XB;
        int i6 = i;
        C6755OyIbF7L6XB[] oyIbF7L6XBArr = this.OooO0O0;
        C6755OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XBArr[i6];
        boolean z = oyIbF7L6XB2.Wja3o2vx62;
        ArrayList arrayList = this.OooOOO0;
        HashMap hashMap = this.OooOO0o;
        if (z) {
            int[] iArr2 = oyIbF7L6XB2.OooO00o;
            this.OooO0oo = new HashMap[iArr2.length];
            this.OooO = new ArrayList[iArr2.length];
            this.OooOOO = new byte[iArr2.length][];
            oyIbF7L6XB2.OooOOO = new int[iArr2.length];
            oyIbF7L6XB2.OooOOOO = new int[iArr2.length][];
            ArrayList arrayList2 = new ArrayList(this.OooO0oO);
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                int intValue = ((Integer) arrayList2.get(i7)).intValue();
                this.OooO0oo[intValue] = new HashMap();
                this.OooO[intValue] = new ArrayList();
                C6755OyIbF7L6XB oyIbF7L6XB3 = oyIbF7L6XBArr[i6];
                oyIbF7L6XB3.OooOOO[intValue] = -1;
                R7N8DF4OVS(oyIbF7L6XB3.OooO00o[intValue]);
                while (true) {
                    int BsUTWEAMAI = BsUTWEAMAI();
                    oyIbF7L6XB = oyIbF7L6XBArr[i6];
                    if (BsUTWEAMAI >= oyIbF7L6XB.OooO00o[intValue] + oyIbF7L6XB.OooO0O0[intValue]) {
                        break;
                    }
                    eyd3OXAZgV();
                    if (this.HISPj7KHQ7 == "Subrs") {
                        oyIbF7L6XBArr[i6].OooOOO[intValue] = ((Integer) this.Wja3o2vx62[0]).intValue() + oyIbF7L6XBArr[i6].OooO00o[intValue];
                    }
                }
                int i8 = oyIbF7L6XB.OooOOO[intValue];
                if (i8 >= 0) {
                    oyIbF7L6XB.OooOOOO[intValue] = DxDJysLV5r(i8);
                }
                C6755OyIbF7L6XB oyIbF7L6XB4 = oyIbF7L6XBArr[i6];
                int i9 = oyIbF7L6XB4.OooOOO[intValue];
                if (i9 >= 0) {
                    OooO0OO(i, intValue, i9, oyIbF7L6XB4.OooOOOO[intValue], this.OooO0oo[intValue], this.OooO[intValue]);
                    this.OooOOO[intValue] = OooO00o(oyIbF7L6XBArr[i6].OooOOOO[intValue], this.OooO0oo[intValue], (byte) 11);
                }
            }
        } else {
            int i10 = oyIbF7L6XB2.BsUTWEAMAI;
            if (i10 >= 0) {
                oyIbF7L6XB2.OooOOOo = DxDJysLV5r(i10);
                C6755OyIbF7L6XB oyIbF7L6XB5 = oyIbF7L6XBArr[i6];
                OooO0OO(i, -1, oyIbF7L6XB5.BsUTWEAMAI, oyIbF7L6XB5.OooOOOo, hashMap, arrayList);
            }
        }
        int i11 = oyIbF7L6XBArr[i6].BsUTWEAMAI;
        if (i11 >= 0) {
            int OooO0Oo = OooO0Oo(i11, i6);
            i3 = arrayList.size();
            i2 = OooO0Oo;
        } else {
            i3 = 0;
            i2 = 0;
        }
        int i12 = i3;
        int i13 = 0;
        while (true) {
            ArrayList arrayList3 = this.OooOO0O;
            int size = arrayList3.size();
            iArr = this.OooO00o;
            if (i13 >= size) {
                break;
            }
            int intValue2 = ((Integer) arrayList3.get(i13)).intValue();
            if (intValue2 >= iArr.length - 1 || intValue2 < 0) {
                i4 = i13;
                i5 = i12;
            } else {
                int i14 = iArr[intValue2];
                int i15 = iArr[intValue2 + 1];
                C6755OyIbF7L6XB oyIbF7L6XB6 = oyIbF7L6XBArr[i6];
                if (oyIbF7L6XB6.Wja3o2vx62) {
                    ArrayList arrayList4 = arrayList3;
                    i4 = i13;
                    i5 = i12;
                    OooOO0o(i14, i15, this.OooOOo, 0, this.OooOO0, arrayList4, (int[]) null);
                } else {
                    i4 = i13;
                    i5 = i12;
                    OooOO0o(i14, i15, this.OooOOo, i2, hashMap, arrayList, oyIbF7L6XB6.OooOOOo);
                    if (i5 < arrayList.size()) {
                        while (i5 < arrayList.size()) {
                            int intValue3 = ((Integer) arrayList.get(i5)).intValue();
                            int[] iArr3 = oyIbF7L6XBArr[i6].OooOOOo;
                            if (intValue3 < iArr3.length - 1 && intValue3 >= 0) {
                                OooOO0o(iArr3[intValue3], iArr3[intValue3 + 1], this.OooOOo, i2, hashMap, arrayList, iArr3);
                            }
                            i5++;
                        }
                        i12 = arrayList.size();
                        i13 = i4 + 1;
                    }
                }
            }
            i12 = i5;
            i13 = i4 + 1;
        }
        C6755OyIbF7L6XB oyIbF7L6XB7 = oyIbF7L6XBArr[i6];
        if (oyIbF7L6XB7.BsUTWEAMAI >= 0) {
            this.OooOOOO = OooO00o(oyIbF7L6XB7.OooOOOo, hashMap, (byte) 11);
        }
        int[] iArr4 = new int[iArr.length];
        int i16 = 0;
        int i17 = 0;
        while (i16 < iArr.length - 1) {
            iArr4[i16] = i17;
            int i18 = i16 + 1;
            i17 += iArr[i18] - iArr[i16];
            i16 = i18;
        }
        iArr4[iArr.length - 1] = i17;
        byte[] bArr = new byte[(i17 + 1)];
        int i19 = 0;
        int i20 = 0;
        while (i19 < iArr.length - 1) {
            int i21 = iArr4[i19];
            int i22 = i19 + 1;
            int i23 = iArr4[i22];
            int i24 = i21 + i20;
            iArr4[i19] = i24;
            if (i21 != i23) {
                long j = (long) iArr[i19];
                o0000 o0000 = this.DxDJysLV5r;
                o0000.OooO00o(j);
                o0000.readFully(bArr, i24, i23 - i21);
            } else {
                bArr[i24] = 11;
                i20++;
            }
            i19 = i22;
        }
        int length = iArr.length - 1;
        iArr4[length] = iArr4[length] + i20;
        this.OooOOOo = cWbN6pumKk(bArr, iArr4);
    }

    public final void OooO0OO(int i, int i2, int i3, int[] iArr, HashMap hashMap, ArrayList arrayList) {
        int i4 = i;
        int i5 = i2;
        int[] iArr2 = iArr;
        int OooO0Oo = OooO0Oo(i3, i4);
        int i6 = 0;
        while (true) {
            ArrayList arrayList2 = this.OooO0o;
            if (i6 >= arrayList2.size()) {
                break;
            }
            int intValue = ((Integer) arrayList2.get(i6)).intValue();
            C6755OyIbF7L6XB[] oyIbF7L6XBArr = this.OooO0O0;
            int[] iArr3 = oyIbF7L6XBArr[i4].OooO0o;
            int i7 = iArr3[intValue];
            int i8 = iArr3[intValue + 1];
            if (i5 >= 0) {
                OooO();
                this.OooOo00 = 0;
                if (oyIbF7L6XBArr[i4].OooO0oO[intValue] == i5) {
                    OooOO0o(i7, i8, this.OooOOo, OooO0Oo, hashMap, arrayList, iArr);
                }
            } else {
                OooOO0o(i7, i8, this.OooOOo, OooO0Oo, hashMap, arrayList, iArr);
            }
            i6++;
        }
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            int intValue2 = ((Integer) arrayList.get(i9)).intValue();
            if (intValue2 < iArr2.length - 1 && intValue2 >= 0) {
                OooOO0o(iArr2[intValue2], iArr2[intValue2 + 1], this.OooOOo, OooO0Oo, hashMap, arrayList, iArr);
            }
        }
    }

    public final int OooO0Oo(int i, int i2) {
        R7N8DF4OVS(i);
        char HISPj7KHQ7 = HISPj7KHQ7();
        if (this.OooO0O0[i2].OooOO0 == 1) {
            return 0;
        }
        if (HISPj7KHQ7 < 1240) {
            return 107;
        }
        return HISPj7KHQ7 < 33900 ? 1131 : 32768;
    }

    public final int OooO0o(int i, int i2) {
        R7N8DF4OVS(i);
        int i3 = 0;
        while (BsUTWEAMAI() < i + i2) {
            int BsUTWEAMAI = BsUTWEAMAI();
            eyd3OXAZgV();
            int BsUTWEAMAI2 = BsUTWEAMAI();
            if (this.HISPj7KHQ7 == "Subrs") {
                i3 = (BsUTWEAMAI2 - BsUTWEAMAI) - 1;
            }
        }
        return i3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0o0(int r9, int r10, int r11, int r12, int[] r13) {
        /*
            r8 = this;
            r8.R7N8DF4OVS(r9)
        L_0x0003:
            int r9 = r8.BsUTWEAMAI()
            if (r9 >= r10) goto L_0x0096
            r8.OooOOO0()
            int r9 = r8.BsUTWEAMAI()
            int r0 = r8.eyd3OXAZgV
            if (r0 <= 0) goto L_0x001b
            int r1 = r0 + -1
            java.lang.Object[] r2 = r8.Wja3o2vx62
            r1 = r2[r1]
            goto L_0x001c
        L_0x001b:
            r1 = 0
        L_0x001c:
            r8.OooOO0()
            java.lang.String r2 = r8.HISPj7KHQ7
            java.lang.String r3 = "callsubr"
            if (r2 != r3) goto L_0x003f
            if (r0 <= 0) goto L_0x0003
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            int r0 = r0 + r11
            r2 = r13[r0]
            int r0 = r0 + 1
            r3 = r13[r0]
            r1 = r8
            r4 = r11
            r5 = r12
            r6 = r13
            r1.OooO0o0(r2, r3, r4, r5, r6)
            r8.R7N8DF4OVS(r9)
            goto L_0x0003
        L_0x003f:
            java.lang.String r3 = "callgsubr"
            if (r2 != r3) goto L_0x005f
            if (r0 <= 0) goto L_0x0003
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            int r0 = r0 + r12
            int[] r1 = r8.OooO00o
            r3 = r1[r0]
            int r0 = r0 + 1
            r4 = r1[r0]
            r2 = r8
            r5 = r11
            r6 = r12
            r7 = r13
            r2.OooO0o0(r3, r4, r5, r6, r7)
            r8.R7N8DF4OVS(r9)
            goto L_0x0003
        L_0x005f:
            java.lang.String r9 = "hstem"
            if (r2 == r9) goto L_0x008d
            java.lang.String r9 = "vstem"
            if (r2 == r9) goto L_0x008d
            java.lang.String r9 = "hstemhm"
            if (r2 == r9) goto L_0x008d
            java.lang.String r9 = "vstemhm"
            if (r2 != r9) goto L_0x0070
            goto L_0x008d
        L_0x0070:
            java.lang.String r9 = "hintmask"
            if (r2 == r9) goto L_0x0078
            java.lang.String r9 = "cntrmask"
            if (r2 != r9) goto L_0x0003
        L_0x0078:
            int r9 = r8.OooOo00
            int r0 = r9 / 8
            int r9 = r9 % 8
            if (r9 != 0) goto L_0x0082
            if (r0 != 0) goto L_0x0084
        L_0x0082:
            int r0 = r0 + 1
        L_0x0084:
            r9 = 0
        L_0x0085:
            if (r9 >= r0) goto L_0x0003
            r8.Wja3o2vx62()
            int r9 = r9 + 1
            goto L_0x0085
        L_0x008d:
            int r9 = r8.OooOo00
            int r0 = r0 / 2
            int r0 = r0 + r9
            r8.OooOo00 = r0
            goto L_0x0003
        L_0x0096:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6704OooOO0O.OooO0o0(int, int, int, int, int[]):void");
    }

    /* JADX WARNING: type inference failed for: r4v3, types: [oOOO0O0O.o0ooO0OO.OooO00o, oOOO0O0O.o0ooO0OO.OooO0Oo, java.lang.Object] */
    public final void OooO0oO(C6757SJowARcXwM sJowARcXwM, C6757SJowARcXwM sJowARcXwM2, int i) {
        this.OooOOoo.addLast(new C6700OooO0o0(sJowARcXwM, 0));
        SJowARcXwM(1, 1);
        C6697OooO0OO oooO0OO = new C6697OooO0OO(1);
        this.OooOOoo.addLast(oooO0OO);
        ? oooO0Oo = new C6698OooO0Oo();
        this.OooOOoo.addLast(oooO0Oo);
        C6755OyIbF7L6XB oyIbF7L6XB = this.OooO0O0[i];
        int i2 = oyIbF7L6XB.DxDJysLV5r;
        int OooO0o2 = OooO0o(oyIbF7L6XB.eyd3OXAZgV, i2);
        if (OooO0o2 != 0) {
            i2 += 5 - OooO0o2;
        }
        this.OooOOoo.addLast(new C6759cWbN6pumKk(i2));
        this.OooOOoo.addLast(sJowARcXwM2);
        this.OooOOoo.addLast(new C6694OooO(18, 1));
        this.OooOOoo.addLast(new C6696OooO0O0(oooO0OO, oooO0Oo));
    }

    public final void OooO0oo(C6757SJowARcXwM sJowARcXwM, int i) {
        this.OooOOoo.addLast(new C6700OooO0o0(sJowARcXwM, 0));
        this.OooOOoo.addLast(new C6694OooO(3, 1));
        this.OooOOoo.addLast(new C6694OooO(1, 0));
        this.OooOOoo.addLast(new C6694OooO(0, 0));
        this.OooOOoo.addLast(new C6694OooO(0, 1));
        this.OooOOoo.addLast(new C6694OooO((char) i, 0));
    }

    public final void OooOO0() {
        String str = this.HISPj7KHQ7;
        int i = str == "ifelse" ? -3 : (str == "roll" || str == "put") ? -2 : (str == "callsubr" || str == "callgsubr" || str == "add" || str == AuthenticationTokenClaims.JSON_KEY_SUB || str == TtmlNode.TAG_DIV || str == "mul" || str == "drop" || str == "and" || str == "or" || str == "eq") ? -1 : (str == "abs" || str == "neg" || str == "sqrt" || str == "exch" || str == FirebaseAnalytics.Param.INDEX || str == "get" || str == "not" || str == "return") ? 0 : (str == "random" || str == "dup") ? 1 : 2;
        if (i >= 2) {
            OooO();
        } else if (i == 1) {
            this.eyd3OXAZgV++;
        } else {
            int i2 = i * -1;
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = this.eyd3OXAZgV;
                if (i4 > 0) {
                    int i5 = i4 - 1;
                    this.Wja3o2vx62[i5] = null;
                    this.eyd3OXAZgV = i5;
                }
            }
        }
    }

    public final byte[] OooOO0O(String str) {
        C6755OyIbF7L6XB[] oyIbF7L6XBArr = this.OooO0O0;
        o0000 o0000 = this.DxDJysLV5r;
        try {
            o0000.DxDJysLV5r();
            int i = 0;
            while (true) {
                if (i >= oyIbF7L6XBArr.length) {
                    break;
                } else if (str.equals(oyIbF7L6XBArr[i].HISPj7KHQ7)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == oyIbF7L6XBArr.length) {
                try {
                    o0000.close();
                    return null;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                int i2 = this.R7N8DF4OVS;
                if (i2 >= 0) {
                    this.OooOOo = OooO0Oo(i2, i);
                }
                this.OooOOo0 = OooO00o(oyIbF7L6XBArr[i].OooO0o, this.OooO0o0, (byte) 14);
                OooO0O0(i);
                byte[] OyIbF7L6XB = OyIbF7L6XB(i);
                try {
                    o0000.close();
                } catch (Exception unused2) {
                }
                return OyIbF7L6XB;
            }
        } catch (Throwable th) {
            try {
                o0000.close();
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOO0o(int r13, int r14, int r15, int r16, java.util.HashMap r17, java.util.ArrayList r18, int[] r19) {
        /*
            r12 = this;
            r6 = r12
            r7 = r17
            r12.OooO()
            r8 = 0
            r6.OooOo00 = r8
            r12.R7N8DF4OVS(r13)
        L_0x000c:
            int r0 = r12.BsUTWEAMAI()
            r9 = r14
            if (r0 >= r9) goto L_0x00ec
            r12.OooOOO0()
            int r10 = r12.BsUTWEAMAI()
            int r0 = r6.eyd3OXAZgV
            r1 = 0
            if (r0 <= 0) goto L_0x0026
            int r2 = r0 + -1
            java.lang.Object[] r3 = r6.Wja3o2vx62
            r2 = r3[r2]
            goto L_0x0027
        L_0x0026:
            r2 = r1
        L_0x0027:
            r12.OooOO0()
            java.lang.String r3 = r6.HISPj7KHQ7
            java.lang.String r4 = "callsubr"
            if (r3 != r4) goto L_0x006d
            if (r0 <= 0) goto L_0x006a
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r0 = r2.intValue()
            int r0 = r0 + r16
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            boolean r2 = r7.containsKey(r2)
            if (r2 != 0) goto L_0x0055
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r7.put(r2, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r11 = r18
            r11.add(r1)
            goto L_0x0057
        L_0x0055:
            r11 = r18
        L_0x0057:
            r1 = r19[r0]
            int r0 = r0 + 1
            r2 = r19[r0]
            r0 = r12
            r3 = r16
            r4 = r15
            r5 = r19
            r0.OooO0o0(r1, r2, r3, r4, r5)
            r12.R7N8DF4OVS(r10)
            goto L_0x000c
        L_0x006a:
            r11 = r18
            goto L_0x000c
        L_0x006d:
            r11 = r18
            java.lang.String r4 = "callgsubr"
            if (r3 != r4) goto L_0x00b0
            if (r0 <= 0) goto L_0x000c
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r0 = r2.intValue()
            int r0 = r0 + r15
            java.util.HashMap r2 = r6.OooOO0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r3 = r2.containsKey(r3)
            if (r3 != 0) goto L_0x0098
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r2.put(r3, r1)
            java.util.ArrayList r1 = r6.OooOO0O
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r1.add(r2)
        L_0x0098:
            int[] r1 = r6.OooO00o
            r2 = r1[r0]
            int r0 = r0 + 1
            r3 = r1[r0]
            r0 = r12
            r1 = r2
            r2 = r3
            r3 = r16
            r4 = r15
            r5 = r19
            r0.OooO0o0(r1, r2, r3, r4, r5)
            r12.R7N8DF4OVS(r10)
            goto L_0x000c
        L_0x00b0:
            java.lang.String r1 = "hstem"
            if (r3 == r1) goto L_0x00e3
            java.lang.String r1 = "vstem"
            if (r3 == r1) goto L_0x00e3
            java.lang.String r1 = "hstemhm"
            if (r3 == r1) goto L_0x00e3
            java.lang.String r1 = "vstemhm"
            if (r3 != r1) goto L_0x00c1
            goto L_0x00e3
        L_0x00c1:
            java.lang.String r1 = "hintmask"
            if (r3 == r1) goto L_0x00c9
            java.lang.String r1 = "cntrmask"
            if (r3 != r1) goto L_0x000c
        L_0x00c9:
            int r1 = r6.OooOo00
            int r0 = r0 / 2
            int r0 = r0 + r1
            r6.OooOo00 = r0
            int r1 = r0 / 8
            int r0 = r0 % 8
            if (r0 != 0) goto L_0x00d8
            if (r1 != 0) goto L_0x00da
        L_0x00d8:
            int r1 = r1 + 1
        L_0x00da:
            r0 = r8
        L_0x00db:
            if (r0 >= r1) goto L_0x000c
            r12.Wja3o2vx62()
            int r0 = r0 + 1
            goto L_0x00db
        L_0x00e3:
            int r1 = r6.OooOo00
            int r0 = r0 / 2
            int r0 = r0 + r1
            r6.OooOo00 = r0
            goto L_0x000c
        L_0x00ec:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6704OooOO0O.OooOO0o(int, int, int, int, java.util.HashMap, java.util.ArrayList, int[]):void");
    }

    public final void OooOOO0() {
        this.HISPj7KHQ7 = null;
        boolean z = false;
        while (!z) {
            char Wja3o2vx62 = Wja3o2vx62();
            Object[] objArr = this.Wja3o2vx62;
            if (Wja3o2vx62 == 28) {
                objArr[this.eyd3OXAZgV] = Integer.valueOf((Wja3o2vx62() << 8) | Wja3o2vx62());
                this.eyd3OXAZgV++;
            } else if (Wja3o2vx62 >= ' ' && Wja3o2vx62 <= 246) {
                objArr[this.eyd3OXAZgV] = Integer.valueOf(Wja3o2vx62 - 139);
                this.eyd3OXAZgV++;
            } else if (Wja3o2vx62 >= 247 && Wja3o2vx62 <= 250) {
                objArr[this.eyd3OXAZgV] = Integer.valueOf(((Wja3o2vx62 - 247) * 256) + Wja3o2vx62() + 108);
                this.eyd3OXAZgV++;
            } else if (Wja3o2vx62 >= 251 && Wja3o2vx62 <= 254) {
                objArr[this.eyd3OXAZgV] = Integer.valueOf((((-(Wja3o2vx62 - 251)) * 256) - Wja3o2vx62()) + PlaybackException.ERROR_CODE_SETUP_REQUIRED);
                this.eyd3OXAZgV++;
            } else if (Wja3o2vx62 == 255) {
                objArr[this.eyd3OXAZgV] = Integer.valueOf((Wja3o2vx62() << 24) | (Wja3o2vx62() << 16) | (Wja3o2vx62() << 8) | Wja3o2vx62());
                this.eyd3OXAZgV++;
            } else if (Wja3o2vx62 <= 31 && Wja3o2vx62 != 28) {
                if (Wja3o2vx62 == 12) {
                    char Wja3o2vx622 = Wja3o2vx62();
                    if (Wja3o2vx622 > '&') {
                        Wja3o2vx622 = '&';
                    }
                    this.HISPj7KHQ7 = OooOo0O[Wja3o2vx622];
                } else {
                    this.HISPj7KHQ7 = OooOo0[Wja3o2vx62];
                }
                z = true;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v0, resolved type: oOOO0O0O.o0ooO0OO.OooO0Oo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v26, resolved type: oOOO0O0O.o0ooO0OO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v31, resolved type: oOOO0O0O.o0ooO0OO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v13, resolved type: oOOO0O0O.o0ooO0OO.OooO00o[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v28, resolved type: oOOO0O0O.o0ooO0OO.SJowARcXwM[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v36, resolved type: oOOO0O0O.o0ooO0OO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: oOOO0O0O.o0ooO0OO.OooO00o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v1, resolved type: oOOO0O0O.o0ooO0OO.OooO0Oo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v2, resolved type: oOOO0O0O.o0ooO0OO.OooO0Oo} */
    /* JADX WARNING: type inference failed for: r8v8, types: [oOOO0O0O.o0ooO0OO.OooO00o, oOOO0O0O.o0ooO0OO.OooO0Oo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r11v0, types: [oOOO0O0O.o0ooO0OO.SJowARcXwM, oOOO0O0O.o0ooO0OO.OooO0Oo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r12v0, types: [oOOO0O0O.o0ooO0OO.SJowARcXwM, oOOO0O0O.o0ooO0OO.OooO0Oo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v29, types: [oOOO0O0O.o0ooO0OO.OooO00o, oOOO0O0O.o0ooO0OO.OooO0Oo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v24, types: [oOOO0O0O.o0ooO0OO.OooO0o, oOOO0O0O.o0ooO0OO.OooO0Oo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r10v9, types: [oOOO0O0O.o0ooO0OO.OooO00o, oOOO0O0O.o0ooO0OO.OooO0Oo, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] OyIbF7L6XB(int r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            r0.OooOOoo = r2
            r2 = 0
            r0.R7N8DF4OVS(r2)
            r21.Wja3o2vx62()
            r21.Wja3o2vx62()
            char r3 = r21.Wja3o2vx62()
            r21.Wja3o2vx62()
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oO r5 = new oOOO0O0O.o0ooO0OO.OooO0oO
            oOOO0O0O.o0ooO0OO.o0000 r6 = r0.DxDJysLV5r
            r5.<init>(r6, r2, r3)
            r4.addLast(r5)
            r3 = 1
            r0.SJowARcXwM(r3, r3)
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r5 = new oOOO0O0O.o0ooO0OO.OooO
            oOOO0O0O.o0ooO0OO.OyIbF7L6XB[] r7 = r0.OooO0O0
            r8 = r7[r1]
            java.lang.String r8 = r8.HISPj7KHQ7
            int r8 = r8.length()
            int r8 = r8 + r3
            char r8 = (char) r8
            r9 = 1
            r5.<init>(r8, r9)
            r4.addLast(r5)
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0o0 r5 = new oOOO0O0O.o0ooO0OO.OooO0o0
            r8 = r7[r1]
            java.lang.String r8 = r8.HISPj7KHQ7
            r5.<init>(r8, r9)
            r4.addLast(r5)
            r4 = 2
            r0.SJowARcXwM(r3, r4)
            oOOO0O0O.o0ooO0OO.OooO0OO r5 = new oOOO0O0O.o0ooO0OO.OooO0OO
            r5.<init>(r4)
            java.util.LinkedList r8 = r0.OooOOoo
            r8.addLast(r5)
            oOOO0O0O.o0ooO0OO.OooO00o r8 = new oOOO0O0O.o0ooO0OO.OooO00o
            r8.<init>()
            java.util.LinkedList r9 = r0.OooOOoo
            r9.addLast(r8)
            oOOO0O0O.o0ooO0OO.SJowARcXwM r9 = new oOOO0O0O.o0ooO0OO.SJowARcXwM
            r9.<init>()
            oOOO0O0O.o0ooO0OO.SJowARcXwM r10 = new oOOO0O0O.o0ooO0OO.SJowARcXwM
            r10.<init>()
            oOOO0O0O.o0ooO0OO.SJowARcXwM r11 = new oOOO0O0O.o0ooO0OO.SJowARcXwM
            r11.<init>()
            oOOO0O0O.o0ooO0OO.SJowARcXwM r12 = new oOOO0O0O.o0ooO0OO.SJowARcXwM
            r12.<init>()
            oOOO0O0O.o0ooO0OO.SJowARcXwM r13 = new oOOO0O0O.o0ooO0OO.SJowARcXwM
            r13.<init>()
            r14 = r7[r1]
            boolean r15 = r14.Wja3o2vx62
            if (r15 != 0) goto L_0x00ee
            java.util.LinkedList r15 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.cWbN6pumKk r4 = new oOOO0O0O.o0ooO0OO.cWbN6pumKk
            int r14 = r14.OooO0Oo
            r4.<init>(r14)
            r15.addLast(r4)
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.cWbN6pumKk r14 = new oOOO0O0O.o0ooO0OO.cWbN6pumKk
            r15 = r7[r1]
            int r15 = r15.OooO0Oo
            int r15 = r15 + r3
            r14.<init>(r15)
            r4.addLast(r14)
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.cWbN6pumKk r14 = new oOOO0O0O.o0ooO0OO.cWbN6pumKk
            r14.<init>(r2)
            r4.addLast(r14)
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r14 = new oOOO0O0O.o0ooO0OO.OooO
            r15 = 1
            r2 = 12
            r14.<init>(r2, r15)
            r4.addLast(r14)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r4 = new oOOO0O0O.o0ooO0OO.OooO
            r14 = 30
            r4.<init>(r14, r15)
            r2.addLast(r4)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.cWbN6pumKk r4 = new oOOO0O0O.o0ooO0OO.cWbN6pumKk
            r14 = r7[r1]
            int r14 = r14.OooO0OO
            r4.<init>(r14)
            r2.addLast(r4)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r4 = new oOOO0O0O.o0ooO0OO.OooO
            r14 = 1
            r15 = 12
            r4.<init>(r15, r14)
            r2.addLast(r4)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r4 = new oOOO0O0O.o0ooO0OO.OooO
            r14 = 34
            r15 = 1
            r4.<init>(r14, r15)
            r2.addLast(r4)
        L_0x00ee:
            int[] r2 = r0.SJowARcXwM
            r4 = r2[r1]
            r0.R7N8DF4OVS(r4)
        L_0x00f5:
            int r4 = r21.BsUTWEAMAI()
            int r14 = r1 + 1
            r14 = r2[r14]
            java.lang.String r15 = "Private"
            if (r4 >= r14) goto L_0x0136
            int r4 = r21.BsUTWEAMAI()
            r21.eyd3OXAZgV()
            int r14 = r21.BsUTWEAMAI()
            java.lang.String r3 = r0.HISPj7KHQ7
            r17 = r2
            java.lang.String r2 = "Encoding"
            if (r3 == r2) goto L_0x0132
            if (r3 == r15) goto L_0x0132
            java.lang.String r2 = "FDSelect"
            if (r3 == r2) goto L_0x0132
            java.lang.String r2 = "FDArray"
            if (r3 == r2) goto L_0x0132
            java.lang.String r2 = "charset"
            if (r3 == r2) goto L_0x0132
            java.lang.String r2 = "CharStrings"
            if (r3 != r2) goto L_0x0127
            goto L_0x0132
        L_0x0127:
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oO r3 = new oOOO0O0O.o0ooO0OO.OooO0oO
            int r14 = r14 - r4
            r3.<init>(r6, r4, r14)
            r2.add(r3)
        L_0x0132:
            r2 = r17
            r3 = 1
            goto L_0x00f5
        L_0x0136:
            java.util.LinkedList r2 = r0.OooOOoo
            r2.addLast(r11)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r3 = new oOOO0O0O.o0ooO0OO.OooO
            r4 = 1
            r14 = 12
            r3.<init>(r14, r4)
            r2.addLast(r3)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r3 = new oOOO0O0O.o0ooO0OO.OooO
            r4 = 36
            r14 = 1
            r3.<init>(r4, r14)
            r2.addLast(r3)
            java.util.LinkedList r2 = r0.OooOOoo
            r2.addLast(r12)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r3 = new oOOO0O0O.o0ooO0OO.OooO
            r4 = 1
            r14 = 12
            r3.<init>(r14, r4)
            r2.addLast(r3)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r3 = new oOOO0O0O.o0ooO0OO.OooO
            r4 = 37
            r14 = 1
            r3.<init>(r4, r14)
            r2.addLast(r3)
            java.util.LinkedList r2 = r0.OooOOoo
            r2.addLast(r9)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r3 = new oOOO0O0O.o0ooO0OO.OooO
            r4 = 15
            r3.<init>(r4, r14)
            r2.addLast(r3)
            java.util.LinkedList r2 = r0.OooOOoo
            r2.addLast(r10)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r3 = new oOOO0O0O.o0ooO0OO.OooO
            r4 = 17
            r3.<init>(r4, r14)
            r2.addLast(r3)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0O0 r3 = new oOOO0O0O.o0ooO0OO.OooO0O0
            r3.<init>(r5, r8)
            r2.addLast(r3)
            r2 = r7[r1]
            boolean r2 = r2.Wja3o2vx62
            if (r2 == 0) goto L_0x01f0
            java.util.LinkedList r2 = r0.OooOOoo
            int r4 = r0.BsUTWEAMAI
            r0.R7N8DF4OVS(r4)
            char r5 = r21.HISPj7KHQ7()
            if (r5 != 0) goto L_0x01bc
            oOOO0O0O.o0ooO0OO.OooO0oO r3 = new oOOO0O0O.o0ooO0OO.OooO0oO
            r5 = 2
            r3.<init>(r6, r4, r5)
            r17 = r10
            goto L_0x01e7
        L_0x01bc:
            char r8 = r21.Wja3o2vx62()
            int r14 = r4 + 3
            int r16 = r5 * r8
            int r14 = r16 + r14
            r0.R7N8DF4OVS(r14)
            r3 = 0
            r14 = 0
        L_0x01cb:
            if (r14 >= r8) goto L_0x01d8
            int r3 = r3 * 256
            char r17 = r21.Wja3o2vx62()
            int r3 = r17 + r3
            int r14 = r14 + 1
            goto L_0x01cb
        L_0x01d8:
            r14 = 1
            int r3 = r3 - r14
            r17 = r10
            oOOO0O0O.o0ooO0OO.OooO0oO r10 = new oOOO0O0O.o0ooO0OO.OooO0oO
            int r5 = r5 + r14
            int r5 = r5 * r8
            r8 = 3
            int r5 = r5 + r8
            int r5 = r5 + r3
            r10.<init>(r6, r4, r5)
            r3 = r10
        L_0x01e7:
            r2.addLast(r3)
            r18 = r13
            r19 = r15
            goto L_0x02c6
        L_0x01f0:
            r17 = r10
            r8 = 3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = r7[r1]
            java.lang.String r3 = r3.HISPj7KHQ7
            java.lang.String r4 = "-OneRange"
            java.lang.String r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r2, r3, r4)
            int r3 = r2.length()
            r4 = 127(0x7f, float:1.78E-43)
            if (r3 <= r4) goto L_0x0210
            r3 = 0
            java.lang.String r2 = r2.substring(r3, r4)
            goto L_0x0211
        L_0x0210:
            r3 = 0
        L_0x0211:
            java.lang.String r4 = "AdobeIdentity"
            java.lang.String r4 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r4, r2)
            int[] r5 = r0.OyIbF7L6XB
            int r10 = r5.length
            r14 = 1
            int r10 = r10 - r14
            r10 = r5[r10]
            r16 = r5[r3]
            int r10 = r10 - r16
            int r16 = r16 + -1
            int r3 = r4.length()
            int r3 = r3 + r10
            r14 = 255(0xff, float:3.57E-43)
            if (r3 > r14) goto L_0x022f
            r3 = 1
            goto L_0x0248
        L_0x022f:
            int r3 = r4.length()
            int r3 = r3 + r10
            r14 = 65535(0xffff, float:9.1834E-41)
            if (r3 > r14) goto L_0x023b
            r3 = 2
            goto L_0x0248
        L_0x023b:
            int r3 = r4.length()
            int r3 = r3 + r10
            r14 = 16777215(0xffffff, float:2.3509886E-38)
            if (r3 > r14) goto L_0x0247
            r3 = r8
            goto L_0x0248
        L_0x0247:
            r3 = 4
        L_0x0248:
            java.util.LinkedList r8 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r14 = new oOOO0O0O.o0ooO0OO.OooO
            r18 = r13
            int r13 = r5.length
            int r13 = r13 + 2
            char r13 = (char) r13
            r19 = r15
            r15 = 0
            r14.<init>(r13, r15)
            r8.addLast(r14)
            java.util.LinkedList r8 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r13 = new oOOO0O0O.o0ooO0OO.OooO
            char r14 = (char) r3
            r15 = 1
            r13.<init>(r14, r15)
            r8.addLast(r13)
            int r8 = r5.length
            r13 = 0
        L_0x0269:
            if (r13 >= r8) goto L_0x0280
            r14 = r5[r13]
            java.util.LinkedList r15 = r0.OooOOoo
            r20 = r8
            oOOO0O0O.o0ooO0OO.OooO0OO r8 = new oOOO0O0O.o0ooO0OO.OooO0OO
            int r14 = r14 - r16
            r8.<init>(r3, r14)
            r15.addLast(r8)
            int r13 = r13 + 1
            r8 = r20
            goto L_0x0269
        L_0x0280:
            int r8 = r5.length
            r13 = 1
            int r8 = r8 - r13
            r8 = r5[r8]
            int r8 = r8 - r16
            int r13 = r8 + 5
            java.util.LinkedList r14 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0OO r15 = new oOOO0O0O.o0ooO0OO.OooO0OO
            r15.<init>(r3, r13)
            r14.addLast(r15)
            int r8 = r8 + 13
            java.util.LinkedList r13 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0OO r14 = new oOOO0O0O.o0ooO0OO.OooO0OO
            r14.<init>(r3, r8)
            r13.addLast(r14)
            int r2 = r2.length()
            int r2 = r2 + r8
            java.util.LinkedList r8 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0OO r13 = new oOOO0O0O.o0ooO0OO.OooO0OO
            r13.<init>(r3, r2)
            r8.addLast(r13)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oO r3 = new oOOO0O0O.o0ooO0OO.OooO0oO
            r8 = 0
            r5 = r5[r8]
            r3.<init>(r6, r5, r10)
            r2.addLast(r3)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0o0 r3 = new oOOO0O0O.o0ooO0OO.OooO0o0
            r5 = 1
            r3.<init>(r4, r5)
            r2.addLast(r3)
        L_0x02c6:
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oO r3 = new oOOO0O0O.o0ooO0OO.OooO0oO
            oOOO0O0O.o0ooO0OO.o0000 r4 = new oOOO0O0O.o0ooO0OO.o0000
            byte[] r5 = r0.OooOOOo
            r4.<init>((byte[]) r5)
            byte[] r5 = r0.OooOOOo
            int r5 = r5.length
            r8 = 0
            r3.<init>(r4, r8, r5)
            r2.addLast(r3)
            r2 = r7[r1]
            boolean r3 = r2.Wja3o2vx62
            java.lang.String r5 = "Subrs"
            if (r3 == 0) goto L_0x04c7
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0o0 r3 = new oOOO0O0O.o0ooO0OO.OooO0o0
            r8 = 0
            r3.<init>(r12, r8)
            r2.addLast(r3)
            r2 = r7[r1]
            int r3 = r2.OyIbF7L6XB
            if (r3 < 0) goto L_0x0301
            java.util.LinkedList r8 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oO r10 = new oOOO0O0O.o0ooO0OO.OooO0oO
            int r2 = r2.OooO0oo
            r10.<init>(r6, r3, r2)
            r8.addLast(r10)
            goto L_0x0306
        L_0x0301:
            int r2 = r2.OooO0OO
            r0.OooO0oo(r12, r2)
        L_0x0306:
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0o0 r3 = new oOOO0O0O.o0ooO0OO.OooO0o0
            r8 = 0
            r3.<init>(r9, r8)
            r2.addLast(r3)
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oO r3 = new oOOO0O0O.o0ooO0OO.OooO0oO
            r8 = r7[r1]
            int r9 = r8.cWbN6pumKk
            int r8 = r8.OooO0o0
            r3.<init>(r6, r9, r8)
            r2.addLast(r3)
            r2 = r7[r1]
            int r2 = r2.SJowARcXwM
            if (r2 < 0) goto L_0x04c1
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0o0 r3 = new oOOO0O0O.o0ooO0OO.OooO0o0
            r8 = 0
            r3.<init>(r11, r8)
            r2.addLast(r3)
            r2 = r7[r1]
            int[] r3 = r2.OooOOO0
            int r3 = r3.length
            r8 = 1
            int r3 = r3 - r8
            oOOO0O0O.o0ooO0OO.SJowARcXwM[] r3 = new oOOO0O0O.o0ooO0OO.C6757SJowARcXwM[r3]
            int[] r8 = r2.OooO00o
            int r9 = r8.length
            oOOO0O0O.o0ooO0OO.OooO00o[] r9 = new oOOO0O0O.o0ooO0OO.C6695OooO00o[r9]
            int r8 = r8.length
            oOOO0O0O.o0ooO0OO.SJowARcXwM[] r8 = new oOOO0O0O.o0ooO0OO.C6757SJowARcXwM[r8]
            int r10 = r2.OooOO0O
            int r2 = r2.OooOO0o
            r0.SJowARcXwM(r10, r2)
            r2 = r7[r1]
            int[] r2 = r2.OooOOO0
            int r2 = r2.length
            r10 = 1
            int r2 = r2 - r10
            oOOO0O0O.o0ooO0OO.OooO0OO[] r2 = new oOOO0O0O.o0ooO0OO.C6697OooO0OO[r2]
            r11 = 0
        L_0x0354:
            r12 = r7[r1]
            int[] r13 = r12.OooOOO0
            int r13 = r13.length
            int r13 = r13 - r10
            if (r11 >= r13) goto L_0x036e
            oOOO0O0O.o0ooO0OO.OooO0OO r10 = new oOOO0O0O.o0ooO0OO.OooO0OO
            int r12 = r12.OooOO0o
            r10.<init>(r12)
            r2[r11] = r10
            java.util.LinkedList r12 = r0.OooOOoo
            r12.addLast(r10)
            int r11 = r11 + 1
            r10 = 1
            goto L_0x0354
        L_0x036e:
            oOOO0O0O.o0ooO0OO.OooO00o r10 = new oOOO0O0O.o0ooO0OO.OooO00o
            r10.<init>()
            java.util.LinkedList r11 = r0.OooOOoo
            r11.addLast(r10)
            r11 = 0
        L_0x0379:
            r12 = r7[r1]
            int[] r12 = r12.OooOOO0
            int r13 = r12.length
            r14 = 1
            int r13 = r13 - r14
            if (r11 >= r13) goto L_0x040a
            r12 = r12[r11]
            r0.R7N8DF4OVS(r12)
        L_0x0387:
            int r12 = r21.BsUTWEAMAI()
            r13 = r7[r1]
            int[] r13 = r13.OooOOO0
            int r14 = r11 + 1
            r13 = r13[r14]
            if (r12 >= r13) goto L_0x03fb
            int r12 = r21.BsUTWEAMAI()
            r21.eyd3OXAZgV()
            int r13 = r21.BsUTWEAMAI()
            java.lang.String r14 = r0.HISPj7KHQ7
            r15 = r19
            if (r14 != r15) goto L_0x03ed
            java.lang.Object[] r12 = r0.Wja3o2vx62
            r14 = 0
            r12 = r12[r14]
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r14 = r7[r1]
            int[] r4 = r14.OooO00o
            r4 = r4[r11]
            int[] r14 = r14.OooO0O0
            r14 = r14[r11]
            int r4 = r0.OooO0o(r4, r14)
            if (r4 == 0) goto L_0x03c4
            int r4 = 5 - r4
            int r12 = r12 + r4
        L_0x03c4:
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.cWbN6pumKk r14 = new oOOO0O0O.o0ooO0OO.cWbN6pumKk
            r14.<init>(r12)
            r4.addLast(r14)
            oOOO0O0O.o0ooO0OO.SJowARcXwM r4 = new oOOO0O0O.o0ooO0OO.SJowARcXwM
            r4.<init>()
            r3[r11] = r4
            java.util.LinkedList r12 = r0.OooOOoo
            r12.addLast(r4)
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r12 = new oOOO0O0O.o0ooO0OO.OooO
            r14 = 18
            r19 = r15
            r15 = 1
            r12.<init>(r14, r15)
            r4.addLast(r12)
            r0.R7N8DF4OVS(r13)
            goto L_0x0387
        L_0x03ed:
            r19 = r15
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oO r14 = new oOOO0O0O.o0ooO0OO.OooO0oO
            int r13 = r13 - r12
            r14.<init>(r6, r12, r13)
            r4.addLast(r14)
            goto L_0x0387
        L_0x03fb:
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0O0 r12 = new oOOO0O0O.o0ooO0OO.OooO0O0
            r11 = r2[r11]
            r12.<init>(r11, r10)
            r4.addLast(r12)
            r11 = r14
            goto L_0x0379
        L_0x040a:
            r2 = 0
        L_0x040b:
            r4 = r7[r1]
            int[] r4 = r4.OooO00o
            int r4 = r4.length
            if (r2 >= r4) goto L_0x047d
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0o0 r10 = new oOOO0O0O.o0ooO0OO.OooO0o0
            r11 = r3[r2]
            r12 = 0
            r10.<init>(r11, r12)
            r4.addLast(r10)
            oOOO0O0O.o0ooO0OO.OooO00o r4 = new oOOO0O0O.o0ooO0OO.OooO00o
            r4.<init>()
            r9[r2] = r4
            java.util.LinkedList r10 = r0.OooOOoo
            r10.addLast(r4)
            r4 = r7[r1]
            int[] r4 = r4.OooO00o
            r4 = r4[r2]
            r0.R7N8DF4OVS(r4)
        L_0x0434:
            int r4 = r21.BsUTWEAMAI()
            r10 = r7[r1]
            int[] r11 = r10.OooO00o
            r11 = r11[r2]
            int[] r10 = r10.OooO0O0
            r10 = r10[r2]
            int r11 = r11 + r10
            if (r4 >= r11) goto L_0x047a
            int r4 = r21.BsUTWEAMAI()
            r21.eyd3OXAZgV()
            int r10 = r21.BsUTWEAMAI()
            java.lang.String r11 = r0.HISPj7KHQ7
            if (r11 != r5) goto L_0x046e
            oOOO0O0O.o0ooO0OO.SJowARcXwM r4 = new oOOO0O0O.o0ooO0OO.SJowARcXwM
            r4.<init>()
            r8[r2] = r4
            java.util.LinkedList r10 = r0.OooOOoo
            r10.addLast(r4)
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r10 = new oOOO0O0O.o0ooO0OO.OooO
            r11 = 1
            r12 = 19
            r10.<init>(r12, r11)
            r4.addLast(r10)
            goto L_0x0434
        L_0x046e:
            java.util.LinkedList r11 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oO r12 = new oOOO0O0O.o0ooO0OO.OooO0oO
            int r10 = r10 - r4
            r12.<init>(r6, r4, r10)
            r11.addLast(r12)
            goto L_0x0434
        L_0x047a:
            int r2 = r2 + 1
            goto L_0x040b
        L_0x047d:
            r2 = 0
        L_0x047e:
            r3 = r7[r1]
            int[] r4 = r3.OooO0O0
            int r4 = r4.length
            if (r2 >= r4) goto L_0x04be
            r4 = r8[r2]
            if (r4 == 0) goto L_0x04bb
            int[] r3 = r3.OooOOO
            r3 = r3[r2]
            if (r3 < 0) goto L_0x04bb
            java.util.LinkedList r3 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oo r10 = new oOOO0O0O.o0ooO0OO.OooO0oo
            r11 = r9[r2]
            r10.<init>(r4, r11)
            r3.addLast(r10)
            byte[][] r3 = r0.OooOOO
            r3 = r3[r2]
            if (r3 == 0) goto L_0x04bb
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oO r10 = new oOOO0O0O.o0ooO0OO.OooO0oO
            oOOO0O0O.o0ooO0OO.o0000 r11 = new oOOO0O0O.o0ooO0OO.o0000
            oOOO0O0O.o0ooO00o.HISPj7KHQ7 r12 = new oOOO0O0O.o0ooO00o.HISPj7KHQ7
            r12.<init>(r3)
            r11.<init>((oOOO0O0O.o0ooO00o.C6675OooO0Oo) r12)
            byte[][] r3 = r0.OooOOO
            r3 = r3[r2]
            int r3 = r3.length
            r12 = 0
            r10.<init>(r11, r12, r3)
            r4.addLast(r10)
        L_0x04bb:
            int r2 = r2 + 1
            goto L_0x047e
        L_0x04be:
            r3 = r18
            goto L_0x0504
        L_0x04c1:
            r3 = r18
            r0.OooO0oO(r11, r3, r1)
            goto L_0x0504
        L_0x04c7:
            r3 = r18
            int r2 = r2.OooO0OO
            r0.OooO0oo(r12, r2)
            r2 = r7[r1]
            int r2 = r2.OooO0OO
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0o0 r8 = new oOOO0O0O.o0ooO0OO.OooO0o0
            r10 = 0
            r8.<init>(r9, r10)
            r4.addLast(r8)
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r8 = new oOOO0O0O.o0ooO0OO.OooO
            r9 = 1
            r10 = 2
            r8.<init>(r10, r9)
            r4.addLast(r8)
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r8 = new oOOO0O0O.o0ooO0OO.OooO
            r9 = 0
            r10 = 1
            r8.<init>(r10, r9)
            r4.addLast(r8)
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r8 = new oOOO0O0O.o0ooO0OO.OooO
            int r2 = r2 - r10
            char r2 = (char) r2
            r8.<init>(r2, r9)
            r4.addLast(r8)
            r0.OooO0oO(r11, r3, r1)
        L_0x0504:
            r2 = r7[r1]
            int r2 = r2.eyd3OXAZgV
            if (r2 < 0) goto L_0x058e
            oOOO0O0O.o0ooO0OO.OooO00o r2 = new oOOO0O0O.o0ooO0OO.OooO00o
            r2.<init>()
            java.util.LinkedList r4 = r0.OooOOoo
            r4.addLast(r2)
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0o0 r8 = new oOOO0O0O.o0ooO0OO.OooO0o0
            r9 = 0
            r8.<init>(r3, r9)
            r4.addLast(r8)
            oOOO0O0O.o0ooO0OO.SJowARcXwM r3 = new oOOO0O0O.o0ooO0OO.SJowARcXwM
            r3.<init>()
            r4 = r7[r1]
            int r4 = r4.eyd3OXAZgV
            r0.R7N8DF4OVS(r4)
        L_0x052b:
            int r4 = r21.BsUTWEAMAI()
            r8 = r7[r1]
            int r9 = r8.eyd3OXAZgV
            int r8 = r8.DxDJysLV5r
            int r9 = r9 + r8
            if (r4 >= r9) goto L_0x0568
            int r4 = r21.BsUTWEAMAI()
            r21.eyd3OXAZgV()
            int r8 = r21.BsUTWEAMAI()
            java.lang.String r9 = r0.HISPj7KHQ7
            if (r9 != r5) goto L_0x055a
            java.util.LinkedList r4 = r0.OooOOoo
            r4.addLast(r3)
            java.util.LinkedList r4 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO r8 = new oOOO0O0O.o0ooO0OO.OooO
            r9 = 1
            r10 = 19
            r8.<init>(r10, r9)
            r4.addLast(r8)
            goto L_0x052b
        L_0x055a:
            r10 = 19
            java.util.LinkedList r9 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oO r11 = new oOOO0O0O.o0ooO0OO.OooO0oO
            int r8 = r8 - r4
            r11.<init>(r6, r4, r8)
            r9.addLast(r11)
            goto L_0x052b
        L_0x0568:
            java.util.LinkedList r1 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oo r4 = new oOOO0O0O.o0ooO0OO.OooO0oo
            r4.<init>(r3, r2)
            r1.addLast(r4)
            byte[] r1 = r0.OooOOOO
            if (r1 == 0) goto L_0x058e
            java.util.LinkedList r2 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oO r3 = new oOOO0O0O.o0ooO0OO.OooO0oO
            oOOO0O0O.o0ooO0OO.o0000 r4 = new oOOO0O0O.o0ooO0OO.o0000
            oOOO0O0O.o0ooO00o.HISPj7KHQ7 r5 = new oOOO0O0O.o0ooO00o.HISPj7KHQ7
            r5.<init>(r1)
            r4.<init>((oOOO0O0O.o0ooO00o.C6675OooO0Oo) r5)
            byte[] r1 = r0.OooOOOO
            int r1 = r1.length
            r5 = 0
            r3.<init>(r4, r5, r1)
            r2.addLast(r3)
        L_0x058e:
            java.util.LinkedList r1 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0o0 r2 = new oOOO0O0O.o0ooO0OO.OooO0o0
            r3 = 0
            r4 = r17
            r2.<init>(r4, r3)
            r1.addLast(r2)
            java.util.LinkedList r1 = r0.OooOOoo
            oOOO0O0O.o0ooO0OO.OooO0oO r2 = new oOOO0O0O.o0ooO0OO.OooO0oO
            oOOO0O0O.o0ooO0OO.o0000 r3 = new oOOO0O0O.o0ooO0OO.o0000
            byte[] r4 = r0.OooOOo0
            r3.<init>((byte[]) r4)
            byte[] r4 = r0.OooOOo0
            int r4 = r4.length
            r5 = 0
            r2.<init>(r3, r5, r4)
            r1.addLast(r2)
            int[] r1 = new int[]{r5}
            java.util.LinkedList r2 = r0.OooOOoo
            java.util.Iterator r2 = r2.iterator()
        L_0x05ba:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x05ca
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o0ooO0OO.OooO0Oo r3 = (oOOO0O0O.o0ooO0OO.C6698OooO0Oo) r3
            r3.Wja3o2vx62(r1)
            goto L_0x05ba
        L_0x05ca:
            java.util.LinkedList r2 = r0.OooOOoo
            java.util.Iterator r2 = r2.iterator()
        L_0x05d0:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x05e0
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o0ooO0OO.OooO0Oo r3 = (oOOO0O0O.o0ooO0OO.C6698OooO0Oo) r3
            r3.eyd3OXAZgV()
            goto L_0x05d0
        L_0x05e0:
            r3 = 0
            r1 = r1[r3]
            byte[] r1 = new byte[r1]
            java.util.LinkedList r2 = r0.OooOOoo
            java.util.Iterator r2 = r2.iterator()
        L_0x05eb:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x05fb
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o0ooO0OO.OooO0Oo r3 = (oOOO0O0O.o0ooO0OO.C6698OooO0Oo) r3
            r3.HISPj7KHQ7(r1)
            goto L_0x05eb
        L_0x05fb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6704OooOO0O.OyIbF7L6XB(int):byte[]");
    }

    public final void SJowARcXwM(int i, int i2) {
        this.OooOOoo.addLast(new C6694OooO((char) i, 0));
        this.OooOOoo.addLast(new C6694OooO((char) i2, 1));
        if (i2 == 1) {
            this.OooOOoo.addLast(new C6694OooO((char) 1, 1));
        } else if (i2 == 2) {
            this.OooOOoo.addLast(new C6694OooO((char) 1, 0));
        } else if (i2 == 3) {
            LinkedList linkedList = this.OooOOoo;
            C6759cWbN6pumKk cwbn6pumkk = new C6759cWbN6pumKk(1, (byte) 0);
            cwbn6pumkk.eyd3OXAZgV = (char) 1;
            linkedList.addLast(cwbn6pumkk);
        } else if (i2 == 4) {
            LinkedList linkedList2 = this.OooOOoo;
            C6759cWbN6pumKk cwbn6pumkk2 = new C6759cWbN6pumKk(2, (byte) 0);
            cwbn6pumkk2.eyd3OXAZgV = (char) 1;
            linkedList2.addLast(cwbn6pumkk2);
        }
    }
}
