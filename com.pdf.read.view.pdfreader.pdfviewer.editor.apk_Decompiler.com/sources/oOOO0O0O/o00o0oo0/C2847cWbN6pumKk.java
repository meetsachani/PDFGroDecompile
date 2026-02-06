package oOOO0O0O.o00o0Oo0;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: oOOO0O0O.o00o0Oo0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2847cWbN6pumKk {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("Data");
    public static final C2847cWbN6pumKk Wja3o2vx62 = new C2844R7N8DF4OVS().HISPj7KHQ7();
    public final HashMap HISPj7KHQ7;

    public C2847cWbN6pumKk(C2847cWbN6pumKk cwbn6pumkk) {
        this.HISPj7KHQ7 = new HashMap(cwbn6pumkk.HISPj7KHQ7);
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0058 A[SYNTHETIC, Splitter:B:27:0x0058] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x006d A[SYNTHETIC, Splitter:B:36:0x006d] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:31:0x0062=Splitter:B:31:0x0062, B:16:0x003b=Splitter:B:16:0x003b} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk HISPj7KHQ7(byte[] r7) {
        /*
            java.lang.String r0 = "Error in Data#fromByteArray: "
            int r1 = r7.length
            r2 = 10240(0x2800, float:1.4349E-41)
            if (r1 > r2) goto L_0x0082
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream
            r2.<init>(r7)
            r7 = 0
            java.io.ObjectInputStream r3 = new java.io.ObjectInputStream     // Catch:{ IOException -> 0x004f, ClassNotFoundException -> 0x004a, all -> 0x0046 }
            r3.<init>(r2)     // Catch:{ IOException -> 0x004f, ClassNotFoundException -> 0x004a, all -> 0x0046 }
            int r7 = r3.readInt()     // Catch:{ IOException -> 0x002f, ClassNotFoundException -> 0x002d }
        L_0x001b:
            if (r7 <= 0) goto L_0x0031
            java.lang.String r4 = r3.readUTF()     // Catch:{ IOException -> 0x002f, ClassNotFoundException -> 0x002d }
            java.lang.Object r5 = r3.readObject()     // Catch:{ IOException -> 0x002f, ClassNotFoundException -> 0x002d }
            r1.put(r4, r5)     // Catch:{ IOException -> 0x002f, ClassNotFoundException -> 0x002d }
            int r7 = r7 + -1
            goto L_0x001b
        L_0x002b:
            r7 = move-exception
            goto L_0x006b
        L_0x002d:
            r7 = move-exception
            goto L_0x0051
        L_0x002f:
            r7 = move-exception
            goto L_0x0051
        L_0x0031:
            r3.close()     // Catch:{ IOException -> 0x0035 }
            goto L_0x003b
        L_0x0035:
            r7 = move-exception
            java.lang.String r3 = TAG
            android.util.Log.e(r3, r0, r7)
        L_0x003b:
            r2.close()     // Catch:{ IOException -> 0x003f }
            goto L_0x0065
        L_0x003f:
            r7 = move-exception
            java.lang.String r2 = TAG
            android.util.Log.e(r2, r0, r7)
            goto L_0x0065
        L_0x0046:
            r1 = move-exception
            r3 = r7
            r7 = r1
            goto L_0x006b
        L_0x004a:
            r3 = move-exception
        L_0x004b:
            r6 = r3
            r3 = r7
            r7 = r6
            goto L_0x0051
        L_0x004f:
            r3 = move-exception
            goto L_0x004b
        L_0x0051:
            java.lang.String r4 = TAG     // Catch:{ all -> 0x002b }
            android.util.Log.e(r4, r0, r7)     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x0062
            r3.close()     // Catch:{ IOException -> 0x005c }
            goto L_0x0062
        L_0x005c:
            r7 = move-exception
            java.lang.String r3 = TAG
            android.util.Log.e(r3, r0, r7)
        L_0x0062:
            r2.close()     // Catch:{ IOException -> 0x003f }
        L_0x0065:
            oOOO0O0O.o00o0Oo0.cWbN6pumKk r7 = new oOOO0O0O.o00o0Oo0.cWbN6pumKk
            r7.<init>((java.util.Map) r1)
            return r7
        L_0x006b:
            if (r3 == 0) goto L_0x0077
            r3.close()     // Catch:{ IOException -> 0x0071 }
            goto L_0x0077
        L_0x0071:
            r1 = move-exception
            java.lang.String r3 = TAG
            android.util.Log.e(r3, r0, r1)
        L_0x0077:
            r2.close()     // Catch:{ IOException -> 0x007b }
            goto L_0x0081
        L_0x007b:
            r1 = move-exception
            java.lang.String r2 = TAG
            android.util.Log.e(r2, r0, r1)
        L_0x0081:
            throw r7
        L_0x0082:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data cannot occupy more than 10240 bytes when serialized"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk.HISPj7KHQ7(byte[]):oOOO0O0O.o00o0Oo0.cWbN6pumKk");
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x007a A[SYNTHETIC, Splitter:B:31:0x007a] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0091 A[SYNTHETIC, Splitter:B:41:0x0091] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] eyd3OXAZgV(oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk r5) {
        /*
            java.lang.String r0 = "Error in Data#toByteArray: "
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            r2 = 0
            java.io.ObjectOutputStream r3 = new java.io.ObjectOutputStream     // Catch:{ IOException -> 0x006e }
            r3.<init>(r1)     // Catch:{ IOException -> 0x006e }
            java.util.HashMap r2 = r5.HISPj7KHQ7     // Catch:{ IOException -> 0x0040, all -> 0x003d }
            int r2 = r2.size()     // Catch:{ IOException -> 0x0040, all -> 0x003d }
            r3.writeInt(r2)     // Catch:{ IOException -> 0x0040, all -> 0x003d }
            java.util.HashMap r5 = r5.HISPj7KHQ7     // Catch:{ IOException -> 0x0040, all -> 0x003d }
            java.util.Set r5 = r5.entrySet()     // Catch:{ IOException -> 0x0040, all -> 0x003d }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ IOException -> 0x0040, all -> 0x003d }
        L_0x0020:
            boolean r2 = r5.hasNext()     // Catch:{ IOException -> 0x0040, all -> 0x003d }
            if (r2 == 0) goto L_0x0043
            java.lang.Object r2 = r5.next()     // Catch:{ IOException -> 0x0040, all -> 0x003d }
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch:{ IOException -> 0x0040, all -> 0x003d }
            java.lang.Object r4 = r2.getKey()     // Catch:{ IOException -> 0x0040, all -> 0x003d }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ IOException -> 0x0040, all -> 0x003d }
            r3.writeUTF(r4)     // Catch:{ IOException -> 0x0040, all -> 0x003d }
            java.lang.Object r2 = r2.getValue()     // Catch:{ IOException -> 0x0040, all -> 0x003d }
            r3.writeObject(r2)     // Catch:{ IOException -> 0x0040, all -> 0x003d }
            goto L_0x0020
        L_0x003d:
            r5 = move-exception
            r2 = r3
            goto L_0x008f
        L_0x0040:
            r5 = move-exception
            r2 = r3
            goto L_0x006f
        L_0x0043:
            r3.close()     // Catch:{ IOException -> 0x0047 }
            goto L_0x004d
        L_0x0047:
            r5 = move-exception
            java.lang.String r2 = TAG
            android.util.Log.e(r2, r0, r5)
        L_0x004d:
            r1.close()     // Catch:{ IOException -> 0x0051 }
            goto L_0x0057
        L_0x0051:
            r5 = move-exception
            java.lang.String r2 = TAG
            android.util.Log.e(r2, r0, r5)
        L_0x0057:
            int r5 = r1.size()
            r0 = 10240(0x2800, float:1.4349E-41)
            if (r5 > r0) goto L_0x0064
            byte[] r5 = r1.toByteArray()
            return r5
        L_0x0064:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data cannot occupy more than 10240 bytes when serialized"
            r5.<init>(r0)
            throw r5
        L_0x006c:
            r5 = move-exception
            goto L_0x008f
        L_0x006e:
            r5 = move-exception
        L_0x006f:
            java.lang.String r3 = TAG     // Catch:{ all -> 0x006c }
            android.util.Log.e(r3, r0, r5)     // Catch:{ all -> 0x006c }
            byte[] r5 = r1.toByteArray()     // Catch:{ all -> 0x006c }
            if (r2 == 0) goto L_0x0084
            r2.close()     // Catch:{ IOException -> 0x007e }
            goto L_0x0084
        L_0x007e:
            r2 = move-exception
            java.lang.String r3 = TAG
            android.util.Log.e(r3, r0, r2)
        L_0x0084:
            r1.close()     // Catch:{ IOException -> 0x0088 }
            goto L_0x008e
        L_0x0088:
            r1 = move-exception
            java.lang.String r2 = TAG
            android.util.Log.e(r2, r0, r1)
        L_0x008e:
            return r5
        L_0x008f:
            if (r2 == 0) goto L_0x009b
            r2.close()     // Catch:{ IOException -> 0x0095 }
            goto L_0x009b
        L_0x0095:
            r2 = move-exception
            java.lang.String r3 = TAG
            android.util.Log.e(r3, r0, r2)
        L_0x009b:
            r1.close()     // Catch:{ IOException -> 0x009f }
            goto L_0x00a5
        L_0x009f:
            r1 = move-exception
            java.lang.String r2 = TAG
            android.util.Log.e(r2, r0, r1)
        L_0x00a5:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk.eyd3OXAZgV(oOOO0O0O.o00o0Oo0.cWbN6pumKk):byte[]");
    }

    public final String Wja3o2vx62(String str) {
        Object obj = this.HISPj7KHQ7.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj == null || C2847cWbN6pumKk.class != obj.getClass()) {
            return false;
        }
        HashMap hashMap = this.HISPj7KHQ7;
        Set<String> keySet = hashMap.keySet();
        HashMap hashMap2 = ((C2847cWbN6pumKk) obj).HISPj7KHQ7;
        if (!keySet.equals(hashMap2.keySet())) {
            return false;
        }
        for (String str : keySet) {
            Object obj2 = hashMap.get(str);
            Object obj3 = hashMap2.get(str);
            if (obj2 == null || obj3 == null) {
                if (obj2 == obj3) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
            } else if (!(obj2 instanceof Object[]) || !(obj3 instanceof Object[])) {
                z = obj2.equals(obj3);
                continue;
            } else {
                z = Arrays.deepEquals((Object[]) obj2, (Object[]) obj3);
                continue;
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.HISPj7KHQ7.hashCode() * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Data {");
        HashMap hashMap = this.HISPj7KHQ7;
        if (!hashMap.isEmpty()) {
            for (String str : hashMap.keySet()) {
                sb.append(str);
                sb.append(" : ");
                Object obj = hashMap.get(str);
                if (obj instanceof Object[]) {
                    sb.append(Arrays.toString((Object[]) obj));
                } else {
                    sb.append(obj);
                }
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public C2847cWbN6pumKk(Map map) {
        this.HISPj7KHQ7 = new HashMap(map);
    }
}
