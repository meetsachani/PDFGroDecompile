package com.box.androidsdk.content.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import java.io.File;
import java.util.HashMap;
import oOOO0O0O.o0O000o.C3587OooOO0o;

public abstract class HISPj7KHQ7 {
    public static final long HISPj7KHQ7 = 3000;
    public static final /* synthetic */ int Wja3o2vx62 = 0;
    private static final char[] c = "0123456789abcdef".toCharArray();
    /* access modifiers changed from: private */
    public static HashMap<Integer, Long> d = new SdkUtils$3(10);

    public static boolean BsUTWEAMAI(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean DxDJysLV5r(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
        NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
        if (!networkInfo.isConnected()) {
            return networkInfo2 != null && networkInfo2.isConnected();
        }
        return true;
    }

    public static void HISPj7KHQ7(Context context, int i) {
        Long l = d.get(Integer.valueOf(i));
        if (l == null || l.longValue() + HISPj7KHQ7 >= System.currentTimeMillis()) {
            Looper mainLooper = Looper.getMainLooper();
            if (Thread.currentThread().equals(mainLooper.getThread())) {
                d.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
                Toast.makeText(context, i, 1).show();
                return;
            }
            new Handler(mainLooper).post(new C3587OooOO0o(i, context));
        }
    }

    public static void Wja3o2vx62(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File Wja3o2vx622 : listFiles) {
                    Wja3o2vx62(Wja3o2vx622);
                }
            } else {
                return;
            }
        }
        file.delete();
    }

    public static boolean cWbN6pumKk(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void eyd3OXAZgV(java.io.InputStream r4, java.io.OutputStream r5) {
        /*
            r0 = 8192(0x2000, float:1.14794E-41)
            byte[] r0 = new byte[r0]
        L_0x0004:
            r1 = 0
            int r2 = r4.read(r0)     // Catch:{ Exception -> 0x001c }
            if (r2 <= 0) goto L_0x0025
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch:{ Exception -> 0x001c }
            boolean r3 = r3.isInterrupted()     // Catch:{ Exception -> 0x001c }
            if (r3 != 0) goto L_0x001f
            r3 = 0
            r5.write(r0, r3, r2)     // Catch:{ Exception -> 0x001c }
            goto L_0x0004
        L_0x001a:
            r4 = move-exception
            goto L_0x003a
        L_0x001c:
            r4 = move-exception
            r1 = r4
            goto L_0x0029
        L_0x001f:
            java.lang.InterruptedException r4 = new java.lang.InterruptedException     // Catch:{ Exception -> 0x001c }
            r4.<init>()     // Catch:{ Exception -> 0x001c }
            throw r4     // Catch:{ Exception -> 0x001c }
        L_0x0025:
            r5.flush()
            goto L_0x0031
        L_0x0029:
            boolean r4 = r1 instanceof java.io.IOException     // Catch:{ all -> 0x001a }
            if (r4 != 0) goto L_0x0036
            boolean r4 = r1 instanceof java.lang.InterruptedException     // Catch:{ all -> 0x001a }
            if (r4 != 0) goto L_0x0032
        L_0x0031:
            return
        L_0x0032:
            r4 = r1
            java.lang.InterruptedException r4 = (java.lang.InterruptedException) r4     // Catch:{ all -> 0x001a }
            throw r4     // Catch:{ all -> 0x001a }
        L_0x0036:
            r4 = r1
            java.io.IOException r4 = (java.io.IOException) r4     // Catch:{ all -> 0x001a }
            throw r4     // Catch:{ all -> 0x001a }
        L_0x003a:
            if (r1 != 0) goto L_0x003f
            r5.flush()
        L_0x003f:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.box.androidsdk.content.utils.HISPj7KHQ7.eyd3OXAZgV(java.io.InputStream, java.io.OutputStream):void");
    }
}
