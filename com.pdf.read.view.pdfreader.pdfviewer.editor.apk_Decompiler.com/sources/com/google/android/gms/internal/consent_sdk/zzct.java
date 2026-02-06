package com.google.android.gms.internal.consent_sdk;

public final class zzct {
    private static Boolean zza;

    private zzct() {
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:6|7|8|10|11) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x0014 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void zza(android.webkit.WebView r3, java.lang.String r4) {
        /*
            java.lang.Class<com.google.android.gms.internal.consent_sdk.zzct> r0 = com.google.android.gms.internal.consent_sdk.zzct.class
            monitor-enter(r0)
            java.lang.Boolean r1 = zza     // Catch:{ all -> 0x0012 }
            r2 = 0
            if (r1 != 0) goto L_0x0018
            java.lang.String r1 = "(function(){})()"
            r3.evaluateJavascript(r1, r2)     // Catch:{ IllegalStateException -> 0x0014 }
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ IllegalStateException -> 0x0014 }
            zza = r1     // Catch:{ IllegalStateException -> 0x0014 }
            goto L_0x0018
        L_0x0012:
            r3 = move-exception
            goto L_0x002f
        L_0x0014:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0012 }
            zza = r1     // Catch:{ all -> 0x0012 }
        L_0x0018:
            java.lang.Boolean r1 = zza     // Catch:{ all -> 0x0012 }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0012 }
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x0025
            r3.evaluateJavascript(r4, r2)
            return
        L_0x0025:
            java.lang.String r0 = "javascript:"
            java.lang.String r4 = r0.concat(r4)
            r3.loadUrl(r4)
            return
        L_0x002f:
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.consent_sdk.zzct.zza(android.webkit.WebView, java.lang.String):void");
    }
}
