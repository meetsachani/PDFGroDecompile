package oOOO0O0O.o00oo;

import com.ironsource.d9;
import java.util.Map;

/* renamed from: oOOO0O0O.o00oo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3212BsUTWEAMAI implements Map.Entry {
    public C3212BsUTWEAMAI o0000OO;
    public C3212BsUTWEAMAI o0000OO0;
    public C3212BsUTWEAMAI o0000OOO;
    public C3212BsUTWEAMAI o0000OOo;
    public final Object o0000Oo;
    public C3212BsUTWEAMAI o0000Oo0;
    public final int o0000OoO;
    public Object o0000o0;
    public int o0000o0O;

    public C3212BsUTWEAMAI() {
        this.o0000Oo = null;
        this.o0000OoO = -1;
        this.o0000Oo0 = this;
        this.o0000OOo = this;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 == 0) goto L_0x0032
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r0 = r3.o0000Oo
            if (r0 != 0) goto L_0x0012
            java.lang.Object r0 = r4.getKey()
            if (r0 != 0) goto L_0x0032
            goto L_0x001c
        L_0x0012:
            java.lang.Object r2 = r4.getKey()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0032
        L_0x001c:
            java.lang.Object r0 = r3.o0000o0
            if (r0 != 0) goto L_0x0027
            java.lang.Object r4 = r4.getValue()
            if (r4 != 0) goto L_0x0032
            goto L_0x0031
        L_0x0027:
            java.lang.Object r4 = r4.getValue()
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x0032
        L_0x0031:
            r1 = 1
        L_0x0032:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oo.C3212BsUTWEAMAI.equals(java.lang.Object):boolean");
    }

    public final Object getKey() {
        return this.o0000Oo;
    }

    public final Object getValue() {
        return this.o0000o0;
    }

    public final int hashCode() {
        int i = 0;
        Object obj = this.o0000Oo;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.o0000o0;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        return i ^ hashCode;
    }

    public final Object setValue(Object obj) {
        Object obj2 = this.o0000o0;
        this.o0000o0 = obj;
        return obj2;
    }

    public final String toString() {
        return this.o0000Oo + d9.i.f4696b + this.o0000o0;
    }

    public C3212BsUTWEAMAI(C3212BsUTWEAMAI bsUTWEAMAI, Object obj, int i, C3212BsUTWEAMAI bsUTWEAMAI2, C3212BsUTWEAMAI bsUTWEAMAI3) {
        this.o0000OO0 = bsUTWEAMAI;
        this.o0000Oo = obj;
        this.o0000OoO = i;
        this.o0000o0O = 1;
        this.o0000OOo = bsUTWEAMAI2;
        this.o0000Oo0 = bsUTWEAMAI3;
        bsUTWEAMAI3.o0000OOo = this;
        bsUTWEAMAI2.o0000Oo0 = this;
    }
}
