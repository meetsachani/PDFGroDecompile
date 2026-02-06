package oOOO0O0O.oOooo0o;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOooo0o.OooOOOO  reason: case insensitive filesystem */
public final class C3500OooOOOO extends C3507OooOo0O {
    public final /* synthetic */ int OooO0oo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3500OooOOOO(boolean z, int i) {
        super(z);
        this.OooO0oo = i;
    }

    public static float[] OooO00o(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        return new float[]{((Number) C3507OooOo0O.SJowARcXwM.BsUTWEAMAI(str)).floatValue()};
    }

    public static int[] OooO0O0(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        return new int[]{((Number) C3507OooOo0O.HISPj7KHQ7.BsUTWEAMAI(str)).intValue()};
    }

    public static long[] OooO0OO(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        return new long[]{((Number) C3507OooOo0O.BsUTWEAMAI.BsUTWEAMAI(str)).longValue()};
    }

    public static boolean[] OooO0Oo(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        return new boolean[]{((Boolean) C3507OooOo0O.OooO0O0.BsUTWEAMAI(str)).booleanValue()};
    }

    public final Object BsUTWEAMAI(String str) {
        switch (this.OooO0oo) {
            case 0:
                return OooO0Oo(str);
            case 1:
                C8255OooO0o0.OooOOO0(str, "value");
                return C8368OooOo0o.Oooo0o0(C3507OooOo0O.OooO0O0.BsUTWEAMAI(str));
            case 2:
                return OooO00o(str);
            case 3:
                C8255OooO0o0.OooOOO0(str, "value");
                return C8368OooOo0o.Oooo0o0(C3507OooOo0O.SJowARcXwM.BsUTWEAMAI(str));
            case 4:
                return OooO0O0(str);
            case 5:
                C8255OooO0o0.OooOOO0(str, "value");
                return C8368OooOo0o.Oooo0o0(C3507OooOo0O.HISPj7KHQ7.BsUTWEAMAI(str));
            case 6:
                return OooO0OO(str);
            case 7:
                C8255OooO0o0.OooOOO0(str, "value");
                return C8368OooOo0o.Oooo0o0(C3507OooOo0O.BsUTWEAMAI.BsUTWEAMAI(str));
            case 8:
                C8255OooO0o0.OooOOO0(str, "value");
                return new String[]{str};
            default:
                C8255OooO0o0.OooOOO0(str, "value");
                return C8368OooOo0o.Oooo0o0(str);
        }
    }

    public final Object DxDJysLV5r(Object obj, String str) {
        switch (this.OooO0oo) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null) {
                    return OooO0Oo(str);
                }
                boolean[] OooO0Oo = OooO0Oo(str);
                int length = zArr.length;
                boolean[] copyOf = Arrays.copyOf(zArr, length + 1);
                System.arraycopy(OooO0Oo, 0, copyOf, length, 1);
                C8255OooO0o0.OooOO0(copyOf);
                return copyOf;
            case 1:
                List list = (List) obj;
                C3501OooOOOo oooOOOo = C3507OooOo0O.OooO0O0;
                if (list == null) {
                    return C8368OooOo0o.Oooo0o0(oooOOOo.BsUTWEAMAI(str));
                }
                return OooOO0.o0000OOo(C8368OooOo0o.Oooo0o0(oooOOOo.BsUTWEAMAI(str)), list);
            case 2:
                float[] fArr = (float[]) obj;
                if (fArr == null) {
                    return OooO00o(str);
                }
                float[] OooO00o = OooO00o(str);
                int length2 = fArr.length;
                float[] copyOf2 = Arrays.copyOf(fArr, length2 + 1);
                System.arraycopy(OooO00o, 0, copyOf2, length2, 1);
                C8255OooO0o0.OooOO0(copyOf2);
                return copyOf2;
            case 3:
                List list2 = (List) obj;
                C3501OooOOOo oooOOOo2 = C3507OooOo0O.SJowARcXwM;
                if (list2 == null) {
                    return C8368OooOo0o.Oooo0o0(oooOOOo2.BsUTWEAMAI(str));
                }
                return OooOO0.o0000OOo(C8368OooOo0o.Oooo0o0(oooOOOo2.BsUTWEAMAI(str)), list2);
            case 4:
                int[] iArr = (int[]) obj;
                if (iArr == null) {
                    return OooO0O0(str);
                }
                int[] OooO0O0 = OooO0O0(str);
                int length3 = iArr.length;
                int[] copyOf3 = Arrays.copyOf(iArr, length3 + 1);
                System.arraycopy(OooO0O0, 0, copyOf3, length3, 1);
                C8255OooO0o0.OooOO0(copyOf3);
                return copyOf3;
            case 5:
                List list3 = (List) obj;
                C3501OooOOOo oooOOOo3 = C3507OooOo0O.HISPj7KHQ7;
                if (list3 == null) {
                    return C8368OooOo0o.Oooo0o0(oooOOOo3.BsUTWEAMAI(str));
                }
                return OooOO0.o0000OOo(C8368OooOo0o.Oooo0o0(oooOOOo3.BsUTWEAMAI(str)), list3);
            case 6:
                long[] jArr = (long[]) obj;
                if (jArr == null) {
                    return OooO0OO(str);
                }
                long[] OooO0OO = OooO0OO(str);
                int length4 = jArr.length;
                long[] copyOf4 = Arrays.copyOf(jArr, length4 + 1);
                System.arraycopy(OooO0OO, 0, copyOf4, length4, 1);
                C8255OooO0o0.OooOO0(copyOf4);
                return copyOf4;
            case 7:
                List list4 = (List) obj;
                C3501OooOOOo oooOOOo4 = C3507OooOo0O.BsUTWEAMAI;
                if (list4 == null) {
                    return C8368OooOo0o.Oooo0o0(oooOOOo4.BsUTWEAMAI(str));
                }
                return OooOO0.o0000OOo(C8368OooOo0o.Oooo0o0(oooOOOo4.BsUTWEAMAI(str)), list4);
            case 8:
                String[] strArr = (String[]) obj;
                if (strArr == null) {
                    return new String[]{str};
                }
                int length5 = strArr.length;
                Object[] copyOf5 = Arrays.copyOf(strArr, length5 + 1);
                System.arraycopy(new String[]{str}, 0, copyOf5, length5, 1);
                C8255OooO0o0.OooOO0(copyOf5);
                return (String[]) copyOf5;
            default:
                List list5 = (List) obj;
                if (list5 == null) {
                    return C8368OooOo0o.Oooo0o0(str);
                }
                return OooOO0.o0000OOo(C8368OooOo0o.Oooo0o0(str), list5);
        }
    }

    public final Object HISPj7KHQ7(Bundle bundle, String str) {
        switch (this.OooO0oo) {
            case 0:
                return (boolean[]) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
            case 1:
                boolean[] zArr = (boolean[]) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
                if (zArr != null) {
                    return C8179OooO0oO.o000000O(zArr);
                }
                return null;
            case 2:
                return (float[]) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
            case 3:
                float[] fArr = (float[]) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
                if (fArr != null) {
                    return C8179OooO0oO.oo0o0Oo(fArr);
                }
                return null;
            case 4:
                return (int[]) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
            case 5:
                int[] iArr = (int[]) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
                if (iArr != null) {
                    return C8179OooO0oO.o0O0O00(iArr);
                }
                return null;
            case 6:
                return (long[]) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
            case 7:
                long[] jArr = (long[]) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
                if (jArr != null) {
                    return C8179OooO0oO.o000OOo(jArr);
                }
                return null;
            case 8:
                return (String[]) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
            default:
                String[] strArr = (String[]) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
                if (strArr != null) {
                    return C8179OooO0oO.o000000(strArr);
                }
                return null;
        }
    }

    public final List OooO0o0(Object obj) {
        List o000000O;
        List oo0o0Oo;
        List o0O0O00;
        List o000OOo;
        switch (this.OooO0oo) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null || (o000000O = C8179OooO0oO.o000000O(zArr)) == null) {
                    return EmptyList.INSTANCE;
                }
                Iterable<Boolean> iterable = o000000O;
                ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
                for (Boolean booleanValue : iterable) {
                    arrayList.add(String.valueOf(booleanValue.booleanValue()));
                }
                return arrayList;
            case 1:
                List list = (List) obj;
                if (list == null) {
                    return EmptyList.INSTANCE;
                }
                Iterable<Boolean> iterable2 = list;
                ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable2, 10));
                for (Boolean booleanValue2 : iterable2) {
                    arrayList2.add(String.valueOf(booleanValue2.booleanValue()));
                }
                return arrayList2;
            case 2:
                float[] fArr = (float[]) obj;
                if (fArr == null || (oo0o0Oo = C8179OooO0oO.oo0o0Oo(fArr)) == null) {
                    return EmptyList.INSTANCE;
                }
                Iterable<Number> iterable3 = oo0o0Oo;
                ArrayList arrayList3 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable3, 10));
                for (Number floatValue : iterable3) {
                    arrayList3.add(String.valueOf(floatValue.floatValue()));
                }
                return arrayList3;
            case 3:
                List list2 = (List) obj;
                if (list2 == null) {
                    return EmptyList.INSTANCE;
                }
                Iterable<Number> iterable4 = list2;
                ArrayList arrayList4 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable4, 10));
                for (Number floatValue2 : iterable4) {
                    arrayList4.add(String.valueOf(floatValue2.floatValue()));
                }
                return arrayList4;
            case 4:
                int[] iArr = (int[]) obj;
                if (iArr == null || (o0O0O00 = C8179OooO0oO.o0O0O00(iArr)) == null) {
                    return EmptyList.INSTANCE;
                }
                Iterable<Number> iterable5 = o0O0O00;
                ArrayList arrayList5 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable5, 10));
                for (Number intValue : iterable5) {
                    arrayList5.add(String.valueOf(intValue.intValue()));
                }
                return arrayList5;
            case 5:
                List list3 = (List) obj;
                if (list3 == null) {
                    return EmptyList.INSTANCE;
                }
                Iterable<Number> iterable6 = list3;
                ArrayList arrayList6 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable6, 10));
                for (Number intValue2 : iterable6) {
                    arrayList6.add(String.valueOf(intValue2.intValue()));
                }
                return arrayList6;
            case 6:
                long[] jArr = (long[]) obj;
                if (jArr == null || (o000OOo = C8179OooO0oO.o000OOo(jArr)) == null) {
                    return EmptyList.INSTANCE;
                }
                Iterable<Number> iterable7 = o000OOo;
                ArrayList arrayList7 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable7, 10));
                for (Number longValue : iterable7) {
                    arrayList7.add(String.valueOf(longValue.longValue()));
                }
                return arrayList7;
            case 7:
                List list4 = (List) obj;
                if (list4 == null) {
                    return EmptyList.INSTANCE;
                }
                Iterable<Number> iterable8 = list4;
                ArrayList arrayList8 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable8, 10));
                for (Number longValue2 : iterable8) {
                    arrayList8.add(String.valueOf(longValue2.longValue()));
                }
                return arrayList8;
            case 8:
                String[] strArr = (String[]) obj;
                if (strArr == null) {
                    return EmptyList.INSTANCE;
                }
                ArrayList arrayList9 = new ArrayList(strArr.length);
                for (String encode : strArr) {
                    arrayList9.add(Uri.encode(encode));
                }
                return arrayList9;
            default:
                List list5 = (List) obj;
                if (list5 == null) {
                    return EmptyList.INSTANCE;
                }
                Iterable<String> iterable9 = list5;
                ArrayList arrayList10 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable9, 10));
                for (String encode2 : iterable9) {
                    arrayList10.add(Uri.encode(encode2));
                }
                return arrayList10;
        }
    }

    public final Object OyIbF7L6XB() {
        switch (this.OooO0oo) {
            case 0:
                return new boolean[0];
            case 1:
                return EmptyList.INSTANCE;
            case 2:
                return new float[0];
            case 3:
                return EmptyList.INSTANCE;
            case 4:
                return new int[0];
            case 5:
                return EmptyList.INSTANCE;
            case 6:
                return new long[0];
            case 7:
                return EmptyList.INSTANCE;
            case 8:
                return new String[0];
            default:
                return EmptyList.INSTANCE;
        }
    }

    public final void R7N8DF4OVS(Bundle bundle, String str, Object obj) {
        float[] fArr;
        long[] jArr;
        switch (this.OooO0oo) {
            case 0:
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putBooleanArray(str, (boolean[]) obj);
                return;
            case 1:
                List list = (List) obj;
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putBooleanArray(str, list != null ? OooOO0.o0000oO0(list) : null);
                return;
            case 2:
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putFloatArray(str, (float[]) obj);
                return;
            case 3:
                List list2 = (List) obj;
                C8255OooO0o0.OooOOO0(str, "key");
                if (list2 != null) {
                    Collection<Number> collection = list2;
                    fArr = new float[collection.size()];
                    int i = 0;
                    for (Number floatValue : collection) {
                        fArr[i] = floatValue.floatValue();
                        i++;
                    }
                } else {
                    fArr = null;
                }
                bundle.putFloatArray(str, fArr);
                return;
            case 4:
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putIntArray(str, (int[]) obj);
                return;
            case 5:
                List list3 = (List) obj;
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putIntArray(str, list3 != null ? OooOO0.o0000oOo(list3) : null);
                return;
            case 6:
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putLongArray(str, (long[]) obj);
                return;
            case 7:
                List list4 = (List) obj;
                C8255OooO0o0.OooOOO0(str, "key");
                if (list4 != null) {
                    Collection<Number> collection2 = list4;
                    jArr = new long[collection2.size()];
                    int i2 = 0;
                    for (Number longValue : collection2) {
                        jArr[i2] = longValue.longValue();
                        i2++;
                    }
                } else {
                    jArr = null;
                }
                bundle.putLongArray(str, jArr);
                return;
            case 8:
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putStringArray(str, (String[]) obj);
                return;
            default:
                List list5 = (List) obj;
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putStringArray(str, list5 != null ? (String[]) list5.toArray(new String[0]) : null);
                return;
        }
    }

    /* JADX WARNING: type inference failed for: r9v4, types: [java.lang.Object[]] */
    /* JADX WARNING: type inference failed for: r9v8, types: [java.lang.Object[]] */
    /* JADX WARNING: type inference failed for: r9v12, types: [java.lang.Object[]] */
    /* JADX WARNING: type inference failed for: r9v16, types: [java.lang.Object[]] */
    /* JADX WARNING: type inference failed for: r9v20, types: [java.lang.Object[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean SJowARcXwM(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            int r0 = r7.OooO0oo
            switch(r0) {
                case 0: goto L_0x0165;
                case 1: goto L_0x013f;
                case 2: goto L_0x010c;
                case 3: goto L_0x00e6;
                case 4: goto L_0x00b3;
                case 5: goto L_0x008d;
                case 6: goto L_0x005a;
                case 7: goto L_0x0034;
                case 8: goto L_0x002b;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.util.List r8 = (java.util.List) r8
            java.util.List r9 = (java.util.List) r9
            r0 = 0
            r1 = 0
            if (r8 == 0) goto L_0x0018
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.String[] r2 = new java.lang.String[r1]
            java.lang.Object[] r8 = r8.toArray(r2)
            java.lang.String[] r8 = (java.lang.String[]) r8
            goto L_0x0019
        L_0x0018:
            r8 = r0
        L_0x0019:
            if (r9 == 0) goto L_0x0026
            java.util.Collection r9 = (java.util.Collection) r9
            java.lang.String[] r0 = new java.lang.String[r1]
            java.lang.Object[] r9 = r9.toArray(r0)
            r0 = r9
            java.lang.String[] r0 = (java.lang.String[]) r0
        L_0x0026:
            boolean r8 = oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooo0o(r8, r0)
            return r8
        L_0x002b:
            java.lang.String[] r8 = (java.lang.String[]) r8
            java.lang.String[] r9 = (java.lang.String[]) r9
            boolean r8 = oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooo0o(r8, r9)
            return r8
        L_0x0034:
            java.util.List r8 = (java.util.List) r8
            java.util.List r9 = (java.util.List) r9
            r0 = 0
            r1 = 0
            if (r8 == 0) goto L_0x0047
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.Long[] r2 = new java.lang.Long[r1]
            java.lang.Object[] r8 = r8.toArray(r2)
            java.lang.Long[] r8 = (java.lang.Long[]) r8
            goto L_0x0048
        L_0x0047:
            r8 = r0
        L_0x0048:
            if (r9 == 0) goto L_0x0055
            java.util.Collection r9 = (java.util.Collection) r9
            java.lang.Long[] r0 = new java.lang.Long[r1]
            java.lang.Object[] r9 = r9.toArray(r0)
            r0 = r9
            java.lang.Long[] r0 = (java.lang.Long[]) r0
        L_0x0055:
            boolean r8 = oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooo0o(r8, r0)
            return r8
        L_0x005a:
            long[] r8 = (long[]) r8
            long[] r9 = (long[]) r9
            r0 = 0
            r1 = 0
            if (r8 == 0) goto L_0x0074
            int r2 = r8.length
            java.lang.Long[] r2 = new java.lang.Long[r2]
            int r3 = r8.length
            r4 = r0
        L_0x0067:
            if (r4 >= r3) goto L_0x0075
            r5 = r8[r4]
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            r2[r4] = r5
            int r4 = r4 + 1
            goto L_0x0067
        L_0x0074:
            r2 = r1
        L_0x0075:
            if (r9 == 0) goto L_0x0088
            int r8 = r9.length
            java.lang.Long[] r1 = new java.lang.Long[r8]
            int r8 = r9.length
        L_0x007b:
            if (r0 >= r8) goto L_0x0088
            r3 = r9[r0]
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r1[r0] = r3
            int r0 = r0 + 1
            goto L_0x007b
        L_0x0088:
            boolean r8 = oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooo0o(r2, r1)
            return r8
        L_0x008d:
            java.util.List r8 = (java.util.List) r8
            java.util.List r9 = (java.util.List) r9
            r0 = 0
            r1 = 0
            if (r8 == 0) goto L_0x00a0
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.Integer[] r2 = new java.lang.Integer[r1]
            java.lang.Object[] r8 = r8.toArray(r2)
            java.lang.Integer[] r8 = (java.lang.Integer[]) r8
            goto L_0x00a1
        L_0x00a0:
            r8 = r0
        L_0x00a1:
            if (r9 == 0) goto L_0x00ae
            java.util.Collection r9 = (java.util.Collection) r9
            java.lang.Integer[] r0 = new java.lang.Integer[r1]
            java.lang.Object[] r9 = r9.toArray(r0)
            r0 = r9
            java.lang.Integer[] r0 = (java.lang.Integer[]) r0
        L_0x00ae:
            boolean r8 = oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooo0o(r8, r0)
            return r8
        L_0x00b3:
            int[] r8 = (int[]) r8
            int[] r9 = (int[]) r9
            r0 = 0
            r1 = 0
            if (r8 == 0) goto L_0x00cd
            int r2 = r8.length
            java.lang.Integer[] r2 = new java.lang.Integer[r2]
            int r3 = r8.length
            r4 = r0
        L_0x00c0:
            if (r4 >= r3) goto L_0x00ce
            r5 = r8[r4]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r2[r4] = r5
            int r4 = r4 + 1
            goto L_0x00c0
        L_0x00cd:
            r2 = r1
        L_0x00ce:
            if (r9 == 0) goto L_0x00e1
            int r8 = r9.length
            java.lang.Integer[] r1 = new java.lang.Integer[r8]
            int r8 = r9.length
        L_0x00d4:
            if (r0 >= r8) goto L_0x00e1
            r3 = r9[r0]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1[r0] = r3
            int r0 = r0 + 1
            goto L_0x00d4
        L_0x00e1:
            boolean r8 = oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooo0o(r2, r1)
            return r8
        L_0x00e6:
            java.util.List r8 = (java.util.List) r8
            java.util.List r9 = (java.util.List) r9
            r0 = 0
            r1 = 0
            if (r8 == 0) goto L_0x00f9
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.Float[] r2 = new java.lang.Float[r1]
            java.lang.Object[] r8 = r8.toArray(r2)
            java.lang.Float[] r8 = (java.lang.Float[]) r8
            goto L_0x00fa
        L_0x00f9:
            r8 = r0
        L_0x00fa:
            if (r9 == 0) goto L_0x0107
            java.util.Collection r9 = (java.util.Collection) r9
            java.lang.Float[] r0 = new java.lang.Float[r1]
            java.lang.Object[] r9 = r9.toArray(r0)
            r0 = r9
            java.lang.Float[] r0 = (java.lang.Float[]) r0
        L_0x0107:
            boolean r8 = oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooo0o(r8, r0)
            return r8
        L_0x010c:
            float[] r8 = (float[]) r8
            float[] r9 = (float[]) r9
            r0 = 0
            r1 = 0
            if (r8 == 0) goto L_0x0126
            int r2 = r8.length
            java.lang.Float[] r2 = new java.lang.Float[r2]
            int r3 = r8.length
            r4 = r0
        L_0x0119:
            if (r4 >= r3) goto L_0x0127
            r5 = r8[r4]
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r2[r4] = r5
            int r4 = r4 + 1
            goto L_0x0119
        L_0x0126:
            r2 = r1
        L_0x0127:
            if (r9 == 0) goto L_0x013a
            int r8 = r9.length
            java.lang.Float[] r1 = new java.lang.Float[r8]
            int r8 = r9.length
        L_0x012d:
            if (r0 >= r8) goto L_0x013a
            r3 = r9[r0]
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r1[r0] = r3
            int r0 = r0 + 1
            goto L_0x012d
        L_0x013a:
            boolean r8 = oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooo0o(r2, r1)
            return r8
        L_0x013f:
            java.util.List r8 = (java.util.List) r8
            java.util.List r9 = (java.util.List) r9
            r0 = 0
            r1 = 0
            if (r8 == 0) goto L_0x0152
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.Boolean[] r2 = new java.lang.Boolean[r1]
            java.lang.Object[] r8 = r8.toArray(r2)
            java.lang.Boolean[] r8 = (java.lang.Boolean[]) r8
            goto L_0x0153
        L_0x0152:
            r8 = r0
        L_0x0153:
            if (r9 == 0) goto L_0x0160
            java.util.Collection r9 = (java.util.Collection) r9
            java.lang.Boolean[] r0 = new java.lang.Boolean[r1]
            java.lang.Object[] r9 = r9.toArray(r0)
            r0 = r9
            java.lang.Boolean[] r0 = (java.lang.Boolean[]) r0
        L_0x0160:
            boolean r8 = oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooo0o(r8, r0)
            return r8
        L_0x0165:
            boolean[] r8 = (boolean[]) r8
            boolean[] r9 = (boolean[]) r9
            r0 = 0
            r1 = 0
            if (r8 == 0) goto L_0x017f
            int r2 = r8.length
            java.lang.Boolean[] r2 = new java.lang.Boolean[r2]
            int r3 = r8.length
            r4 = r0
        L_0x0172:
            if (r4 >= r3) goto L_0x0180
            boolean r5 = r8[r4]
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r2[r4] = r5
            int r4 = r4 + 1
            goto L_0x0172
        L_0x017f:
            r2 = r1
        L_0x0180:
            if (r9 == 0) goto L_0x0193
            int r8 = r9.length
            java.lang.Boolean[] r1 = new java.lang.Boolean[r8]
            int r8 = r9.length
        L_0x0186:
            if (r0 >= r8) goto L_0x0193
            boolean r3 = r9[r0]
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r1[r0] = r3
            int r0 = r0 + 1
            goto L_0x0186
        L_0x0193:
            boolean r8 = oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooo0o(r2, r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOooo0o.C3500OooOOOO.SJowARcXwM(java.lang.Object, java.lang.Object):boolean");
    }

    public final String Wja3o2vx62() {
        switch (this.OooO0oo) {
            case 0:
                return "boolean[]";
            case 1:
                return "List<Boolean>";
            case 2:
                return "float[]";
            case 3:
                return "List<Float>";
            case 4:
                return "integer[]";
            case 5:
                return "List<Int>";
            case 6:
                return "long[]";
            case 7:
                return "List<Long>";
            case 8:
                return "string[]";
            default:
                return "List<String>";
        }
    }
}
