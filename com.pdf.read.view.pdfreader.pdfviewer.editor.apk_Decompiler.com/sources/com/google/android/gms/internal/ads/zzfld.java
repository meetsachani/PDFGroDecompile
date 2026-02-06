package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.client.zzce;
import com.google.android.gms.ads.internal.client.zzch;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzea;
import com.google.android.gms.ads.internal.client.zzfv;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public abstract class zzfld {
    protected final ClientApi zza;
    protected final Context zzb;
    protected final int zzc;
    protected final zzbpq zzd;
    protected zzfv zze;
    protected AtomicBoolean zzf;
    @Nullable
    protected zzch zzg;
    @Nullable
    private zzce zzh;
    private final Queue zzi;
    private final zzfkg zzj;
    private final String zzk;
    private AtomicBoolean zzl;
    private final ScheduledExecutorService zzm;
    private AtomicBoolean zzn;
    private AtomicBoolean zzo;
    /* access modifiers changed from: private */
    public zzfkl zzp;
    /* access modifiers changed from: private */
    public final Clock zzq;
    /* access modifiers changed from: private */
    public final zzfkt zzr;

    public zzfld(ClientApi clientApi, Context context, int i, zzbpq zzbpq, @NonNull zzfv zzfv, @Nullable zzce zzce, @NonNull ScheduledExecutorService scheduledExecutorService, zzfkg zzfkg, Clock clock) {
        this("none", clientApi, context, i, zzbpq, zzfv, scheduledExecutorService, zzfkg, clock);
        this.zzh = zzce;
    }

    /* access modifiers changed from: private */
    public final String zzD() {
        return true != "none".equals(this.zzk) ? "2" : "1";
    }

    private final synchronized void zzE(Object obj) {
        try {
            Clock clock = this.zzq;
            zzfku zzfku = new zzfku(obj, clock);
            this.zzi.add(zzfku);
            zzea zza2 = zza(obj);
            long currentTimeMillis = clock.currentTimeMillis();
            if (this.zzn.get()) {
                zzs.zza.post(new zzfky(this, zza2));
            }
            ScheduledExecutorService scheduledExecutorService = this.zzm;
            scheduledExecutorService.execute(new zzfkz(this, currentTimeMillis, zza2));
            scheduledExecutorService.schedule(new zzfkx(this), zzfku.zza(), TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* access modifiers changed from: private */
    public final synchronized void zzF(Throwable th) {
        try {
            this.zzl.set(false);
            if (th instanceof zzfka) {
                if (((zzfka) th).zza() == 0) {
                    throw null;
                }
            }
            zzN(true);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* access modifiers changed from: private */
    public final synchronized void zzG(Object obj) {
        try {
            boolean z = false;
            this.zzl.set(false);
            if (obj != null) {
                this.zzj.zzc();
                this.zzo.set(true);
                zzE(obj);
            }
            if (obj == null) {
                z = true;
            }
            zzN(z);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r3 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call onAdPreloaded");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0027, code lost:
        return;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x001f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x000d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzH(@androidx.annotation.Nullable com.google.android.gms.ads.internal.client.zzea r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.ads.internal.client.zzce r0 = r2.zzh     // Catch:{ all -> 0x000b }
            if (r0 == 0) goto L_0x0014
            com.google.android.gms.ads.internal.client.zzfv r1 = r2.zze     // Catch:{ RemoteException -> 0x000d }
            r0.zze(r1)     // Catch:{ RemoteException -> 0x000d }
            goto L_0x0014
        L_0x000b:
            r3 = move-exception
            goto L_0x002a
        L_0x000d:
            int r0 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x000b }
            java.lang.String r0 = "Failed to call onAdsAvailable"
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch:{ all -> 0x000b }
        L_0x0014:
            com.google.android.gms.ads.internal.client.zzch r0 = r2.zzg     // Catch:{ all -> 0x000b }
            if (r0 == 0) goto L_0x0028
            java.lang.String r1 = r2.zzk     // Catch:{ RemoteException -> 0x001f }
            r0.zzf(r1, r3)     // Catch:{ RemoteException -> 0x001f }
            monitor-exit(r2)
            return
        L_0x001f:
            int r3 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x000b }
            java.lang.String r3 = "Failed to call onAdPreloaded"
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r3)     // Catch:{ all -> 0x000b }
            monitor-exit(r2)
            return
        L_0x0028:
            monitor-exit(r2)
            return
        L_0x002a:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfld.zzH(com.google.android.gms.ads.internal.client.zzea):void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r0 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call onAdsExhausted");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0027, code lost:
        return;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x001f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x000d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzI() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.ads.internal.client.zzce r0 = r2.zzh     // Catch:{ all -> 0x000b }
            if (r0 == 0) goto L_0x0014
            com.google.android.gms.ads.internal.client.zzfv r1 = r2.zze     // Catch:{ RemoteException -> 0x000d }
            r0.zzf(r1)     // Catch:{ RemoteException -> 0x000d }
            goto L_0x0014
        L_0x000b:
            r0 = move-exception
            goto L_0x002a
        L_0x000d:
            int r0 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x000b }
            java.lang.String r0 = "Failed to call onAdsExhausted"
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch:{ all -> 0x000b }
        L_0x0014:
            com.google.android.gms.ads.internal.client.zzch r0 = r2.zzg     // Catch:{ all -> 0x000b }
            if (r0 == 0) goto L_0x0028
            java.lang.String r1 = r2.zzk     // Catch:{ RemoteException -> 0x001f }
            r0.zzg(r1)     // Catch:{ RemoteException -> 0x001f }
            monitor-exit(r2)
            return
        L_0x001f:
            int r0 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x000b }
            java.lang.String r0 = "Failed to call onAdsExhausted"
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch:{ all -> 0x000b }
            monitor-exit(r2)
            return
        L_0x0028:
            monitor-exit(r2)
            return
        L_0x002a:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfld.zzI():void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:9|10|11|12) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
        r3 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call onAdFailedToPreload");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0016, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x000e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzJ(com.google.android.gms.ads.internal.client.zze r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.ads.internal.client.zzch r0 = r2.zzg     // Catch:{ all -> 0x000c }
            if (r0 == 0) goto L_0x0017
            java.lang.String r1 = r2.zzk     // Catch:{ RemoteException -> 0x000e }
            r0.zze(r1, r3)     // Catch:{ RemoteException -> 0x000e }
            monitor-exit(r2)
            return
        L_0x000c:
            r3 = move-exception
            goto L_0x0019
        L_0x000e:
            int r3 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x000c }
            java.lang.String r3 = "Failed to call onAdFailedToPreload"
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r3)     // Catch:{ all -> 0x000c }
            monitor-exit(r2)
            return
        L_0x0017:
            monitor-exit(r2)
            return
        L_0x0019:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfld.zzJ(com.google.android.gms.ads.internal.client.zze):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0039, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized void zzK() {
        /*
            r2 = this;
            monitor-enter(r2)
            java.util.concurrent.atomic.AtomicBoolean r0 = r2.zzo     // Catch:{ all -> 0x002a }
            boolean r0 = r0.get()     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x0038
            java.util.Queue r0 = r2.zzi     // Catch:{ all -> 0x002a }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x0038
            java.util.concurrent.atomic.AtomicBoolean r0 = r2.zzo     // Catch:{ all -> 0x002a }
            r1 = 0
            r0.set(r1)     // Catch:{ all -> 0x002a }
            java.util.concurrent.atomic.AtomicBoolean r0 = r2.zzn     // Catch:{ all -> 0x002a }
            boolean r0 = r0.get()     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x002c
            com.google.android.gms.internal.ads.zzfrw r0 = com.google.android.gms.ads.internal.util.zzs.zza     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.zzflb r1 = new com.google.android.gms.internal.ads.zzflb     // Catch:{ all -> 0x002a }
            r1.<init>(r2)     // Catch:{ all -> 0x002a }
            r0.post(r1)     // Catch:{ all -> 0x002a }
            goto L_0x002c
        L_0x002a:
            r0 = move-exception
            goto L_0x003a
        L_0x002c:
            java.util.concurrent.ScheduledExecutorService r0 = r2.zzm     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.zzflc r1 = new com.google.android.gms.internal.ads.zzflc     // Catch:{ all -> 0x002a }
            r1.<init>(r2)     // Catch:{ all -> 0x002a }
            r0.execute(r1)     // Catch:{ all -> 0x002a }
            monitor-exit(r2)
            return
        L_0x0038:
            monitor-exit(r2)
            return
        L_0x003a:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfld.zzK():void");
    }

    /* access modifiers changed from: private */
    public final synchronized void zzL(zze zze2) {
        try {
            if (this.zzn.get()) {
                zzs.zza.post(new zzfla(this, zze2));
            }
            this.zzl.set(false);
            int i = zze2.zza;
            if (i == 1 || i == 8 || i == 10 || i == 11) {
                zzfv zzfv = this.zze;
                String str = "Preloading " + zzfv.zzb + ", for adUnitId:" + zzfv.zza + ", Ad load failed. Stop preloading due to non-retriable error:";
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                zzo.zzi(str);
                this.zzf.set(false);
                zzfkr zzfkr = new zzfkr(this.zze.zza, zze());
                zzfkr.zzb(this.zzk);
                this.zzp.zzk(this.zzq.currentTimeMillis(), new zzfkt(zzfkr, (zzfks) null), zze2, this.zze.zzd, zzd(), zzD());
                return;
            }
            zzN(true);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void zzM() {
        Iterator it2 = this.zzi.iterator();
        while (it2.hasNext()) {
            if (((zzfku) it2.next()).zzd()) {
                it2.remove();
            }
        }
    }

    private final synchronized void zzN(boolean z) {
        try {
            zzfkg zzfkg = this.zzj;
            if (!zzfkg.zze()) {
                if (z) {
                    zzfkg.zzb();
                }
                this.zzm.schedule(new zzfkx(this), zzfkg.zza(), TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* access modifiers changed from: private */
    @Nullable
    public static final String zzO(@Nullable zzea zzea) {
        if (!(zzea instanceof zzcvr)) {
            return null;
        }
        return ((zzcvr) zzea).zzl();
    }

    public static /* bridge */ /* synthetic */ double zzc(zzfld zzfld, zzea zzea) {
        if (!(zzea instanceof zzcvr)) {
            return 0.0d;
        }
        return ((zzcvr) zzea).zzc();
    }

    public final void zzA() {
        this.zzf.set(false);
        this.zzn.set(false);
    }

    public final void zzB(int i) {
        Preconditions.checkArgument(i > 0);
        AdFormat adFormat = AdFormat.getAdFormat(this.zze.zzb);
        int i2 = this.zze.zzd;
        synchronized (this) {
            try {
                zzfv zzfv = this.zze;
                this.zze = new zzfv(zzfv.zza, zzfv.zzb, zzfv.zzc, i > 0 ? i : zzfv.zzd);
                Queue queue = this.zzi;
                if (queue.size() > i) {
                    if (((Boolean) zzbd.zzc().zzb(zzbde.zzv)).booleanValue()) {
                        ArrayList arrayList = new ArrayList();
                        for (int i3 = 0; i3 < i; i3++) {
                            zzfku zzfku = (zzfku) queue.poll();
                            if (zzfku != null) {
                                arrayList.add(zzfku);
                            }
                        }
                        queue.clear();
                        queue.addAll(arrayList);
                    }
                }
            } finally {
                while (true) {
                }
            }
        }
        zzfkl zzfkl = this.zzp;
        if (zzfkl != null && adFormat != null) {
            zzfkl.zza(i2, i, this.zzq.currentTimeMillis(), new zzfkt(new zzfkr(this.zze.zza, adFormat), (zzfks) null));
        }
    }

    public final synchronized boolean zzC() {
        zzM();
        return !this.zzi.isEmpty();
    }

    @Nullable
    public abstract zzea zza(Object obj);

    public abstract C5537OooOoOO zzb(Context context);

    public final synchronized int zzd() {
        return this.zzi.size();
    }

    @Nullable
    public final AdFormat zze() {
        return AdFormat.getAdFormat(this.zze.zzb);
    }

    public final synchronized zzfld zzh() {
        this.zzm.submit(new zzfkx(this));
        return this;
    }

    @Nullable
    public final synchronized Object zzj() {
        zzfku zzfku = (zzfku) this.zzi.peek();
        if (zzfku == null) {
            return null;
        }
        return zzfku.zzc();
    }

    @Nullable
    public final synchronized Object zzk() {
        try {
            this.zzj.zzc();
            Queue queue = this.zzi;
            zzfku zzfku = (zzfku) queue.poll();
            this.zzo.set(zzfku != null);
            if (zzfku == null) {
                zzfku = null;
            } else if (!queue.isEmpty()) {
                zzfku zzfku2 = (zzfku) queue.peek();
                AdFormat adFormat = AdFormat.getAdFormat(this.zze.zzb);
                String zzO = zzO(zza(zzfku.zzc()));
                if (!(zzfku2 == null || adFormat == null || zzO == null || zzfku2.zzb() >= zzfku.zzb())) {
                    this.zzp.zzn(this.zzq.currentTimeMillis(), this.zze.zzd, zzd(), zzO, this.zzr, zzD());
                }
            }
            zzw();
            if (zzfku == null) {
                return null;
            }
            return zzfku.zzc();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String zzn() {
        return this.zzk;
    }

    @Nullable
    public final synchronized String zzo() {
        Object zzj2;
        zzj2 = zzj();
        return zzO(zzj2 == null ? null : zza(zzj2));
    }

    public final void zzv() {
        this.zzi.clear();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0061, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzw() {
        /*
            r3 = this;
            monitor-enter(r3)
            r3.zzM()     // Catch:{ all -> 0x004e }
            r3.zzK()     // Catch:{ all -> 0x004e }
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.zzl     // Catch:{ all -> 0x004e }
            boolean r0 = r0.get()     // Catch:{ all -> 0x004e }
            if (r0 != 0) goto L_0x0060
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.zzf     // Catch:{ all -> 0x004e }
            boolean r0 = r0.get()     // Catch:{ all -> 0x004e }
            if (r0 == 0) goto L_0x0060
            java.util.Queue r0 = r3.zzi     // Catch:{ all -> 0x004e }
            int r0 = r0.size()     // Catch:{ all -> 0x004e }
            com.google.android.gms.ads.internal.client.zzfv r1 = r3.zze     // Catch:{ all -> 0x004e }
            int r1 = r1.zzd     // Catch:{ all -> 0x004e }
            if (r0 < r1) goto L_0x0024
            goto L_0x0060
        L_0x0024:
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.zzl     // Catch:{ all -> 0x004e }
            r1 = 1
            r0.set(r1)     // Catch:{ all -> 0x004e }
            com.google.android.gms.internal.ads.zzazx r0 = com.google.android.gms.ads.internal.zzv.zzb()     // Catch:{ all -> 0x004e }
            android.app.Activity r0 = r0.zza()     // Catch:{ all -> 0x004e }
            if (r0 != 0) goto L_0x0050
            com.google.android.gms.ads.internal.client.zzfv r0 = r3.zze     // Catch:{ all -> 0x004e }
            java.lang.String r0 = r0.zza     // Catch:{ all -> 0x004e }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x004e }
            int r1 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x004e }
            java.lang.String r1 = "Empty activity context at preloading: "
            java.lang.String r0 = r1.concat(r0)     // Catch:{ all -> 0x004e }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch:{ all -> 0x004e }
            android.content.Context r0 = r3.zzb     // Catch:{ all -> 0x004e }
            oOOO0O0O.o0Ooooo0.OooOoOO r0 = r3.zzb(r0)     // Catch:{ all -> 0x004e }
            goto L_0x0054
        L_0x004e:
            r0 = move-exception
            goto L_0x0062
        L_0x0050:
            oOOO0O0O.o0Ooooo0.OooOoOO r0 = r3.zzb(r0)     // Catch:{ all -> 0x004e }
        L_0x0054:
            com.google.android.gms.internal.ads.zzfkv r1 = new com.google.android.gms.internal.ads.zzfkv     // Catch:{ all -> 0x004e }
            r1.<init>(r3)     // Catch:{ all -> 0x004e }
            java.util.concurrent.ScheduledExecutorService r2 = r3.zzm     // Catch:{ all -> 0x004e }
            com.google.android.gms.internal.ads.zzgdn.zzr(r0, r1, r2)     // Catch:{ all -> 0x004e }
            monitor-exit(r3)
            return
        L_0x0060:
            monitor-exit(r3)
            return
        L_0x0062:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfld.zzw():void");
    }

    public final synchronized void zzx(int i) {
        Preconditions.checkArgument(i >= 5);
        this.zzj.zzd(i);
    }

    public final synchronized void zzy() {
        this.zzf.set(true);
        this.zzn.set(true);
        this.zzm.submit(new zzfkx(this));
    }

    public final void zzz(zzfkl zzfkl) {
        this.zzp = zzfkl;
    }

    public zzfld(String str, ClientApi clientApi, Context context, int i, zzbpq zzbpq, @NonNull zzfv zzfv, @Nullable zzch zzch, @NonNull ScheduledExecutorService scheduledExecutorService, zzfkg zzfkg, Clock clock) {
        this(str, clientApi, context, i, zzbpq, zzfv, scheduledExecutorService, zzfkg, clock);
        this.zzg = zzch;
    }

    private zzfld(String str, ClientApi clientApi, Context context, int i, zzbpq zzbpq, @NonNull zzfv zzfv, @NonNull ScheduledExecutorService scheduledExecutorService, zzfkg zzfkg, Clock clock) {
        this.zzk = str;
        this.zza = clientApi;
        this.zzb = context;
        this.zzc = i;
        this.zzd = zzbpq;
        this.zze = zzfv;
        this.zzi = new PriorityQueue(Math.max(1, zzfv.zzd), new zzfkw(this));
        this.zzf = new AtomicBoolean(true);
        this.zzl = new AtomicBoolean(false);
        this.zzm = scheduledExecutorService;
        this.zzj = zzfkg;
        this.zzn = new AtomicBoolean(true);
        this.zzo = new AtomicBoolean(false);
        this.zzq = clock;
        zzfkr zzfkr = new zzfkr(zzfv.zza, AdFormat.getAdFormat(this.zze.zzb));
        zzfkr.zzb(str);
        this.zzr = new zzfkt(zzfkr, (zzfks) null);
    }
}
