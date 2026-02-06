package com.bytedance.sdk.component.rJU.Is.Is.Is.Is;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.EM.Is;
import com.bytedance.sdk.component.rJU.Is.eV;
import com.bytedance.sdk.component.utils.ySz;
import java.util.ArrayList;
import java.util.List;

public abstract class Eq {
    private static int Eq = 20;
    private boolean Da = true;
    /* access modifiers changed from: private */
    public final List<Is> EM = new ArrayList();
    private final Context Is;
    private final Runnable VH = new Runnable() {
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x005a, code lost:
            if (r1 == null) goto L_0x0062;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x005c, code lost:
            r5.Is.EM(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0061, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0062, code lost:
            r0 = r5.Is;
            r0.EM(com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.vDE(r0));
            com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.vDE(r5.Is).clear();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0074, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r5 = this;
                com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq r0 = com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.this
                monitor-enter(r0)
                com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq r1 = com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.this     // Catch:{ all -> 0x001a }
                r2 = 0
                boolean unused = r1.bTR = r2     // Catch:{ all -> 0x001a }
                com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq r1 = com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.this     // Catch:{ all -> 0x001a }
                java.util.List<com.bytedance.sdk.component.rJU.Is.EM.Is> r1 = r1.vDE     // Catch:{ all -> 0x001a }
                boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x001a }
                if (r1 == 0) goto L_0x001c
                com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq r1 = com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.this     // Catch:{ all -> 0x001a }
                boolean unused = r1.rJU = r2     // Catch:{ all -> 0x001a }
                monitor-exit(r0)     // Catch:{ all -> 0x001a }
                return
            L_0x001a:
                r1 = move-exception
                goto L_0x0075
            L_0x001c:
                com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq r1 = com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.this     // Catch:{ all -> 0x001a }
                boolean r1 = r1.eV     // Catch:{ all -> 0x001a }
                if (r1 == 0) goto L_0x0044
                com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq r1 = com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.this     // Catch:{ all -> 0x001a }
                java.util.List<com.bytedance.sdk.component.rJU.Is.EM.Is> r1 = r1.vDE     // Catch:{ all -> 0x001a }
                java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x001a }
            L_0x002c:
                boolean r3 = r1.hasNext()     // Catch:{ all -> 0x001a }
                if (r3 == 0) goto L_0x0042
                java.lang.Object r3 = r1.next()     // Catch:{ all -> 0x001a }
                com.bytedance.sdk.component.rJU.Is.EM.Is r3 = (com.bytedance.sdk.component.rJU.Is.EM.Is) r3     // Catch:{ all -> 0x001a }
                com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq r4 = com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.this     // Catch:{ all -> 0x001a }
                java.util.List r4 = r4.EM     // Catch:{ all -> 0x001a }
                r4.add(r3)     // Catch:{ all -> 0x001a }
                goto L_0x002c
            L_0x0042:
                r1 = 0
                goto L_0x004d
            L_0x0044:
                java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x001a }
                com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq r3 = com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.this     // Catch:{ all -> 0x001a }
                java.util.List<com.bytedance.sdk.component.rJU.Is.EM.Is> r3 = r3.vDE     // Catch:{ all -> 0x001a }
                r1.<init>(r3)     // Catch:{ all -> 0x001a }
            L_0x004d:
                com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq r3 = com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.this     // Catch:{ all -> 0x001a }
                java.util.List<com.bytedance.sdk.component.rJU.Is.EM.Is> r3 = r3.vDE     // Catch:{ all -> 0x001a }
                r3.clear()     // Catch:{ all -> 0x001a }
                com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq r3 = com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.this     // Catch:{ all -> 0x001a }
                boolean unused = r3.rJU = r2     // Catch:{ all -> 0x001a }
                monitor-exit(r0)     // Catch:{ all -> 0x001a }
                if (r1 == 0) goto L_0x0062
                com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq r0 = com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.this
                r0.EM(r1)
                return
            L_0x0062:
                com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq r0 = com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.this
                java.util.List r1 = r0.EM
                r0.EM(r1)
                com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq r0 = com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.this
                java.util.List r0 = r0.EM
                r0.clear()
                return
            L_0x0075:
                monitor-exit(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.AnonymousClass1.run():void");
        }
    };
    /* access modifiers changed from: private */
    public volatile boolean bTR = false;
    /* access modifiers changed from: private */
    public boolean eV;
    /* access modifiers changed from: private */
    public boolean rJU = false;
    protected final List<Is> vDE = new ArrayList();

    public Eq(Context context) {
        this.Is = context;
        try {
            eV YWK = Da.bTR().YWK();
            if (YWK != null) {
                this.Da = YWK.YWK();
                this.eV = YWK.uQ();
                Eq = YWK.ID();
            }
            ySz.Is("DBInsertMemRepo", "enableOpt:" + this.Da + ",BATCH_SIZE:" + Eq, Boolean.valueOf(this.eV));
        } catch (Throwable unused) {
        }
    }

    public void EM(List<Is> list) {
        com.bytedance.sdk.component.rJU.Is.Is.Is.Eq.Is(eV(), vDE(), list);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0042, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void Eq(java.util.List<java.lang.String> r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            if (r4 == 0) goto L_0x0041
            boolean r0 = r4.isEmpty()     // Catch:{ all -> 0x003e }
            if (r0 == 0) goto L_0x000a
            goto L_0x0041
        L_0x000a:
            java.util.List<com.bytedance.sdk.component.rJU.Is.EM.Is> r0 = r3.vDE     // Catch:{ all -> 0x0032 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0032 }
        L_0x0010:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0032 }
            if (r1 == 0) goto L_0x0034
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0032 }
            com.bytedance.sdk.component.rJU.Is.EM.Is r1 = (com.bytedance.sdk.component.rJU.Is.EM.Is) r1     // Catch:{ all -> 0x0032 }
            if (r1 == 0) goto L_0x0010
            java.lang.String r1 = r1.Eq()     // Catch:{ all -> 0x0032 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x0032 }
            if (r2 != 0) goto L_0x0010
            boolean r1 = r4.contains(r1)     // Catch:{ all -> 0x0032 }
            if (r1 == 0) goto L_0x0010
            r0.remove()     // Catch:{ all -> 0x0032 }
            goto L_0x0010
        L_0x0032:
            r4 = move-exception
            goto L_0x0036
        L_0x0034:
            monitor-exit(r3)
            return
        L_0x0036:
            r3.vDE()     // Catch:{ all -> 0x003e }
            r4.getMessage()     // Catch:{ all -> 0x003e }
            monitor-exit(r3)
            return
        L_0x003e:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        L_0x0041:
            monitor-exit(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Eq.Eq(java.util.List):void");
    }

    public Context eV() {
        return this.Is;
    }

    public long rJU() {
        return 10000;
    }

    public abstract String vDE();

    private void Is() {
        if (!this.rJU) {
            com.bytedance.sdk.component.rJU.Is.bTR.Is.Is().postDelayed(this.VH, this.eV ? rJU() : (long) com.bytedance.sdk.component.rJU.Is.bTR.Is.vDE());
            this.rJU = true;
        }
        if (this.Da && this.vDE.size() >= Eq && !this.bTR) {
            com.bytedance.sdk.component.rJU.Is.bTR.Is.Is().removeCallbacks(this.VH);
            com.bytedance.sdk.component.rJU.Is.bTR.Is.Is().post(this.VH);
            this.rJU = true;
            this.bTR = true;
        }
    }

    public synchronized void Is(Is is) {
        if (is.bTR() != null && !TextUtils.isEmpty(is.Eq())) {
            this.vDE.add(is);
            Is();
        }
    }
}
