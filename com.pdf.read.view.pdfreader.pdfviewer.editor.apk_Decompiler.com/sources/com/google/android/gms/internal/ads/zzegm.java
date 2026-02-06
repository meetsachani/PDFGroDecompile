package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class zzegm {
    private final Map zza = new HashMap();
    private final List zzb = new ArrayList();
    private final zzgeh zzc;
    private final List zzd = new ArrayList();
    private final Set zze = new HashSet();
    private zzehc zzf;
    private int zzg = Integer.MAX_VALUE;
    private final String zzh;
    private final int zzi;
    private final zzehb zzj;
    private zzfca zzk;
    private boolean zzl;

    public zzegm(zzfcn zzfcn, zzehb zzehb, zzgeh zzgeh) {
        this.zzl = false;
        this.zzi = zzfcn.zzb.zzb.zzr;
        this.zzj = zzehb;
        this.zzc = zzgeh;
        this.zzh = zzehi.zzc(zzfcn);
        List list = zzfcn.zzb.zza;
        for (int i = 0; i < list.size(); i++) {
            this.zza.put((zzfca) list.get(i), Integer.valueOf(i));
        }
        this.zzb.addAll(list);
    }

    private final synchronized void zze() {
        this.zzj.zzi(this.zzk);
        zzehc zzehc = this.zzf;
        if (zzehc != null) {
            this.zzc.zzc(zzehc);
        } else {
            this.zzc.zzd(new zzehf(3, this.zzh));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003d, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized boolean zzf(boolean r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.util.List r0 = r4.zzb     // Catch:{ all -> 0x0022 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0022 }
        L_0x0007:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0022 }
            if (r1 == 0) goto L_0x003c
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0022 }
            com.google.android.gms.internal.ads.zzfca r1 = (com.google.android.gms.internal.ads.zzfca) r1     // Catch:{ all -> 0x0022 }
            java.util.Map r2 = r4.zza     // Catch:{ all -> 0x0022 }
            java.lang.Object r2 = r2.get(r1)     // Catch:{ all -> 0x0022 }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0022 }
            if (r2 == 0) goto L_0x0024
            int r2 = r2.intValue()     // Catch:{ all -> 0x0022 }
            goto L_0x0027
        L_0x0022:
            r5 = move-exception
            goto L_0x003f
        L_0x0024:
            r2 = 2147483647(0x7fffffff, float:NaN)
        L_0x0027:
            if (r5 != 0) goto L_0x0033
            java.util.Set r3 = r4.zze     // Catch:{ all -> 0x0022 }
            java.lang.String r1 = r1.zzat     // Catch:{ all -> 0x0022 }
            boolean r1 = r3.contains(r1)     // Catch:{ all -> 0x0022 }
            if (r1 != 0) goto L_0x0007
        L_0x0033:
            int r1 = r4.zzg     // Catch:{ all -> 0x0022 }
            if (r2 >= r1) goto L_0x003a
            monitor-exit(r4)
            r5 = 1
            return r5
        L_0x003a:
            if (r2 <= r1) goto L_0x0007
        L_0x003c:
            monitor-exit(r4)
            r5 = 0
            return r5
        L_0x003f:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzegm.zzf(boolean):boolean");
    }

    private final synchronized boolean zzg() {
        try {
            for (zzfca zzfca : this.zzd) {
                Integer num = (Integer) this.zza.get(zzfca);
                if ((num != null ? num.intValue() : Integer.MAX_VALUE) < this.zzg) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0015, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized boolean zzh() {
        /*
            r2 = this;
            monitor-enter(r2)
            r0 = 1
            boolean r1 = r2.zzf(r0)     // Catch:{ all -> 0x0012 }
            if (r1 != 0) goto L_0x0014
            boolean r1 = r2.zzg()     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x000f
            goto L_0x0014
        L_0x000f:
            monitor-exit(r2)
            r0 = 0
            return r0
        L_0x0012:
            r0 = move-exception
            goto L_0x0016
        L_0x0014:
            monitor-exit(r2)
            return r0
        L_0x0016:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzegm.zzh():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0041, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized boolean zzi() {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.zzl     // Catch:{ all -> 0x0025 }
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r3)
            return r1
        L_0x0008:
            java.util.List r0 = r3.zzb     // Catch:{ all -> 0x0025 }
            boolean r2 = r0.isEmpty()     // Catch:{ all -> 0x0025 }
            if (r2 != 0) goto L_0x0027
            java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x0025 }
            com.google.android.gms.internal.ads.zzfca r0 = (com.google.android.gms.internal.ads.zzfca) r0     // Catch:{ all -> 0x0025 }
            boolean r0 = r0.zzav     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0027
            java.util.List r0 = r3.zzd     // Catch:{ all -> 0x0025 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0023
            goto L_0x0027
        L_0x0023:
            monitor-exit(r3)
            return r1
        L_0x0025:
            r0 = move-exception
            goto L_0x0042
        L_0x0027:
            boolean r0 = r3.zzd()     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x0040
            java.util.List r0 = r3.zzd     // Catch:{ all -> 0x0025 }
            int r2 = r3.zzi     // Catch:{ all -> 0x0025 }
            int r0 = r0.size()     // Catch:{ all -> 0x0025 }
            if (r0 >= r2) goto L_0x0040
            boolean r0 = r3.zzf(r1)     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0040
            monitor-exit(r3)
            r0 = 1
            return r0
        L_0x0040:
            monitor-exit(r3)
            return r1
        L_0x0042:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzegm.zzi():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0044, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.google.android.gms.internal.ads.zzfca zza() {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.zzi()     // Catch:{ all -> 0x002b }
            if (r0 == 0) goto L_0x0043
            r0 = 0
        L_0x0008:
            java.util.List r1 = r6.zzb     // Catch:{ all -> 0x002b }
            int r2 = r1.size()     // Catch:{ all -> 0x002b }
            if (r0 >= r2) goto L_0x0043
            java.lang.Object r2 = r1.get(r0)     // Catch:{ all -> 0x002b }
            com.google.android.gms.internal.ads.zzfca r2 = (com.google.android.gms.internal.ads.zzfca) r2     // Catch:{ all -> 0x002b }
            java.lang.String r3 = r2.zzat     // Catch:{ all -> 0x002b }
            java.util.Set r4 = r6.zze     // Catch:{ all -> 0x002b }
            boolean r5 = r4.contains(r3)     // Catch:{ all -> 0x002b }
            if (r5 == 0) goto L_0x0023
            int r0 = r0 + 1
            goto L_0x0008
        L_0x0023:
            boolean r5 = r2.zzav     // Catch:{ all -> 0x002b }
            if (r5 == 0) goto L_0x002d
            r5 = 1
            r6.zzl = r5     // Catch:{ all -> 0x002b }
            goto L_0x002d
        L_0x002b:
            r0 = move-exception
            goto L_0x0046
        L_0x002d:
            boolean r5 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x002b }
            if (r5 != 0) goto L_0x0036
            r4.add(r3)     // Catch:{ all -> 0x002b }
        L_0x0036:
            java.util.List r3 = r6.zzd     // Catch:{ all -> 0x002b }
            r3.add(r2)     // Catch:{ all -> 0x002b }
            java.lang.Object r0 = r1.remove(r0)     // Catch:{ all -> 0x002b }
            com.google.android.gms.internal.ads.zzfca r0 = (com.google.android.gms.internal.ads.zzfca) r0     // Catch:{ all -> 0x002b }
            monitor-exit(r6)
            return r0
        L_0x0043:
            monitor-exit(r6)
            r0 = 0
            return r0
        L_0x0046:
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzegm.zza():com.google.android.gms.internal.ads.zzfca");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0024, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzb(java.lang.Throwable r1, com.google.android.gms.internal.ads.zzfca r2) {
        /*
            r0 = this;
            monitor-enter(r0)
            r1 = 0
            r0.zzl = r1     // Catch:{ all -> 0x0021 }
            java.util.List r1 = r0.zzd     // Catch:{ all -> 0x0021 }
            r1.remove(r2)     // Catch:{ all -> 0x0021 }
            java.util.Set r1 = r0.zze     // Catch:{ all -> 0x0021 }
            java.lang.String r2 = r2.zzat     // Catch:{ all -> 0x0021 }
            r1.remove(r2)     // Catch:{ all -> 0x0021 }
            boolean r1 = r0.zzd()     // Catch:{ all -> 0x0021 }
            if (r1 != 0) goto L_0x0023
            boolean r1 = r0.zzh()     // Catch:{ all -> 0x0021 }
            if (r1 != 0) goto L_0x0023
            r0.zze()     // Catch:{ all -> 0x0021 }
            monitor-exit(r0)
            return
        L_0x0021:
            r1 = move-exception
            goto L_0x0025
        L_0x0023:
            monitor-exit(r0)
            return
        L_0x0025:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzegm.zzb(java.lang.Throwable, com.google.android.gms.internal.ads.zzfca):void");
    }

    public final synchronized void zzc(zzehc zzehc, zzfca zzfca) {
        this.zzl = false;
        this.zzd.remove(zzfca);
        if (zzd()) {
            zzehc.zzr();
            return;
        }
        Integer num = (Integer) this.zza.get(zzfca);
        int intValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        if (intValue > this.zzg) {
            this.zzj.zzm(zzfca);
            return;
        }
        if (this.zzf != null) {
            this.zzj.zzm(this.zzk);
        }
        this.zzg = intValue;
        this.zzf = zzehc;
        this.zzk = zzfca;
        if (!zzh()) {
            zze();
        }
    }

    public final synchronized boolean zzd() {
        return this.zzc.isDone();
    }
}
