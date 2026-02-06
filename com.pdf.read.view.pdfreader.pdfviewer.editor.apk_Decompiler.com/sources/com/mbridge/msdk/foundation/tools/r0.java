package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.directory.b;
import com.mbridge.msdk.foundation.same.directory.d;
import com.mbridge.msdk.foundation.same.directory.e;
import java.io.File;

public class r0 {
    static String a = "";

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f5646b = false;
    private static int c = -1;
    private static int d = -1;
    private static long e;

    public class a implements Runnable {
        public void run() {
            r0.b();
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:5|(1:7)|9|10|11|12|17) */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x001e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(android.content.Context r1) {
        /*
            if (r1 != 0) goto L_0x0003
            return
        L_0x0003:
            boolean r0 = f5646b     // Catch:{ Exception -> 0x0018 }
            if (r0 != 0) goto L_0x002b
            r0 = 1
            f5646b = r0     // Catch:{ Exception -> 0x0018 }
            r0 = 0
            java.io.File r0 = r1.getExternalFilesDir(r0)     // Catch:{ Exception -> 0x0018 }
            if (r0 == 0) goto L_0x001a
            java.lang.String r0 = r0.getAbsolutePath()     // Catch:{ Exception -> 0x0018 }
            a = r0     // Catch:{ Exception -> 0x0018 }
            goto L_0x001a
        L_0x0018:
            r1 = move-exception
            goto L_0x0022
        L_0x001a:
            b(r1)     // Catch:{ Exception -> 0x001e }
            goto L_0x002b
        L_0x001e:
            b(r1)     // Catch:{ Exception -> 0x0018 }
            goto L_0x002b
        L_0x0022:
            java.lang.String r1 = r1.getMessage()
            java.lang.String r0 = "SameSDCardTool"
            com.mbridge.msdk.foundation.tools.o0.b(r0, r1)
        L_0x002b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.r0.a(android.content.Context):void");
    }

    private static void b(Context context) {
        File externalFilesDir;
        if (TextUtils.isEmpty(a) && (externalFilesDir = context.getExternalFilesDir((String) null)) != null) {
            a = externalFilesDir.getAbsolutePath();
        }
        if (!TextUtils.isEmpty(a)) {
            e.a((b) new d(a));
            e.b().a();
        }
        b();
    }

    public static int c() {
        return d;
    }

    public static int a() {
        if (System.currentTimeMillis() - e > 1800000) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a());
        }
        return c;
    }

    public static void b() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            long blockSize = (long) statFs.getBlockSize();
            long availableBlocks = (long) statFs.getAvailableBlocks();
            d = Long.valueOf(((((long) statFs.getBlockCount()) * blockSize) / 1000) / 1000).intValue();
            c = Long.valueOf(((availableBlocks * blockSize) / 1000) / 1000).intValue();
            e = System.currentTimeMillis();
        } catch (Exception e2) {
            o0.b("SameSDCardTool", e2.getMessage());
        }
    }
}
