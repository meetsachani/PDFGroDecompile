package oOOO0O0O.oO00ooOo;

import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.oO00ooOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7616eyd3OXAZgV {
    private static final IdentityHashMap<C7614Wja3o2vx62, Object> EMPTY_MAP;
    public static final C7616eyd3OXAZgV HISPj7KHQ7;
    /* access modifiers changed from: private */
    public final IdentityHashMap<C7614Wja3o2vx62, Object> data;

    static {
        IdentityHashMap<C7614Wja3o2vx62, Object> identityHashMap = new IdentityHashMap<>();
        EMPTY_MAP = identityHashMap;
        HISPj7KHQ7 = new C7616eyd3OXAZgV(identityHashMap);
    }

    public C7616eyd3OXAZgV(IdentityHashMap identityHashMap) {
        this.data = identityHashMap;
    }

    public final Object Wja3o2vx62(C7614Wja3o2vx62 wja3o2vx62) {
        return this.data.get(wja3o2vx62);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0031  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L_0x0004
            return r0
        L_0x0004:
            r1 = 0
            if (r7 == 0) goto L_0x005a
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<oOOO0O0O.oO00ooOo.eyd3OXAZgV> r3 = oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV.class
            if (r3 == r2) goto L_0x0010
            goto L_0x005a
        L_0x0010:
            oOOO0O0O.oO00ooOo.eyd3OXAZgV r7 = (oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV) r7
            java.util.IdentityHashMap<oOOO0O0O.oO00ooOo.Wja3o2vx62, java.lang.Object> r2 = r6.data
            int r2 = r2.size()
            java.util.IdentityHashMap<oOOO0O0O.oO00ooOo.Wja3o2vx62, java.lang.Object> r3 = r7.data
            int r3 = r3.size()
            if (r2 == r3) goto L_0x0021
            return r1
        L_0x0021:
            java.util.IdentityHashMap<oOOO0O0O.oO00ooOo.Wja3o2vx62, java.lang.Object> r2 = r6.data
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x002b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0059
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.util.IdentityHashMap<oOOO0O0O.oO00ooOo.Wja3o2vx62, java.lang.Object> r4 = r7.data
            java.lang.Object r5 = r3.getKey()
            boolean r4 = r4.containsKey(r5)
            if (r4 != 0) goto L_0x0044
            return r1
        L_0x0044:
            java.lang.Object r4 = r3.getValue()
            java.util.IdentityHashMap<oOOO0O0O.oO00ooOo.Wja3o2vx62, java.lang.Object> r5 = r7.data
            java.lang.Object r3 = r3.getKey()
            java.lang.Object r3 = r5.get(r3)
            boolean r3 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOo00(r4, r3)
            if (r3 != 0) goto L_0x002b
            return r1
        L_0x0059:
            return r0
        L_0x005a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i = 0;
        for (Map.Entry next : this.data.entrySet()) {
            i += Arrays.hashCode(new Object[]{next.getKey(), next.getValue()});
        }
        return i;
    }

    public final String toString() {
        return this.data.toString();
    }
}
