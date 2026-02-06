package oOOO0O0O.o00o0Oo0;

import java.util.HashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.o00o0Oo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C2844R7N8DF4OVS {
    private Map<String, Object> mValues = new HashMap();

    public final void DxDJysLV5r(String str, String str2) {
        this.mValues.put(str, str2);
    }

    public final C2847cWbN6pumKk HISPj7KHQ7() {
        C2847cWbN6pumKk cwbn6pumkk = new C2847cWbN6pumKk((Map) this.mValues);
        C2847cWbN6pumKk.eyd3OXAZgV(cwbn6pumkk);
        return cwbn6pumkk;
    }

    public final void Wja3o2vx62(Object obj, String str) {
        if (obj == null) {
            this.mValues.put(str, (Object) null);
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
            this.mValues.put(str, obj);
            return;
        }
        int i = 0;
        if (cls == boolean[].class) {
            Map<String, Object> map = this.mValues;
            boolean[] zArr = (boolean[]) obj;
            C2847cWbN6pumKk cwbn6pumkk = C2847cWbN6pumKk.Wja3o2vx62;
            Boolean[] boolArr = new Boolean[zArr.length];
            while (i < zArr.length) {
                boolArr[i] = Boolean.valueOf(zArr[i]);
                i++;
            }
            map.put(str, boolArr);
        } else if (cls == byte[].class) {
            Map<String, Object> map2 = this.mValues;
            byte[] bArr = (byte[]) obj;
            C2847cWbN6pumKk cwbn6pumkk2 = C2847cWbN6pumKk.Wja3o2vx62;
            Byte[] bArr2 = new Byte[bArr.length];
            while (i < bArr.length) {
                bArr2[i] = Byte.valueOf(bArr[i]);
                i++;
            }
            map2.put(str, bArr2);
        } else if (cls == int[].class) {
            Map<String, Object> map3 = this.mValues;
            int[] iArr = (int[]) obj;
            C2847cWbN6pumKk cwbn6pumkk3 = C2847cWbN6pumKk.Wja3o2vx62;
            Integer[] numArr = new Integer[iArr.length];
            while (i < iArr.length) {
                numArr[i] = Integer.valueOf(iArr[i]);
                i++;
            }
            map3.put(str, numArr);
        } else if (cls == long[].class) {
            Map<String, Object> map4 = this.mValues;
            long[] jArr = (long[]) obj;
            C2847cWbN6pumKk cwbn6pumkk4 = C2847cWbN6pumKk.Wja3o2vx62;
            Long[] lArr = new Long[jArr.length];
            while (i < jArr.length) {
                lArr[i] = Long.valueOf(jArr[i]);
                i++;
            }
            map4.put(str, lArr);
        } else if (cls == float[].class) {
            Map<String, Object> map5 = this.mValues;
            float[] fArr = (float[]) obj;
            C2847cWbN6pumKk cwbn6pumkk5 = C2847cWbN6pumKk.Wja3o2vx62;
            Float[] fArr2 = new Float[fArr.length];
            while (i < fArr.length) {
                fArr2[i] = Float.valueOf(fArr[i]);
                i++;
            }
            map5.put(str, fArr2);
        } else if (cls == double[].class) {
            Map<String, Object> map6 = this.mValues;
            double[] dArr = (double[]) obj;
            C2847cWbN6pumKk cwbn6pumkk6 = C2847cWbN6pumKk.Wja3o2vx62;
            Double[] dArr2 = new Double[dArr.length];
            while (i < dArr.length) {
                dArr2[i] = Double.valueOf(dArr[i]);
                i++;
            }
            map6.put(str, dArr2);
        } else {
            throw new IllegalArgumentException("Key " + str + "has invalid type " + cls);
        }
    }

    public final void eyd3OXAZgV(HashMap hashMap) {
        for (Map.Entry entry : hashMap.entrySet()) {
            Wja3o2vx62(entry.getValue(), (String) entry.getKey());
        }
    }
}
