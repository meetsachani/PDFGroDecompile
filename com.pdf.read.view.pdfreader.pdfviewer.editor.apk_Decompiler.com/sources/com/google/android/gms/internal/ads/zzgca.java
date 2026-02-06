package com.google.android.gms.internal.ads;

import com.ironsource.d9;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

abstract class zzgca extends zzgdd implements Runnable {
    public static final /* synthetic */ int zzd = 0;
    C5537OooOoOO zza;
    Class zzb;
    Object zzc;

    public zzgca(C5537OooOoOO oooOoOO, Class cls, Object obj) {
        oooOoOO.getClass();
        this.zza = oooOoOO;
        this.zzb = cls;
        this.zzc = obj;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x006b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r10 = this;
            oOOO0O0O.o0Ooooo0.OooOoOO r0 = r10.zza
            java.lang.Class r1 = r10.zzb
            java.lang.Object r2 = r10.zzc
            r3 = 0
            r4 = 1
            if (r0 != 0) goto L_0x000c
            r5 = r4
            goto L_0x000d
        L_0x000c:
            r5 = r3
        L_0x000d:
            if (r1 != 0) goto L_0x0011
            r6 = r4
            goto L_0x0012
        L_0x0011:
            r6 = r3
        L_0x0012:
            r5 = r5 | r6
            if (r2 != 0) goto L_0x0016
            r3 = r4
        L_0x0016:
            r3 = r3 | r5
            if (r3 != 0) goto L_0x0092
            boolean r3 = r10.isCancelled()
            if (r3 == 0) goto L_0x0021
            goto L_0x0092
        L_0x0021:
            r3 = 0
            r10.zza = r3
            boolean r4 = r0 instanceof com.google.android.gms.internal.ads.zzger     // Catch:{ ExecutionException -> 0x0032, all -> 0x0030 }
            if (r4 == 0) goto L_0x0034
            r4 = r0
            com.google.android.gms.internal.ads.zzger r4 = (com.google.android.gms.internal.ads.zzger) r4     // Catch:{ ExecutionException -> 0x0032, all -> 0x0030 }
            java.lang.Throwable r4 = r4.zzi()     // Catch:{ ExecutionException -> 0x0032, all -> 0x0030 }
            goto L_0x0035
        L_0x0030:
            r4 = move-exception
            goto L_0x003c
        L_0x0032:
            r4 = move-exception
            goto L_0x003e
        L_0x0034:
            r4 = r3
        L_0x0035:
            if (r4 != 0) goto L_0x003c
            java.lang.Object r5 = com.google.android.gms.internal.ads.zzgdn.zzp(r0)     // Catch:{ ExecutionException -> 0x0032, all -> 0x0030 }
            goto L_0x0065
        L_0x003c:
            r5 = r3
            goto L_0x0065
        L_0x003e:
            java.lang.Throwable r5 = r4.getCause()
            if (r5 != 0) goto L_0x0063
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.Class r6 = r0.getClass()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r7 = "Future type "
            java.lang.String r8 = " threw "
            java.lang.String r9 = " without a cause"
            java.lang.String r4 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO00o(r7, r6, r8, r4, r9)
            r5.<init>(r4)
        L_0x0063:
            r4 = r5
            goto L_0x003c
        L_0x0065:
            if (r4 != 0) goto L_0x006b
            r10.zzc(r5)
            return
        L_0x006b:
            boolean r1 = r1.isInstance(r4)
            if (r1 == 0) goto L_0x008f
            java.lang.Object r0 = r10.zze(r2, r4)     // Catch:{ all -> 0x007d }
            r10.zzb = r3
            r10.zzc = r3
            r10.zzf(r0)
            return
        L_0x007d:
            r0 = move-exception
            com.google.android.gms.internal.ads.zzgeg.zza(r0)     // Catch:{ all -> 0x0089 }
            r10.zzd(r0)     // Catch:{ all -> 0x0089 }
            r10.zzb = r3
            r10.zzc = r3
            return
        L_0x0089:
            r0 = move-exception
            r10.zzb = r3
            r10.zzc = r3
            throw r0
        L_0x008f:
            r10.zzn(r0)
        L_0x0092:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgca.run():void");
    }

    public final String zza() {
        C5537OooOoOO oooOoOO = this.zza;
        Class cls = this.zzb;
        Object obj = this.zzc;
        String zza2 = super.zza();
        String OooO00o = oooOoOO != null ? OooOOO0.OooO00o("inputFuture=[", oooOoOO.toString(), "], ") : "";
        if (cls != null && obj != null) {
            String obj2 = cls.toString();
            String obj3 = obj.toString();
            return OooO00o + "exceptionType=[" + obj2 + "], fallback=[" + obj3 + d9.i.e;
        } else if (zza2 != null) {
            return OooO00o.concat(zza2);
        } else {
            return null;
        }
    }

    public final void zzb() {
        zzl(this.zza);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    public abstract Object zze(Object obj, Throwable th) throws Exception;

    public abstract void zzf(Object obj);
}
