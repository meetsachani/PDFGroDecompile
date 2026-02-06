package oOOO0O0O.OoooO;

import com.ironsource.d9;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: oOOO0O0O.OoooO.R7N8DF4OVS  reason: case insensitive filesystem */
public class C0657R7N8DF4OVS implements Iterable {
    private C0659eyd3OXAZgV mEnd;
    private final WeakHashMap<C0654BsUTWEAMAI, Boolean> mIterators = new WeakHashMap<>();
    private int mSize = 0;
    public C0659eyd3OXAZgV o0000OO0;

    public final C0659eyd3OXAZgV BsUTWEAMAI() {
        return this.mEnd;
    }

    public final C0655DxDJysLV5r DxDJysLV5r() {
        C0655DxDJysLV5r dxDJysLV5r = new C0655DxDJysLV5r(this);
        this.mIterators.put(dxDJysLV5r, Boolean.FALSE);
        return dxDJysLV5r;
    }

    public final C0658Wja3o2vx62 HISPj7KHQ7() {
        C0658Wja3o2vx62 wja3o2vx62 = new C0658Wja3o2vx62(this.mEnd, this.o0000OO0, 1);
        this.mIterators.put(wja3o2vx62, Boolean.FALSE);
        return wja3o2vx62;
    }

    public final C0659eyd3OXAZgV R7N8DF4OVS(Object obj, Object obj2) {
        C0659eyd3OXAZgV eyd3oxazgv = new C0659eyd3OXAZgV(obj, obj2);
        this.mSize++;
        C0659eyd3OXAZgV eyd3oxazgv2 = this.mEnd;
        if (eyd3oxazgv2 == null) {
            this.o0000OO0 = eyd3oxazgv;
            this.mEnd = eyd3oxazgv;
            return eyd3oxazgv;
        }
        eyd3oxazgv2.o0000OOO = eyd3oxazgv;
        eyd3oxazgv.o0000OOo = eyd3oxazgv2;
        this.mEnd = eyd3oxazgv;
        return eyd3oxazgv;
    }

    public Object SJowARcXwM(Object obj) {
        C0659eyd3OXAZgV Wja3o2vx62 = Wja3o2vx62(obj);
        if (Wja3o2vx62 == null) {
            return null;
        }
        this.mSize--;
        if (!this.mIterators.isEmpty()) {
            for (C0654BsUTWEAMAI HISPj7KHQ7 : this.mIterators.keySet()) {
                HISPj7KHQ7.HISPj7KHQ7(Wja3o2vx62);
            }
        }
        C0659eyd3OXAZgV eyd3oxazgv = Wja3o2vx62.o0000OOo;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.o0000OOO = Wja3o2vx62.o0000OOO;
        } else {
            this.o0000OO0 = Wja3o2vx62.o0000OOO;
        }
        C0659eyd3OXAZgV eyd3oxazgv2 = Wja3o2vx62.o0000OOO;
        if (eyd3oxazgv2 != null) {
            eyd3oxazgv2.o0000OOo = eyd3oxazgv;
        } else {
            this.mEnd = eyd3oxazgv;
        }
        Wja3o2vx62.o0000OOO = null;
        Wja3o2vx62.o0000OOo = null;
        return Wja3o2vx62.o0000OO;
    }

    public C0659eyd3OXAZgV Wja3o2vx62(Object obj) {
        C0659eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
        while (eyd3oxazgv != null && !eyd3oxazgv.o0000OO0.equals(obj)) {
            eyd3oxazgv = eyd3oxazgv.o0000OOO;
        }
        return eyd3oxazgv;
    }

    public Object cWbN6pumKk(Object obj, Object obj2) {
        C0659eyd3OXAZgV Wja3o2vx62 = Wja3o2vx62(obj);
        if (Wja3o2vx62 != null) {
            return Wja3o2vx62.o0000OO;
        }
        R7N8DF4OVS(obj, obj2);
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0048, code lost:
        if (r3.hasNext() != false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0050, code lost:
        if (((oOOO0O0O.OoooO.C0658Wja3o2vx62) r7).hasNext() != false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r7 instanceof oOOO0O0O.OoooO.C0657R7N8DF4OVS
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            oOOO0O0O.OoooO.R7N8DF4OVS r7 = (oOOO0O0O.OoooO.C0657R7N8DF4OVS) r7
            int r1 = r6.mSize
            int r3 = r7.mSize
            if (r1 == r3) goto L_0x0013
            return r2
        L_0x0013:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L_0x001b:
            r3 = r1
            oOOO0O0O.OoooO.Wja3o2vx62 r3 = (oOOO0O0O.OoooO.C0658Wja3o2vx62) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0044
            r4 = r7
            oOOO0O0O.OoooO.Wja3o2vx62 r4 = (oOOO0O0O.OoooO.C0658Wja3o2vx62) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0044
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L_0x003b
            if (r4 != 0) goto L_0x0043
        L_0x003b:
            if (r3 == 0) goto L_0x001b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x001b
        L_0x0043:
            return r2
        L_0x0044:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L_0x0053
            oOOO0O0O.OoooO.Wja3o2vx62 r7 = (oOOO0O0O.OoooO.C0658Wja3o2vx62) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L_0x0053
            goto L_0x0054
        L_0x0053:
            r0 = r2
        L_0x0054:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO.C0657R7N8DF4OVS.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it2 = iterator();
        int i = 0;
        while (true) {
            C0658Wja3o2vx62 wja3o2vx62 = (C0658Wja3o2vx62) it2;
            if (!wja3o2vx62.hasNext()) {
                return i;
            }
            i += ((Map.Entry) wja3o2vx62.next()).hashCode();
        }
    }

    public final Iterator iterator() {
        C0658Wja3o2vx62 wja3o2vx62 = new C0658Wja3o2vx62(this.o0000OO0, this.mEnd, 0);
        this.mIterators.put(wja3o2vx62, Boolean.FALSE);
        return wja3o2vx62;
    }

    public final int size() {
        return this.mSize;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(d9.i.d);
        Iterator it2 = iterator();
        while (true) {
            C0658Wja3o2vx62 wja3o2vx62 = (C0658Wja3o2vx62) it2;
            if (wja3o2vx62.hasNext()) {
                sb.append(((Map.Entry) wja3o2vx62.next()).toString());
                if (wja3o2vx62.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append(d9.i.e);
                return sb.toString();
            }
        }
    }
}
