package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.common.util.CollectionUtils;
import com.ironsource.d9;

public final class zzbso extends zzbsu {
    private String zza = d9.e.f4692b;
    private boolean zzb = true;
    private int zzc = 0;
    private int zzd = 0;
    private int zze = -1;
    private int zzf = 0;
    private int zzg = 0;
    private int zzh = -1;
    private final Object zzi = new Object();
    private final zzcfg zzj;
    private final Activity zzk;
    private zzchd zzl;
    private ImageView zzm;
    private LinearLayout zzn;
    private final zzbsv zzo;
    private PopupWindow zzp;
    private RelativeLayout zzq;
    private ViewGroup zzr;

    static {
        CollectionUtils.setOf(d9.e.c, d9.e.f4692b, "top-center", TtmlNode.CENTER, d9.e.e, d9.e.d, "bottom-center");
    }

    public zzbso(zzcfg zzcfg, zzbsv zzbsv) {
        super(zzcfg, "resize");
        this.zzj = zzcfg;
        this.zzk = zzcfg.zzi();
        this.zzo = zzbsv;
    }

    /* access modifiers changed from: private */
    public final void zzm(boolean z) {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzlm)).booleanValue()) {
            this.zzq.removeView((View) this.zzj);
            this.zzp.dismiss();
        } else {
            this.zzp.dismiss();
            this.zzq.removeView((View) this.zzj);
        }
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzln)).booleanValue()) {
            View view = (View) this.zzj;
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        ViewGroup viewGroup = this.zzr;
        if (viewGroup != null) {
            viewGroup.removeView(this.zzm);
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzlo)).booleanValue()) {
                try {
                    ViewGroup viewGroup2 = this.zzr;
                    zzcfg zzcfg = this.zzj;
                    viewGroup2.addView((View) zzcfg);
                    zzcfg.zzaj(this.zzl);
                } catch (IllegalStateException e) {
                    int i = zze.zza;
                    zzo.zzh("Unable to add webview back to view hierarchy.", e);
                }
            } else {
                ViewGroup viewGroup3 = this.zzr;
                zzcfg zzcfg2 = this.zzj;
                viewGroup3.addView((View) zzcfg2);
                zzcfg2.zzaj(this.zzl);
            }
        }
        if (z) {
            zzl("default");
            zzbsv zzbsv = this.zzo;
            if (zzbsv != null) {
                zzbsv.zzb();
            }
        }
        this.zzp = null;
        this.zzq = null;
        this.zzr = null;
        this.zzn = null;
    }

    public final void zzb(boolean z) {
        synchronized (this.zzi) {
            try {
                if (this.zzp != null) {
                    if (!((Boolean) zzbd.zzc().zzb(zzbde.zzll)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
                        zzm(z);
                    } else {
                        zzcaf.zzf.zza(new zzbsm(this, z));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0201 A[Catch:{ RuntimeException -> 0x0419, all -> 0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x0202 A[Catch:{ RuntimeException -> 0x0419, all -> 0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0261 A[Catch:{ RuntimeException -> 0x0419, all -> 0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0268 A[Catch:{ RuntimeException -> 0x0419, all -> 0x0014 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzc(java.util.Map r19) {
        /*
            r18 = this;
            r1 = r18
            r0 = r19
            java.lang.String r2 = "Cannot show popup window: "
            java.lang.Object r3 = r1.zzi
            monitor-enter(r3)
            android.app.Activity r4 = r1.zzk     // Catch:{ all -> 0x0014 }
            if (r4 != 0) goto L_0x0017
            java.lang.String r0 = "Not an activity context. Cannot resize."
            r1.zzh(r0)     // Catch:{ all -> 0x0014 }
            monitor-exit(r3)     // Catch:{ all -> 0x0014 }
            return
        L_0x0014:
            r0 = move-exception
            goto L_0x0464
        L_0x0017:
            com.google.android.gms.internal.ads.zzcfg r5 = r1.zzj     // Catch:{ all -> 0x0014 }
            com.google.android.gms.internal.ads.zzchd r6 = r5.zzO()     // Catch:{ all -> 0x0014 }
            if (r6 != 0) goto L_0x0026
            java.lang.String r0 = "Webview is not yet available, size is not set."
            r1.zzh(r0)     // Catch:{ all -> 0x0014 }
            monitor-exit(r3)     // Catch:{ all -> 0x0014 }
            return
        L_0x0026:
            com.google.android.gms.internal.ads.zzchd r6 = r5.zzO()     // Catch:{ all -> 0x0014 }
            boolean r6 = r6.zzi()     // Catch:{ all -> 0x0014 }
            if (r6 == 0) goto L_0x0037
            java.lang.String r0 = "Is interstitial. Cannot resize an interstitial."
            r1.zzh(r0)     // Catch:{ all -> 0x0014 }
            monitor-exit(r3)     // Catch:{ all -> 0x0014 }
            return
        L_0x0037:
            boolean r6 = r5.zzaF()     // Catch:{ all -> 0x0014 }
            if (r6 == 0) goto L_0x0044
            java.lang.String r0 = "Cannot resize an expanded banner."
            r1.zzh(r0)     // Catch:{ all -> 0x0014 }
            monitor-exit(r3)     // Catch:{ all -> 0x0014 }
            return
        L_0x0044:
            java.lang.String r6 = "width"
            java.lang.Object r6 = r0.get(r6)     // Catch:{ all -> 0x0014 }
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch:{ all -> 0x0014 }
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x0014 }
            if (r6 != 0) goto L_0x0063
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x0014 }
            java.lang.String r6 = "width"
            java.lang.Object r6 = r0.get(r6)     // Catch:{ all -> 0x0014 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0014 }
            int r6 = com.google.android.gms.ads.internal.util.zzs.zzP(r6)     // Catch:{ all -> 0x0014 }
            r1.zzh = r6     // Catch:{ all -> 0x0014 }
        L_0x0063:
            java.lang.String r6 = "height"
            java.lang.Object r6 = r0.get(r6)     // Catch:{ all -> 0x0014 }
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch:{ all -> 0x0014 }
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x0014 }
            if (r6 != 0) goto L_0x0082
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x0014 }
            java.lang.String r6 = "height"
            java.lang.Object r6 = r0.get(r6)     // Catch:{ all -> 0x0014 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0014 }
            int r6 = com.google.android.gms.ads.internal.util.zzs.zzP(r6)     // Catch:{ all -> 0x0014 }
            r1.zze = r6     // Catch:{ all -> 0x0014 }
        L_0x0082:
            java.lang.String r6 = "offsetX"
            java.lang.Object r6 = r0.get(r6)     // Catch:{ all -> 0x0014 }
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch:{ all -> 0x0014 }
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x0014 }
            if (r6 != 0) goto L_0x00a1
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x0014 }
            java.lang.String r6 = "offsetX"
            java.lang.Object r6 = r0.get(r6)     // Catch:{ all -> 0x0014 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0014 }
            int r6 = com.google.android.gms.ads.internal.util.zzs.zzP(r6)     // Catch:{ all -> 0x0014 }
            r1.zzf = r6     // Catch:{ all -> 0x0014 }
        L_0x00a1:
            java.lang.String r6 = "offsetY"
            java.lang.Object r6 = r0.get(r6)     // Catch:{ all -> 0x0014 }
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch:{ all -> 0x0014 }
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x0014 }
            if (r6 != 0) goto L_0x00c0
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x0014 }
            java.lang.String r6 = "offsetY"
            java.lang.Object r6 = r0.get(r6)     // Catch:{ all -> 0x0014 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0014 }
            int r6 = com.google.android.gms.ads.internal.util.zzs.zzP(r6)     // Catch:{ all -> 0x0014 }
            r1.zzg = r6     // Catch:{ all -> 0x0014 }
        L_0x00c0:
            java.lang.String r6 = "allowOffscreen"
            java.lang.Object r6 = r0.get(r6)     // Catch:{ all -> 0x0014 }
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch:{ all -> 0x0014 }
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x0014 }
            if (r6 != 0) goto L_0x00dc
            java.lang.String r6 = "allowOffscreen"
            java.lang.Object r6 = r0.get(r6)     // Catch:{ all -> 0x0014 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0014 }
            boolean r6 = java.lang.Boolean.parseBoolean(r6)     // Catch:{ all -> 0x0014 }
            r1.zzb = r6     // Catch:{ all -> 0x0014 }
        L_0x00dc:
            java.lang.String r6 = "customClosePosition"
            java.lang.Object r0 = r0.get(r6)     // Catch:{ all -> 0x0014 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0014 }
            boolean r6 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x0014 }
            if (r6 != 0) goto L_0x00ec
            r1.zza = r0     // Catch:{ all -> 0x0014 }
        L_0x00ec:
            int r0 = r1.zzh     // Catch:{ all -> 0x0014 }
            if (r0 < 0) goto L_0x045d
            int r0 = r1.zze     // Catch:{ all -> 0x0014 }
            if (r0 < 0) goto L_0x045d
            android.view.Window r0 = r4.getWindow()     // Catch:{ all -> 0x0014 }
            if (r0 == 0) goto L_0x0456
            android.view.View r6 = r0.getDecorView()     // Catch:{ all -> 0x0014 }
            if (r6 != 0) goto L_0x0102
            goto L_0x0456
        L_0x0102:
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x0014 }
            int[] r6 = com.google.android.gms.ads.internal.util.zzs.zzW(r4)     // Catch:{ all -> 0x0014 }
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x0014 }
            int[] r7 = com.google.android.gms.ads.internal.util.zzs.zzS(r4)     // Catch:{ all -> 0x0014 }
            r8 = 0
            r9 = r6[r8]     // Catch:{ all -> 0x0014 }
            r10 = 1
            r6 = r6[r10]     // Catch:{ all -> 0x0014 }
            int r11 = r1.zzh     // Catch:{ all -> 0x0014 }
            r13 = 2
            r14 = 3
            r12 = 4
            r8 = 50
            r16 = 0
            if (r11 < r8) goto L_0x0258
            if (r11 <= r9) goto L_0x0125
            goto L_0x0258
        L_0x0125:
            int r15 = r1.zze     // Catch:{ all -> 0x0014 }
            if (r15 < r8) goto L_0x0250
            if (r15 <= r6) goto L_0x012d
            goto L_0x0250
        L_0x012d:
            if (r15 != r6) goto L_0x013a
            if (r11 != r9) goto L_0x013a
            java.lang.String r6 = "Cannot resize to a full-screen ad."
            int r7 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x0014 }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r6)     // Catch:{ all -> 0x0014 }
            goto L_0x025f
        L_0x013a:
            boolean r6 = r1.zzb     // Catch:{ all -> 0x0014 }
            if (r6 == 0) goto L_0x0211
            java.lang.String r6 = r1.zza     // Catch:{ all -> 0x0014 }
            int r17 = r6.hashCode()     // Catch:{ all -> 0x0014 }
            switch(r17) {
                case -1364013995: goto L_0x017a;
                case -1012429441: goto L_0x0170;
                case -655373719: goto L_0x0166;
                case 1163912186: goto L_0x015c;
                case 1288627767: goto L_0x0152;
                case 1755462605: goto L_0x0148;
                default: goto L_0x0147;
            }
        L_0x0147:
            goto L_0x0184
        L_0x0148:
            java.lang.String r8 = "top-center"
            boolean r6 = r6.equals(r8)
            if (r6 == 0) goto L_0x0184
            r6 = r10
            goto L_0x0185
        L_0x0152:
            java.lang.String r8 = "bottom-center"
            boolean r6 = r6.equals(r8)
            if (r6 == 0) goto L_0x0184
            r6 = r12
            goto L_0x0185
        L_0x015c:
            java.lang.String r8 = "bottom-right"
            boolean r6 = r6.equals(r8)
            if (r6 == 0) goto L_0x0184
            r6 = 5
            goto L_0x0185
        L_0x0166:
            java.lang.String r8 = "bottom-left"
            boolean r6 = r6.equals(r8)
            if (r6 == 0) goto L_0x0184
            r6 = r14
            goto L_0x0185
        L_0x0170:
            java.lang.String r8 = "top-left"
            boolean r6 = r6.equals(r8)
            if (r6 == 0) goto L_0x0184
            r6 = 0
            goto L_0x0185
        L_0x017a:
            java.lang.String r8 = "center"
            boolean r6 = r6.equals(r8)
            if (r6 == 0) goto L_0x0184
            r6 = r13
            goto L_0x0185
        L_0x0184:
            r6 = -1
        L_0x0185:
            if (r6 == 0) goto L_0x01e8
            r8 = -25
            if (r6 == r10) goto L_0x01dc
            if (r6 == r13) goto L_0x01c9
            r13 = -50
            if (r6 == r14) goto L_0x01c1
            if (r6 == r12) goto L_0x01b5
            r12 = 5
            if (r6 == r12) goto L_0x01a4
            int r6 = r1.zzc     // Catch:{ all -> 0x0014 }
            int r8 = r1.zzf     // Catch:{ all -> 0x0014 }
            int r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.eyd3OXAZgV(r6, r8, r11, r13)
            int r8 = r1.zzd     // Catch:{ all -> 0x0014 }
        L_0x01a0:
            int r11 = r1.zzg     // Catch:{ all -> 0x0014 }
            int r8 = r8 + r11
            goto L_0x01f0
        L_0x01a4:
            int r6 = r1.zzc     // Catch:{ all -> 0x0014 }
            int r8 = r1.zzf     // Catch:{ all -> 0x0014 }
            int r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.eyd3OXAZgV(r6, r8, r11, r13)
            int r8 = r1.zzd     // Catch:{ all -> 0x0014 }
        L_0x01ae:
            int r11 = r1.zzg     // Catch:{ all -> 0x0014 }
            int r8 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.eyd3OXAZgV(r8, r11, r15, r13)
            goto L_0x01f0
        L_0x01b5:
            int r6 = r1.zzc     // Catch:{ all -> 0x0014 }
            int r12 = r1.zzf     // Catch:{ all -> 0x0014 }
            int r11 = r11 >> r10
            int r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.eyd3OXAZgV(r6, r12, r11, r8)
            int r8 = r1.zzd     // Catch:{ all -> 0x0014 }
            goto L_0x01ae
        L_0x01c1:
            int r6 = r1.zzc     // Catch:{ all -> 0x0014 }
            int r8 = r1.zzf     // Catch:{ all -> 0x0014 }
            int r6 = r6 + r8
            int r8 = r1.zzd     // Catch:{ all -> 0x0014 }
            goto L_0x01ae
        L_0x01c9:
            int r6 = r1.zzc     // Catch:{ all -> 0x0014 }
            int r12 = r1.zzf     // Catch:{ all -> 0x0014 }
            int r11 = r11 >> r10
            int r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.eyd3OXAZgV(r6, r12, r11, r8)
            int r11 = r1.zzd     // Catch:{ all -> 0x0014 }
            int r12 = r1.zzg     // Catch:{ all -> 0x0014 }
            int r11 = r11 + r12
            int r12 = r15 >> 1
            int r11 = r11 + r12
            int r8 = r8 + r11
            goto L_0x01f0
        L_0x01dc:
            int r6 = r1.zzc     // Catch:{ all -> 0x0014 }
            int r12 = r1.zzf     // Catch:{ all -> 0x0014 }
            int r11 = r11 >> r10
            int r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.eyd3OXAZgV(r6, r12, r11, r8)
            int r8 = r1.zzd     // Catch:{ all -> 0x0014 }
            goto L_0x01a0
        L_0x01e8:
            int r6 = r1.zzc     // Catch:{ all -> 0x0014 }
            int r8 = r1.zzf     // Catch:{ all -> 0x0014 }
            int r6 = r6 + r8
            int r8 = r1.zzd     // Catch:{ all -> 0x0014 }
            goto L_0x01a0
        L_0x01f0:
            if (r6 < 0) goto L_0x025f
            r11 = 50
            int r6 = r6 + r11
            if (r6 > r9) goto L_0x025f
            r6 = 0
            r9 = r7[r6]     // Catch:{ all -> 0x0014 }
            if (r8 < r9) goto L_0x025f
            int r8 = r8 + r11
            r6 = r7[r10]     // Catch:{ all -> 0x0014 }
            if (r8 <= r6) goto L_0x0202
            goto L_0x025f
        L_0x0202:
            int r6 = r1.zzc     // Catch:{ all -> 0x0014 }
            int r7 = r1.zzf     // Catch:{ all -> 0x0014 }
            int r6 = r6 + r7
            int r7 = r1.zzd     // Catch:{ all -> 0x0014 }
            int r8 = r1.zzg     // Catch:{ all -> 0x0014 }
            int r7 = r7 + r8
            int[] r16 = new int[]{r6, r7}     // Catch:{ all -> 0x0014 }
            goto L_0x025f
        L_0x0211:
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x0014 }
            int[] r6 = com.google.android.gms.ads.internal.util.zzs.zzW(r4)     // Catch:{ all -> 0x0014 }
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x0014 }
            int[] r7 = com.google.android.gms.ads.internal.util.zzs.zzS(r4)     // Catch:{ all -> 0x0014 }
            r8 = 0
            r6 = r6[r8]     // Catch:{ all -> 0x0014 }
            int r8 = r1.zzc     // Catch:{ all -> 0x0014 }
            int r9 = r1.zzf     // Catch:{ all -> 0x0014 }
            int r8 = r8 + r9
            int r9 = r1.zzd     // Catch:{ all -> 0x0014 }
            int r11 = r1.zzg     // Catch:{ all -> 0x0014 }
            int r9 = r9 + r11
            if (r8 >= 0) goto L_0x0231
            r6 = 0
        L_0x022f:
            r8 = 0
            goto L_0x023b
        L_0x0231:
            int r11 = r1.zzh     // Catch:{ all -> 0x0014 }
            int r12 = r8 + r11
            if (r12 <= r6) goto L_0x0239
            int r6 = r6 - r11
            goto L_0x022f
        L_0x0239:
            r6 = r8
            goto L_0x022f
        L_0x023b:
            r11 = r7[r8]     // Catch:{ all -> 0x0014 }
            if (r9 >= r11) goto L_0x0241
            r9 = r11
            goto L_0x024b
        L_0x0241:
            int r8 = r1.zze     // Catch:{ all -> 0x0014 }
            int r11 = r9 + r8
            r7 = r7[r10]     // Catch:{ all -> 0x0014 }
            if (r11 <= r7) goto L_0x024b
            int r9 = r7 - r8
        L_0x024b:
            int[] r16 = new int[]{r6, r9}     // Catch:{ all -> 0x0014 }
            goto L_0x025f
        L_0x0250:
            java.lang.String r6 = "Height is too small or too large."
            int r7 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x0014 }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r6)     // Catch:{ all -> 0x0014 }
            goto L_0x025f
        L_0x0258:
            java.lang.String r6 = "Width is too small or too large."
            int r7 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x0014 }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r6)     // Catch:{ all -> 0x0014 }
        L_0x025f:
            if (r16 != 0) goto L_0x0268
            java.lang.String r0 = "Resize location out of screen or close button is not visible."
            r1.zzh(r0)     // Catch:{ all -> 0x0014 }
            monitor-exit(r3)     // Catch:{ all -> 0x0014 }
            return
        L_0x0268:
            com.google.android.gms.ads.internal.client.zzbb.zzb()     // Catch:{ all -> 0x0014 }
            int r6 = r1.zzh     // Catch:{ all -> 0x0014 }
            int r6 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r4, r6)     // Catch:{ all -> 0x0014 }
            com.google.android.gms.ads.internal.client.zzbb.zzb()     // Catch:{ all -> 0x0014 }
            int r7 = r1.zze     // Catch:{ all -> 0x0014 }
            int r7 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r4, r7)     // Catch:{ all -> 0x0014 }
            r8 = r5
            android.view.View r8 = (android.view.View) r8     // Catch:{ all -> 0x0014 }
            android.view.ViewParent r8 = r8.getParent()     // Catch:{ all -> 0x0014 }
            boolean r9 = r8 instanceof android.view.ViewGroup     // Catch:{ all -> 0x0014 }
            if (r9 == 0) goto L_0x044f
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8     // Catch:{ all -> 0x0014 }
            r9 = r5
            android.view.View r9 = (android.view.View) r9     // Catch:{ all -> 0x0014 }
            r8.removeView(r9)     // Catch:{ all -> 0x0014 }
            android.widget.PopupWindow r9 = r1.zzp     // Catch:{ all -> 0x0014 }
            if (r9 != 0) goto L_0x02c6
            r1.zzr = r8     // Catch:{ all -> 0x0014 }
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x0014 }
            r8 = r5
            android.view.View r8 = (android.view.View) r8     // Catch:{ all -> 0x0014 }
            r8.setDrawingCacheEnabled(r10)     // Catch:{ all -> 0x0014 }
            r8 = r5
            android.view.View r8 = (android.view.View) r8     // Catch:{ all -> 0x0014 }
            android.graphics.Bitmap r8 = r8.getDrawingCache()     // Catch:{ all -> 0x0014 }
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r8)     // Catch:{ all -> 0x0014 }
            r9 = r5
            android.view.View r9 = (android.view.View) r9     // Catch:{ all -> 0x0014 }
            r11 = 0
            r9.setDrawingCacheEnabled(r11)     // Catch:{ all -> 0x0014 }
            android.widget.ImageView r9 = new android.widget.ImageView     // Catch:{ all -> 0x0014 }
            r9.<init>(r4)     // Catch:{ all -> 0x0014 }
            r1.zzm = r9     // Catch:{ all -> 0x0014 }
            r9.setImageBitmap(r8)     // Catch:{ all -> 0x0014 }
            com.google.android.gms.internal.ads.zzchd r8 = r5.zzO()     // Catch:{ all -> 0x0014 }
            r1.zzl = r8     // Catch:{ all -> 0x0014 }
            android.view.ViewGroup r8 = r1.zzr     // Catch:{ all -> 0x0014 }
            android.widget.ImageView r9 = r1.zzm     // Catch:{ all -> 0x0014 }
            r8.addView(r9)     // Catch:{ all -> 0x0014 }
            goto L_0x02c9
        L_0x02c6:
            r9.dismiss()     // Catch:{ all -> 0x0014 }
        L_0x02c9:
            android.widget.RelativeLayout r8 = new android.widget.RelativeLayout     // Catch:{ all -> 0x0014 }
            r8.<init>(r4)     // Catch:{ all -> 0x0014 }
            r1.zzq = r8     // Catch:{ all -> 0x0014 }
            r9 = 0
            r8.setBackgroundColor(r9)     // Catch:{ all -> 0x0014 }
            android.widget.RelativeLayout r8 = r1.zzq     // Catch:{ all -> 0x0014 }
            android.view.ViewGroup$LayoutParams r9 = new android.view.ViewGroup$LayoutParams     // Catch:{ all -> 0x0014 }
            r9.<init>(r6, r7)     // Catch:{ all -> 0x0014 }
            r8.setLayoutParams(r9)     // Catch:{ all -> 0x0014 }
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x0014 }
            android.widget.RelativeLayout r8 = r1.zzq     // Catch:{ all -> 0x0014 }
            android.widget.PopupWindow r9 = new android.widget.PopupWindow     // Catch:{ all -> 0x0014 }
            r11 = 0
            r9.<init>(r8, r6, r7, r11)     // Catch:{ all -> 0x0014 }
            r1.zzp = r9     // Catch:{ all -> 0x0014 }
            r9.setOutsideTouchable(r11)     // Catch:{ all -> 0x0014 }
            android.widget.PopupWindow r8 = r1.zzp     // Catch:{ all -> 0x0014 }
            r8.setTouchable(r10)     // Catch:{ all -> 0x0014 }
            android.widget.PopupWindow r8 = r1.zzp     // Catch:{ all -> 0x0014 }
            boolean r9 = r1.zzb     // Catch:{ all -> 0x0014 }
            r9 = r9 ^ r10
            r8.setClippingEnabled(r9)     // Catch:{ all -> 0x0014 }
            android.widget.RelativeLayout r8 = r1.zzq     // Catch:{ all -> 0x0014 }
            android.view.View r5 = (android.view.View) r5     // Catch:{ all -> 0x0014 }
            r9 = -1
            r8.addView(r5, r9, r9)     // Catch:{ all -> 0x0014 }
            android.widget.LinearLayout r5 = new android.widget.LinearLayout     // Catch:{ all -> 0x0014 }
            r5.<init>(r4)     // Catch:{ all -> 0x0014 }
            r1.zzn = r5     // Catch:{ all -> 0x0014 }
            android.widget.RelativeLayout$LayoutParams r5 = new android.widget.RelativeLayout$LayoutParams     // Catch:{ all -> 0x0014 }
            com.google.android.gms.ads.internal.client.zzbb.zzb()     // Catch:{ all -> 0x0014 }
            r8 = 50
            int r11 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r4, r8)     // Catch:{ all -> 0x0014 }
            com.google.android.gms.ads.internal.client.zzbb.zzb()     // Catch:{ all -> 0x0014 }
            int r8 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r4, r8)     // Catch:{ all -> 0x0014 }
            r5.<init>(r11, r8)     // Catch:{ all -> 0x0014 }
            java.lang.String r8 = r1.zza     // Catch:{ all -> 0x0014 }
            int r11 = r8.hashCode()     // Catch:{ all -> 0x0014 }
            switch(r11) {
                case -1364013995: goto L_0x035b;
                case -1012429441: goto L_0x0351;
                case -655373719: goto L_0x0347;
                case 1163912186: goto L_0x033d;
                case 1288627767: goto L_0x0333;
                case 1755462605: goto L_0x0329;
                default: goto L_0x0328;
            }
        L_0x0328:
            goto L_0x0365
        L_0x0329:
            java.lang.String r11 = "top-center"
            boolean r8 = r8.equals(r11)
            if (r8 == 0) goto L_0x0365
            r12 = r10
            goto L_0x0366
        L_0x0333:
            java.lang.String r11 = "bottom-center"
            boolean r8 = r8.equals(r11)
            if (r8 == 0) goto L_0x0365
            r12 = 4
            goto L_0x0366
        L_0x033d:
            java.lang.String r11 = "bottom-right"
            boolean r8 = r8.equals(r11)
            if (r8 == 0) goto L_0x0365
            r12 = 5
            goto L_0x0366
        L_0x0347:
            java.lang.String r11 = "bottom-left"
            boolean r8 = r8.equals(r11)
            if (r8 == 0) goto L_0x0365
            r12 = r14
            goto L_0x0366
        L_0x0351:
            java.lang.String r11 = "top-left"
            boolean r8 = r8.equals(r11)
            if (r8 == 0) goto L_0x0365
            r12 = 0
            goto L_0x0366
        L_0x035b:
            java.lang.String r11 = "center"
            boolean r8 = r8.equals(r11)
            if (r8 == 0) goto L_0x0365
            r12 = 2
            goto L_0x0366
        L_0x0365:
            r12 = r9
        L_0x0366:
            r8 = 9
            r9 = 10
            if (r12 == 0) goto L_0x03a8
            r11 = 14
            if (r12 == r10) goto L_0x03a1
            r13 = 2
            if (r12 == r13) goto L_0x039b
            r13 = 12
            if (r12 == r14) goto L_0x0394
            r14 = 4
            if (r12 == r14) goto L_0x038d
            r8 = 11
            r11 = 5
            if (r12 == r11) goto L_0x0386
            r5.addRule(r9)     // Catch:{ all -> 0x0014 }
            r5.addRule(r8)     // Catch:{ all -> 0x0014 }
            goto L_0x03ae
        L_0x0386:
            r5.addRule(r13)     // Catch:{ all -> 0x0014 }
            r5.addRule(r8)     // Catch:{ all -> 0x0014 }
            goto L_0x03ae
        L_0x038d:
            r5.addRule(r13)     // Catch:{ all -> 0x0014 }
            r5.addRule(r11)     // Catch:{ all -> 0x0014 }
            goto L_0x03ae
        L_0x0394:
            r5.addRule(r13)     // Catch:{ all -> 0x0014 }
            r5.addRule(r8)     // Catch:{ all -> 0x0014 }
            goto L_0x03ae
        L_0x039b:
            r8 = 13
            r5.addRule(r8)     // Catch:{ all -> 0x0014 }
            goto L_0x03ae
        L_0x03a1:
            r5.addRule(r9)     // Catch:{ all -> 0x0014 }
            r5.addRule(r11)     // Catch:{ all -> 0x0014 }
            goto L_0x03ae
        L_0x03a8:
            r5.addRule(r9)     // Catch:{ all -> 0x0014 }
            r5.addRule(r8)     // Catch:{ all -> 0x0014 }
        L_0x03ae:
            android.widget.LinearLayout r8 = r1.zzn     // Catch:{ all -> 0x0014 }
            com.google.android.gms.internal.ads.zzbsn r9 = new com.google.android.gms.internal.ads.zzbsn     // Catch:{ all -> 0x0014 }
            r9.<init>(r1)     // Catch:{ all -> 0x0014 }
            r8.setOnClickListener(r9)     // Catch:{ all -> 0x0014 }
            android.widget.LinearLayout r8 = r1.zzn     // Catch:{ all -> 0x0014 }
            java.lang.String r9 = "Close button"
            r8.setContentDescription(r9)     // Catch:{ all -> 0x0014 }
            android.widget.RelativeLayout r8 = r1.zzq     // Catch:{ all -> 0x0014 }
            android.widget.LinearLayout r9 = r1.zzn     // Catch:{ all -> 0x0014 }
            r8.addView(r9, r5)     // Catch:{ all -> 0x0014 }
            android.widget.PopupWindow r5 = r1.zzp     // Catch:{ RuntimeException -> 0x0419 }
            android.view.View r0 = r0.getDecorView()     // Catch:{ RuntimeException -> 0x0419 }
            com.google.android.gms.ads.internal.client.zzbb.zzb()     // Catch:{ RuntimeException -> 0x0419 }
            r8 = 0
            r9 = r16[r8]     // Catch:{ RuntimeException -> 0x0419 }
            int r9 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r4, r9)     // Catch:{ RuntimeException -> 0x0419 }
            com.google.android.gms.ads.internal.client.zzbb.zzb()     // Catch:{ RuntimeException -> 0x0419 }
            r11 = r16[r10]     // Catch:{ RuntimeException -> 0x0419 }
            int r4 = com.google.android.gms.ads.internal.util.client.zzf.zzC(r4, r11)     // Catch:{ RuntimeException -> 0x0419 }
            r5.showAtLocation(r0, r8, r9, r4)     // Catch:{ RuntimeException -> 0x0419 }
            r0 = r16[r8]     // Catch:{ all -> 0x0014 }
            r2 = r16[r10]     // Catch:{ all -> 0x0014 }
            com.google.android.gms.internal.ads.zzbsv r4 = r1.zzo     // Catch:{ all -> 0x0014 }
            if (r4 == 0) goto L_0x03f1
            int r5 = r1.zzh     // Catch:{ all -> 0x0014 }
            int r8 = r1.zze     // Catch:{ all -> 0x0014 }
            r4.zza(r0, r2, r5, r8)     // Catch:{ all -> 0x0014 }
        L_0x03f1:
            com.google.android.gms.internal.ads.zzcfg r0 = r1.zzj     // Catch:{ all -> 0x0014 }
            com.google.android.gms.internal.ads.zzchd r2 = com.google.android.gms.internal.ads.zzchd.zzb(r6, r7)     // Catch:{ all -> 0x0014 }
            r0.zzaj(r2)     // Catch:{ all -> 0x0014 }
            r0 = 0
            r2 = r16[r0]     // Catch:{ all -> 0x0014 }
            r4 = r16[r10]     // Catch:{ all -> 0x0014 }
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x0014 }
            android.app.Activity r5 = r1.zzk     // Catch:{ all -> 0x0014 }
            int[] r5 = com.google.android.gms.ads.internal.util.zzs.zzS(r5)     // Catch:{ all -> 0x0014 }
            r0 = r5[r0]     // Catch:{ all -> 0x0014 }
            int r4 = r4 - r0
            int r0 = r1.zzh     // Catch:{ all -> 0x0014 }
            int r5 = r1.zze     // Catch:{ all -> 0x0014 }
            r1.zzk(r2, r4, r0, r5)     // Catch:{ all -> 0x0014 }
            java.lang.String r0 = "resized"
            r1.zzl(r0)     // Catch:{ all -> 0x0014 }
            monitor-exit(r3)     // Catch:{ all -> 0x0014 }
            return
        L_0x0419:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0014 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0014 }
            r4.<init>(r2)     // Catch:{ all -> 0x0014 }
            r4.append(r0)     // Catch:{ all -> 0x0014 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x0014 }
            r1.zzh(r0)     // Catch:{ all -> 0x0014 }
            android.widget.RelativeLayout r0 = r1.zzq     // Catch:{ all -> 0x0014 }
            com.google.android.gms.internal.ads.zzcfg r2 = r1.zzj     // Catch:{ all -> 0x0014 }
            r4 = r2
            android.view.View r4 = (android.view.View) r4     // Catch:{ all -> 0x0014 }
            r0.removeView(r4)     // Catch:{ all -> 0x0014 }
            android.view.ViewGroup r0 = r1.zzr     // Catch:{ all -> 0x0014 }
            if (r0 == 0) goto L_0x044d
            android.widget.ImageView r4 = r1.zzm     // Catch:{ all -> 0x0014 }
            r0.removeView(r4)     // Catch:{ all -> 0x0014 }
            android.view.ViewGroup r0 = r1.zzr     // Catch:{ all -> 0x0014 }
            r4 = r2
            android.view.View r4 = (android.view.View) r4     // Catch:{ all -> 0x0014 }
            r0.addView(r4)     // Catch:{ all -> 0x0014 }
            com.google.android.gms.internal.ads.zzchd r0 = r1.zzl     // Catch:{ all -> 0x0014 }
            r2.zzaj(r0)     // Catch:{ all -> 0x0014 }
        L_0x044d:
            monitor-exit(r3)     // Catch:{ all -> 0x0014 }
            return
        L_0x044f:
            java.lang.String r0 = "Webview is detached, probably in the middle of a resize or expand."
            r1.zzh(r0)     // Catch:{ all -> 0x0014 }
            monitor-exit(r3)     // Catch:{ all -> 0x0014 }
            return
        L_0x0456:
            java.lang.String r0 = "Activity context is not ready, cannot get window or decor view."
            r1.zzh(r0)     // Catch:{ all -> 0x0014 }
            monitor-exit(r3)     // Catch:{ all -> 0x0014 }
            return
        L_0x045d:
            java.lang.String r0 = "Invalid width and height options. Cannot resize."
            r1.zzh(r0)     // Catch:{ all -> 0x0014 }
            monitor-exit(r3)     // Catch:{ all -> 0x0014 }
            return
        L_0x0464:
            monitor-exit(r3)     // Catch:{ all -> 0x0014 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbso.zzc(java.util.Map):void");
    }

    public final void zzd(int i, int i2, boolean z) {
        synchronized (this.zzi) {
            this.zzc = i;
            this.zzd = i2;
        }
    }

    public final void zze(int i, int i2) {
        this.zzc = i;
        this.zzd = i2;
    }

    public final boolean zzf() {
        boolean z;
        synchronized (this.zzi) {
            z = this.zzp != null;
        }
        return z;
    }
}
