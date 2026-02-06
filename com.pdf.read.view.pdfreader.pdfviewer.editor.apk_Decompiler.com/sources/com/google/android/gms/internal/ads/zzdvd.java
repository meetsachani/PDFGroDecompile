package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

public final class zzdvd {
    private final zzdun zza;
    private final zzdpw zzb;
    private final Object zzc = new Object();
    private final List zzd;
    private boolean zze;

    public zzdvd(zzdun zzdun, zzdpw zzdpw) {
        this.zza = zzdun;
        this.zzb = zzdpw;
        this.zzd = new ArrayList();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x005d, code lost:
        r3 = r12.zzb.zza(r1.zza);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzd(java.util.List r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.zzc
            monitor-enter(r0)
            boolean r1 = r12.zze     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x000c
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return
        L_0x0009:
            r13 = move-exception
            goto L_0x008c
        L_0x000c:
            java.util.Iterator r13 = r13.iterator()     // Catch:{ all -> 0x0009 }
        L_0x0010:
            boolean r1 = r13.hasNext()     // Catch:{ all -> 0x0009 }
            r2 = 1
            if (r1 == 0) goto L_0x0088
            java.lang.Object r1 = r13.next()     // Catch:{ all -> 0x0009 }
            com.google.android.gms.internal.ads.zzbmd r1 = (com.google.android.gms.internal.ads.zzbmd) r1     // Catch:{ all -> 0x0009 }
            com.google.android.gms.internal.ads.zzbcv r3 = com.google.android.gms.internal.ads.zzbde.zzjL     // Catch:{ all -> 0x0009 }
            com.google.android.gms.internal.ads.zzbdc r4 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0009 }
            java.lang.Object r3 = r4.zzb(r3)     // Catch:{ all -> 0x0009 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x0009 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x0009 }
            if (r3 == 0) goto L_0x0047
            com.google.android.gms.internal.ads.zzdpw r3 = r12.zzb     // Catch:{ all -> 0x0009 }
            java.lang.String r4 = r1.zza     // Catch:{ all -> 0x0009 }
            com.google.android.gms.internal.ads.zzdpv r3 = r3.zza(r4)     // Catch:{ all -> 0x0009 }
            if (r3 == 0) goto L_0x0044
            com.google.android.gms.internal.ads.zzbse r3 = r3.zzc     // Catch:{ all -> 0x0009 }
            if (r3 != 0) goto L_0x003e
            goto L_0x0044
        L_0x003e:
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0009 }
        L_0x0042:
            r6 = r3
            goto L_0x004a
        L_0x0044:
            java.lang.String r3 = ""
            goto L_0x0042
        L_0x0047:
            java.lang.String r3 = ""
            goto L_0x0042
        L_0x004a:
            com.google.android.gms.internal.ads.zzbcv r3 = com.google.android.gms.internal.ads.zzbde.zzjM     // Catch:{ all -> 0x0009 }
            com.google.android.gms.internal.ads.zzbdc r4 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0009 }
            java.lang.Object r3 = r4.zzb(r3)     // Catch:{ all -> 0x0009 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x0009 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x0009 }
            r4 = 0
            if (r3 == 0) goto L_0x0067
            com.google.android.gms.internal.ads.zzdpw r3 = r12.zzb     // Catch:{ all -> 0x0009 }
            java.lang.String r5 = r1.zza     // Catch:{ all -> 0x0009 }
            com.google.android.gms.internal.ads.zzdpv r3 = r3.zza(r5)     // Catch:{ all -> 0x0009 }
            if (r3 != 0) goto L_0x0069
        L_0x0067:
            r11 = r4
            goto L_0x006e
        L_0x0069:
            boolean r3 = r3.zzd     // Catch:{ all -> 0x0009 }
            if (r3 == 0) goto L_0x0067
            r11 = r2
        L_0x006e:
            java.util.List r2 = r12.zzd     // Catch:{ all -> 0x0009 }
            com.google.android.gms.internal.ads.zzdvc r3 = new com.google.android.gms.internal.ads.zzdvc     // Catch:{ all -> 0x0009 }
            java.lang.String r5 = r1.zza     // Catch:{ all -> 0x0009 }
            com.google.android.gms.internal.ads.zzdpw r4 = r12.zzb     // Catch:{ all -> 0x0009 }
            java.lang.String r7 = r4.zzb(r5)     // Catch:{ all -> 0x0009 }
            boolean r8 = r1.zzb     // Catch:{ all -> 0x0009 }
            java.lang.String r9 = r1.zzd     // Catch:{ all -> 0x0009 }
            int r10 = r1.zzc     // Catch:{ all -> 0x0009 }
            r4 = r3
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x0009 }
            r2.add(r3)     // Catch:{ all -> 0x0009 }
            goto L_0x0010
        L_0x0088:
            r12.zze = r2     // Catch:{ all -> 0x0009 }
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return
        L_0x008c:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdvd.zzd(java.util.List):void");
    }

    public final JSONArray zza() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.zzc) {
            try {
                if (!this.zze) {
                    zzdun zzdun = this.zza;
                    if (zzdun.zzt()) {
                        zzd(zzdun.zzg());
                    } else {
                        zzc();
                    }
                }
                for (zzdvc zza2 : this.zzd) {
                    jSONArray.put(zza2.zza());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONArray;
    }

    public final void zzc() {
        this.zza.zzs(new zzdvb(this));
    }
}
