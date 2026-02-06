package oOOO0O0O.o0ooO0OO;

import com.inmobi.commons.core.configs.AdConfig;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.ExceptionConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;

public final class o0000OO {
    public static final String[] OooO = {"cmap", "cvt ", "fpgm", "glyf", TtmlNode.TAG_HEAD, "hhea", "hmtx", "loca", "maxp", "prep"};
    public static final String[] OooOO0 = {"OS/2", "cmap", "cvt ", "fpgm", "glyf", TtmlNode.TAG_HEAD, "hhea", "hmtx", "loca", "maxp", "name, prep"};
    public static final int[] OooOO0O = {0, 0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4};
    public boolean BsUTWEAMAI;
    public final boolean DxDJysLV5r;
    public HashMap HISPj7KHQ7;
    public int[] OooO00o;
    public byte[] OooO0O0;
    public byte[] OooO0OO;
    public int OooO0Oo;
    public byte[] OooO0o;
    public int OooO0o0;
    public int OooO0oO;
    public final int OooO0oo;
    public int OyIbF7L6XB;
    public int[] R7N8DF4OVS;
    public final ArrayList SJowARcXwM;
    public final o0000 Wja3o2vx62;
    public final HashSet cWbN6pumKk;
    public final String eyd3OXAZgV;

    public o0000OO(String str, o0000 o0000, HashSet hashSet, int i, boolean z) {
        this.eyd3OXAZgV = str;
        this.Wja3o2vx62 = o0000;
        this.cWbN6pumKk = hashSet;
        this.DxDJysLV5r = z;
        this.OooO0oo = i;
        this.SJowARcXwM = new ArrayList(hashSet);
    }

    public static int Wja3o2vx62(byte[] bArr) {
        int length = bArr.length / 4;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            i4 += bArr[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            i3 += bArr[i5 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int i7 = i5 + 3;
            i2 += bArr[i5 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            i5 += 4;
            i += bArr[i7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
        return i + (i2 << 8) + (i3 << 16) + (i4 << 24);
    }

    public final void BsUTWEAMAI() {
        int[] iArr = (int[]) this.HISPj7KHQ7.get("glyf");
        if (iArr != null) {
            HashSet hashSet = this.cWbN6pumKk;
            boolean contains = hashSet.contains(0);
            ArrayList arrayList = this.SJowARcXwM;
            if (!contains) {
                hashSet.add(0);
                arrayList.add(0);
            }
            this.OyIbF7L6XB = iArr[1];
            for (int i = 0; i < arrayList.size(); i++) {
                int intValue = ((Integer) arrayList.get(i)).intValue();
                int[] iArr2 = this.R7N8DF4OVS;
                int i2 = iArr2[intValue];
                if (i2 != iArr2[intValue + 1]) {
                    long j = (long) (this.OyIbF7L6XB + i2);
                    o0000 o0000 = this.Wja3o2vx62;
                    o0000.OooO00o(j);
                    if (o0000.readShort() < 0) {
                        o0000.skipBytes(8);
                        while (true) {
                            int readUnsignedShort = o0000.readUnsignedShort();
                            Integer valueOf = Integer.valueOf(o0000.readUnsignedShort());
                            if (!hashSet.contains(valueOf)) {
                                hashSet.add(valueOf);
                                arrayList.add(valueOf);
                            }
                            if ((readUnsignedShort & 32) == 0) {
                                break;
                            }
                            int i3 = (readUnsignedShort & 1) != 0 ? 4 : 2;
                            if ((readUnsignedShort & 8) != 0) {
                                i3 += 2;
                            } else if ((readUnsignedShort & 64) != 0) {
                                i3 += 4;
                            }
                            if ((readUnsignedShort & 128) != 0) {
                                i3 += 8;
                            }
                            o0000.skipBytes(i3);
                        }
                    }
                }
            }
            return;
        }
        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("table.1.does.not.exist.in.2", "glyf", this.eyd3OXAZgV));
    }

    public final void DxDJysLV5r() {
        this.HISPj7KHQ7 = new HashMap();
        o0000 o0000 = this.Wja3o2vx62;
        o0000.OooO00o((long) this.OooO0oo);
        if (o0000.readInt() == 65536) {
            int readUnsignedShort = o0000.readUnsignedShort();
            o0000.skipBytes(6);
            int i = 0;
            while (i < readUnsignedShort) {
                byte[] bArr = new byte[4];
                o0000.getClass();
                o0000.readFully(bArr, 0, 4);
                try {
                    this.HISPj7KHQ7.put(new String(bArr, "Cp1252"), new int[]{o0000.readInt(), o0000.readInt(), o0000.readInt()});
                    i++;
                } catch (Exception e) {
                    throw new ExceptionConverter(e);
                }
            }
            return;
        }
        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("1.is.not.a.true.type.file", this.eyd3OXAZgV));
    }

    public final void HISPj7KHQ7() {
        int i;
        int[] iArr;
        String[] strArr = this.DxDJysLV5r ? OooOO0 : OooO;
        int i2 = 2;
        int i3 = 0;
        for (String str : strArr) {
            if (!str.equals("glyf") && !str.equals("loca") && (iArr = (int[]) this.HISPj7KHQ7.get(str)) != null) {
                i2++;
                i3 += (iArr[2] + 3) & -4;
            }
        }
        int i4 = (i2 * 16) + 12;
        this.OooO0o = new byte[(i3 + this.OooO0O0.length + this.OooO0OO.length + i4)];
        this.OooO0oO = 0;
        OyIbF7L6XB(65536);
        OooO00o(i2);
        int i5 = OooOO0O[i2];
        int i6 = 1 << i5;
        OooO00o(i6 * 16);
        OooO00o(i5);
        OooO00o((i2 - i6) * 16);
        for (String str2 : strArr) {
            int[] iArr2 = (int[]) this.HISPj7KHQ7.get(str2);
            if (iArr2 != null) {
                byte[] eyd3OXAZgV2 = C6752Oooooo0.eyd3OXAZgV(str2, "Cp1252");
                System.arraycopy(eyd3OXAZgV2, 0, this.OooO0o, this.OooO0oO, eyd3OXAZgV2.length);
                this.OooO0oO += eyd3OXAZgV2.length;
                if (str2.equals("glyf")) {
                    OyIbF7L6XB(Wja3o2vx62(this.OooO0OO));
                    i = this.OooO0Oo;
                } else if (str2.equals("loca")) {
                    OyIbF7L6XB(Wja3o2vx62(this.OooO0O0));
                    i = this.OooO0o0;
                } else {
                    OyIbF7L6XB(iArr2[0]);
                    i = iArr2[2];
                }
                OyIbF7L6XB(i4);
                OyIbF7L6XB(i);
                i4 += (i + 3) & -4;
            }
        }
        for (String str3 : strArr) {
            int[] iArr3 = (int[]) this.HISPj7KHQ7.get(str3);
            if (iArr3 != null) {
                if (str3.equals("glyf")) {
                    byte[] bArr = this.OooO0OO;
                    System.arraycopy(bArr, 0, this.OooO0o, this.OooO0oO, bArr.length);
                    this.OooO0oO += this.OooO0OO.length;
                    this.OooO0OO = null;
                } else if (str3.equals("loca")) {
                    byte[] bArr2 = this.OooO0O0;
                    System.arraycopy(bArr2, 0, this.OooO0o, this.OooO0oO, bArr2.length);
                    this.OooO0oO += this.OooO0O0.length;
                    this.OooO0O0 = null;
                } else {
                    long j = (long) iArr3[1];
                    o0000 o0000 = this.Wja3o2vx62;
                    o0000.OooO00o(j);
                    o0000.readFully(this.OooO0o, this.OooO0oO, iArr3[2]);
                    this.OooO0oO += (iArr3[2] + 3) & -4;
                }
            }
        }
    }

    public final void OooO00o(int i) {
        byte[] bArr = this.OooO0o;
        int i2 = this.OooO0oO;
        int i3 = i2 + 1;
        this.OooO0oO = i3;
        bArr[i2] = (byte) (i >> 8);
        this.OooO0oO = i2 + 2;
        bArr[i3] = (byte) i;
    }

    public final void OyIbF7L6XB(int i) {
        byte[] bArr = this.OooO0o;
        int i2 = this.OooO0oO;
        int i3 = i2 + 1;
        this.OooO0oO = i3;
        bArr[i2] = (byte) (i >> 24);
        int i4 = i2 + 2;
        this.OooO0oO = i4;
        bArr[i3] = (byte) (i >> 16);
        int i5 = i2 + 3;
        this.OooO0oO = i5;
        bArr[i4] = (byte) (i >> 8);
        this.OooO0oO = i2 + 4;
        bArr[i5] = (byte) i;
    }

    public final void R7N8DF4OVS() {
        if (this.BsUTWEAMAI) {
            this.OooO0o0 = this.OooO00o.length * 2;
        } else {
            this.OooO0o0 = this.OooO00o.length * 4;
        }
        byte[] bArr = new byte[((this.OooO0o0 + 3) & -4)];
        this.OooO0O0 = bArr;
        this.OooO0o = bArr;
        int i = 0;
        this.OooO0oO = 0;
        while (true) {
            int[] iArr = this.OooO00o;
            if (i < iArr.length) {
                if (this.BsUTWEAMAI) {
                    OooO00o(iArr[i] / 2);
                } else {
                    OyIbF7L6XB(iArr[i]);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void SJowARcXwM() {
        int[] iArr = (int[]) this.HISPj7KHQ7.get(TtmlNode.TAG_HEAD);
        String str = this.eyd3OXAZgV;
        if (iArr != null) {
            long j = (long) (iArr[1] + 51);
            o0000 o0000 = this.Wja3o2vx62;
            o0000.OooO00o(j);
            int i = 0;
            this.BsUTWEAMAI = o0000.readUnsignedShort() == 0;
            int[] iArr2 = (int[]) this.HISPj7KHQ7.get("loca");
            if (iArr2 != null) {
                o0000.OooO00o((long) iArr2[1]);
                if (this.BsUTWEAMAI) {
                    int i2 = iArr2[2] / 2;
                    this.R7N8DF4OVS = new int[i2];
                    while (i < i2) {
                        this.R7N8DF4OVS[i] = o0000.readUnsignedShort() * 2;
                        i++;
                    }
                    return;
                }
                int i3 = iArr2[2] / 4;
                this.R7N8DF4OVS = new int[i3];
                while (i < i3) {
                    this.R7N8DF4OVS[i] = o0000.readInt();
                    i++;
                }
                return;
            }
            throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("table.1.does.not.exist.in.2", "loca", str));
        }
        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("table.1.does.not.exist.in.2", TtmlNode.TAG_HEAD, str));
    }

    public final byte[] cWbN6pumKk() {
        o0000 o0000 = this.Wja3o2vx62;
        try {
            o0000.DxDJysLV5r();
            DxDJysLV5r();
            SJowARcXwM();
            BsUTWEAMAI();
            eyd3OXAZgV();
            R7N8DF4OVS();
            HISPj7KHQ7();
            return this.OooO0o;
        } finally {
            try {
                o0000.close();
            } catch (Exception unused) {
            }
        }
    }

    public final void eyd3OXAZgV() {
        this.OooO00o = new int[this.R7N8DF4OVS.length];
        ArrayList arrayList = this.SJowARcXwM;
        int size = arrayList.size();
        int[] iArr = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        Arrays.sort(iArr);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            int i5 = iArr[i4];
            int[] iArr2 = this.R7N8DF4OVS;
            i3 += iArr2[i5 + 1] - iArr2[i5];
        }
        this.OooO0Oo = i3;
        this.OooO0OO = new byte[((i3 + 3) & -4)];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int[] iArr3 = this.OooO00o;
            if (i < iArr3.length) {
                iArr3[i] = i6;
                if (i7 < size && iArr[i7] == i) {
                    i7++;
                    iArr3[i] = i6;
                    int[] iArr4 = this.R7N8DF4OVS;
                    int i8 = iArr4[i];
                    int i9 = iArr4[i + 1] - i8;
                    if (i9 > 0) {
                        o0000 o0000 = this.Wja3o2vx62;
                        o0000.OooO00o((long) (this.OyIbF7L6XB + i8));
                        o0000.readFully(this.OooO0OO, i6, i9);
                        i6 += i9;
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
