package com.apm.insight.i;

import android.content.Context;
import android.text.TextUtils;
import java.util.UUID;

public class a {
    private static volatile UUID a = null;

    /* renamed from: b  reason: collision with root package name */
    private static String f3191b = "";

    /* JADX WARNING: Can't wrap try/catch for region: R(4:(2:11|12)|(3:16|17|18)(1:19)|20|21) */
    /* JADX WARNING: Can't wrap try/catch for region: R(5:4|5|(2:7|(1:9)(5:11|12|(3:16|17|18)(1:19)|20|21))|22|23) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x0042 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:22:0x004f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private a(android.content.Context r3) {
        /*
            r2 = this;
            r2.<init>()
            java.util.UUID r0 = a
            if (r0 != 0) goto L_0x0053
            java.lang.Class<com.apm.insight.i.a> r0 = com.apm.insight.i.a.class
            monitor-enter(r0)
            java.util.UUID r1 = a     // Catch:{ all -> 0x001f }
            if (r1 != 0) goto L_0x004f
            com.apm.insight.runtime.o r1 = com.apm.insight.runtime.o.a()     // Catch:{ all -> 0x001f }
            java.lang.String r1 = r1.c()     // Catch:{ all -> 0x001f }
            if (r1 == 0) goto L_0x0021
            java.util.UUID r3 = java.util.UUID.fromString(r1)     // Catch:{ all -> 0x001f }
            a = r3     // Catch:{ all -> 0x001f }
            goto L_0x004f
        L_0x001f:
            r3 = move-exception
            goto L_0x0051
        L_0x0021:
            android.content.ContentResolver r3 = r3.getContentResolver()     // Catch:{ all -> 0x002c }
            java.lang.String r1 = "android_id"
            java.lang.String r3 = android.provider.Settings.Secure.getString(r3, r1)     // Catch:{ all -> 0x002c }
            goto L_0x002d
        L_0x002c:
            r3 = 0
        L_0x002d:
            if (r3 == 0) goto L_0x003c
            java.lang.String r1 = "utf8"
            byte[] r3 = r3.getBytes(r1)     // Catch:{ all -> 0x0042 }
            java.util.UUID r3 = java.util.UUID.nameUUIDFromBytes(r3)     // Catch:{ all -> 0x0042 }
            a = r3     // Catch:{ all -> 0x0042 }
            goto L_0x0042
        L_0x003c:
            java.util.UUID r3 = java.util.UUID.randomUUID()     // Catch:{ all -> 0x0042 }
            a = r3     // Catch:{ all -> 0x0042 }
        L_0x0042:
            com.apm.insight.runtime.o r3 = com.apm.insight.runtime.o.a()     // Catch:{ all -> 0x004f }
            java.util.UUID r1 = a     // Catch:{ all -> 0x004f }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x004f }
            r3.b((java.lang.String) r1)     // Catch:{ all -> 0x004f }
        L_0x004f:
            monitor-exit(r0)     // Catch:{ all -> 0x001f }
            return
        L_0x0051:
            monitor-exit(r0)     // Catch:{ all -> 0x001f }
            throw r3
        L_0x0053:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.i.a.<init>(android.content.Context):void");
    }

    public static synchronized String a(Context context) {
        String str;
        synchronized (a.class) {
            try {
                if (TextUtils.isEmpty(f3191b)) {
                    new a(context);
                    UUID uuid = a;
                    if (uuid != null) {
                        f3191b = uuid.toString();
                    }
                }
                str = f3191b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
