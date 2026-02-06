package com.moloco.sdk.internal.services;

import android.content.Context;

/* renamed from: com.moloco.sdk.internal.services.OooO0oo  reason: case insensitive filesystem */
public final class C6901OooO0oo {
    public final Context HISPj7KHQ7;

    public C6901OooO0oo(Context context) {
        this.HISPj7KHQ7 = context;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7() {
        /*
            r5 = this;
            int r0 = oOOO0O0O.o00o00o0.C2756OooO0OO.HISPj7KHQ7
            android.content.pm.PackageInfo r0 = oOOO0O0O.o00o00o.C2747SJowARcXwM.HISPj7KHQ7()
            android.content.Context r1 = r5.HISPj7KHQ7
            if (r0 == 0) goto L_0x000b
            goto L_0x002a
        L_0x000b:
            r0 = 0
            java.lang.String r2 = "android.webkit.WebViewUpdateService"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException -> 0x002a }
            java.lang.String r3 = "getCurrentWebViewPackageName"
            java.lang.reflect.Method r2 = r2.getMethod(r3, r0)     // Catch:{ ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException -> 0x002a }
            java.lang.Object r2 = r2.invoke(r0, r0)     // Catch:{ ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException -> 0x002a }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException -> 0x002a }
            if (r2 != 0) goto L_0x0021
            goto L_0x002a
        L_0x0021:
            android.content.pm.PackageManager r3 = r1.getPackageManager()
            r4 = 0
            android.content.pm.PackageInfo r0 = r3.getPackageInfo(r2, r4)     // Catch:{  }
        L_0x002a:
            if (r0 != 0) goto L_0x003c
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r1 = "No current WebView package exists"
            r0.<init>(r1)
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            return r0
        L_0x003c:
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            java.lang.String r0 = r0.packageName
            int r0 = r1.getApplicationEnabledSetting(r0)
            r1 = 2
            if (r0 == r1) goto L_0x0076
            r1 = 3
            if (r0 == r1) goto L_0x0066
            r1 = 4
            if (r0 == r1) goto L_0x0056
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            goto L_0x0085
        L_0x0056:
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r1 = "WebView component is disabled until used"
            r0.<init>(r1)
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            goto L_0x0085
        L_0x0066:
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r1 = "WebView component is disabled by user"
            r0.<init>(r1)
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            goto L_0x0085
        L_0x0076:
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r1 = "WebView component is disabled by system"
            r0.<init>(r1)
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
        L_0x0085:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.C6901OooO0oo.HISPj7KHQ7():java.lang.Object");
    }
}
