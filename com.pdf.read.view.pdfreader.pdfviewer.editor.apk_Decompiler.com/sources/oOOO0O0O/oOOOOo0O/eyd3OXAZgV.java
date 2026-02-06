package oOOO0O0O.oOOOOo0O;

import java.io.PrintStream;

public abstract class eyd3OXAZgV {
    private static Wja3o2vx62 SECURITY_MANAGER = null;
    private static boolean SECURITY_MANAGER_CREATION_ALREADY_ATTEMPTED = false;

    /* JADX WARNING: type inference failed for: r0v8, types: [java.lang.SecurityManager] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Class HISPj7KHQ7() {
        /*
            oOOO0O0O.oOOOOo0O.Wja3o2vx62 r0 = SECURITY_MANAGER
            r1 = 0
            if (r0 == 0) goto L_0x0006
            goto L_0x0018
        L_0x0006:
            boolean r0 = SECURITY_MANAGER_CREATION_ALREADY_ATTEMPTED
            if (r0 == 0) goto L_0x000c
            r0 = r1
            goto L_0x0018
        L_0x000c:
            oOOO0O0O.oOOOOo0O.Wja3o2vx62 r0 = new oOOO0O0O.oOOOOo0O.Wja3o2vx62     // Catch:{ SecurityException -> 0x0012 }
            r0.<init>()     // Catch:{ SecurityException -> 0x0012 }
            goto L_0x0013
        L_0x0012:
            r0 = r1
        L_0x0013:
            SECURITY_MANAGER = r0
            r2 = 1
            SECURITY_MANAGER_CREATION_ALREADY_ATTEMPTED = r2
        L_0x0018:
            if (r0 != 0) goto L_0x001b
            return r1
        L_0x001b:
            java.lang.Class[] r0 = r0.getClassContext()
            java.lang.Class<oOOO0O0O.oOOOOo0O.eyd3OXAZgV> r1 = oOOO0O0O.oOOOOo0O.eyd3OXAZgV.class
            java.lang.String r1 = r1.getName()
            r2 = 0
        L_0x0026:
            int r3 = r0.length
            if (r2 >= r3) goto L_0x0039
            r3 = r0[r2]
            java.lang.String r3 = r3.getName()
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L_0x0036
            goto L_0x0039
        L_0x0036:
            int r2 = r2 + 1
            goto L_0x0026
        L_0x0039:
            int r1 = r0.length
            if (r2 >= r1) goto L_0x0044
            int r2 = r2 + 2
            int r1 = r0.length
            if (r2 >= r1) goto L_0x0044
            r0 = r0[r2]
            return r0
        L_0x0044:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOOOo0O.eyd3OXAZgV.HISPj7KHQ7():java.lang.Class");
    }

    public static final void Wja3o2vx62(String str) {
        PrintStream printStream = System.err;
        printStream.println("SLF4J: " + str);
    }

    public static final void eyd3OXAZgV(String str, Throwable th) {
        PrintStream printStream = System.err;
        printStream.println(str);
        printStream.println("Reported exception:");
        th.printStackTrace();
    }
}
