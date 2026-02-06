package oOOO0O0O.oO00OOO;

import com.ironsource.dc;

public final class OooO {
    private final String className;
    private C7291OooO0oo holderHead;
    private C7291OooO0oo holderTail;
    private boolean omitNullValues = false;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO00OOO.OooO0oo, java.lang.Object] */
    public OooO(String str) {
        ? obj = new Object();
        this.holderHead = obj;
        this.holderTail = obj;
        str.getClass();
        this.className = str;
    }

    public final void HISPj7KHQ7(long j, String str) {
        Wja3o2vx62(str, String.valueOf(j));
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO00OOO.OooO0oo, java.lang.Object] */
    public final void Wja3o2vx62(String str, String str2) {
        ? obj = new Object();
        this.holderTail.Wja3o2vx62 = obj;
        this.holderTail = obj;
        obj.eyd3OXAZgV = str2;
        obj.HISPj7KHQ7 = str;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO00OOO.OooO0oo, java.lang.Object] */
    public final void eyd3OXAZgV(String str) {
        ? obj = new Object();
        this.holderTail.Wja3o2vx62 = obj;
        this.holderTail = obj;
        obj.eyd3OXAZgV = str;
    }

    public final String toString() {
        boolean z = this.omitNullValues;
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.className);
        sb.append('{');
        String str = "";
        for (C7291OooO0oo oooO0oo = this.holderHead.Wja3o2vx62; oooO0oo != null; oooO0oo = oooO0oo.Wja3o2vx62) {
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
