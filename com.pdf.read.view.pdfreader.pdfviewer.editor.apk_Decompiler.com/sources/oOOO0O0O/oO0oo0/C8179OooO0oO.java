package oOOO0O0O.oO0oO0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0oO0.OooO0oO  reason: case insensitive filesystem */
public abstract class C8179OooO0oO extends C8275HISPj7KHQ7 {
    public static List OoooOo0(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        List asList = Arrays.asList(objArr);
        C8255OooO0o0.OooOO0o(asList, "asList(...)");
        return asList;
    }

    public static boolean OoooOoO(int[] iArr, int i) {
        C8255OooO0o0.OooOOO0(iArr, "<this>");
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            } else if (i == iArr[i2]) {
                break;
            } else {
                i2++;
            }
        }
        return i2 >= 0;
    }

    public static boolean OoooOoo(long[] jArr, long j) {
        C8255OooO0o0.OooOOO0(jArr, "<this>");
        int length = jArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (j == jArr[i]) {
                break;
            } else {
                i++;
            }
        }
        return i >= 0;
    }

    public static boolean Ooooo00(Object[] objArr, Object obj) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        return o0ooOO0(objArr, obj) >= 0;
    }

    /* JADX WARNING: type inference failed for: r5v2, types: [long[]] */
    /* JADX WARNING: type inference failed for: r5v4, types: [int[]] */
    /* JADX WARNING: type inference failed for: r5v6, types: [short[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 3 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean Ooooo0o(java.lang.Object[] r8, java.lang.Object[] r9) {
        /*
            r0 = 1
            if (r8 != r9) goto L_0x0004
            return r0
        L_0x0004:
            r1 = 0
            if (r8 == 0) goto L_0x0162
            if (r9 == 0) goto L_0x0162
            int r2 = r8.length
            int r3 = r9.length
            if (r2 == r3) goto L_0x000f
            goto L_0x0162
        L_0x000f:
            int r2 = r8.length
            r3 = r1
        L_0x0011:
            if (r3 >= r2) goto L_0x0161
            r4 = r8[r3]
            r5 = r9[r3]
            if (r4 != r5) goto L_0x001b
            goto L_0x015c
        L_0x001b:
            if (r4 == 0) goto L_0x0160
            if (r5 != 0) goto L_0x0021
            goto L_0x0160
        L_0x0021:
            boolean r6 = r4 instanceof java.lang.Object[]
            if (r6 == 0) goto L_0x0034
            boolean r6 = r5 instanceof java.lang.Object[]
            if (r6 == 0) goto L_0x0034
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            boolean r4 = Ooooo0o(r4, r5)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x0034:
            boolean r6 = r4 instanceof byte[]
            if (r6 == 0) goto L_0x0047
            boolean r6 = r5 instanceof byte[]
            if (r6 == 0) goto L_0x0047
            byte[] r4 = (byte[]) r4
            byte[] r5 = (byte[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x0047:
            boolean r6 = r4 instanceof short[]
            if (r6 == 0) goto L_0x005a
            boolean r6 = r5 instanceof short[]
            if (r6 == 0) goto L_0x005a
            short[] r4 = (short[]) r4
            short[] r5 = (short[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x005a:
            boolean r6 = r4 instanceof int[]
            if (r6 == 0) goto L_0x006d
            boolean r6 = r5 instanceof int[]
            if (r6 == 0) goto L_0x006d
            int[] r4 = (int[]) r4
            int[] r5 = (int[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x006d:
            boolean r6 = r4 instanceof long[]
            if (r6 == 0) goto L_0x0080
            boolean r6 = r5 instanceof long[]
            if (r6 == 0) goto L_0x0080
            long[] r4 = (long[]) r4
            long[] r5 = (long[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x0080:
            boolean r6 = r4 instanceof float[]
            if (r6 == 0) goto L_0x0093
            boolean r6 = r5 instanceof float[]
            if (r6 == 0) goto L_0x0093
            float[] r4 = (float[]) r4
            float[] r5 = (float[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x0093:
            boolean r6 = r4 instanceof double[]
            if (r6 == 0) goto L_0x00a6
            boolean r6 = r5 instanceof double[]
            if (r6 == 0) goto L_0x00a6
            double[] r4 = (double[]) r4
            double[] r5 = (double[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x00a6:
            boolean r6 = r4 instanceof char[]
            if (r6 == 0) goto L_0x00b9
            boolean r6 = r5 instanceof char[]
            if (r6 == 0) goto L_0x00b9
            char[] r4 = (char[]) r4
            char[] r5 = (char[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x00b9:
            boolean r6 = r4 instanceof boolean[]
            if (r6 == 0) goto L_0x00cc
            boolean r6 = r5 instanceof boolean[]
            if (r6 == 0) goto L_0x00cc
            boolean[] r4 = (boolean[]) r4
            boolean[] r5 = (boolean[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x00cc:
            boolean r6 = r4 instanceof oOOO0O0O.oO0oO00o.C8205OooO0o
            r7 = 0
            if (r6 == 0) goto L_0x00ef
            boolean r6 = r5 instanceof oOOO0O0O.oO0oO00o.C8205OooO0o
            if (r6 == 0) goto L_0x00ef
            oOOO0O0O.oO0oO00o.OooO0o r4 = (oOOO0O0O.oO0oO00o.C8205OooO0o) r4
            byte[] r4 = r4.HISPj7KHQ7()
            oOOO0O0O.oO0oO00o.OooO0o r5 = (oOOO0O0O.oO0oO00o.C8205OooO0o) r5
            byte[] r5 = r5.HISPj7KHQ7()
            if (r4 != 0) goto L_0x00e4
            r4 = r7
        L_0x00e4:
            if (r5 != 0) goto L_0x00e7
            goto L_0x00e8
        L_0x00e7:
            r7 = r5
        L_0x00e8:
            boolean r4 = java.util.Arrays.equals(r4, r7)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x00ef:
            boolean r6 = r4 instanceof oOOO0O0O.oO0oO00o.C8215OooOOOo
            if (r6 == 0) goto L_0x0111
            boolean r6 = r5 instanceof oOOO0O0O.oO0oO00o.C8215OooOOOo
            if (r6 == 0) goto L_0x0111
            oOOO0O0O.oO0oO00o.OooOOOo r4 = (oOOO0O0O.oO0oO00o.C8215OooOOOo) r4
            short[] r4 = r4.HISPj7KHQ7()
            oOOO0O0O.oO0oO00o.OooOOOo r5 = (oOOO0O0O.oO0oO00o.C8215OooOOOo) r5
            short[] r5 = r5.HISPj7KHQ7()
            if (r4 != 0) goto L_0x0106
            r4 = r7
        L_0x0106:
            if (r5 != 0) goto L_0x0109
            goto L_0x010a
        L_0x0109:
            r7 = r5
        L_0x010a:
            boolean r4 = java.util.Arrays.equals(r4, r7)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x0111:
            boolean r6 = r4 instanceof oOOO0O0O.oO0oO00o.C8200OooO
            if (r6 == 0) goto L_0x0133
            boolean r6 = r5 instanceof oOOO0O0O.oO0oO00o.C8200OooO
            if (r6 == 0) goto L_0x0133
            oOOO0O0O.oO0oO00o.OooO r4 = (oOOO0O0O.oO0oO00o.C8200OooO) r4
            int[] r4 = r4.HISPj7KHQ7()
            oOOO0O0O.oO0oO00o.OooO r5 = (oOOO0O0O.oO0oO00o.C8200OooO) r5
            int[] r5 = r5.HISPj7KHQ7()
            if (r4 != 0) goto L_0x0128
            r4 = r7
        L_0x0128:
            if (r5 != 0) goto L_0x012b
            goto L_0x012c
        L_0x012b:
            r7 = r5
        L_0x012c:
            boolean r4 = java.util.Arrays.equals(r4, r7)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x0133:
            boolean r6 = r4 instanceof oOOO0O0O.oO0oO00o.C8211OooOO0o
            if (r6 == 0) goto L_0x0155
            boolean r6 = r5 instanceof oOOO0O0O.oO0oO00o.C8211OooOO0o
            if (r6 == 0) goto L_0x0155
            oOOO0O0O.oO0oO00o.OooOO0o r4 = (oOOO0O0O.oO0oO00o.C8211OooOO0o) r4
            long[] r4 = r4.HISPj7KHQ7()
            oOOO0O0O.oO0oO00o.OooOO0o r5 = (oOOO0O0O.oO0oO00o.C8211OooOO0o) r5
            long[] r5 = r5.HISPj7KHQ7()
            if (r4 != 0) goto L_0x014a
            r4 = r7
        L_0x014a:
            if (r5 != 0) goto L_0x014d
            goto L_0x014e
        L_0x014d:
            r7 = r5
        L_0x014e:
            boolean r4 = java.util.Arrays.equals(r4, r7)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x0155:
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x015c
            return r1
        L_0x015c:
            int r3 = r3 + 1
            goto L_0x0011
        L_0x0160:
            return r1
        L_0x0161:
            return r0
        L_0x0162:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooo0o(java.lang.Object[], java.lang.Object[]):boolean");
    }

    public static void OooooO0(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        C8255OooO0o0.OooOOO0(iArr, "<this>");
        C8255OooO0o0.OooOOO0(iArr2, "destination");
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    public static void OooooOO(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        C8255OooO0o0.OooOOO0(bArr, "<this>");
        C8255OooO0o0.OooOOO0(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    public static void OooooOo(char[] cArr, char[] cArr2, int i, int i2, int i3) {
        C8255OooO0o0.OooOOO0(cArr, "<this>");
        C8255OooO0o0.OooOOO0(cArr2, "destination");
        System.arraycopy(cArr, i2, cArr2, i, i3 - i2);
    }

    public static /* synthetic */ void Oooooo(int i, int i2, int[] iArr, int[] iArr2) {
        if ((i2 & 8) != 0) {
            i = iArr.length;
        }
        OooooO0(0, 0, i, iArr, iArr2);
    }

    public static void Oooooo0(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        C8255OooO0o0.OooOOO0(objArr2, "destination");
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static /* synthetic */ void OoooooO(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        Oooooo0(objArr, 0, objArr2, i, i2);
    }

    public static byte[] Ooooooo(int i, int i2, byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "<this>");
        C8275HISPj7KHQ7.OooOOoo(i2, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i, i2);
        C8255OooO0o0.OooOO0o(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static ArrayList o00000(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        return new ArrayList(new C8178OooO0o0(objArr, false));
    }

    public static List o000000(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? o00000(objArr) : C8368OooOo0o.Oooo0o0(objArr[0]) : EmptyList.INSTANCE;
    }

    public static List o000000O(boolean[] zArr) {
        C8255OooO0o0.OooOOO0(zArr, "<this>");
        int length = zArr.length;
        if (length == 0) {
            return EmptyList.INSTANCE;
        }
        if (length == 1) {
            return C8368OooOo0o.Oooo0o0(Boolean.valueOf(zArr[0]));
        }
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean valueOf : zArr) {
            arrayList.add(Boolean.valueOf(valueOf));
        }
        return arrayList;
    }

    public static ArrayList o000000o(int[] iArr) {
        C8255OooO0o0.OooOOO0(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int valueOf : iArr) {
            arrayList.add(Integer.valueOf(valueOf));
        }
        return arrayList;
    }

    public static Set o00000O0(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            return EmptySet.INSTANCE;
        }
        if (length == 1) {
            return Wja3o2vx62.OoooO0O(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(C8190OooOoO0.Wja3o2vx62(objArr.length));
        o0OO00O(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static List o000OOo(long[] jArr) {
        C8255OooO0o0.OooOOO0(jArr, "<this>");
        int length = jArr.length;
        if (length == 0) {
            return EmptyList.INSTANCE;
        }
        if (length == 1) {
            return C8368OooOo0o.Oooo0o0(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long valueOf : jArr) {
            arrayList.add(Long.valueOf(valueOf));
        }
        return arrayList;
    }

    public static void o00O0O(int i, int i2, Object obj, Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        Arrays.fill(objArr, i, i2, obj);
    }

    public static void o00Ooo(long[] jArr) {
        int length = jArr.length;
        C8255OooO0o0.OooOOO0(jArr, "<this>");
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    public static ArrayList o00o0O(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object o00oO0O(int i, Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    public static C8302SJowARcXwM o00oO0o(int[] iArr) {
        return new C8301R7N8DF4OVS(0, iArr.length - 1, 1);
    }

    public static int o00ooo(int[] iArr) {
        if (iArr.length != 0) {
            return iArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static List o0O0O00(int[] iArr) {
        C8255OooO0o0.OooOOO0(iArr, "<this>");
        int length = iArr.length;
        return length != 0 ? length != 1 ? o000000o(iArr) : C8368OooOo0o.Oooo0o0(Integer.valueOf(iArr[0])) : EmptyList.INSTANCE;
    }

    public static final void o0OO00O(Object[] objArr, HashSet hashSet) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        for (Object add : objArr) {
            hashSet.add(add);
        }
    }

    public static int o0OOO0o(int[] iArr) {
        if (iArr.length != 0) {
            return iArr[iArr.length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static char o0Oo0oo(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        } else if (length == 1) {
            return cArr[0];
        } else {
            throw new IllegalArgumentException("Array has more than one element.");
        }
    }

    public static float[] o0OoOo0(float[] fArr, int i, int i2) {
        C8275HISPj7KHQ7.OooOOoo(i2, fArr.length);
        float[] copyOfRange = Arrays.copyOfRange(fArr, i, i2);
        C8255OooO0o0.OooOO0o(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static int o0ooOO0(Object[] objArr, Object obj) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final void o0ooOOo(Object[] objArr, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        C8255OooO0o0.OooOOO0(charSequence, "separator");
        C8255OooO0o0.OooOOO0(charSequence2, "prefix");
        C8255OooO0o0.OooOOO0(charSequence3, "postfix");
        C8255OooO0o0.OooOOO0(charSequence4, "truncated");
        sb.append(charSequence2);
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                sb.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            C8255OooO0o0.OooO0Oo(sb, obj, function1);
        }
        if (i >= 0 && i2 > i) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static String o0ooOoO(byte[] bArr, String str, String str2, String str3, C7098Wja3o2vx62 wja3o2vx62, int i) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        if ((i & 32) != 0) {
            wja3o2vx62 = null;
        }
        C8255OooO0o0.OooOOO0(bArr, "<this>");
        C8255OooO0o0.OooOOO0(str2, "prefix");
        C8255OooO0o0.OooOOO0(str3, "postfix");
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        int i2 = 0;
        for (byte b2 : bArr) {
            i2++;
            if (i2 > 1) {
                sb.append(str);
            }
            if (wja3o2vx62 != null) {
                sb.append((CharSequence) wja3o2vx62.invoke(Byte.valueOf(b2)));
            } else {
                sb.append(String.valueOf(b2));
            }
        }
        sb.append(str3);
        return sb.toString();
    }

    public static Object oo000o(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static List oo0o0Oo(float[] fArr) {
        C8255OooO0o0.OooOOO0(fArr, "<this>");
        int length = fArr.length;
        if (length == 0) {
            return EmptyList.INSTANCE;
        }
        if (length == 1) {
            return C8368OooOo0o.Oooo0o0(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float valueOf : fArr) {
            arrayList.add(Float.valueOf(valueOf));
        }
        return arrayList;
    }

    public static Object[] ooOO(Object[] objArr, int i, int i2) {
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        C8275HISPj7KHQ7.OooOOoo(i2, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i, i2);
        C8255OooO0o0.OooOO0o(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }
}
