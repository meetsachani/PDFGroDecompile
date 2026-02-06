package oOOO0O0O.oO00O;

import com.ironsource.dc;

/* renamed from: oOOO0O0O.oO00O.OooO  reason: case insensitive filesystem */
public final class C7259OooO {
    private final String className;
    private C7267OooO0oo holderHead;
    private C7267OooO0oo holderTail;
    private boolean omitNullValues;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO00O.OooO0oo, java.lang.Object] */
    public C7259OooO(String str) {
        ? obj = new Object();
        this.holderHead = obj;
        this.holderTail = obj;
        this.className = str;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO00O.OooO0oo, java.lang.Object] */
    public final void HISPj7KHQ7(Object obj, String str) {
        ? obj2 = new Object();
        this.holderTail.Wja3o2vx62 = obj2;
        this.holderTail = obj2;
        obj2.eyd3OXAZgV = obj;
        obj2.HISPj7KHQ7 = str;
    }

    public final String toString() {
        boolean z = this.omitNullValues;
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.className);
        sb.append('{');
        String str = "";
        for (C7267OooO0oo oooO0oo = this.holderHead.Wja3o2vx62; oooO0oo != null; oooO0oo = oooO0oo.Wja3o2vx62) {
            if (!z || oooO0oo.eyd3OXAZgV != null) {
                sb.append(str);
                String str2 = oooO0oo.HISPj7KHQ7;
                if (str2 != null) {
                    sb.append(str2);
                    sb.append(dc.T);
                }
                sb.append(oooO0oo.eyd3OXAZgV);
                str = ", ";
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
