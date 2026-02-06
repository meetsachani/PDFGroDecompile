package com.mbridge.msdk.mbnative.controller;

import android.app.Activity;
import android.content.Context;
import android.view.View;

public class f {
    public static View a(Context context, View view) {
        View a = a(context);
        return a != null ? a : a(view);
    }

    private static View a(Context context) {
        if (context != null && (context instanceof Activity)) {
            return ((Activity) context).getWindow().getDecorView().findViewById(16908290);
        }
        return null;
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0009 */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x000f A[Catch:{ all -> 0x001b }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0010 A[Catch:{ all -> 0x001b }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static android.view.View a(android.view.View r2) {
        /*
            r0 = 0
            if (r2 != 0) goto L_0x0004
            return r0
        L_0x0004:
            int r1 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7     // Catch:{ all -> 0x0009 }
            r2.isAttachedToWindow()     // Catch:{ all -> 0x0009 }
        L_0x0009:
            android.view.View r2 = r2.getRootView()     // Catch:{ all -> 0x001b }
            if (r2 != 0) goto L_0x0010
            return r0
        L_0x0010:
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r2.findViewById(r1)     // Catch:{ all -> 0x001b }
            if (r0 == 0) goto L_0x001a
            r2 = r0
        L_0x001a:
            return r2
        L_0x001b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.f.a(android.view.View):android.view.View");
    }
}
