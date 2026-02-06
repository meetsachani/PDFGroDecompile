package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

public abstract class zzavq implements zzavp {
    protected static volatile zzawx zza;
    protected MotionEvent zzb;
    protected final LinkedList zzc = new LinkedList();
    protected long zzd = 0;
    protected long zze = 0;
    protected long zzf = 0;
    protected long zzg = 0;
    protected long zzh = 0;
    protected long zzi = 0;
    protected long zzj = 0;
    protected double zzk;
    protected float zzl;
    protected float zzm;
    protected float zzn;
    protected float zzo;
    protected boolean zzp = false;
    protected DisplayMetrics zzq;
    @Nullable
    protected zzawp zzr;
    private double zzs;
    private double zzt;
    private boolean zzu = false;

    public zzavq(Context context) {
        try {
            zzaus.zze();
            this.zzq = context.getResources().getDisplayMetrics();
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzdd)).booleanValue()) {
                this.zzr = new zzawp();
            }
        } catch (Throwable unused) {
        }
    }

    private final void zzm() {
        this.zzh = 0;
        this.zzd = 0;
        this.zze = 0;
        this.zzf = 0;
        this.zzg = 0;
        this.zzi = 0;
        this.zzj = 0;
        LinkedList linkedList = this.zzc;
        if (!linkedList.isEmpty()) {
            Iterator it2 = linkedList.iterator();
            while (it2.hasNext()) {
                ((MotionEvent) it2.next()).recycle();
            }
            linkedList.clear();
        } else {
            MotionEvent motionEvent = this.zzb;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        }
        this.zzb = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a8 A[SYNTHETIC, Splitter:B:45:0x00a8] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String zzp(android.content.Context r20, java.lang.String r21, int r22, android.view.View r23, android.app.Activity r24, byte[] r25) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            r2 = r22
            r3 = r23
            r4 = r24
            long r5 = java.lang.System.currentTimeMillis()
            com.google.android.gms.internal.ads.zzbcv r7 = com.google.android.gms.internal.ads.zzbde.zzcP
            com.google.android.gms.internal.ads.zzbdc r8 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r7 = r8.zzb(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r8 = 0
            if (r7 == 0) goto L_0x0030
            com.google.android.gms.internal.ads.zzawx r9 = zza
            if (r9 == 0) goto L_0x002c
            com.google.android.gms.internal.ads.zzawx r9 = zza
            com.google.android.gms.internal.ads.zzavo r9 = r9.zzd()
            goto L_0x002d
        L_0x002c:
            r9 = r8
        L_0x002d:
            java.lang.String r10 = "be"
            goto L_0x0032
        L_0x0030:
            r9 = r8
            r10 = r9
        L_0x0032:
            r14 = 1
            r15 = 2
            r13 = 3
            if (r2 != r13) goto L_0x0048
            com.google.android.gms.internal.ads.zzast r8 = r1.zzb(r0, r3, r4)     // Catch:{ Exception -> 0x0074 }
            r1.zzu = r14     // Catch:{ Exception -> 0x0041 }
            r0 = 1002(0x3ea, float:1.404E-42)
            r12 = r0
            goto L_0x005a
        L_0x0041:
            r0 = move-exception
            r17 = r0
            r1 = r13
            r18 = r14
            goto L_0x007e
        L_0x0048:
            if (r2 != r15) goto L_0x0053
            com.google.android.gms.internal.ads.zzast r0 = r1.zzi(r0, r3, r4)     // Catch:{ Exception -> 0x0074 }
            r3 = 1008(0x3f0, float:1.413E-42)
        L_0x0050:
            r8 = r0
            r12 = r3
            goto L_0x005a
        L_0x0053:
            com.google.android.gms.internal.ads.zzast r0 = r1.zzc(r0, r8)     // Catch:{ Exception -> 0x0074 }
            r3 = 1000(0x3e8, float:1.401E-42)
            goto L_0x0050
        L_0x005a:
            if (r7 == 0) goto L_0x007b
            if (r9 == 0) goto L_0x007b
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0074 }
            long r3 = r3 - r5
            r0 = -1
            r17 = 0
            r11 = r9
            r1 = r13
            r13 = r0
            r18 = r14
            r14 = r3
            r16 = r10
            r11.zzc(r12, r13, r14, r16, r17)     // Catch:{ Exception -> 0x0072 }
            goto L_0x007c
        L_0x0072:
            r0 = move-exception
            goto L_0x0078
        L_0x0074:
            r0 = move-exception
            r1 = r13
            r18 = r14
        L_0x0078:
            r17 = r0
            goto L_0x007e
        L_0x007b:
            r1 = r13
        L_0x007c:
            r3 = 2
            goto L_0x00a2
        L_0x007e:
            if (r7 == 0) goto L_0x007c
            if (r9 == 0) goto L_0x007c
            if (r2 != r1) goto L_0x0089
            r0 = 1003(0x3eb, float:1.406E-42)
            r12 = r0
            r3 = 2
            goto L_0x0095
        L_0x0089:
            r3 = 2
            if (r2 != r3) goto L_0x0090
            r0 = 1009(0x3f1, float:1.414E-42)
            r12 = r0
            goto L_0x0095
        L_0x0090:
            r0 = 1001(0x3e9, float:1.403E-42)
            r12 = r0
            r2 = r18
        L_0x0095:
            long r13 = java.lang.System.currentTimeMillis()
            long r14 = r13 - r5
            r13 = -1
            r11 = r9
            r16 = r10
            r11.zzc(r12, r13, r14, r16, r17)
        L_0x00a2:
            long r4 = java.lang.System.currentTimeMillis()
            if (r8 == 0) goto L_0x00ed
            com.google.android.gms.internal.ads.zzgzh r0 = r8.zzbr()     // Catch:{ Exception -> 0x00e9 }
            com.google.android.gms.internal.ads.zzatq r0 = (com.google.android.gms.internal.ads.zzatq) r0     // Catch:{ Exception -> 0x00e9 }
            int r0 = r0.zzaY()     // Catch:{ Exception -> 0x00e9 }
            if (r0 != 0) goto L_0x00b5
            goto L_0x00ed
        L_0x00b5:
            com.google.android.gms.internal.ads.zzgzh r0 = r8.zzbr()     // Catch:{ Exception -> 0x00e9 }
            com.google.android.gms.internal.ads.zzatq r0 = (com.google.android.gms.internal.ads.zzatq) r0     // Catch:{ Exception -> 0x00e9 }
            int r6 = com.google.android.gms.internal.ads.zzaus.zzc     // Catch:{ Exception -> 0x00e9 }
            byte[] r0 = r0.zzaV()     // Catch:{ Exception -> 0x00e9 }
            r6 = r21
            java.lang.String r0 = com.google.android.gms.internal.ads.zzaus.zzb(r0, r6)     // Catch:{ Exception -> 0x00e9 }
            if (r7 == 0) goto L_0x0117
            if (r9 == 0) goto L_0x0117
            if (r2 != r1) goto L_0x00d1
            r6 = 1006(0x3ee, float:1.41E-42)
        L_0x00cf:
            r12 = r6
            goto L_0x00d9
        L_0x00d1:
            if (r2 != r3) goto L_0x00d6
            r6 = 1010(0x3f2, float:1.415E-42)
            goto L_0x00cf
        L_0x00d6:
            r6 = 1004(0x3ec, float:1.407E-42)
            goto L_0x00cf
        L_0x00d9:
            long r13 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00e9 }
            long r14 = r13 - r4
            r13 = -1
            r17 = 0
            r11 = r9
            r16 = r10
            r11.zzc(r12, r13, r14, r16, r17)     // Catch:{ Exception -> 0x00e9 }
            goto L_0x0117
        L_0x00e9:
            r0 = move-exception
            r17 = r0
            goto L_0x00f3
        L_0x00ed:
            r0 = 5
            java.lang.String r0 = java.lang.Integer.toString(r0)     // Catch:{ Exception -> 0x00e9 }
            goto L_0x0117
        L_0x00f3:
            r0 = 7
            java.lang.String r0 = java.lang.Integer.toString(r0)
            if (r7 == 0) goto L_0x0117
            if (r9 == 0) goto L_0x0117
            if (r2 != r1) goto L_0x0102
            r1 = 1007(0x3ef, float:1.411E-42)
        L_0x0100:
            r12 = r1
            goto L_0x010a
        L_0x0102:
            if (r2 != r3) goto L_0x0107
            r1 = 1011(0x3f3, float:1.417E-42)
            goto L_0x0100
        L_0x0107:
            r1 = 1005(0x3ed, float:1.408E-42)
            goto L_0x0100
        L_0x010a:
            long r1 = java.lang.System.currentTimeMillis()
            long r14 = r1 - r4
            r13 = -1
            r11 = r9
            r16 = r10
            r11.zzc(r12, r13, r14, r16, r17)
        L_0x0117:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzavq.zzp(android.content.Context, java.lang.String, int, android.view.View, android.app.Activity, byte[]):java.lang.String");
    }

    public abstract long zza(StackTraceElement[] stackTraceElementArr) throws zzawn;

    public abstract zzast zzb(Context context, View view, Activity activity);

    public abstract zzast zzc(Context context, zzasg zzasg);

    public final String zzd(Context context, @Nullable String str, @Nullable View view) {
        return zzp(context, str, 3, view, (Activity) null, (byte[]) null);
    }

    public final String zze(Context context, @Nullable String str, @Nullable View view, @Nullable Activity activity) {
        return zzp(context, str, 3, view, activity, (byte[]) null);
    }

    public final String zzf(Context context) {
        if (!zzaxa.zzc()) {
            return zzp(context, (String) null, 1, (View) null, (Activity) null, (byte[]) null);
        }
        throw new IllegalStateException("The caller must not be called from the UI thread.");
    }

    public final String zzg(Context context) {
        return "19";
    }

    public final String zzh(Context context, @Nullable View view, @Nullable Activity activity) {
        return zzp(context, (String) null, 2, view, activity, (byte[]) null);
    }

    public abstract zzast zzi(Context context, View view, Activity activity);

    public abstract zzawz zzj(MotionEvent motionEvent) throws zzawn;

    public final synchronized void zzk(@Nullable MotionEvent motionEvent) {
        Long l;
        try {
            if (this.zzu) {
                zzm();
                this.zzu = false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.zzk = 0.0d;
                this.zzs = (double) motionEvent.getRawX();
                this.zzt = (double) motionEvent.getRawY();
            } else if (action == 1 || action == 2) {
                double rawX = (double) motionEvent.getRawX();
                double rawY = (double) motionEvent.getRawY();
                double d = rawX - this.zzs;
                double d2 = rawY - this.zzt;
                this.zzk += Math.sqrt((d2 * d2) + (d * d));
                this.zzs = rawX;
                this.zzt = rawY;
            }
            int action2 = motionEvent.getAction();
            if (action2 == 0) {
                this.zzl = motionEvent.getX();
                this.zzm = motionEvent.getY();
                this.zzn = motionEvent.getRawX();
                this.zzo = motionEvent.getRawY();
                this.zzd++;
            } else if (action2 == 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                this.zzb = obtain;
                LinkedList linkedList = this.zzc;
                linkedList.add(obtain);
                if (linkedList.size() > 6) {
                    ((MotionEvent) linkedList.remove()).recycle();
                }
                this.zzf++;
                this.zzh = zza(new Throwable().getStackTrace());
            } else if (action2 == 2) {
                this.zze += (long) (motionEvent.getHistorySize() + 1);
                try {
                    zzawz zzj2 = zzj(motionEvent);
                    Long l2 = zzj2.zzd;
                    if (!(l2 == null || zzj2.zzg == null)) {
                        this.zzi = l2.longValue() + zzj2.zzg.longValue() + this.zzi;
                    }
                    if (!(this.zzq == null || (l = zzj2.zze) == null || zzj2.zzh == null)) {
                        this.zzj = l.longValue() + zzj2.zzh.longValue() + this.zzj;
                    }
                } catch (zzawn unused) {
                }
            } else if (action2 == 3) {
                this.zzg++;
            }
            this.zzp = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzl(int i, int i2, int i3) {
        synchronized (this) {
            try {
                if (this.zzb != null) {
                    if (((Boolean) zzbd.zzc().zzb(zzbde.zzcN)).booleanValue()) {
                        zzm();
                    } else {
                        this.zzb.recycle();
                    }
                }
                DisplayMetrics displayMetrics = this.zzq;
                if (displayMetrics != null) {
                    float f = displayMetrics.density;
                    this.zzb = MotionEvent.obtain(0, (long) i3, 1, ((float) i) * f, ((float) i2) * f, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
                } else {
                    this.zzb = null;
                }
                this.zzp = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzn(StackTraceElement[] stackTraceElementArr) {
        zzawp zzawp;
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzdd)).booleanValue() && (zzawp = this.zzr) != null) {
            zzawp.zzb(Arrays.asList(stackTraceElementArr));
        }
    }

    public void zzo(View view) {
    }
}
