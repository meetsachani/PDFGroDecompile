package com.bytedance.sdk.component.rJU.Is.Is;

import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.EM.Is;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class vDE extends Is {
    private final Queue<String> Eq;
    private final EM Is;
    private final Eq vDE = new Eq();

    public vDE() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.Eq = concurrentLinkedQueue;
        this.Is = new rJU(concurrentLinkedQueue);
    }

    public synchronized void Is(Is is, int i) {
        EM em;
        if (i != 5) {
            try {
                if (!(!Da.bTR().YWK().Is(Da.bTR().rJU()) || (em = this.Is) == null || is == null)) {
                    em.Is(is, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Eq eq = this.vDE;
        if (!(eq == null || is == null)) {
            eq.Is(is, i);
        }
    }

    public synchronized void Is(int i, List<Is> list) {
        try {
            for (Is Eq2 : list) {
                this.Eq.remove(Eq2.Eq());
            }
            EM em = this.Is;
            if (em != null) {
                em.Is(i, list);
            }
            Eq eq = this.vDE;
            if (eq != null) {
                eq.Is(i, list);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized List<Is> Is(int i, int i2, List<String> list) {
        List<Is> vDE2;
        try {
            List<Is> Is2 = this.Is.Is(i, i2, list);
            if (Is2 == null || Is2.size() == 0) {
                ArrayList arrayList = new ArrayList(this.Eq);
                if (list != null && !list.isEmpty()) {
                    arrayList.addAll(list);
                }
                List<Is> Is3 = this.vDE.Is(i, i2, arrayList);
                if (!(Is3 == null || Is3.size() == 0)) {
                    HashMap hashMap = new HashMap();
                    for (Is next : Is3) {
                        hashMap.put(next.Eq(), next);
                    }
                    arrayList.size();
                    if (arrayList.size() != 0) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            String str = (String) it2.next();
                            if (hashMap.get(str) != null) {
                                hashMap.remove(str);
                            }
                        }
                    }
                    Is3.clear();
                    for (String str2 : hashMap.keySet()) {
                        Is3.add(hashMap.get(str2));
                    }
                }
                Is2 = Is3;
            } else {
                Is2.size();
                if (!((i != 1 && i != 2) || (vDE2 = this.vDE.vDE(Is2.get(0), Is2.size())) == null || vDE2.size() == 0)) {
                    vDE2.size();
                    HashMap hashMap2 = new HashMap();
                    for (Is next2 : vDE2) {
                        hashMap2.put(next2.Eq(), next2);
                    }
                    ArrayList arrayList2 = new ArrayList(this.Eq);
                    for (Is next3 : vDE2) {
                        Iterator it3 = arrayList2.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            if (TextUtils.equals(next3.Eq(), (String) it3.next())) {
                                hashMap2.remove(next3.Eq());
                                break;
                            }
                        }
                    }
                    for (Is next4 : Is2) {
                        hashMap2.put(next4.Eq(), next4);
                    }
                    Is2.clear();
                    for (String str3 : hashMap2.keySet()) {
                        Is2.add(hashMap2.get(str3));
                    }
                    vDE2.clear();
                }
            }
            if (Is2 != null) {
                if (!Is2.isEmpty()) {
                    for (Is Eq2 : Is2) {
                        this.Eq.offer(Eq2.Eq());
                    }
                    return Is2;
                }
            }
            return new ArrayList();
        } finally {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0030, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean Is(int r3, boolean r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            com.bytedance.sdk.component.rJU.Is.Is.EM r0 = r2.Is     // Catch:{ all -> 0x0015 }
            boolean r0 = r0.Is((int) r3, (boolean) r4)     // Catch:{ all -> 0x0015 }
            r1 = 1
            if (r0 == 0) goto L_0x0017
            com.bytedance.sdk.component.rJU.Is.vDE.Is.Is r3 = com.bytedance.sdk.component.rJU.Is.vDE.EM.EM     // Catch:{ all -> 0x0015 }
            java.util.concurrent.atomic.AtomicLong r3 = r3.by()     // Catch:{ all -> 0x0015 }
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(r3, r1)     // Catch:{ all -> 0x0015 }
            monitor-exit(r2)
            return r1
        L_0x0015:
            r3 = move-exception
            goto L_0x0032
        L_0x0017:
            if (r3 == r1) goto L_0x001c
            r0 = 2
            if (r3 != r0) goto L_0x002f
        L_0x001c:
            com.bytedance.sdk.component.rJU.Is.Is.Eq r0 = r2.vDE     // Catch:{ all -> 0x0015 }
            boolean r3 = r0.Is((int) r3, (boolean) r4)     // Catch:{ all -> 0x0015 }
            if (r3 == 0) goto L_0x002f
            com.bytedance.sdk.component.rJU.Is.vDE.Is.Is r3 = com.bytedance.sdk.component.rJU.Is.vDE.EM.EM     // Catch:{ all -> 0x0015 }
            java.util.concurrent.atomic.AtomicLong r3 = r3.Tf()     // Catch:{ all -> 0x0015 }
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(r3, r1)     // Catch:{ all -> 0x0015 }
            monitor-exit(r2)
            return r1
        L_0x002f:
            monitor-exit(r2)
            r3 = 0
            return r3
        L_0x0032:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.Is.vDE.Is(int, boolean):boolean");
    }

    public void Is(int i, long j) {
        this.vDE.Is(i, j);
        this.Is.Is(i, j);
    }
}
