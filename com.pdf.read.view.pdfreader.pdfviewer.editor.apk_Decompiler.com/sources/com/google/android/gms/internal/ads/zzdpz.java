package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;

public final class zzdpz {
    private final zzfds zza;
    private final zzdpw zzb;

    public zzdpz(zzfds zzfds, zzdpw zzdpw) {
        this.zza = zzfds;
        this.zzb = zzdpw;
    }

    public final zzbpq zza() throws RemoteException {
        zzbpq zzb2 = this.zza.zzb();
        if (zzb2 != null) {
            return zzb2;
        }
        int i = zze.zza;
        zzo.zzj("Unexpected call to adapter creator.");
        throw new RemoteException();
    }

    public final zzbrp zzb(String str) throws RemoteException {
        zzbrp zzc = zza().zzc(str);
        this.zzb.zzd(str, zzc);
        return zzc;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003c, code lost:
        if ("com.google.ads.mediation.customevent.CustomEventAdapter".equals(r6) != false) goto L_0x003e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.zzfdu zzc(java.lang.String r6, org.json.JSONObject r7) throws com.google.android.gms.internal.ads.zzfdd {
        /*
            r5 = this;
            java.lang.String r0 = "com.google.android.gms.ads.mediation.customevent.CustomEventAdapter"
            com.google.android.gms.internal.ads.zzfdu r1 = new com.google.android.gms.internal.ads.zzfdu     // Catch:{ all -> 0x0017 }
            java.lang.String r2 = "com.google.ads.mediation.admob.AdMobAdapter"
            boolean r2 = r2.equals(r6)     // Catch:{ all -> 0x0017 }
            if (r2 == 0) goto L_0x0019
            com.google.android.gms.internal.ads.zzbqr r7 = new com.google.android.gms.internal.ads.zzbqr     // Catch:{ all -> 0x0017 }
            com.google.ads.mediation.admob.AdMobAdapter r0 = new com.google.ads.mediation.admob.AdMobAdapter     // Catch:{ all -> 0x0017 }
            r0.<init>()     // Catch:{ all -> 0x0017 }
            r7.<init>((com.google.android.gms.ads.mediation.MediationAdapter) r0)     // Catch:{ all -> 0x0017 }
            goto L_0x006c
        L_0x0017:
            r7 = move-exception
            goto L_0x0075
        L_0x0019:
            java.lang.String r2 = "com.google.ads.mediation.admob.AdMobCustomTabsAdapter"
            boolean r2 = r2.equals(r6)     // Catch:{ all -> 0x0017 }
            if (r2 == 0) goto L_0x002c
            com.google.android.gms.internal.ads.zzbqr r7 = new com.google.android.gms.internal.ads.zzbqr     // Catch:{ all -> 0x0017 }
            com.google.android.gms.internal.ads.zzbsi r0 = new com.google.android.gms.internal.ads.zzbsi     // Catch:{ all -> 0x0017 }
            r0.<init>()     // Catch:{ all -> 0x0017 }
            r7.<init>((com.google.android.gms.ads.mediation.MediationAdapter) r0)     // Catch:{ all -> 0x0017 }
            goto L_0x006c
        L_0x002c:
            com.google.android.gms.internal.ads.zzbpq r2 = r5.zza()     // Catch:{ all -> 0x0017 }
            boolean r3 = r0.equals(r6)     // Catch:{ all -> 0x0017 }
            java.lang.String r4 = "com.google.ads.mediation.customevent.CustomEventAdapter"
            if (r3 != 0) goto L_0x003e
            boolean r3 = r4.equals(r6)     // Catch:{ all -> 0x0017 }
            if (r3 == 0) goto L_0x0068
        L_0x003e:
            java.lang.String r3 = "class_name"
            java.lang.String r7 = r7.getString(r3)     // Catch:{ JSONException -> 0x004f }
            boolean r3 = r2.zze(r7)     // Catch:{ JSONException -> 0x004f }
            if (r3 == 0) goto L_0x0051
            com.google.android.gms.internal.ads.zzbpt r7 = r2.zzb(r0)     // Catch:{ JSONException -> 0x004f }
            goto L_0x006c
        L_0x004f:
            r7 = move-exception
            goto L_0x0061
        L_0x0051:
            boolean r0 = r2.zzd(r7)     // Catch:{ JSONException -> 0x004f }
            if (r0 == 0) goto L_0x005c
            com.google.android.gms.internal.ads.zzbpt r7 = r2.zzb(r7)     // Catch:{ JSONException -> 0x004f }
            goto L_0x006c
        L_0x005c:
            com.google.android.gms.internal.ads.zzbpt r7 = r2.zzb(r4)     // Catch:{ JSONException -> 0x004f }
            goto L_0x006c
        L_0x0061:
            java.lang.String r0 = "Invalid custom event."
            int r3 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x0017 }
            com.google.android.gms.ads.internal.util.client.zzo.zzh(r0, r7)     // Catch:{ all -> 0x0017 }
        L_0x0068:
            com.google.android.gms.internal.ads.zzbpt r7 = r2.zzb(r6)     // Catch:{ all -> 0x0017 }
        L_0x006c:
            r1.<init>(r7)     // Catch:{ all -> 0x0017 }
            com.google.android.gms.internal.ads.zzdpw r7 = r5.zzb
            r7.zzc(r6, r1)
            return r1
        L_0x0075:
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzjM
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r0 = r1.zzb(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x008d
            com.google.android.gms.internal.ads.zzdpw r0 = r5.zzb
            r1 = 0
            r0.zzc(r6, r1)
        L_0x008d:
            com.google.android.gms.internal.ads.zzfdd r6 = new com.google.android.gms.internal.ads.zzfdd
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdpz.zzc(java.lang.String, org.json.JSONObject):com.google.android.gms.internal.ads.zzfdu");
    }

    public final boolean zzd() {
        return this.zza.zzb() != null;
    }
}
