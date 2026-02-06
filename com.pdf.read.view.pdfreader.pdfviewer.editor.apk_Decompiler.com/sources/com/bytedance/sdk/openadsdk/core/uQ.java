package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Is.EM;
import com.bytedance.sdk.openadsdk.core.settings.VH;
import com.bytedance.sdk.openadsdk.core.settings.rJU;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.sWS.Eq.Eq;
import com.bytedance.sdk.openadsdk.sWS.Eq.vDE;
import java.lang.reflect.Method;

public class uQ {
    private static int Eq = -1;
    private static volatile Context Is;
    private static volatile ySz<com.bytedance.sdk.openadsdk.EM.Is> vDE;

    public static class Is {
        private static volatile Application Is;

        static {
            try {
                Object vDE = vDE();
                Is = (Application) vDE.getClass().getMethod("getApplication", (Class[]) null).invoke(vDE, (Object[]) null);
            } catch (Throwable th) {
                ySz.Is("MyApplication", "application get failed", th);
            }
        }

        @Nullable
        public static Application Is() {
            return Is;
        }

        private static Object vDE() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", (Class[]) null);
                method.setAccessible(true);
                return method.invoke((Object) null, (Object[]) null);
            } catch (Throwable th) {
                ySz.Is("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }

    public static rJU EM() {
        return vZ.eC();
    }

    public static ySz<com.bytedance.sdk.openadsdk.EM.Is> Eq() {
        if (vDE == null) {
            synchronized (uQ.class) {
                try {
                    if (vDE == null) {
                        vDE = new feP(Is);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vDE;
    }

    public static Context Is() {
        if (Is == null) {
            vDE((Context) null);
        }
        return Is;
    }

    public static vDE eV() {
        return !VH.Is() ? Eq.Is() : EM.Is();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:4|5|(1:(2:8|(1:10))(3:15|16|(1:18)))|19|20|21) */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001b, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0024 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void vDE(android.content.Context r2) {
        /*
            android.content.Context r0 = Is
            if (r0 != 0) goto L_0x0028
            java.lang.Class<com.bytedance.sdk.openadsdk.core.uQ> r0 = com.bytedance.sdk.openadsdk.core.uQ.class
            monitor-enter(r0)
            android.content.Context r1 = Is     // Catch:{ all -> 0x0018 }
            if (r1 != 0) goto L_0x0024
            if (r2 == 0) goto L_0x001c
            Is = r2     // Catch:{ all -> 0x0018 }
            android.content.Context r2 = r2.getApplicationContext()     // Catch:{ all -> 0x0018 }
            if (r2 == 0) goto L_0x001a
            Is = r2     // Catch:{ all -> 0x0018 }
            goto L_0x001a
        L_0x0018:
            r2 = move-exception
            goto L_0x0026
        L_0x001a:
            monitor-exit(r0)     // Catch:{ all -> 0x0018 }
            return
        L_0x001c:
            android.app.Application r2 = com.bytedance.sdk.openadsdk.core.uQ.Is.Is()     // Catch:{ all -> 0x0024 }
            if (r2 == 0) goto L_0x0024
            Is = r2     // Catch:{ all -> 0x0024 }
        L_0x0024:
            monitor-exit(r0)     // Catch:{ all -> 0x0018 }
            return
        L_0x0026:
            monitor-exit(r0)
            throw r2
        L_0x0028:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.uQ.vDE(android.content.Context):void");
    }

    public static Context Is(Context context) {
        if (context == null) {
            context = Is();
        }
        if (context instanceof Application) {
            return context;
        }
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public static int vDE() {
        Context Is2;
        if (Eq < 0 && (Is2 = Is()) != null) {
            Eq = ViewConfiguration.get(Is2).getScaledTouchSlop();
        }
        return Eq;
    }
}
