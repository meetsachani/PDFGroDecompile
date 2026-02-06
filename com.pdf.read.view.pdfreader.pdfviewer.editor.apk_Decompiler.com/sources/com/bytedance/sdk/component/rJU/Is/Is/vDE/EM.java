package com.bytedance.sdk.component.rJU.Is.Is.vDE;

import com.bytedance.sdk.component.rJU.Is.EM.Is;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public abstract class EM<T extends Is> {
    private String EM;
    private Queue<String> Eq;
    private com.bytedance.sdk.component.rJU.Is.EM.vDE.Is Is;
    private Queue<T> vDE = new ConcurrentLinkedQueue();

    public EM(com.bytedance.sdk.component.rJU.Is.EM.vDE.Is is, Queue<String> queue, String str) {
        this.Is = is;
        this.Eq = queue;
        this.EM = str;
    }

    public void Is(T t) {
        Queue<T> queue = this.vDE;
        if (queue != null && t != null) {
            queue.offer(t);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0021, code lost:
        if (r6 <= 0) goto L_0x0024;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0023, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0024, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0026, code lost:
        if (r6 < r0) goto L_0x0029;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0028, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0029, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0016, code lost:
        if (r6 < r0) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0018, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0019, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean vDE(int r5, int r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.util.Queue<T> r6 = r4.vDE     // Catch:{ all -> 0x002a }
            int r6 = r6.size()     // Catch:{ all -> 0x002a }
            com.bytedance.sdk.component.rJU.Is.EM.vDE.Is r0 = r4.Is     // Catch:{ all -> 0x002a }
            int r0 = r0.Is()     // Catch:{ all -> 0x002a }
            r1 = 2
            r2 = 0
            r3 = 1
            if (r5 == r1) goto L_0x001a
            if (r5 != r3) goto L_0x0015
            goto L_0x001a
        L_0x0015:
            monitor-exit(r4)
            if (r6 < r0) goto L_0x0019
            return r3
        L_0x0019:
            return r2
        L_0x001a:
            boolean r5 = com.bytedance.sdk.component.rJU.Is.Eq.Is.Eq()     // Catch:{ all -> 0x002a }
            if (r5 == 0) goto L_0x0025
            monitor-exit(r4)
            if (r6 <= 0) goto L_0x0024
            return r3
        L_0x0024:
            return r2
        L_0x0025:
            monitor-exit(r4)
            if (r6 < r0) goto L_0x0029
            return r3
        L_0x0029:
            return r2
        L_0x002a:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.Is.vDE.EM.vDE(int, int):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002f, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.util.List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is(int r2, int r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r2 = r1.vDE(r2, r3)     // Catch:{ all -> 0x002c }
            if (r2 == 0) goto L_0x0030
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x002c }
            com.bytedance.sdk.component.rJU.Is.EM.vDE.Is r3 = r1.Is     // Catch:{ all -> 0x002c }
            int r3 = r3.Is()     // Catch:{ all -> 0x002c }
            r2.<init>(r3)     // Catch:{ all -> 0x002c }
        L_0x0012:
            java.util.Queue<T> r3 = r1.vDE     // Catch:{ all -> 0x002c }
            java.lang.Object r3 = r3.poll()     // Catch:{ all -> 0x002c }
            com.bytedance.sdk.component.rJU.Is.EM.Is r3 = (com.bytedance.sdk.component.rJU.Is.EM.Is) r3     // Catch:{ all -> 0x002c }
            if (r3 == 0) goto L_0x002e
            r2.add(r3)     // Catch:{ all -> 0x002c }
            int r3 = r2.size()     // Catch:{ all -> 0x002c }
            com.bytedance.sdk.component.rJU.Is.EM.vDE.Is r0 = r1.Is     // Catch:{ all -> 0x002c }
            int r0 = r0.vDE()     // Catch:{ all -> 0x002c }
            if (r3 != r0) goto L_0x0012
            goto L_0x002e
        L_0x002c:
            r2 = move-exception
            goto L_0x0033
        L_0x002e:
            monitor-exit(r1)
            return r2
        L_0x0030:
            monitor-exit(r1)
            r2 = 0
            return r2
        L_0x0033:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.Is.vDE.EM.Is(int, int):java.util.List");
    }

    public synchronized void Is(int i, List<T> list) {
        if (i == -1 || i == 200 || i == 509) {
            this.vDE.size();
        } else {
            this.vDE.addAll(list);
        }
    }
}
