package oOOO0O0O.oooOO0;

import java.util.Arrays;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.oooOO0.R7N8DF4OVS  reason: case insensitive filesystem */
public class C4879R7N8DF4OVS {
    public final String HISPj7KHQ7;
    public final String Wja3o2vx62;

    public C4879R7N8DF4OVS(String str, String str2) {
        if (Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            this.HISPj7KHQ7 = str;
            if (Pattern.matches("[-_0-9a-zA-Z:]+", str2)) {
                this.Wja3o2vx62 = str2;
                return;
            }
            throw new IllegalArgumentException("String 'homeNamespaceId' does not match pattern");
        }
        throw new IllegalArgumentException("String 'rootNamespaceId' does not match pattern");
    }

    public String HISPj7KHQ7() {
        return C4876BsUTWEAMAI.Wja3o2vx62.eyd3OXAZgV(this, true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0024, code lost:
        r2 = r4.Wja3o2vx62;
        r5 = r5.Wja3o2vx62;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            r1 = 0
            if (r5 != 0) goto L_0x0008
            return r1
        L_0x0008:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class r3 = r4.getClass()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0033
            oOOO0O0O.oooOO0.R7N8DF4OVS r5 = (oOOO0O0O.oooOO0.C4879R7N8DF4OVS) r5
            java.lang.String r2 = r4.HISPj7KHQ7
            java.lang.String r3 = r5.HISPj7KHQ7
            if (r2 == r3) goto L_0x0024
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0031
        L_0x0024:
            java.lang.String r2 = r4.Wja3o2vx62
            java.lang.String r5 = r5.Wja3o2vx62
            if (r2 == r5) goto L_0x0032
            boolean r5 = r2.equals(r5)
            if (r5 == 0) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r0 = r1
        L_0x0032:
            return r0
        L_0x0033:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oooOO0.C4879R7N8DF4OVS.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, this.Wja3o2vx62});
    }

    public String toString() {
        return C4876BsUTWEAMAI.Wja3o2vx62.eyd3OXAZgV(this, false);
    }
}
