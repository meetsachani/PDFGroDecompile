package com.bytedance.sdk.component.Is;

import com.bytedance.sdk.component.Is.HO;
import com.bytedance.sdk.component.Is.PLq;
import com.bytedance.sdk.component.Is.feP;
import java.util.LinkedHashSet;
import java.util.Set;

class ySz {
    private final feP EM;
    private final HO Eq = uQ.Is;
    private final Set<String> Is;
    private PLq.Is eV;
    private final Set<String> vDE;

    public ySz(feP fep, Set<String> set, Set<String> set2) {
        this.EM = fep;
        if (set == null || set.isEmpty()) {
            this.Is = new LinkedHashSet();
        } else {
            this.Is = new LinkedHashSet(set);
        }
        if (set2 == null || set2.isEmpty()) {
            this.vDE = new LinkedHashSet();
        } else {
            this.vDE = new LinkedHashSet(set2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x002c A[Catch:{ all -> 0x001d }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x004e A[EDGE_INSN: B:45:0x004e->B:22:0x004e ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.bytedance.sdk.component.Is.iEF Is(boolean r8, java.lang.String r9, com.bytedance.sdk.component.Is.vDE r10) throws com.bytedance.sdk.component.Is.feP.Is {
        /*
            r7 = this;
            monitor-enter(r7)
            android.net.Uri r0 = android.net.Uri.parse(r9)     // Catch:{ all -> 0x001d }
            java.lang.String r1 = r0.getHost()     // Catch:{ all -> 0x001d }
            r2 = 0
            if (r1 != 0) goto L_0x000e
            monitor-exit(r7)
            return r2
        L_0x000e:
            java.util.Set<java.lang.String> r3 = r7.vDE     // Catch:{ all -> 0x001d }
            java.lang.String r4 = r10.Is()     // Catch:{ all -> 0x001d }
            boolean r3 = r3.contains(r4)     // Catch:{ all -> 0x001d }
            if (r3 == 0) goto L_0x001f
            com.bytedance.sdk.component.Is.iEF r3 = com.bytedance.sdk.component.Is.iEF.PUBLIC     // Catch:{ all -> 0x001d }
            goto L_0x0020
        L_0x001d:
            r8 = move-exception
            goto L_0x007b
        L_0x001f:
            r3 = r2
        L_0x0020:
            java.util.Set<java.lang.String> r4 = r7.Is     // Catch:{ all -> 0x001d }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x001d }
        L_0x0026:
            boolean r5 = r4.hasNext()     // Catch:{ all -> 0x001d }
            if (r5 == 0) goto L_0x004e
            java.lang.Object r5 = r4.next()     // Catch:{ all -> 0x001d }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x001d }
            java.lang.String r6 = r0.getHost()     // Catch:{ all -> 0x001d }
            boolean r6 = r6.equals(r5)     // Catch:{ all -> 0x001d }
            if (r6 != 0) goto L_0x004c
            java.lang.String r6 = "."
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x001d }
            java.lang.String r5 = r6.concat(r5)     // Catch:{ all -> 0x001d }
            boolean r5 = r1.endsWith(r5)     // Catch:{ all -> 0x001d }
            if (r5 == 0) goto L_0x0026
        L_0x004c:
            com.bytedance.sdk.component.Is.iEF r3 = com.bytedance.sdk.component.Is.iEF.PRIVATE     // Catch:{ all -> 0x001d }
        L_0x004e:
            if (r3 != 0) goto L_0x006a
            com.bytedance.sdk.component.Is.PLq$Is r0 = r7.eV     // Catch:{ all -> 0x001d }
            if (r0 == 0) goto L_0x006a
            boolean r0 = r0.Is(r9)     // Catch:{ all -> 0x001d }
            if (r0 == 0) goto L_0x006a
            com.bytedance.sdk.component.Is.PLq$Is r0 = r7.eV     // Catch:{ all -> 0x001d }
            java.lang.String r1 = r10.Is()     // Catch:{ all -> 0x001d }
            boolean r0 = r0.Is(r9, r1)     // Catch:{ all -> 0x001d }
            if (r0 == 0) goto L_0x0068
            monitor-exit(r7)
            return r2
        L_0x0068:
            com.bytedance.sdk.component.Is.iEF r3 = com.bytedance.sdk.component.Is.iEF.PRIVATE     // Catch:{ all -> 0x001d }
        L_0x006a:
            if (r8 == 0) goto L_0x0071
            com.bytedance.sdk.component.Is.iEF r8 = r7.Is(r9, r10)     // Catch:{ all -> 0x001d }
            goto L_0x0075
        L_0x0071:
            com.bytedance.sdk.component.Is.iEF r8 = r7.vDE(r9, r10)     // Catch:{ all -> 0x001d }
        L_0x0075:
            if (r8 == 0) goto L_0x0079
            monitor-exit(r7)
            return r8
        L_0x0079:
            monitor-exit(r7)
            return r3
        L_0x007b:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.Is.ySz.Is(boolean, java.lang.String, com.bytedance.sdk.component.Is.vDE):com.bytedance.sdk.component.Is.iEF");
    }

    public final synchronized iEF vDE(String str, vDE vde) {
        return Is(str, vde, false);
    }

    public void vDE(HO.Is is) {
        if (this.Eq != null) {
            throw null;
        }
    }

    public final synchronized iEF Is(String str, vDE vde) throws feP.Is {
        return Is(str, vde, true);
    }

    public void Is(PLq.Is is) {
        this.eV = is;
    }

    public void Is(HO.Is is) {
        if (this.Eq != null) {
            throw null;
        }
    }

    private iEF Is(String str, vDE vde, boolean z) {
        if (!z || this.EM == null) {
            return null;
        }
        throw null;
    }
}
