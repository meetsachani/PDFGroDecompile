package com.bytedance.sdk.openadsdk.multipro;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ySz;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

public class Eq {
    private static boolean Is = true;
    private static final AtomicBoolean vDE = new AtomicBoolean(false);

    /* JADX WARNING: Missing exception handler attribute for start block: B:22:0x0044 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Is(android.content.Context r3) {
        /*
            if (r3 != 0) goto L_0x0003
            return
        L_0x0003:
            boolean r0 = Is
            if (r0 != 0) goto L_0x0008
            return
        L_0x0008:
            java.util.concurrent.atomic.AtomicBoolean r0 = vDE
            r1 = 1
            r2 = 0
            boolean r0 = r0.compareAndSet(r2, r1)
            if (r0 != 0) goto L_0x0013
            return
        L_0x0013:
            boolean r0 = com.bytedance.sdk.component.utils.feP.Is(r3)     // Catch:{ all -> 0x001d }
            if (r0 == 0) goto L_0x001f
            vDE(r3)     // Catch:{ all -> 0x001d }
            return
        L_0x001d:
            r3 = move-exception
            goto L_0x0048
        L_0x001f:
            java.lang.String r0 = com.bytedance.sdk.component.utils.feP.vDE(r3)     // Catch:{ all -> 0x001d }
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ IllegalStateException -> 0x0044, Exception -> 0x0043 }
            if (r1 == 0) goto L_0x0040
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IllegalStateException -> 0x0044, Exception -> 0x0043 }
            r1.<init>()     // Catch:{ IllegalStateException -> 0x0044, Exception -> 0x0043 }
            java.lang.String r3 = r3.getPackageName()     // Catch:{ IllegalStateException -> 0x0044, Exception -> 0x0043 }
            r1.append(r3)     // Catch:{ IllegalStateException -> 0x0044, Exception -> 0x0043 }
            int r3 = android.os.Process.myPid()     // Catch:{ IllegalStateException -> 0x0044, Exception -> 0x0043 }
            r1.append(r3)     // Catch:{ IllegalStateException -> 0x0044, Exception -> 0x0043 }
            java.lang.String r0 = r1.toString()     // Catch:{ IllegalStateException -> 0x0044, Exception -> 0x0043 }
        L_0x0040:
            android.webkit.WebView.setDataDirectorySuffix(r0)     // Catch:{ IllegalStateException -> 0x0044, Exception -> 0x0043 }
        L_0x0043:
            return
        L_0x0044:
            Is((java.lang.String) r0)     // Catch:{ all -> 0x001d }
            return
        L_0x0048:
            java.lang.String r3 = r3.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[r2]
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r3, (java.lang.Object[]) r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.multipro.Eq.Is(android.content.Context):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: java.nio.channels.FileLock} */
    /* JADX WARNING: type inference failed for: r3v4 */
    /* JADX WARNING: type inference failed for: r3v6, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARNING: type inference failed for: r3v13 */
    /* JADX WARNING: type inference failed for: r3v16 */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:32|31|40|41|(0)|(0)(0)) */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0064, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0065, code lost:
        r2 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0076, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0077, code lost:
        r3.getMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x007f, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0080, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0081, code lost:
        r3.getMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x008b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x008c, code lost:
        r0.getMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0095, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0096, code lost:
        r0.getMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:40:0x006d */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0072 A[SYNTHETIC, Splitter:B:43:0x0072] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x007c A[SYNTHETIC, Splitter:B:48:0x007c] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0087 A[SYNTHETIC, Splitter:B:54:0x0087] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0091 A[SYNTHETIC, Splitter:B:59:0x0091] */
    /* JADX WARNING: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void vDE(android.content.Context r3) {
        /*
            java.lang.String r0 = vDE()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L_0x000d
            java.lang.String r0 = "webview"
            goto L_0x0017
        L_0x000d:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "webview_"
            java.lang.String r0 = r1.concat(r0)
        L_0x0017:
            r1 = 0
            java.io.File r3 = r3.getDir(r0, r1)
            java.lang.String r3 = r3.getPath()
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "webview_data.lock"
            r0.<init>(r3, r1)
            r0.getAbsolutePath()
            boolean r3 = r0.exists()
            if (r3 != 0) goto L_0x0031
            return
        L_0x0031:
            r3 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch:{ Exception -> 0x006c, all -> 0x0068 }
            java.lang.String r2 = "rw"
            r1.<init>(r0, r2)     // Catch:{ Exception -> 0x006c, all -> 0x0068 }
            java.nio.channels.FileChannel r2 = r1.getChannel()     // Catch:{ Exception -> 0x006d }
            if (r2 == 0) goto L_0x0046
            java.nio.channels.FileLock r3 = r2.tryLock()     // Catch:{ Exception -> 0x0062, all -> 0x0044 }
            goto L_0x0046
        L_0x0044:
            r3 = move-exception
            goto L_0x0085
        L_0x0046:
            if (r3 == 0) goto L_0x004c
            r3.close()     // Catch:{ Exception -> 0x0062, all -> 0x0044 }
            goto L_0x004f
        L_0x004c:
            Is((java.io.File) r0)     // Catch:{ Exception -> 0x0062, all -> 0x0044 }
        L_0x004f:
            if (r2 == 0) goto L_0x0059
            r2.close()     // Catch:{ all -> 0x0055 }
            goto L_0x0059
        L_0x0055:
            r3 = move-exception
            r3.getMessage()
        L_0x0059:
            r1.close()     // Catch:{ all -> 0x005d }
            return
        L_0x005d:
            r3 = move-exception
            r3.getMessage()
            return
        L_0x0062:
            r3 = r2
            goto L_0x006d
        L_0x0064:
            r0 = move-exception
            r2 = r3
        L_0x0066:
            r3 = r0
            goto L_0x0085
        L_0x0068:
            r0 = move-exception
            r1 = r3
            r2 = r1
            goto L_0x0066
        L_0x006c:
            r1 = r3
        L_0x006d:
            Is((java.io.File) r0)     // Catch:{ all -> 0x0064 }
            if (r3 == 0) goto L_0x007a
            r3.close()     // Catch:{ all -> 0x0076 }
            goto L_0x007a
        L_0x0076:
            r3 = move-exception
            r3.getMessage()
        L_0x007a:
            if (r1 == 0) goto L_0x0084
            r1.close()     // Catch:{ all -> 0x0080 }
            return
        L_0x0080:
            r3 = move-exception
            r3.getMessage()
        L_0x0084:
            return
        L_0x0085:
            if (r2 == 0) goto L_0x008f
            r2.close()     // Catch:{ all -> 0x008b }
            goto L_0x008f
        L_0x008b:
            r0 = move-exception
            r0.getMessage()
        L_0x008f:
            if (r1 == 0) goto L_0x0099
            r1.close()     // Catch:{ all -> 0x0095 }
            goto L_0x0099
        L_0x0095:
            r0 = move-exception
            r0.getMessage()
        L_0x0099:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.multipro.Eq.vDE(android.content.Context):void");
    }

    public static void Is() {
        Is = false;
    }

    private static void Is(String str) {
        Class<String> cls = String.class;
        Class<Class> cls2 = Class.class;
        try {
            Method declaredMethod = cls2.getDeclaredMethod("forName", new Class[]{cls});
            Method declaredMethod2 = cls2.getDeclaredMethod("getDeclaredField", new Class[]{cls});
            declaredMethod2.setAccessible(true);
            Class cls3 = (Class) declaredMethod.invoke((Object) null, new Object[]{"android.webkit.WebViewFactory"});
            Field field = (Field) declaredMethod2.invoke(cls3, new Object[]{"sDataDirectorySuffix"});
            field.setAccessible(true);
            if (TextUtils.isEmpty((String) field.get(cls3))) {
                field.set(cls3, str);
            }
        } catch (Throwable unused) {
        }
    }

    private static void Is(File file) {
        Is(file, file.exists() ? file.delete() : false);
    }

    private static void Is(File file, boolean z) {
        if (z && !file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                ySz.Eq("TTAD.TTMultiInitHelper", e.getMessage());
            }
        }
    }

    private static String vDE() {
        Class<String> cls = String.class;
        Class<Class> cls2 = Class.class;
        try {
            Method declaredMethod = cls2.getDeclaredMethod("forName", new Class[]{cls});
            Method declaredMethod2 = cls2.getDeclaredMethod("getDeclaredField", new Class[]{cls});
            declaredMethod2.setAccessible(true);
            Class cls3 = (Class) declaredMethod.invoke((Object) null, new Object[]{"android.webkit.WebViewFactory"});
            return (String) ((Field) declaredMethod2.invoke(cls3, new Object[]{"sDataDirectorySuffix"})).get(cls3);
        } catch (Throwable unused) {
            return null;
        }
    }
}
