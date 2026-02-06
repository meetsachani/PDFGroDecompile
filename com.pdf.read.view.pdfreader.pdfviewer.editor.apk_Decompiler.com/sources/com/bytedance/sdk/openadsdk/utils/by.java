package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.bytedance.sdk.component.Da.Eq.EM;
import com.bytedance.sdk.component.Da.VH;
import com.bytedance.sdk.component.Da.rJU;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.uQ;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

public class by implements Thread.UncaughtExceptionHandler {
    public static volatile boolean Is;
    private String Eq;
    private final Thread.UncaughtExceptionHandler vDE = Thread.getDefaultUncaughtExceptionHandler();

    private by() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        vDE();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|(1:4)|5|7|8|(1:10)|11|12|(3:13|14|16)) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0033 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Eq() {
        /*
            r5 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "a"
            r2 = 0
            java.lang.String r3 = "com.bytedance.sdk.openadsdk.TTC2Proxy"
            java.lang.Class[] r4 = new java.lang.Class[]{r0}     // Catch:{ all -> 0x001c }
            java.lang.reflect.Method r3 = com.bytedance.sdk.component.utils.hi.Is(r3, r1, r4)     // Catch:{ all -> 0x001c }
            if (r3 == 0) goto L_0x001c
            android.content.Context r4 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ all -> 0x001c }
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch:{ all -> 0x001c }
            r3.invoke(r2, r4)     // Catch:{ all -> 0x001c }
        L_0x001c:
            java.lang.String r3 = "com.bytedance.sdk.openadsdk.TTC3Proxy"
            java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch:{ all -> 0x0033 }
            java.lang.reflect.Method r0 = com.bytedance.sdk.component.utils.hi.Is(r3, r1, r0)     // Catch:{ all -> 0x0033 }
            if (r0 == 0) goto L_0x0033
            android.content.Context r1 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ all -> 0x0033 }
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch:{ all -> 0x0033 }
            r0.invoke(r2, r1)     // Catch:{ all -> 0x0033 }
        L_0x0033:
            com.bytedance.sdk.openadsdk.core.settings.rJU r0 = com.bytedance.sdk.openadsdk.core.settings.vZ.eC()     // Catch:{ all -> 0x003a }
            r0.Is()     // Catch:{ all -> 0x003a }
        L_0x003a:
            com.bytedance.sdk.component.adexpress.Is.vDE.vDE.vDE()     // Catch:{ all -> 0x003d }
        L_0x003d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.by.Eq():void");
    }

    public static by Is() {
        return new by();
    }

    private void vDE() {
        Context Is2 = uQ.Is();
        if (Is2 != null) {
            try {
                File file = new File(Is2.getFilesDir(), "TTCache");
                file.mkdirs();
                this.Eq = file.getPath();
            } catch (Throwable unused) {
            }
        }
    }

    public void uncaughtException(Thread thread, Throwable th) {
        Is = true;
        VH.sCrashHappened = true;
        EM.Eq = true;
        boolean z = false;
        rJU.Is(false);
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String stringWriter2 = stringWriter.toString();
            if (stringWriter2 != null) {
                z = stringWriter2.contains(AdSlot.class.getPackage().getName());
            }
        } catch (Throwable unused) {
        }
        if (z) {
            Is(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.vDE;
        if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != this) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: java.io.FileOutputStream} */
    /* JADX WARNING: type inference failed for: r1v4, types: [java.io.FileOutputStream] */
    /* JADX WARNING: type inference failed for: r1v13 */
    /* JADX WARNING: type inference failed for: r12v13, types: [java.io.OutputStream, java.io.FileOutputStream] */
    /* JADX WARNING: type inference failed for: r1v17 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00d1 A[SYNTHETIC, Splitter:B:56:0x00d1] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00d6 A[SYNTHETIC, Splitter:B:60:0x00d6] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00e4 A[SYNTHETIC, Splitter:B:68:0x00e4] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00e9 A[SYNTHETIC, Splitter:B:72:0x00e9] */
    /* JADX WARNING: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Is(java.lang.Thread r12, java.lang.Throwable r13) {
        /*
            r11 = this;
            java.lang.String r12 = "0"
            r13 = 0
            java.lang.String r0 = r11.Eq     // Catch:{ all -> 0x000f }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x0013
            r11.vDE()     // Catch:{ all -> 0x000f }
            goto L_0x0013
        L_0x000f:
            r12 = move-exception
            r1 = r13
            goto L_0x00db
        L_0x0013:
            java.lang.String r0 = r11.Eq     // Catch:{ all -> 0x000f }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x001c
            return
        L_0x001c:
            java.io.File r0 = new java.io.File     // Catch:{ all -> 0x000f }
            java.lang.String r1 = r11.Eq     // Catch:{ all -> 0x000f }
            java.lang.String r2 = "tt_crash_count.properties"
            r0.<init>(r1, r2)     // Catch:{ all -> 0x000f }
            boolean r1 = r0.exists()     // Catch:{ all -> 0x000f }
            java.lang.String r2 = "tt_crash_info"
            java.lang.String r3 = "crash_last_time"
            java.lang.String r4 = "crash_count"
            if (r1 == 0) goto L_0x00b2
            boolean r1 = r0.isFile()     // Catch:{ all -> 0x000f }
            if (r1 == 0) goto L_0x00b2
            boolean r1 = r0.canRead()     // Catch:{ all -> 0x000f }
            if (r1 == 0) goto L_0x00b2
            java.util.Properties r1 = new java.util.Properties     // Catch:{ all -> 0x000f }
            r1.<init>()     // Catch:{ all -> 0x000f }
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ all -> 0x000f }
            r5.<init>(r0)     // Catch:{ all -> 0x000f }
            r1.load(r5)     // Catch:{ all -> 0x0099 }
            java.lang.String r6 = r1.getProperty(r4, r12)     // Catch:{ all -> 0x0099 }
            java.lang.String r12 = r1.getProperty(r3, r12)     // Catch:{ all -> 0x0099 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x0099 }
            int r6 = r6.intValue()     // Catch:{ all -> 0x0099 }
            java.lang.Long r12 = java.lang.Long.valueOf(r12)     // Catch:{ all -> 0x0099 }
            long r7 = r12.longValue()     // Catch:{ all -> 0x0099 }
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0099 }
            long r9 = r9 - r7
            r7 = 300000(0x493e0, double:1.482197E-318)
            int r12 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            r7 = 0
            r8 = 1
            if (r12 >= 0) goto L_0x0073
            int r6 = r6 + r8
            r12 = r7
            goto L_0x0075
        L_0x0073:
            r12 = r8
            r6 = r12
        L_0x0075:
            r9 = 3
            if (r6 < r9) goto L_0x0079
            goto L_0x007a
        L_0x0079:
            r8 = r7
        L_0x007a:
            if (r8 == 0) goto L_0x007d
            goto L_0x007e
        L_0x007d:
            r7 = r6
        L_0x007e:
            if (r8 == 0) goto L_0x0084
            r0.delete()     // Catch:{ all -> 0x00a6 }
            goto L_0x00a6
        L_0x0084:
            java.lang.String r6 = java.lang.String.valueOf(r7)     // Catch:{ all -> 0x0099 }
            r1.setProperty(r4, r6)     // Catch:{ all -> 0x0099 }
            if (r12 == 0) goto L_0x009d
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0099 }
            java.lang.String r12 = java.lang.String.valueOf(r6)     // Catch:{ all -> 0x0099 }
            r1.setProperty(r3, r12)     // Catch:{ all -> 0x0099 }
            goto L_0x009d
        L_0x0099:
            r12 = move-exception
            r1 = r13
        L_0x009b:
            r13 = r5
            goto L_0x00db
        L_0x009d:
            java.io.FileOutputStream r12 = new java.io.FileOutputStream     // Catch:{ all -> 0x0099 }
            r12.<init>(r0)     // Catch:{ all -> 0x0099 }
            r1.store(r12, r2)     // Catch:{ all -> 0x00ae }
            r13 = r12
        L_0x00a6:
            if (r8 == 0) goto L_0x00ab
            r11.Eq()     // Catch:{ all -> 0x0099 }
        L_0x00ab:
            r1 = r13
            r13 = r5
            goto L_0x00cf
        L_0x00ae:
            r13 = move-exception
            r1 = r12
            r12 = r13
            goto L_0x009b
        L_0x00b2:
            java.util.Properties r12 = new java.util.Properties     // Catch:{ all -> 0x000f }
            r12.<init>()     // Catch:{ all -> 0x000f }
            java.lang.String r1 = "1"
            r12.setProperty(r4, r1)     // Catch:{ all -> 0x000f }
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x000f }
            java.lang.String r1 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x000f }
            r12.setProperty(r3, r1)     // Catch:{ all -> 0x000f }
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ all -> 0x000f }
            r1.<init>(r0)     // Catch:{ all -> 0x000f }
            r12.store(r1, r2)     // Catch:{ all -> 0x00da }
        L_0x00cf:
            if (r13 == 0) goto L_0x00d4
            r13.close()     // Catch:{ all -> 0x00d4 }
        L_0x00d4:
            if (r1 == 0) goto L_0x00ec
            r1.close()     // Catch:{ all -> 0x00d9 }
        L_0x00d9:
            return
        L_0x00da:
            r12 = move-exception
        L_0x00db:
            java.lang.String r0 = "TTCrashHandler"
            java.lang.String r2 = "crash count error"
            com.bytedance.sdk.component.utils.ySz.Is(r0, r2, r12)     // Catch:{ all -> 0x00ed }
            if (r13 == 0) goto L_0x00e7
            r13.close()     // Catch:{ all -> 0x00e7 }
        L_0x00e7:
            if (r1 == 0) goto L_0x00ec
            r1.close()     // Catch:{ all -> 0x00ec }
        L_0x00ec:
            return
        L_0x00ed:
            r12 = move-exception
            if (r13 == 0) goto L_0x00f3
            r13.close()     // Catch:{ all -> 0x00f3 }
        L_0x00f3:
            if (r1 == 0) goto L_0x00f8
            r1.close()     // Catch:{ all -> 0x00f8 }
        L_0x00f8:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.by.Is(java.lang.Thread, java.lang.Throwable):void");
    }
}
