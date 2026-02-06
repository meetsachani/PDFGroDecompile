package oOOO0O0O.oOOO00oO;

import java.security.AccessControlException;

public abstract class cWbN6pumKk {
    private static final ThreadLocal threadProperties = new ThreadLocal();

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0019, code lost:
        r0 = (java.lang.String) r0.get(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String HISPj7KHQ7(java.lang.String r2) {
        /*
            oOOO0O0O.oOO0O0o.eyd3OXAZgV r0 = new oOOO0O0O.oOO0O0o.eyd3OXAZgV
            r1 = 3
            r0.<init>(r2, r1)
            java.lang.Object r0 = java.security.AccessController.doPrivileged(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x000f
            return r0
        L_0x000f:
            java.lang.ThreadLocal r0 = threadProperties
            java.lang.Object r0 = r0.get()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L_0x0022
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x0022
            return r0
        L_0x0022:
            oOOO0O0O.oOO0O0o.eyd3OXAZgV r0 = new oOOO0O0O.oOO0O0o.eyd3OXAZgV
            r1 = 4
            r0.<init>(r2, r1)
            java.lang.Object r2 = java.security.AccessController.doPrivileged(r0)
            java.lang.String r2 = (java.lang.String) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOO00oO.cWbN6pumKk.HISPj7KHQ7(java.lang.String):java.lang.String");
    }

    public static boolean Wja3o2vx62(String str) {
        try {
            String HISPj7KHQ7 = HISPj7KHQ7(str);
            if (HISPj7KHQ7 == null) {
                return false;
            }
            if (HISPj7KHQ7.length() != 4) {
                return false;
            }
            if (HISPj7KHQ7.charAt(0) != 't' && HISPj7KHQ7.charAt(0) != 'T') {
                return false;
            }
            if (HISPj7KHQ7.charAt(1) != 'r' && HISPj7KHQ7.charAt(1) != 'R') {
                return false;
            }
            if (HISPj7KHQ7.charAt(2) == 'u' || HISPj7KHQ7.charAt(2) == 'U') {
                return HISPj7KHQ7.charAt(3) == 'e' || HISPj7KHQ7.charAt(3) == 'E';
            }
            return false;
        } catch (AccessControlException unused) {
            return false;
        }
    }
}
