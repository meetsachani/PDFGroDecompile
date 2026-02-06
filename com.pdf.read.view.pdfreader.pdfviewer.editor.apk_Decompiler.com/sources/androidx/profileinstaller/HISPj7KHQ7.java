package androidx.profileinstaller;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Map;
import java.util.TreeMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO0o.OooO00o;
import oOOO0O0O.o00OoO0o.Wja3o2vx62;

public abstract class HISPj7KHQ7 {
    private static final int FIRST_FLAG = 1;
    public static final byte[] HISPj7KHQ7 = {112, 114, 111, 0};
    private static final int HOT = 1;
    private static final int INLINE_CACHE_MEGAMORPHIC_ENCODING = 7;
    private static final int INLINE_CACHE_MISSING_TYPES_ENCODING = 6;
    private static final int LAST_FLAG = 4;
    private static final int POST_STARTUP = 4;
    private static final int STARTUP = 2;
    public static final byte[] Wja3o2vx62 = {112, 114, 109, 0};

    public static Wja3o2vx62[] BsUTWEAMAI(ByteArrayInputStream byteArrayInputStream, int i, Wja3o2vx62[] wja3o2vx62Arr) {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new Wja3o2vx62[0];
        }
        if (i == wja3o2vx62Arr.length) {
            String[] strArr = new String[i];
            int[] iArr = new int[i];
            for (int i3 = 0; i3 < i; i3++) {
                iArr[i3] = (int) OooO00o.BsUTWEAMAI(byteArrayInputStream, 2);
                strArr[i3] = new String(OooO00o.eyd3OXAZgV(byteArrayInputStream, (int) OooO00o.BsUTWEAMAI(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            }
            while (i2 < i) {
                Wja3o2vx62 wja3o2vx62 = wja3o2vx62Arr[i2];
                if (wja3o2vx62.Wja3o2vx62.equals(strArr[i2])) {
                    int i4 = iArr[i2];
                    wja3o2vx62.BsUTWEAMAI = i4;
                    wja3o2vx62.SJowARcXwM = eyd3OXAZgV(byteArrayInputStream, i4);
                    i2++;
                } else {
                    throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
                }
            }
            return wja3o2vx62Arr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static Wja3o2vx62[] DxDJysLV5r(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, Wja3o2vx62[] wja3o2vx62Arr) {
        byte[] bArr3 = OooO00o.R7N8DF4OVS;
        if (Arrays.equals(bArr, bArr3)) {
            if (Arrays.equals(OooO00o.HISPj7KHQ7, bArr2)) {
                throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            } else if (Arrays.equals(bArr, bArr3)) {
                int BsUTWEAMAI = (int) OooO00o.BsUTWEAMAI(fileInputStream, 1);
                byte[] DxDJysLV5r = OooO00o.DxDJysLV5r(fileInputStream, (int) OooO00o.BsUTWEAMAI(fileInputStream, 4), (int) OooO00o.BsUTWEAMAI(fileInputStream, 4));
                if (fileInputStream.read() <= 0) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(DxDJysLV5r);
                    try {
                        Wja3o2vx62[] BsUTWEAMAI2 = BsUTWEAMAI(byteArrayInputStream, BsUTWEAMAI, wja3o2vx62Arr);
                        byteArrayInputStream.close();
                        return BsUTWEAMAI2;
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                } else {
                    throw new IllegalStateException("Content found after the end of file");
                }
            } else {
                throw new IllegalStateException("Unsupported meta version");
            }
        } else if (Arrays.equals(bArr, OooO00o.cWbN6pumKk)) {
            int BsUTWEAMAI3 = (int) OooO00o.BsUTWEAMAI(fileInputStream, 2);
            byte[] DxDJysLV5r2 = OooO00o.DxDJysLV5r(fileInputStream, (int) OooO00o.BsUTWEAMAI(fileInputStream, 4), (int) OooO00o.BsUTWEAMAI(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(DxDJysLV5r2);
                try {
                    Wja3o2vx62[] R7N8DF4OVS = R7N8DF4OVS(byteArrayInputStream2, bArr2, BsUTWEAMAI3, wja3o2vx62Arr);
                    byteArrayInputStream2.close();
                    return R7N8DF4OVS;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            } else {
                throw new IllegalStateException("Content found after the end of file");
            }
        } else {
            throw new IllegalStateException("Unsupported meta version");
        }
        throw th;
        throw th;
    }

    public static byte[] HISPj7KHQ7(Wja3o2vx62[] wja3o2vx62Arr, byte[] bArr) {
        int i = 0;
        int i2 = 0;
        for (Wja3o2vx62 wja3o2vx62 : wja3o2vx62Arr) {
            i2 += ((((wja3o2vx62.cWbN6pumKk * 2) + 7) & -8) / 8) + (wja3o2vx62.BsUTWEAMAI * 2) + Wja3o2vx62(wja3o2vx62.HISPj7KHQ7, wja3o2vx62.Wja3o2vx62, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + wja3o2vx62.R7N8DF4OVS;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i2);
        if (Arrays.equals(bArr, OooO00o.eyd3OXAZgV)) {
            int length = wja3o2vx62Arr.length;
            while (i < length) {
                Wja3o2vx62 wja3o2vx622 = wja3o2vx62Arr[i];
                OooO0O0(byteArrayOutputStream, wja3o2vx622, Wja3o2vx62(wja3o2vx622.HISPj7KHQ7, wja3o2vx622.Wja3o2vx62, bArr));
                OooO00o(byteArrayOutputStream, wja3o2vx622);
                i++;
            }
        } else {
            for (Wja3o2vx62 wja3o2vx623 : wja3o2vx62Arr) {
                OooO0O0(byteArrayOutputStream, wja3o2vx623, Wja3o2vx62(wja3o2vx623.HISPj7KHQ7, wja3o2vx623.Wja3o2vx62, bArr));
            }
            int length2 = wja3o2vx62Arr.length;
            while (i < length2) {
                OooO00o(byteArrayOutputStream, wja3o2vx62Arr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == i2) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i2);
    }

    public static void OooO00o(ByteArrayOutputStream byteArrayOutputStream, Wja3o2vx62 wja3o2vx62) {
        OooO0Oo(byteArrayOutputStream, wja3o2vx62);
        int[] iArr = wja3o2vx62.SJowARcXwM;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            OooO00o.cWbN6pumKk(i3 - i2, byteArrayOutputStream);
            i++;
            i2 = i3;
        }
        int i4 = wja3o2vx62.cWbN6pumKk;
        byte[] bArr = new byte[((((i4 * 2) + 7) & -8) / 8)];
        for (Map.Entry entry : wja3o2vx62.OyIbF7L6XB.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i5 = intValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i6 = intValue + i4;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void OooO0O0(ByteArrayOutputStream byteArrayOutputStream, Wja3o2vx62 wja3o2vx62, String str) {
        Charset charset = StandardCharsets.UTF_8;
        OooO00o.cWbN6pumKk(str.getBytes(charset).length, byteArrayOutputStream);
        OooO00o.cWbN6pumKk(wja3o2vx62.BsUTWEAMAI, byteArrayOutputStream);
        OooO00o.R7N8DF4OVS(byteArrayOutputStream, (long) wja3o2vx62.R7N8DF4OVS, 4);
        OooO00o.R7N8DF4OVS(byteArrayOutputStream, wja3o2vx62.eyd3OXAZgV, 4);
        OooO00o.R7N8DF4OVS(byteArrayOutputStream, (long) wja3o2vx62.cWbN6pumKk, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void OooO0OO(ByteArrayOutputStream byteArrayOutputStream, int i, Wja3o2vx62 wja3o2vx62) {
        int bitCount = Integer.bitCount(i & -2);
        int i2 = wja3o2vx62.cWbN6pumKk;
        byte[] bArr = new byte[((((bitCount * i2) + 7) & -8) / 8)];
        for (Map.Entry entry : wja3o2vx62.OyIbF7L6XB.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (!(i4 == 1 || (i4 & i) == 0)) {
                    if ((i4 & intValue2) == i4) {
                        int i5 = (i3 * i2) + intValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void OooO0Oo(ByteArrayOutputStream byteArrayOutputStream, Wja3o2vx62 wja3o2vx62) {
        int i = 0;
        for (Map.Entry entry : wja3o2vx62.OyIbF7L6XB.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                OooO00o.cWbN6pumKk(intValue - i, byteArrayOutputStream);
                OooO00o.cWbN6pumKk(0, byteArrayOutputStream);
                i = intValue;
            }
        }
    }

    public static boolean OyIbF7L6XB(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, Wja3o2vx62[] wja3o2vx62Arr) {
        Throwable th;
        Throwable th2;
        Throwable th3;
        ArrayList arrayList;
        int length;
        ByteArrayOutputStream byteArrayOutputStream2;
        Throwable th4;
        ByteArrayOutputStream byteArrayOutputStream3;
        Throwable th5;
        ByteArrayOutputStream byteArrayOutputStream4 = byteArrayOutputStream;
        byte[] bArr2 = bArr;
        Wja3o2vx62[] wja3o2vx62Arr2 = wja3o2vx62Arr;
        byte[] bArr3 = OooO00o.HISPj7KHQ7;
        int i = 0;
        if (Arrays.equals(bArr2, bArr3)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
            try {
                OooO00o.cWbN6pumKk(wja3o2vx62Arr2.length, byteArrayOutputStream5);
                int i2 = 2;
                int i3 = 2;
                for (Wja3o2vx62 wja3o2vx62 : wja3o2vx62Arr2) {
                    OooO00o.R7N8DF4OVS(byteArrayOutputStream5, wja3o2vx62.eyd3OXAZgV, 4);
                    OooO00o.R7N8DF4OVS(byteArrayOutputStream5, wja3o2vx62.DxDJysLV5r, 4);
                    OooO00o.R7N8DF4OVS(byteArrayOutputStream5, (long) wja3o2vx62.cWbN6pumKk, 4);
                    String Wja3o2vx622 = Wja3o2vx62(wja3o2vx62.HISPj7KHQ7, wja3o2vx62.Wja3o2vx62, bArr3);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = Wja3o2vx622.getBytes(charset).length;
                    OooO00o.cWbN6pumKk(length2, byteArrayOutputStream5);
                    i3 = i3 + 14 + length2;
                    byteArrayOutputStream5.write(Wja3o2vx622.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream5.toByteArray();
                if (i3 == byteArray.length) {
                    Wja3o2vx62 wja3o2vx622 = new Wja3o2vx62(FileSectionType.DEX_FILES, byteArray, false);
                    byteArrayOutputStream5.close();
                    arrayList2.add(wja3o2vx622);
                    ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < wja3o2vx62Arr2.length) {
                        try {
                            Wja3o2vx62 wja3o2vx623 = wja3o2vx62Arr2[i4];
                            OooO00o.cWbN6pumKk(i4, byteArrayOutputStream6);
                            OooO00o.cWbN6pumKk(wja3o2vx623.BsUTWEAMAI, byteArrayOutputStream6);
                            i5 = i5 + 4 + (wja3o2vx623.BsUTWEAMAI * 2);
                            int[] iArr = wja3o2vx623.SJowARcXwM;
                            int length3 = iArr.length;
                            int i6 = i;
                            int i7 = i6;
                            while (i6 < length3) {
                                int i8 = iArr[i6];
                                OooO00o.cWbN6pumKk(i8 - i7, byteArrayOutputStream6);
                                i6++;
                                i7 = i8;
                            }
                            i4++;
                            i = 0;
                        } catch (Throwable th6) {
                            th2.addSuppressed(th6);
                        }
                    }
                    byte[] byteArray2 = byteArrayOutputStream6.toByteArray();
                    if (i5 == byteArray2.length) {
                        Wja3o2vx62 wja3o2vx624 = new Wja3o2vx62(FileSectionType.CLASSES, byteArray2, true);
                        byteArrayOutputStream6.close();
                        arrayList2.add(wja3o2vx624);
                        ByteArrayOutputStream byteArrayOutputStream7 = new ByteArrayOutputStream();
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < wja3o2vx62Arr2.length) {
                            try {
                                Wja3o2vx62 wja3o2vx625 = wja3o2vx62Arr2[i9];
                                int i11 = 0;
                                for (Map.Entry value : wja3o2vx625.OyIbF7L6XB.entrySet()) {
                                    i11 |= ((Integer) value.getValue()).intValue();
                                }
                                byteArrayOutputStream2 = new ByteArrayOutputStream();
                                OooO0OO(byteArrayOutputStream2, i11, wja3o2vx625);
                                byte[] byteArray3 = byteArrayOutputStream2.toByteArray();
                                byteArrayOutputStream2.close();
                                byteArrayOutputStream3 = new ByteArrayOutputStream();
                                OooO0Oo(byteArrayOutputStream3, wja3o2vx625);
                                byte[] byteArray4 = byteArrayOutputStream3.toByteArray();
                                byteArrayOutputStream3.close();
                                OooO00o.cWbN6pumKk(i9, byteArrayOutputStream7);
                                int length4 = byteArray3.length + i2 + byteArray4.length;
                                int i12 = i10 + 6;
                                ArrayList arrayList4 = arrayList3;
                                OooO00o.R7N8DF4OVS(byteArrayOutputStream7, (long) length4, 4);
                                OooO00o.cWbN6pumKk(i11, byteArrayOutputStream7);
                                byteArrayOutputStream7.write(byteArray3);
                                byteArrayOutputStream7.write(byteArray4);
                                i10 = i12 + length4;
                                i9++;
                                arrayList3 = arrayList4;
                                i2 = 2;
                            } catch (Throwable th7) {
                                th3.addSuppressed(th7);
                            }
                        }
                        ArrayList arrayList5 = arrayList3;
                        byte[] byteArray5 = byteArrayOutputStream7.toByteArray();
                        if (i10 == byteArray5.length) {
                            Wja3o2vx62 wja3o2vx626 = new Wja3o2vx62(FileSectionType.METHODS, byteArray5, true);
                            byteArrayOutputStream7.close();
                            arrayList2.add(wja3o2vx626);
                            long j = (long) 4;
                            long size = j + j + 4 + ((long) (arrayList2.size() * 16));
                            OooO00o.R7N8DF4OVS(byteArrayOutputStream4, (long) arrayList2.size(), 4);
                            int i13 = 0;
                            while (i13 < arrayList2.size()) {
                                Wja3o2vx62 wja3o2vx627 = (Wja3o2vx62) arrayList2.get(i13);
                                OooO00o.R7N8DF4OVS(byteArrayOutputStream4, wja3o2vx627.HISPj7KHQ7.getValue(), 4);
                                OooO00o.R7N8DF4OVS(byteArrayOutputStream4, size, 4);
                                boolean z = wja3o2vx627.eyd3OXAZgV;
                                byte[] bArr4 = wja3o2vx627.Wja3o2vx62;
                                if (z) {
                                    byte[] HISPj7KHQ72 = OooO00o.HISPj7KHQ7(bArr4);
                                    arrayList = arrayList5;
                                    arrayList.add(HISPj7KHQ72);
                                    OooO00o.R7N8DF4OVS(byteArrayOutputStream4, (long) HISPj7KHQ72.length, 4);
                                    OooO00o.R7N8DF4OVS(byteArrayOutputStream4, (long) bArr4.length, 4);
                                    length = HISPj7KHQ72.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr4);
                                    OooO00o.R7N8DF4OVS(byteArrayOutputStream4, (long) bArr4.length, 4);
                                    OooO00o.R7N8DF4OVS(byteArrayOutputStream4, 0, 4);
                                    length = bArr4.length;
                                }
                                size += (long) length;
                                i13++;
                                arrayList5 = arrayList;
                            }
                            ArrayList arrayList6 = arrayList5;
                            for (int i14 = 0; i14 < arrayList6.size(); i14++) {
                                byteArrayOutputStream4.write((byte[]) arrayList6.get(i14));
                            }
                            return true;
                        }
                        throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray5.length);
                    }
                    throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray2.length);
                }
                throw new IllegalStateException("Expected size " + i3 + ", does not match actual size " + byteArray.length);
            } catch (Throwable th8) {
                th.addSuppressed(th8);
            }
        } else {
            byte[] bArr5 = OooO00o.Wja3o2vx62;
            if (Arrays.equals(bArr2, bArr5)) {
                byte[] HISPj7KHQ73 = HISPj7KHQ7(wja3o2vx62Arr2, bArr5);
                OooO00o.R7N8DF4OVS(byteArrayOutputStream4, (long) wja3o2vx62Arr2.length, 1);
                OooO00o.R7N8DF4OVS(byteArrayOutputStream4, (long) HISPj7KHQ73.length, 4);
                byte[] HISPj7KHQ74 = OooO00o.HISPj7KHQ7(HISPj7KHQ73);
                OooO00o.R7N8DF4OVS(byteArrayOutputStream4, (long) HISPj7KHQ74.length, 4);
                byteArrayOutputStream4.write(HISPj7KHQ74);
                return true;
            }
            byte[] bArr6 = OooO00o.DxDJysLV5r;
            if (Arrays.equals(bArr2, bArr6)) {
                OooO00o.R7N8DF4OVS(byteArrayOutputStream4, (long) wja3o2vx62Arr2.length, 1);
                for (Wja3o2vx62 wja3o2vx628 : wja3o2vx62Arr2) {
                    String Wja3o2vx623 = Wja3o2vx62(wja3o2vx628.HISPj7KHQ7, wja3o2vx628.Wja3o2vx62, bArr6);
                    Charset charset2 = StandardCharsets.UTF_8;
                    OooO00o.cWbN6pumKk(Wja3o2vx623.getBytes(charset2).length, byteArrayOutputStream4);
                    OooO00o.cWbN6pumKk(wja3o2vx628.SJowARcXwM.length, byteArrayOutputStream4);
                    OooO00o.R7N8DF4OVS(byteArrayOutputStream4, (long) (wja3o2vx628.OyIbF7L6XB.size() * 4), 4);
                    OooO00o.R7N8DF4OVS(byteArrayOutputStream4, wja3o2vx628.eyd3OXAZgV, 4);
                    byteArrayOutputStream4.write(Wja3o2vx623.getBytes(charset2));
                    for (Integer intValue : wja3o2vx628.OyIbF7L6XB.keySet()) {
                        OooO00o.cWbN6pumKk(intValue.intValue(), byteArrayOutputStream4);
                        OooO00o.cWbN6pumKk(0, byteArrayOutputStream4);
                    }
                    for (int cWbN6pumKk : wja3o2vx628.SJowARcXwM) {
                        OooO00o.cWbN6pumKk(cWbN6pumKk, byteArrayOutputStream4);
                    }
                }
                return true;
            }
            byte[] bArr7 = OooO00o.eyd3OXAZgV;
            if (Arrays.equals(bArr2, bArr7)) {
                byte[] HISPj7KHQ75 = HISPj7KHQ7(wja3o2vx62Arr2, bArr7);
                OooO00o.R7N8DF4OVS(byteArrayOutputStream4, (long) wja3o2vx62Arr2.length, 1);
                OooO00o.R7N8DF4OVS(byteArrayOutputStream4, (long) HISPj7KHQ75.length, 4);
                byte[] HISPj7KHQ76 = OooO00o.HISPj7KHQ7(HISPj7KHQ75);
                OooO00o.R7N8DF4OVS(byteArrayOutputStream4, (long) HISPj7KHQ76.length, 4);
                byteArrayOutputStream4.write(HISPj7KHQ76);
                return true;
            }
            byte[] bArr8 = OooO00o.BsUTWEAMAI;
            if (!Arrays.equals(bArr2, bArr8)) {
                return false;
            }
            OooO00o.cWbN6pumKk(wja3o2vx62Arr2.length, byteArrayOutputStream4);
            for (Wja3o2vx62 wja3o2vx629 : wja3o2vx62Arr2) {
                String Wja3o2vx624 = Wja3o2vx62(wja3o2vx629.HISPj7KHQ7, wja3o2vx629.Wja3o2vx62, bArr8);
                Charset charset3 = StandardCharsets.UTF_8;
                OooO00o.cWbN6pumKk(Wja3o2vx624.getBytes(charset3).length, byteArrayOutputStream4);
                TreeMap treeMap = wja3o2vx629.OyIbF7L6XB;
                OooO00o.cWbN6pumKk(treeMap.size(), byteArrayOutputStream4);
                OooO00o.cWbN6pumKk(wja3o2vx629.SJowARcXwM.length, byteArrayOutputStream4);
                OooO00o.R7N8DF4OVS(byteArrayOutputStream4, wja3o2vx629.eyd3OXAZgV, 4);
                byteArrayOutputStream4.write(Wja3o2vx624.getBytes(charset3));
                for (Integer intValue2 : treeMap.keySet()) {
                    OooO00o.cWbN6pumKk(intValue2.intValue(), byteArrayOutputStream4);
                }
                for (int cWbN6pumKk2 : wja3o2vx629.SJowARcXwM) {
                    OooO00o.cWbN6pumKk(cWbN6pumKk2, byteArrayOutputStream4);
                }
            }
            return true;
        }
        throw th5;
        throw th3;
        throw th2;
        throw th4;
        throw th;
    }

    public static Wja3o2vx62[] R7N8DF4OVS(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, Wja3o2vx62[] wja3o2vx62Arr) {
        if (byteArrayInputStream.available() == 0) {
            return new Wja3o2vx62[0];
        }
        if (i == wja3o2vx62Arr.length) {
            int i2 = 0;
            while (i2 < i) {
                OooO00o.BsUTWEAMAI(byteArrayInputStream, 2);
                String str = new String(OooO00o.eyd3OXAZgV(byteArrayInputStream, (int) OooO00o.BsUTWEAMAI(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
                long BsUTWEAMAI = OooO00o.BsUTWEAMAI(byteArrayInputStream, 4);
                int BsUTWEAMAI2 = (int) OooO00o.BsUTWEAMAI(byteArrayInputStream, 2);
                Wja3o2vx62 wja3o2vx62 = null;
                if (wja3o2vx62Arr.length > 0) {
                    int indexOf = str.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str.indexOf(":");
                    }
                    String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= wja3o2vx62Arr.length) {
                            break;
                        } else if (wja3o2vx62Arr[i3].Wja3o2vx62.equals(substring)) {
                            wja3o2vx62 = wja3o2vx62Arr[i3];
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                if (wja3o2vx62 != null) {
                    wja3o2vx62.DxDJysLV5r = BsUTWEAMAI;
                    int[] eyd3OXAZgV = eyd3OXAZgV(byteArrayInputStream, BsUTWEAMAI2);
                    if (Arrays.equals(bArr, OooO00o.BsUTWEAMAI)) {
                        wja3o2vx62.BsUTWEAMAI = BsUTWEAMAI2;
                        wja3o2vx62.SJowARcXwM = eyd3OXAZgV;
                    }
                    i2++;
                } else {
                    throw new IllegalStateException("Missing profile key: ".concat(str));
                }
            }
            return wja3o2vx62Arr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static Wja3o2vx62[] SJowARcXwM(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        TreeMap treeMap;
        ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
        int i2 = i;
        if (byteArrayInputStream.available() == 0) {
            return new Wja3o2vx62[0];
        }
        Wja3o2vx62[] wja3o2vx62Arr = new Wja3o2vx62[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int BsUTWEAMAI = (int) OooO00o.BsUTWEAMAI(byteArrayInputStream2, 2);
            String str2 = str;
            wja3o2vx62Arr[i3] = new Wja3o2vx62(str2, new String(OooO00o.eyd3OXAZgV(byteArrayInputStream2, (int) OooO00o.BsUTWEAMAI(byteArrayInputStream2, 2)), StandardCharsets.UTF_8), OooO00o.BsUTWEAMAI(byteArrayInputStream2, 4), BsUTWEAMAI, (int) OooO00o.BsUTWEAMAI(byteArrayInputStream2, 4), (int) OooO00o.BsUTWEAMAI(byteArrayInputStream2, 4), new int[BsUTWEAMAI], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i2) {
            Wja3o2vx62 wja3o2vx62 = wja3o2vx62Arr[i4];
            int available = byteArrayInputStream.available() - wja3o2vx62.R7N8DF4OVS;
            int i5 = 0;
            while (true) {
                int available2 = byteArrayInputStream.available();
                treeMap = wja3o2vx62.OyIbF7L6XB;
                if (available2 <= available) {
                    break;
                }
                i5 += (int) OooO00o.BsUTWEAMAI(byteArrayInputStream2, 2);
                treeMap.put(Integer.valueOf(i5), 1);
                for (int BsUTWEAMAI2 = (int) OooO00o.BsUTWEAMAI(byteArrayInputStream2, 2); BsUTWEAMAI2 > 0; BsUTWEAMAI2--) {
                    OooO00o.BsUTWEAMAI(byteArrayInputStream2, 2);
                    int BsUTWEAMAI3 = (int) OooO00o.BsUTWEAMAI(byteArrayInputStream2, 1);
                    if (!(BsUTWEAMAI3 == 6 || BsUTWEAMAI3 == 7)) {
                        while (BsUTWEAMAI3 > 0) {
                            OooO00o.BsUTWEAMAI(byteArrayInputStream2, 1);
                            for (int BsUTWEAMAI4 = (int) OooO00o.BsUTWEAMAI(byteArrayInputStream2, 1); BsUTWEAMAI4 > 0; BsUTWEAMAI4--) {
                                OooO00o.BsUTWEAMAI(byteArrayInputStream2, 2);
                            }
                            BsUTWEAMAI3--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() == available) {
                wja3o2vx62.SJowARcXwM = eyd3OXAZgV(byteArrayInputStream2, wja3o2vx62.BsUTWEAMAI);
                int i6 = wja3o2vx62.cWbN6pumKk;
                BitSet valueOf = BitSet.valueOf(OooO00o.eyd3OXAZgV(byteArrayInputStream2, (((i6 * 2) + 7) & -8) / 8));
                for (int i7 = 0; i7 < i6; i7++) {
                    int i8 = valueOf.get(i7) ? 2 : 0;
                    if (valueOf.get(i7 + i6)) {
                        i8 |= 4;
                    }
                    if (i8 != 0) {
                        Integer num = (Integer) treeMap.get(Integer.valueOf(i7));
                        if (num == null) {
                            num = 0;
                        }
                        treeMap.put(Integer.valueOf(i7), Integer.valueOf(i8 | num.intValue()));
                    }
                }
                i4++;
            } else {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
        }
        return wja3o2vx62Arr;
    }

    public static String Wja3o2vx62(String str, String str2, byte[] bArr) {
        byte[] bArr2 = OooO00o.BsUTWEAMAI;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = OooO00o.DxDJysLV5r;
        String str3 = "!";
        String str4 = (!equals && !Arrays.equals(bArr, bArr3)) ? str3 : ":";
        if (str.length() <= 0) {
            return str3.equals(str4) ? str2.replace(":", str3) : ":".equals(str4) ? str2.replace(str3, ":") : str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains(str3) || str2.contains(":")) {
            return str3.equals(str4) ? str2.replace(":", str3) : ":".equals(str4) ? str2.replace(str3, ":") : str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
        if (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) {
            str3 = ":";
        }
        return C2371HISPj7KHQ7.OooO0oO(OooOO0O, str3, str2);
    }

    public static Wja3o2vx62[] cWbN6pumKk(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, OooO00o.Wja3o2vx62)) {
            int BsUTWEAMAI = (int) OooO00o.BsUTWEAMAI(fileInputStream, 1);
            byte[] DxDJysLV5r = OooO00o.DxDJysLV5r(fileInputStream, (int) OooO00o.BsUTWEAMAI(fileInputStream, 4), (int) OooO00o.BsUTWEAMAI(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(DxDJysLV5r);
                try {
                    Wja3o2vx62[] SJowARcXwM = SJowARcXwM(byteArrayInputStream, str, BsUTWEAMAI);
                    byteArrayInputStream.close();
                    return SJowARcXwM;
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            } else {
                throw new IllegalStateException("Content found after the end of file");
            }
        } else {
            throw new IllegalStateException("Unsupported version");
        }
        throw th;
    }

    public static int[] eyd3OXAZgV(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) OooO00o.BsUTWEAMAI(byteArrayInputStream, 2);
            iArr[i3] = i2;
        }
        return iArr;
    }
}
