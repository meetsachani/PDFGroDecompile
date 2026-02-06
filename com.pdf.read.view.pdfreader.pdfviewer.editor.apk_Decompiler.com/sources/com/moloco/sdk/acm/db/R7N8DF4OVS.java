package com.moloco.sdk.acm.db;

import java.util.concurrent.Callable;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;

public final class R7N8DF4OVS implements Callable, C7867SJowARcXwM {
    public final Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ R7N8DF4OVS(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public Object apply(Object obj) {
        return this.o0000OO;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object call() {
        /*
            r5 = this;
            int r0 = r5.o0000OO0
            switch(r0) {
                case 0: goto L_0x00a2;
                case 1: goto L_0x0098;
                case 2: goto L_0x008f;
                case 3: goto L_0x0058;
                case 4: goto L_0x0044;
                case 5: goto L_0x003f;
                case 6: goto L_0x0008;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r5.o0000OO
            return r0
        L_0x0008:
            java.lang.Object r0 = r5.o0000OO
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r0 = (oOOO0O0O.o0O0oOOO.BsUTWEAMAI) r0
            monitor-enter(r0)
            java.lang.Object r1 = r5.o0000OO     // Catch:{ all -> 0x0019 }
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r1 = (oOOO0O0O.o0O0oOOO.BsUTWEAMAI) r1     // Catch:{ all -> 0x0019 }
            java.io.Writer r1 = r1.k     // Catch:{ all -> 0x0019 }
            if (r1 != 0) goto L_0x001b
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            goto L_0x003b
        L_0x0019:
            r1 = move-exception
            goto L_0x003d
        L_0x001b:
            java.lang.Object r1 = r5.o0000OO     // Catch:{ all -> 0x0019 }
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r1 = (oOOO0O0O.o0O0oOOO.BsUTWEAMAI) r1     // Catch:{ all -> 0x0019 }
            r1.o0OOO0o()     // Catch:{ all -> 0x0019 }
            java.lang.Object r1 = r5.o0000OO     // Catch:{ all -> 0x0019 }
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r1 = (oOOO0O0O.o0O0oOOO.BsUTWEAMAI) r1     // Catch:{ all -> 0x0019 }
            boolean r1 = r1.o00ooo()     // Catch:{ all -> 0x0019 }
            if (r1 == 0) goto L_0x003a
            java.lang.Object r1 = r5.o0000OO     // Catch:{ all -> 0x0019 }
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r1 = (oOOO0O0O.o0O0oOOO.BsUTWEAMAI) r1     // Catch:{ all -> 0x0019 }
            r1.OoooOoO()     // Catch:{ all -> 0x0019 }
            java.lang.Object r1 = r5.o0000OO     // Catch:{ all -> 0x0019 }
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r1 = (oOOO0O0O.o0O0oOOO.BsUTWEAMAI) r1     // Catch:{ all -> 0x0019 }
            r1.m = 0     // Catch:{ all -> 0x0019 }
        L_0x003a:
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
        L_0x003b:
            r0 = 0
            return r0
        L_0x003d:
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            throw r1
        L_0x003f:
            java.lang.Object r0 = r5.o0000OO
            com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo r0 = (com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo) r0
            return r0
        L_0x0044:
            java.lang.Object r0 = r5.o0000OO
            com.box.androidsdk.content.requests.BoxRequest r0 = (com.box.androidsdk.content.requests.BoxRequest) r0
            r1 = 0
            com.box.androidsdk.content.models.BoxObject r2 = r0.f()     // Catch:{ Exception -> 0x0051 }
            r4 = r2
            r2 = r1
            r1 = r4
            goto L_0x0052
        L_0x0051:
            r2 = move-exception
        L_0x0052:
            com.box.androidsdk.content.requests.BoxResponse r3 = new com.box.androidsdk.content.requests.BoxResponse
            r3.<init>(r1, r2, r0)
            return r3
        L_0x0058:
            java.lang.Object r0 = r5.o0000OO
            oOOO0O0O.o0O00.BsUTWEAMAI r0 = (oOOO0O0O.o0O00.BsUTWEAMAI) r0
            monitor-enter(r0)
            java.lang.Object r1 = r5.o0000OO     // Catch:{ all -> 0x0069 }
            oOOO0O0O.o0O00.BsUTWEAMAI r1 = (oOOO0O0O.o0O00.BsUTWEAMAI) r1     // Catch:{ all -> 0x0069 }
            java.io.Writer r1 = r1.journalWriter     // Catch:{ all -> 0x0069 }
            if (r1 != 0) goto L_0x006b
            monitor-exit(r0)     // Catch:{ all -> 0x0069 }
            goto L_0x008b
        L_0x0069:
            r1 = move-exception
            goto L_0x008d
        L_0x006b:
            java.lang.Object r1 = r5.o0000OO     // Catch:{ all -> 0x0069 }
            oOOO0O0O.o0O00.BsUTWEAMAI r1 = (oOOO0O0O.o0O00.BsUTWEAMAI) r1     // Catch:{ all -> 0x0069 }
            r1.OoooOoO()     // Catch:{ all -> 0x0069 }
            java.lang.Object r1 = r5.o0000OO     // Catch:{ all -> 0x0069 }
            oOOO0O0O.o0O00.BsUTWEAMAI r1 = (oOOO0O0O.o0O00.BsUTWEAMAI) r1     // Catch:{ all -> 0x0069 }
            boolean r1 = r1.OooOoOO()     // Catch:{ all -> 0x0069 }
            if (r1 == 0) goto L_0x008a
            java.lang.Object r1 = r5.o0000OO     // Catch:{ all -> 0x0069 }
            oOOO0O0O.o0O00.BsUTWEAMAI r1 = (oOOO0O0O.o0O00.BsUTWEAMAI) r1     // Catch:{ all -> 0x0069 }
            r1.OoooO00()     // Catch:{ all -> 0x0069 }
            java.lang.Object r1 = r5.o0000OO     // Catch:{ all -> 0x0069 }
            oOOO0O0O.o0O00.BsUTWEAMAI r1 = (oOOO0O0O.o0O00.BsUTWEAMAI) r1     // Catch:{ all -> 0x0069 }
            r1.redundantOpCount = 0     // Catch:{ all -> 0x0069 }
        L_0x008a:
            monitor-exit(r0)     // Catch:{ all -> 0x0069 }
        L_0x008b:
            r0 = 0
            return r0
        L_0x008d:
            monitor-exit(r0)     // Catch:{ all -> 0x0069 }
            throw r1
        L_0x008f:
            java.lang.Object r0 = r5.o0000OO
            oOOO0O0O.o00ooO0O.OooOoOO r0 = (oOOO0O0O.o00ooO0O.C3349OooOoOO) r0
            r0.HISPj7KHQ7()
            r0 = 0
            return r0
        L_0x0098:
            oOOO0O0O.o00o00o.OooO0o0 r0 = new oOOO0O0O.o00o00o.OooO0o0
            java.lang.Object r1 = r5.o0000OO
            org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface r1 = (org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface) r1
            r0.<init>(r1)
            return r0
        L_0x00a2:
            java.lang.Object r0 = r5.o0000OO
            com.moloco.sdk.acm.db.SJowARcXwM r0 = (com.moloco.sdk.acm.db.SJowARcXwM) r0
            com.moloco.sdk.acm.db.BsUTWEAMAI r1 = r0.DxDJysLV5r
            oOOO0O0O.o00Ooo0o.OooO00o r2 = r1.HISPj7KHQ7()
            androidx.room.BsUTWEAMAI r0 = r0.HISPj7KHQ7
            r0.R7N8DF4OVS()
            r2.OooO()     // Catch:{ all -> 0x00c0 }
            r0.OooOo0()     // Catch:{ all -> 0x00c0 }
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00c0 }
            r0.OooO00o()
            r1.DxDJysLV5r(r2)
            return r3
        L_0x00c0:
            r3 = move-exception
            r0.OooO00o()
            r1.DxDJysLV5r(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.db.R7N8DF4OVS.call():java.lang.Object");
    }
}
