package com.bytedance.sdk.openadsdk.core.bTR;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.settings.rJU;
import com.bytedance.sdk.openadsdk.core.uQ;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class Is {
    private static volatile long Eq;
    private static volatile Is Is;
    private static volatile boolean vDE;
    private final Queue<C0078Is> EM = new LinkedList();
    private Handler eV;
    private final rJU rJU = uQ.EM();

    /* renamed from: com.bytedance.sdk.openadsdk.core.bTR.Is$Is  reason: collision with other inner class name */
    public static class C0078Is {
        /* access modifiers changed from: private */
        public final long Is;
        /* access modifiers changed from: private */
        public final String vDE;

        private C0078Is(long j, String str) {
            this.Is = j;
            this.vDE = str;
        }
    }

    private Is() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005c, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized boolean vDE(java.lang.String r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            long r0 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x003f }
            com.bytedance.sdk.openadsdk.core.settings.rJU r2 = r9.rJU     // Catch:{ all -> 0x003f }
            int r2 = r2.HO()     // Catch:{ all -> 0x003f }
            com.bytedance.sdk.openadsdk.core.settings.rJU r3 = r9.rJU     // Catch:{ all -> 0x003f }
            long r3 = r3.feP()     // Catch:{ all -> 0x003f }
            java.util.Queue<com.bytedance.sdk.openadsdk.core.bTR.Is$Is> r5 = r9.EM     // Catch:{ all -> 0x003f }
            int r5 = r5.size()     // Catch:{ all -> 0x003f }
            r6 = 0
            if (r5 <= 0) goto L_0x0051
            java.util.Queue<com.bytedance.sdk.openadsdk.core.bTR.Is$Is> r5 = r9.EM     // Catch:{ all -> 0x003f }
            int r5 = r5.size()     // Catch:{ all -> 0x003f }
            if (r5 < r2) goto L_0x0051
            java.util.Queue<com.bytedance.sdk.openadsdk.core.bTR.Is$Is> r2 = r9.EM     // Catch:{ all -> 0x003f }
            java.lang.Object r2 = r2.peek()     // Catch:{ all -> 0x003f }
            com.bytedance.sdk.openadsdk.core.bTR.Is$Is r2 = (com.bytedance.sdk.openadsdk.core.bTR.Is.C0078Is) r2     // Catch:{ all -> 0x003f }
            long r7 = r2.Is     // Catch:{ all -> 0x003f }
            long r7 = r0 - r7
            long r7 = java.lang.Math.abs(r7)     // Catch:{ all -> 0x003f }
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 > 0) goto L_0x0041
            long r3 = r3 - r7
            r9.vDE((long) r3)     // Catch:{ all -> 0x003f }
            monitor-exit(r9)
            r10 = 1
            return r10
        L_0x003f:
            r10 = move-exception
            goto L_0x005e
        L_0x0041:
            java.util.Queue<com.bytedance.sdk.openadsdk.core.bTR.Is$Is> r2 = r9.EM     // Catch:{ all -> 0x003f }
            r2.poll()     // Catch:{ all -> 0x003f }
            java.util.Queue<com.bytedance.sdk.openadsdk.core.bTR.Is$Is> r2 = r9.EM     // Catch:{ all -> 0x003f }
            com.bytedance.sdk.openadsdk.core.bTR.Is$Is r3 = new com.bytedance.sdk.openadsdk.core.bTR.Is$Is     // Catch:{ all -> 0x003f }
            r3.<init>(r0, r10)     // Catch:{ all -> 0x003f }
            r2.offer(r3)     // Catch:{ all -> 0x003f }
            goto L_0x005b
        L_0x0051:
            java.util.Queue<com.bytedance.sdk.openadsdk.core.bTR.Is$Is> r2 = r9.EM     // Catch:{ all -> 0x003f }
            com.bytedance.sdk.openadsdk.core.bTR.Is$Is r3 = new com.bytedance.sdk.openadsdk.core.bTR.Is$Is     // Catch:{ all -> 0x003f }
            r3.<init>(r0, r10)     // Catch:{ all -> 0x003f }
            r2.offer(r3)     // Catch:{ all -> 0x003f }
        L_0x005b:
            monitor-exit(r9)
            r10 = 0
            return r10
        L_0x005e:
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.bTR.Is.vDE(java.lang.String):boolean");
    }

    public synchronized String Eq() {
        String str;
        try {
            HashMap hashMap = new HashMap();
            for (C0078Is next : this.EM) {
                if (hashMap.containsKey(next.vDE)) {
                    hashMap.put(next.vDE, Integer.valueOf(((Integer) hashMap.get(next.vDE)).intValue() + 1));
                } else {
                    hashMap.put(next.vDE, 1);
                }
            }
            str = "";
            int i = Integer.MIN_VALUE;
            for (String str2 : hashMap.keySet()) {
                int intValue = ((Integer) hashMap.get(str2)).intValue();
                if (i < intValue) {
                    str = str2;
                    i = intValue;
                }
            }
        } finally {
        }
        return str;
    }

    public static Is Is() {
        if (Is == null) {
            synchronized (Is.class) {
                try {
                    if (Is == null) {
                        Is = new Is();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public synchronized boolean Is(String str) {
        try {
            if (vDE(str)) {
                Is(true);
                Is(Eq);
            } else {
                Is(false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return vDE;
    }

    private synchronized void Is(long j) {
        try {
            if (this.eV == null) {
                this.eV = new Handler(Looper.getMainLooper());
            }
            this.eV.postDelayed(new Runnable() {
                public void run() {
                    Is.this.Is(false);
                }
            }, j);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean vDE() {
        return vDE;
    }

    private synchronized void vDE(long j) {
        Eq = j;
    }

    /* access modifiers changed from: private */
    public synchronized void Is(boolean z) {
        vDE = z;
    }
}
