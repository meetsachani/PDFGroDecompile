package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5705OooOooO;

public final class Oooo0 implements o0OO00O {
    private static final Oooo0 instance = new Oooo0();

    private Oooo0() {
    }

    public static Oooo0 getInstance() {
        return instance;
    }

    public boolean isSupported(Class<?> cls) {
        return C5705OooOooO.class.isAssignableFrom(cls);
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [java.lang.Class<?>, java.lang.Class] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.o0o00oo0.o0Oo0oo messageInfoFor(java.lang.Class<?> r4) {
        /*
            r3 = this;
            java.lang.Class<com.google.protobuf.OooOooO> r0 = com.google.protobuf.C5705OooOooO.class
            boolean r1 = r0.isAssignableFrom(r4)
            if (r1 == 0) goto L_0x0028
            java.lang.Class r0 = r4.asSubclass(r0)     // Catch:{ Exception -> 0x0017 }
            com.google.protobuf.OooOooO r0 = com.google.protobuf.C5705OooOooO.getDefaultInstance(r0)     // Catch:{ Exception -> 0x0017 }
            java.lang.Object r0 = r0.buildMessageInfo()     // Catch:{ Exception -> 0x0017 }
            oOOO0O0O.o0o00oo0.o0Oo0oo r0 = (oOOO0O0O.o0o00oo0.o0Oo0oo) r0     // Catch:{ Exception -> 0x0017 }
            return r0
        L_0x0017:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r4 = r4.getName()
            java.lang.String r2 = "Unable to get message info for "
            java.lang.String r4 = r2.concat(r4)
            r1.<init>(r4, r0)
            throw r1
        L_0x0028:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.getName()
            java.lang.String r1 = "Unsupported message type: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o00oo0.Oooo0.messageInfoFor(java.lang.Class):oOOO0O0O.o0o00oo0.o0Oo0oo");
    }
}
