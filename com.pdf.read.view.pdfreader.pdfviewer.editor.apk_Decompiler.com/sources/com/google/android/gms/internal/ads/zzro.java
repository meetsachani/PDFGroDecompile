package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class zzro implements zzqo {
    private static final Object zza = new Object();
    @Nullable
    private static ScheduledExecutorService zzb;
    private static int zzc;
    private zzrf zzA;
    private zzbb zzB;
    private boolean zzC;
    private long zzD;
    private long zzE;
    private long zzF;
    private long zzG;
    private int zzH;
    private boolean zzI;
    private boolean zzJ;
    private long zzK;
    private float zzL;
    @Nullable
    private ByteBuffer zzM;
    private int zzN;
    @Nullable
    private ByteBuffer zzO;
    private boolean zzP;
    private boolean zzQ;
    /* access modifiers changed from: private */
    public boolean zzR;
    /* access modifiers changed from: private */
    public boolean zzS;
    private int zzT;
    private zzf zzU;
    @Nullable
    private zzpp zzV;
    /* access modifiers changed from: private */
    public long zzW;
    private boolean zzX;
    private boolean zzY;
    @Nullable
    private Looper zzZ;
    private long zzaa;
    private long zzab;
    private Handler zzac;
    @Nullable
    private Context zzad;
    private boolean zzae;
    private final zzre zzaf;
    private final zzqu zzag;
    @Nullable
    private final Context zzd;
    private final zzqt zze;
    private final zzry zzf;
    private final zzcr zzg;
    private final zzrx zzh;
    private final zzfyq zzi;
    private final zzqs zzj;
    private final ArrayDeque zzk;
    private zzrm zzl;
    private final zzri zzm;
    private final zzri zzn;
    private final int zzo;
    @Nullable
    private zzph zzp;
    /* access modifiers changed from: private */
    @Nullable
    public zzql zzq;
    @Nullable
    private zzrd zzr;
    private zzrd zzs;
    private zzck zzt;
    /* access modifiers changed from: private */
    @Nullable
    public AudioTrack zzu;
    private zzpj zzv;
    private zzpo zzw;
    @Nullable
    private zzrh zzx;
    private zze zzy;
    @Nullable
    private zzrf zzz;

    public /* synthetic */ zzro(zzrc zzrc, zzrn zzrn) {
        int HISPj7KHQ7;
        Context applicationContext = zzrc.zza == null ? null : zzrc.zza.getApplicationContext();
        this.zzd = applicationContext;
        this.zzy = zze.zza;
        this.zzv = applicationContext != null ? null : zzrc.zzb;
        this.zzaf = zzrc.zzf;
        zzqu zze2 = zzrc.zzg;
        zze2.getClass();
        this.zzag = zze2;
        this.zzj = new zzqs(new zzrj(this, (zzrn) null));
        zzqt zzqt = new zzqt();
        this.zze = zzqt;
        zzry zzry = new zzry();
        this.zzf = zzry;
        this.zzg = new zzcr();
        this.zzh = new zzrx();
        this.zzi = zzfyq.zzp(zzry, zzqt);
        this.zzL = 1.0f;
        this.zzT = 0;
        this.zzU = new zzf(0, 0.0f);
        zzbb zzbb = zzbb.zza;
        this.zzA = new zzrf(zzbb, 0, 0, (zzrn) null);
        this.zzB = zzbb;
        this.zzC = false;
        this.zzk = new ArrayDeque();
        this.zzm = new zzri();
        this.zzn = new zzri();
        int i = -1;
        if (!(Build.VERSION.SDK_INT < 34 || zzrc.zza == null || (HISPj7KHQ7 = zzrc.zza.getDeviceId()) == 0 || HISPj7KHQ7 == -1)) {
            i = HISPj7KHQ7;
        }
        this.zzo = i;
        this.zzae = true;
    }

    public static /* synthetic */ void zzH(zzro zzro) {
        if (zzro.zzab >= 300000) {
            ((zzrs) zzro.zzq).zza.zzn = true;
            zzro.zzab = 0;
        }
    }

    public static /* synthetic */ void zzJ(AudioTrack audioTrack, zzql zzql, Handler handler, zzqi zzqi) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (zzql != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new zzqx(zzql, zzqi));
            }
            synchronized (zza) {
                try {
                    int i = zzc - 1;
                    zzc = i;
                    if (i == 0) {
                        zzb.shutdown();
                        zzb = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (zzql != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new zzqx(zzql, zzqi));
            }
            synchronized (zza) {
                int i2 = zzc - 1;
                zzc = i2;
                if (i2 == 0) {
                    zzb.shutdown();
                    zzb = null;
                }
                throw th2;
            }
        } finally {
            while (true) {
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean zzM() {
        boolean z;
        synchronized (zza) {
            z = zzc > 0;
        }
        return z;
    }

    /* access modifiers changed from: private */
    public final long zzN() {
        zzrd zzrd = this.zzs;
        return zzrd.zzc == 0 ? this.zzD / ((long) zzrd.zzb) : this.zzE;
    }

    /* access modifiers changed from: private */
    public final long zzO() {
        zzrd zzrd = this.zzs;
        if (zzrd.zzc != 0) {
            return this.zzG;
        }
        long j = this.zzF;
        long j2 = (long) zzrd.zzd;
        String str = zzex.zza;
        return ((j + j2) - 1) / j2;
    }

    private final AudioTrack zzP(zzrd zzrd) throws zzqk {
        Context context;
        try {
            int i = this.zzT;
            int i2 = this.zzo;
            Context context2 = null;
            if (!(i2 == -1 || (context = this.zzd) == null || Build.VERSION.SDK_INT < 34)) {
                if (this.zzad == null) {
                    this.zzad = context.createDeviceContext(i2);
                }
                context2 = this.zzad;
                i = 0;
            }
            return zzae(zzrd.zza(), this.zzy, i, zzrd.zza, context2);
        } catch (zzqk e) {
            zzql zzql = this.zzq;
            if (zzql != null) {
                zzql.zza(e);
            }
            throw e;
        }
    }

    private final void zzQ(long j) {
        zzbb zzbb;
        boolean z;
        if (zzad()) {
            zzre zzre = this.zzaf;
            zzbb = this.zzB;
            zzre.zzc(zzbb);
        } else {
            zzbb = zzbb.zza;
        }
        zzbb zzbb2 = zzbb;
        this.zzB = zzbb2;
        if (zzad()) {
            zzre zzre2 = this.zzaf;
            z = this.zzC;
            zzre2.zzd(z);
        } else {
            z = false;
        }
        this.zzC = z;
        this.zzk.add(new zzrf(zzbb2, Math.max(0, j), zzex.zzt(zzO(), this.zzs.zze), (zzrn) null));
        zzZ();
        zzql zzql = this.zzq;
        if (zzql != null) {
            ((zzrs) zzql).zza.zzc.zzy(this.zzC);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0069  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzR(long r8) throws com.google.android.gms.internal.ads.zzqn {
        /*
            r7 = this;
            java.nio.ByteBuffer r8 = r7.zzO
            if (r8 != 0) goto L_0x0006
            goto L_0x00b6
        L_0x0006:
            com.google.android.gms.internal.ads.zzri r8 = r7.zzn
            boolean r9 = r8.zzc()
            if (r9 != 0) goto L_0x00b6
            java.nio.ByteBuffer r9 = r7.zzO
            int r9 = r9.remaining()
            android.media.AudioTrack r0 = r7.zzu
            java.nio.ByteBuffer r1 = r7.zzO
            r2 = 1
            int r0 = r0.write(r1, r9, r2)
            long r3 = android.os.SystemClock.elapsedRealtime()
            r7.zzW = r3
            r3 = 0
            r1 = 0
            if (r0 >= 0) goto L_0x006d
            r9 = -6
            if (r0 == r9) goto L_0x0032
            r9 = -32
            if (r0 != r9) goto L_0x0030
            goto L_0x0032
        L_0x0030:
            r2 = r1
            goto L_0x0046
        L_0x0032:
            long r5 = r7.zzO()
            int r9 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r9 <= 0) goto L_0x003b
            goto L_0x0046
        L_0x003b:
            android.media.AudioTrack r9 = r7.zzu
            boolean r9 = zzac(r9)
            if (r9 == 0) goto L_0x0030
            r7.zzS()
        L_0x0046:
            com.google.android.gms.internal.ads.zzqn r9 = new com.google.android.gms.internal.ads.zzqn
            com.google.android.gms.internal.ads.zzrd r1 = r7.zzs
            com.google.android.gms.internal.ads.zzz r1 = r1.zza
            r9.<init>(r0, r1, r2)
            com.google.android.gms.internal.ads.zzql r0 = r7.zzq
            if (r0 == 0) goto L_0x0056
            r0.zza(r9)
        L_0x0056:
            boolean r0 = r9.zzb
            if (r0 == 0) goto L_0x0069
            android.content.Context r0 = r7.zzd
            if (r0 != 0) goto L_0x005f
            goto L_0x0069
        L_0x005f:
            com.google.android.gms.internal.ads.zzpj r8 = com.google.android.gms.internal.ads.zzpj.zza
            r7.zzv = r8
            com.google.android.gms.internal.ads.zzpo r0 = r7.zzw
            r0.zzg(r8)
            throw r9
        L_0x0069:
            r8.zzb(r9)
            return
        L_0x006d:
            r8.zza()
            android.media.AudioTrack r8 = r7.zzu
            boolean r8 = zzac(r8)
            if (r8 == 0) goto L_0x008c
            long r5 = r7.zzG
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 <= 0) goto L_0x0080
            r7.zzY = r1
        L_0x0080:
            boolean r8 = r7.zzS
            if (r8 == 0) goto L_0x008c
            com.google.android.gms.internal.ads.zzql r8 = r7.zzq
            if (r8 == 0) goto L_0x008c
            if (r0 >= r9) goto L_0x008c
            com.google.android.gms.internal.ads.zzrs r8 = (com.google.android.gms.internal.ads.zzrs) r8
        L_0x008c:
            com.google.android.gms.internal.ads.zzrd r8 = r7.zzs
            int r8 = r8.zzc
            if (r8 != 0) goto L_0x0098
            long r3 = r7.zzF
            long r5 = (long) r0
            long r3 = r3 + r5
            r7.zzF = r3
        L_0x0098:
            if (r0 != r9) goto L_0x00b6
            if (r8 == 0) goto L_0x00b3
            java.nio.ByteBuffer r8 = r7.zzO
            java.nio.ByteBuffer r9 = r7.zzM
            if (r8 != r9) goto L_0x00a3
            goto L_0x00a4
        L_0x00a3:
            r2 = r1
        L_0x00a4:
            com.google.android.gms.internal.ads.zzdd.zzf(r2)
            long r8 = r7.zzG
            int r0 = r7.zzH
            long r0 = (long) r0
            int r2 = r7.zzN
            long r2 = (long) r2
            long r0 = r0 * r2
            long r0 = r0 + r8
            r7.zzG = r0
        L_0x00b3:
            r8 = 0
            r7.zzO = r8
        L_0x00b6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzro.zzR(long):void");
    }

    private final void zzS() {
        if (this.zzs.zzc == 1) {
            this.zzX = true;
        }
    }

    private final void zzT() {
        Context context;
        if (this.zzw == null && (context = this.zzd) != null) {
            this.zzZ = Looper.myLooper();
            zzpo zzpo = new zzpo(context, new zzqy(this), this.zzy, this.zzV);
            this.zzw = zzpo;
            this.zzv = zzpo.zzc();
        }
        this.zzv.getClass();
    }

    private final void zzU() {
        if (!this.zzQ) {
            this.zzQ = true;
            this.zzj.zzb(zzO());
            if (zzac(this.zzu)) {
                this.zzR = false;
            }
            this.zzu.stop();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002f, code lost:
        r0 = r2.zzM;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0031, code lost:
        if (r0 == null) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0037, code lost:
        if (r0.hasRemaining() == false) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0039, code lost:
        r2.zzt.zze(r2.zzM);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzV(long r3) throws com.google.android.gms.internal.ads.zzqn {
        /*
            r2 = this;
            r2.zzR(r3)
            java.nio.ByteBuffer r0 = r2.zzO
            if (r0 == 0) goto L_0x0008
            goto L_0x004b
        L_0x0008:
            com.google.android.gms.internal.ads.zzck r0 = r2.zzt
            boolean r0 = r0.zzh()
            if (r0 == 0) goto L_0x0041
        L_0x0010:
            com.google.android.gms.internal.ads.zzck r0 = r2.zzt
            boolean r0 = r0.zzg()
            if (r0 != 0) goto L_0x004b
        L_0x0018:
            com.google.android.gms.internal.ads.zzck r0 = r2.zzt
            java.nio.ByteBuffer r0 = r0.zzb()
            boolean r1 = r0.hasRemaining()
            if (r1 == 0) goto L_0x002f
            r2.zzX(r0)
            r2.zzR(r3)
            java.nio.ByteBuffer r0 = r2.zzO
            if (r0 == 0) goto L_0x0018
            goto L_0x004b
        L_0x002f:
            java.nio.ByteBuffer r0 = r2.zzM
            if (r0 == 0) goto L_0x004b
            boolean r0 = r0.hasRemaining()
            if (r0 == 0) goto L_0x004b
            com.google.android.gms.internal.ads.zzck r0 = r2.zzt
            java.nio.ByteBuffer r1 = r2.zzM
            r0.zze(r1)
            goto L_0x0010
        L_0x0041:
            java.nio.ByteBuffer r0 = r2.zzM
            if (r0 == 0) goto L_0x004b
            r2.zzX(r0)
            r2.zzR(r3)
        L_0x004b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzro.zzV(long):void");
    }

    private final void zzW(zzbb zzbb) {
        zzrf zzrf = new zzrf(zzbb, C.TIME_UNSET, C.TIME_UNSET, (zzrn) null);
        if (zzab()) {
            this.zzz = zzrf;
        } else {
            this.zzA = zzrf;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01d9  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01ed  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x004b A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzX(java.nio.ByteBuffer r17) {
        /*
            r16 = this;
            r0 = r16
            java.nio.ByteBuffer r1 = r0.zzO
            if (r1 != 0) goto L_0x0008
            r1 = 1
            goto L_0x0009
        L_0x0008:
            r1 = 0
        L_0x0009:
            com.google.android.gms.internal.ads.zzdd.zzf(r1)
            boolean r1 = r17.hasRemaining()
            if (r1 == 0) goto L_0x0203
            com.google.android.gms.internal.ads.zzrd r1 = r0.zzs
            int r1 = r1.zzc
            if (r1 != 0) goto L_0x01ff
            r1 = 20
            long r1 = com.google.android.gms.internal.ads.zzex.zzs(r1)
            com.google.android.gms.internal.ads.zzrd r3 = r0.zzs
            int r3 = r3.zze
            long r1 = com.google.android.gms.internal.ads.zzex.zzp(r1, r3)
            int r1 = (int) r1
            long r2 = r16.zzO()
            long r4 = (long) r1
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto L_0x01ff
            com.google.android.gms.internal.ads.zzrd r6 = r0.zzs
            int r7 = r6.zzg
            int r6 = r6.zzd
            int r8 = r17.remaining()
            java.nio.ByteBuffer r8 = java.nio.ByteBuffer.allocateDirect(r8)
            java.nio.ByteOrder r9 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r8 = r8.order(r9)
            int r9 = r17.position()
            int r2 = (int) r2
        L_0x004b:
            boolean r3 = r17.hasRemaining()
            if (r3 == 0) goto L_0x01f5
            if (r2 >= r1) goto L_0x01f5
            r12 = 1342177280(0x50000000, float:8.5899346E9)
            r13 = 268435456(0x10000000, float:2.5243549E-29)
            r14 = 22
            r15 = 21
            r3 = 4
            r10 = 3
            r11 = 2
            if (r7 == r11) goto L_0x0127
            if (r7 == r10) goto L_0x011e
            if (r7 == r3) goto L_0x0100
            if (r7 == r15) goto L_0x00e7
            if (r7 == r14) goto L_0x00c8
            if (r7 == r13) goto L_0x00b5
            if (r7 == r12) goto L_0x0099
            r12 = 1610612736(0x60000000, float:3.6893488E19)
            if (r7 != r12) goto L_0x0093
            byte r12 = r17.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 24
            byte r13 = r17.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 16
            byte r14 = r17.get()
            r14 = r14 & 255(0xff, float:3.57E-43)
            int r14 = r14 << 8
            byte r15 = r17.get()
            r15 = r15 & 255(0xff, float:3.57E-43)
        L_0x008e:
            r12 = r12 | r13
            r12 = r12 | r14
            r12 = r12 | r15
            goto L_0x0138
        L_0x0093:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0099:
            byte r12 = r17.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 24
            byte r13 = r17.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 16
            byte r14 = r17.get()
            r14 = r14 & 255(0xff, float:3.57E-43)
            int r14 = r14 << 8
        L_0x00b1:
            r12 = r12 | r13
            r12 = r12 | r14
            goto L_0x0138
        L_0x00b5:
            byte r12 = r17.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 24
            byte r13 = r17.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 16
        L_0x00c5:
            r12 = r12 | r13
            goto L_0x0138
        L_0x00c8:
            byte r12 = r17.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            byte r13 = r17.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 8
            byte r14 = r17.get()
            r14 = r14 & 255(0xff, float:3.57E-43)
            int r14 = r14 << 16
            byte r15 = r17.get()
            r15 = r15 & 255(0xff, float:3.57E-43)
            int r15 = r15 << 24
            goto L_0x008e
        L_0x00e7:
            byte r12 = r17.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 8
            byte r13 = r17.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 16
            byte r14 = r17.get()
            r14 = r14 & 255(0xff, float:3.57E-43)
            int r14 = r14 << 24
            goto L_0x00b1
        L_0x0100:
            float r12 = r17.getFloat()
            r13 = 1065353216(0x3f800000, float:1.0)
            float r12 = java.lang.Math.min(r12, r13)
            r13 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r12 = java.lang.Math.max(r13, r12)
            r13 = 0
            int r13 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r13 >= 0) goto L_0x011b
            float r12 = -r12
            r13 = -822083584(0xffffffffcf000000, float:-2.14748365E9)
        L_0x0118:
            float r12 = r12 * r13
            int r12 = (int) r12
            goto L_0x0138
        L_0x011b:
            r13 = 1325400064(0x4f000000, float:2.14748365E9)
            goto L_0x0118
        L_0x011e:
            byte r12 = r17.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 24
            goto L_0x0138
        L_0x0127:
            byte r12 = r17.get()
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 16
            byte r13 = r17.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 24
            goto L_0x00c5
        L_0x0138:
            long r12 = (long) r12
            long r14 = (long) r2
            long r12 = r12 * r14
            long r12 = r12 / r4
            int r12 = (int) r12
            if (r7 == r11) goto L_0x01d9
            if (r7 == r10) goto L_0x01d2
            if (r7 == r3) goto L_0x01bf
            r3 = 21
            if (r7 == r3) goto L_0x01ac
            r3 = 22
            if (r7 == r3) goto L_0x0195
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            if (r7 == r3) goto L_0x0188
            r3 = 1342177280(0x50000000, float:8.5899346E9)
            if (r7 == r3) goto L_0x0175
            r3 = 1610612736(0x60000000, float:3.6893488E19)
            if (r7 != r3) goto L_0x016f
            int r3 = r12 >> 8
            int r10 = r12 >> 16
            int r11 = r12 >> 24
            byte r12 = (byte) r12
            byte r11 = (byte) r11
            r8.put(r11)
            byte r10 = (byte) r10
            r8.put(r10)
            byte r3 = (byte) r3
            r8.put(r3)
            r8.put(r12)
            goto L_0x01e5
        L_0x016f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0175:
            int r3 = r12 >> 8
            int r10 = r12 >> 16
            int r11 = r12 >> 24
            byte r11 = (byte) r11
            r8.put(r11)
            byte r10 = (byte) r10
            r8.put(r10)
            byte r3 = (byte) r3
            r8.put(r3)
            goto L_0x01e5
        L_0x0188:
            int r3 = r12 >> 16
            int r10 = r12 >> 24
            byte r10 = (byte) r10
            r8.put(r10)
            byte r3 = (byte) r3
            r8.put(r3)
            goto L_0x01e5
        L_0x0195:
            int r3 = r12 >> 8
            int r10 = r12 >> 16
            int r11 = r12 >> 24
            byte r12 = (byte) r12
            r8.put(r12)
            byte r3 = (byte) r3
            r8.put(r3)
            byte r3 = (byte) r10
            r8.put(r3)
            byte r3 = (byte) r11
            r8.put(r3)
            goto L_0x01e5
        L_0x01ac:
            int r3 = r12 >> 8
            int r10 = r12 >> 16
            int r11 = r12 >> 24
            byte r3 = (byte) r3
            r8.put(r3)
            byte r3 = (byte) r10
            r8.put(r3)
            byte r3 = (byte) r11
            r8.put(r3)
            goto L_0x01e5
        L_0x01bf:
            if (r12 >= 0) goto L_0x01ca
            float r3 = (float) r12
            float r3 = -r3
            r10 = -822083584(0xffffffffcf000000, float:-2.14748365E9)
            float r3 = r3 / r10
            r8.putFloat(r3)
            goto L_0x01e5
        L_0x01ca:
            float r3 = (float) r12
            r10 = 1325400064(0x4f000000, float:2.14748365E9)
            float r3 = r3 / r10
            r8.putFloat(r3)
            goto L_0x01e5
        L_0x01d2:
            int r3 = r12 >> 24
            byte r3 = (byte) r3
            r8.put(r3)
            goto L_0x01e5
        L_0x01d9:
            int r3 = r12 >> 16
            int r10 = r12 >> 24
            byte r3 = (byte) r3
            r8.put(r3)
            byte r3 = (byte) r10
            r8.put(r3)
        L_0x01e5:
            int r3 = r17.position()
            int r10 = r9 + r6
            if (r3 != r10) goto L_0x004b
            int r2 = r2 + 1
            int r9 = r17.position()
            goto L_0x004b
        L_0x01f5:
            r1 = r17
            r8.put(r1)
            r8.flip()
            r1 = r8
            goto L_0x0201
        L_0x01ff:
            r1 = r17
        L_0x0201:
            r0.zzO = r1
        L_0x0203:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzro.zzX(java.nio.ByteBuffer):void");
    }

    private final void zzY() {
        if (zzab()) {
            this.zzu.setVolume(this.zzL);
        }
    }

    private final void zzZ() {
        zzck zzck = this.zzs.zzi;
        this.zzt = zzck;
        zzck.zzc();
    }

    private final boolean zzaa() throws zzqn {
        if (!this.zzt.zzh()) {
            zzR(Long.MIN_VALUE);
            return this.zzO == null;
        }
        this.zzt.zzd();
        zzV(Long.MIN_VALUE);
        if (!this.zzt.zzg()) {
            return false;
        }
        ByteBuffer byteBuffer = this.zzO;
        if (byteBuffer != null) {
            return !byteBuffer.hasRemaining();
        }
        return true;
    }

    private final boolean zzab() {
        return this.zzu != null;
    }

    private static boolean zzac(AudioTrack audioTrack) {
        return Build.VERSION.SDK_INT >= 29 && audioTrack.isOffloadedPlayback();
    }

    private final boolean zzad() {
        zzrd zzrd = this.zzs;
        if (zzrd.zzc != 0) {
            return false;
        }
        int i = zzrd.zza.zzI;
        return true;
    }

    private static final AudioTrack zzae(zzqi zzqi, zze zze2, int i, zzz zzz2, @Nullable Context context) throws zzqk {
        try {
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(zze2.zza().zza).setAudioFormat(zzex.zzx(zzqi.zzb, zzqi.zzc, zzqi.zza)).setTransferMode(1).setBufferSizeInBytes(zzqi.zze).setSessionId(i);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                sessionId.setOffloadedPlayback(zzqi.zzd);
            }
            if (i2 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            int state = build.getState();
            if (state == 1) {
                return build;
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new zzqk(state, zzqi.zzb, zzqi.zzc, zzqi.zza, zzqi.zze, zzz2, zzqi.zzd, (Exception) null);
        } catch (UnsupportedOperationException e) {
            e = e;
            throw new zzqk(0, zzqi.zzb, zzqi.zzc, zzqi.zza, zzqi.zze, zzz2, zzqi.zzd, e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw new zzqk(0, zzqi.zzb, zzqi.zzc, zzqi.zza, zzqi.zze, zzz2, zzqi.zzd, e);
        }
    }

    public final boolean zzA() {
        if (!zzab()) {
            return true;
        }
        if (this.zzP) {
            return !zzz();
        }
        return false;
    }

    public final boolean zzB(zzz zzz2) {
        return zza(zzz2) != 0;
    }

    public final void zzK(zzpj zzpj) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.zzZ;
        if (looper != myLooper) {
            String str = "null";
            String name = looper == null ? str : looper.getThread().getName();
            if (myLooper != null) {
                str = myLooper.getThread().getName();
            }
            throw new IllegalStateException(C2371HISPj7KHQ7.OooO00o("Current looper (", str, ") is not the playback looper (", name, ")"));
        }
        zzpj zzpj2 = this.zzv;
        if (zzpj2 != null && !zzpj.equals(zzpj2)) {
            this.zzv = zzpj;
            zzql zzql = this.zzq;
            if (zzql != null) {
                ((zzrs) zzql).zza.zzC();
            }
        }
    }

    public final int zza(zzz zzz2) {
        zzT();
        if (!MimeTypes.AUDIO_RAW.equals(zzz2.zzo)) {
            return this.zzv.zzb(zzz2, this.zzy) != null ? 2 : 0;
        }
        int i = zzz2.zzI;
        if (zzex.zzK(i)) {
            return i != 2 ? 1 : 2;
        }
        C3038OoooO.OooOOo(i, "Invalid PCM encoding: ", "DefaultAudioSink");
        return 0;
    }

    public final long zzb() {
        if (!zzab()) {
            return C.TIME_UNSET;
        }
        AudioTrack audioTrack = this.zzu;
        zzrd zzrd = this.zzs;
        if (zzrd.zzc == 0) {
            return zzex.zzt((long) audioTrack.getBufferSizeInFrames(), zzrd.zze);
        }
        long bufferSizeInFrames = (long) audioTrack.getBufferSizeInFrames();
        int zza2 = zzadz.zza(zzrd.zzg);
        zzdd.zzf(zza2 != -2147483647);
        return zzex.zzu(bufferSizeInFrames, 1000000, (long) zza2, RoundingMode.DOWN);
    }

    public final long zzc(boolean z) {
        ArrayDeque arrayDeque;
        long j;
        if (!zzab() || this.zzJ) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.zzj.zza(), zzex.zzt(zzO(), this.zzs.zze));
        while (true) {
            arrayDeque = this.zzk;
            if (arrayDeque.isEmpty() || min < ((zzrf) arrayDeque.getFirst()).zzc) {
                zzrf zzrf = this.zzA;
                long j2 = min - zzrf.zzc;
                long zzq2 = zzex.zzq(j2, zzrf.zza.zzb);
            } else {
                this.zzA = (zzrf) arrayDeque.remove();
            }
        }
        zzrf zzrf2 = this.zzA;
        long j22 = min - zzrf2.zzc;
        long zzq22 = zzex.zzq(j22, zzrf2.zza.zzb);
        if (arrayDeque.isEmpty()) {
            long zza2 = this.zzaf.zza(j22);
            zzrf zzrf3 = this.zzA;
            j = zzrf3.zzb + zza2;
            zzrf3.zzd = zza2 - zzq22;
        } else {
            zzrf zzrf4 = this.zzA;
            j = zzrf4.zzb + zzq22 + zzrf4.zzd;
        }
        long zzb2 = this.zzaf.zzb();
        long zzt2 = zzex.zzt(zzb2, this.zzs.zze) + j;
        long j3 = this.zzaa;
        if (zzb2 > j3) {
            long zzt3 = zzex.zzt(zzb2 - j3, this.zzs.zze);
            this.zzaa = zzb2;
            this.zzab += zzt3;
            if (this.zzac == null) {
                this.zzac = new Handler(Looper.myLooper());
            }
            this.zzac.removeCallbacksAndMessages((Object) null);
            this.zzac.postDelayed(new zzqw(this), 100);
        }
        return zzt2;
    }

    public final zzbb zzd() {
        return this.zzB;
    }

    public final zzps zze(zzz zzz2) {
        return this.zzX ? zzps.zza : this.zzag.zza(zzz2, this.zzy);
    }

    public final void zzf(zzz zzz2, int i, @Nullable int[] iArr) throws zzqj {
        zzck zzck;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        zzz zzz3 = zzz2;
        zzT();
        if (MimeTypes.AUDIO_RAW.equals(zzz3.zzo)) {
            int i8 = zzz3.zzI;
            zzdd.zzd(zzex.zzK(i8));
            int i9 = zzz3.zzG;
            i5 = zzex.zzk(i8) * i9;
            zzfyn zzfyn = new zzfyn();
            zzfyn.zzh(this.zzi);
            zzfyn.zzf(this.zzg);
            zzfyn.zzg(this.zzaf.zze());
            zzck zzck2 = new zzck(zzfyn.zzi());
            if (zzck2.equals(this.zzt)) {
                zzck2 = this.zzt;
            }
            this.zzf.zzq(zzz3.zzJ, zzz3.zzK);
            this.zze.zzo(iArr);
            try {
                zzcl zza2 = zzck2.zza(new zzcl(zzz3.zzH, i9, i8));
                int i10 = zza2.zzd;
                int i11 = zza2.zzb;
                int i12 = zza2.zzc;
                i2 = i10;
                i4 = i11;
                zzck = zzck2;
                i3 = zzex.zzi(i12);
                i7 = zzex.zzk(i10) * i12;
                i6 = 0;
            } catch (zzcm e) {
                throw new zzqj((Throwable) e, zzz3);
            }
        } else {
            zzck zzck3 = new zzck(zzfyq.zzn());
            int i13 = zzz3.zzH;
            zzps zzps = zzps.zza;
            Pair zzb2 = this.zzv.zzb(zzz3, this.zzy);
            if (zzb2 != null) {
                int intValue = ((Integer) zzb2.first).intValue();
                zzck = zzck3;
                i7 = -1;
                i4 = i13;
                i3 = ((Integer) zzb2.second).intValue();
                i2 = intValue;
                i6 = 2;
                i5 = -1;
            } else {
                throw new zzqj("Unable to configure passthrough for: ".concat(String.valueOf(zzz2)), zzz3);
            }
        }
        if (i2 == 0) {
            throw new zzqj("Invalid output encoding (mode=" + i6 + ") for: " + String.valueOf(zzz2), zzz3);
        } else if (i3 != 0) {
            int i14 = zzz3.zzj;
            if (MimeTypes.AUDIO_DTS_EXPRESS.equals(zzz3.zzo) && i14 == -1) {
                i14 = 768000;
            }
            int i15 = i14;
            int minBufferSize = AudioTrack.getMinBufferSize(i4, i3, i2);
            zzdd.zzf(minBufferSize != -2);
            int i16 = i7 != -1 ? i7 : 1;
            this.zzX = false;
            zzrd zzrd = r2;
            zzrd zzrd2 = new zzrd(zzz2, i5, i6, i7, i4, i3, i2, (((Math.max(minBufferSize, (int) ((double) zzrq.zzb(minBufferSize, i2, i6, i16, i4, i15))) + i16) - 1) / i16) * i16, zzck, false, false, false);
            if (zzab()) {
                this.zzr = zzrd;
            } else {
                this.zzs = zzrd;
            }
        } else {
            throw new zzqj("Invalid output channel config (mode=" + i6 + ") for: " + String.valueOf(zzz2), zzz3);
        }
    }

    public final void zzg() {
        if (zzab()) {
            this.zzD = 0;
            this.zzE = 0;
            this.zzF = 0;
            this.zzG = 0;
            this.zzY = false;
            this.zzH = 0;
            this.zzA = new zzrf(this.zzB, 0, 0, (zzrn) null);
            this.zzK = 0;
            this.zzz = null;
            this.zzk.clear();
            this.zzM = null;
            this.zzN = 0;
            this.zzO = null;
            this.zzQ = false;
            this.zzP = false;
            this.zzR = false;
            this.zzf.zzp();
            zzZ();
            zzqs zzqs = this.zzj;
            if (zzqs.zzh()) {
                this.zzu.pause();
            }
            if (zzac(this.zzu)) {
                zzrm zzrm = this.zzl;
                zzrm.getClass();
                zzrm.zzb(this.zzu);
            }
            zzqi zza2 = this.zzs.zza();
            zzrd zzrd = this.zzr;
            if (zzrd != null) {
                this.zzs = zzrd;
                this.zzr = null;
            }
            zzqs.zzc();
            zzrh zzrh = this.zzx;
            if (zzrh != null) {
                zzrh.zzb();
                this.zzx = null;
            }
            AudioTrack audioTrack = this.zzu;
            zzql zzql = this.zzq;
            Handler handler = new Handler(Looper.myLooper());
            synchronized (zza) {
                try {
                    if (zzb == null) {
                        String str = zzex.zza;
                        zzb = Executors.newSingleThreadScheduledExecutor(new zzew("ExoPlayer:AudioTrackReleaseThread"));
                    }
                    zzc++;
                    zzb.schedule(new zzqv(audioTrack, zzql, handler, zza2), 20, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            this.zzu = null;
        }
        this.zzn.zza();
        this.zzm.zza();
        this.zzaa = 0;
        this.zzab = 0;
        Handler handler2 = this.zzac;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages((Object) null);
        }
    }

    public final void zzh() {
        this.zzI = true;
    }

    public final void zzi() {
        this.zzS = false;
        if (!zzab()) {
            return;
        }
        if (this.zzj.zzk() || zzac(this.zzu)) {
            this.zzu.pause();
        }
    }

    public final void zzj() {
        this.zzS = true;
        if (zzab()) {
            this.zzj.zzf();
            this.zzu.play();
        }
    }

    public final void zzk() throws zzqn {
        if (!this.zzP && zzab() && zzaa()) {
            zzU();
            this.zzP = true;
        }
    }

    public final void zzl() {
        zzpo zzpo = this.zzw;
        if (zzpo != null) {
            zzpo.zzj();
        }
    }

    public final void zzm() {
        zzg();
        zzfyq zzfyq = this.zzi;
        int size = zzfyq.size();
        for (int i = 0; i < size; i++) {
            ((zzcn) zzfyq.get(i)).zzf();
        }
        this.zzg.zzf();
        this.zzh.zzf();
        zzck zzck = this.zzt;
        if (zzck != null) {
            zzck.zzf();
        }
        this.zzS = false;
        this.zzX = false;
    }

    public final void zzn(zze zze2) {
        if (!this.zzy.equals(zze2)) {
            this.zzy = zze2;
            zzpo zzpo = this.zzw;
            if (zzpo != null) {
                zzpo.zzh(zze2);
            }
            zzg();
        }
    }

    public final void zzo(int i) {
        if (this.zzT != i) {
            this.zzT = i;
            zzg();
            zzql zzql = this.zzq;
            if (zzql != null) {
                if (Build.VERSION.SDK_INT >= 35) {
                    zzru zzru = ((zzrs) zzql).zza;
                    if (zzru.zze != null) {
                        zzru.zze.zzd(i);
                    }
                }
                ((zzrs) zzql).zza.zzc.zzo(i);
            }
        }
    }

    public final void zzp(zzf zzf2) {
        if (!this.zzU.equals(zzf2)) {
            if (this.zzu != null) {
                int i = this.zzU.zza;
            }
            this.zzU = zzf2;
        }
    }

    public final void zzq(zzdj zzdj) {
        this.zzj.zze(zzdj);
    }

    public final void zzr(zzql zzql) {
        this.zzq = zzql;
    }

    public final void zzs(int i, int i2) {
        AudioTrack audioTrack = this.zzu;
        if (audioTrack != null) {
            zzac(audioTrack);
        }
    }

    public final void zzt(zzbb zzbb) {
        float f = zzbb.zzb;
        String str = zzex.zza;
        this.zzB = new zzbb(Math.max(0.1f, Math.min(f, 8.0f)), Math.max(0.1f, Math.min(zzbb.zzc, 8.0f)));
        zzW(zzbb);
    }

    public final void zzu(@Nullable zzph zzph) {
        this.zzp = zzph;
    }

    public final void zzv(@Nullable AudioDeviceInfo audioDeviceInfo) {
        this.zzV = audioDeviceInfo == null ? null : new zzpp(audioDeviceInfo);
        zzpo zzpo = this.zzw;
        if (zzpo != null) {
            zzpo.zzi(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.zzu;
        if (audioTrack != null) {
            zzqz.zza(audioTrack, this.zzV);
        }
    }

    public final void zzw(boolean z) {
        this.zzC = z;
        zzW(this.zzB);
    }

    public final void zzx(float f) {
        if (this.zzL != f) {
            this.zzL = f;
            zzY();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0256, code lost:
        r8 = com.google.android.gms.internal.ads.zzacu.zza(r28);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean zzy(java.nio.ByteBuffer r28, long r29, int r31) throws com.google.android.gms.internal.ads.zzqk, com.google.android.gms.internal.ads.zzqn {
        /*
            r27 = this;
            r1 = r27
            r2 = r28
            r3 = r29
            r5 = r31
            java.nio.ByteBuffer r0 = r1.zzM
            r7 = 0
            if (r0 == 0) goto L_0x000f
            if (r2 != r0) goto L_0x0011
        L_0x000f:
            r0 = 1
            goto L_0x0012
        L_0x0011:
            r0 = r7
        L_0x0012:
            com.google.android.gms.internal.ads.zzdd.zzd(r0)
            com.google.android.gms.internal.ads.zzrd r0 = r1.zzr
            r8 = 0
            if (r0 == 0) goto L_0x0066
            boolean r0 = r27.zzaa()
            if (r0 != 0) goto L_0x0021
            return r7
        L_0x0021:
            com.google.android.gms.internal.ads.zzrd r0 = r1.zzr
            com.google.android.gms.internal.ads.zzrd r9 = r1.zzs
            int r10 = r9.zzc
            int r11 = r0.zzc
            if (r10 != r11) goto L_0x0056
            int r10 = r9.zzg
            int r11 = r0.zzg
            if (r10 != r11) goto L_0x0056
            int r10 = r9.zze
            int r11 = r0.zze
            if (r10 != r11) goto L_0x0056
            int r10 = r9.zzf
            int r11 = r0.zzf
            if (r10 != r11) goto L_0x0056
            int r9 = r9.zzd
            int r10 = r0.zzd
            if (r9 != r10) goto L_0x0056
            r1.zzs = r0
            r1.zzr = r8
            android.media.AudioTrack r0 = r1.zzu
            if (r0 == 0) goto L_0x0063
            boolean r0 = zzac(r0)
            if (r0 == 0) goto L_0x0063
            com.google.android.gms.internal.ads.zzrd r0 = r1.zzs
            boolean r0 = r0.zzk
            goto L_0x0063
        L_0x0056:
            r27.zzU()
            boolean r0 = r27.zzz()
            if (r0 == 0) goto L_0x0060
            return r7
        L_0x0060:
            r27.zzg()
        L_0x0063:
            r1.zzQ(r3)
        L_0x0066:
            boolean r0 = r27.zzab()
            r9 = 31
            if (r0 == 0) goto L_0x0070
            goto L_0x0161
        L_0x0070:
            com.google.android.gms.internal.ads.zzri r0 = r1.zzm     // Catch:{ zzqk -> 0x00d7 }
            boolean r0 = r0.zzc()     // Catch:{ zzqk -> 0x00d7 }
            if (r0 == 0) goto L_0x0079
            return r7
        L_0x0079:
            com.google.android.gms.internal.ads.zzrd r0 = r1.zzs     // Catch:{ zzqk -> 0x0083 }
            r0.getClass()
            android.media.AudioTrack r0 = r1.zzP(r0)     // Catch:{ zzqk -> 0x0083 }
            goto L_0x00c1
        L_0x0083:
            r0 = move-exception
            r11 = r0
            com.google.android.gms.internal.ads.zzrd r0 = r1.zzs     // Catch:{ zzqk -> 0x00d7 }
            int r12 = r0.zzh     // Catch:{ zzqk -> 0x00d7 }
            r13 = 1000000(0xf4240, float:1.401298E-39)
            if (r12 <= r13) goto L_0x03ae
            com.google.android.gms.internal.ads.zzrd r12 = new com.google.android.gms.internal.ads.zzrd     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzz r15 = r0.zza     // Catch:{ zzqk -> 0x00d7 }
            int r13 = r0.zzb     // Catch:{ zzqk -> 0x00d7 }
            int r14 = r0.zzc     // Catch:{ zzqk -> 0x00d7 }
            int r8 = r0.zzd     // Catch:{ zzqk -> 0x00d7 }
            int r7 = r0.zze     // Catch:{ zzqk -> 0x00d7 }
            int r6 = r0.zzf     // Catch:{ zzqk -> 0x00d7 }
            int r10 = r0.zzg     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzck r0 = r0.zzi     // Catch:{ zzqk -> 0x00d7 }
            r25 = 0
            r26 = 0
            r22 = 1000000(0xf4240, float:1.401298E-39)
            r24 = 0
            r17 = r14
            r14 = r12
            r16 = r13
            r18 = r8
            r19 = r7
            r20 = r6
            r21 = r10
            r23 = r0
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)     // Catch:{ zzqk -> 0x00d7 }
            android.media.AudioTrack r0 = r1.zzP(r12)     // Catch:{ zzqk -> 0x03aa }
            r1.zzs = r12     // Catch:{ zzqk -> 0x03aa }
        L_0x00c1:
            r1.zzu = r0     // Catch:{ zzqk -> 0x00d7 }
            boolean r0 = zzac(r0)     // Catch:{ zzqk -> 0x00d7 }
            if (r0 == 0) goto L_0x00e3
            android.media.AudioTrack r0 = r1.zzu     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzrm r6 = r1.zzl     // Catch:{ zzqk -> 0x00d7 }
            if (r6 != 0) goto L_0x00da
            com.google.android.gms.internal.ads.zzrm r6 = new com.google.android.gms.internal.ads.zzrm     // Catch:{ zzqk -> 0x00d7 }
            r6.<init>(r1)     // Catch:{ zzqk -> 0x00d7 }
            r1.zzl = r6     // Catch:{ zzqk -> 0x00d7 }
            goto L_0x00da
        L_0x00d7:
            r0 = move-exception
            goto L_0x03b2
        L_0x00da:
            com.google.android.gms.internal.ads.zzrm r6 = r1.zzl     // Catch:{ zzqk -> 0x00d7 }
            r6.zza(r0)     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzrd r0 = r1.zzs     // Catch:{ zzqk -> 0x00d7 }
            boolean r0 = r0.zzk     // Catch:{ zzqk -> 0x00d7 }
        L_0x00e3:
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ zzqk -> 0x00d7 }
            if (r0 < r9) goto L_0x00fe
            com.google.android.gms.internal.ads.zzph r0 = r1.zzp     // Catch:{ zzqk -> 0x00d7 }
            if (r0 == 0) goto L_0x00fe
            android.media.AudioTrack r6 = r1.zzu     // Catch:{ zzqk -> 0x00d7 }
            android.media.metrics.LogSessionId r0 = r0.zza()     // Catch:{ zzqk -> 0x00d7 }
            android.media.metrics.LogSessionId r7 = android.media.metrics.LogSessionId.LOG_SESSION_ID_NONE     // Catch:{ zzqk -> 0x00d7 }
            boolean r7 = r0.equals(r7)     // Catch:{ zzqk -> 0x00d7 }
            if (r7 != 0) goto L_0x00fe
            r6.setLogSessionId(r0)     // Catch:{ zzqk -> 0x00d7 }
        L_0x00fe:
            android.media.AudioTrack r0 = r1.zzu     // Catch:{ zzqk -> 0x00d7 }
            int r0 = r0.getAudioSessionId()     // Catch:{ zzqk -> 0x00d7 }
            r1.zzT = r0     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzqs r10 = r1.zzj     // Catch:{ zzqk -> 0x00d7 }
            android.media.AudioTrack r11 = r1.zzu     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzrd r0 = r1.zzs     // Catch:{ zzqk -> 0x00d7 }
            int r6 = r0.zzc     // Catch:{ zzqk -> 0x00d7 }
            r7 = 2
            if (r6 != r7) goto L_0x0113
            r12 = 1
            goto L_0x0114
        L_0x0113:
            r12 = 0
        L_0x0114:
            int r13 = r0.zzg     // Catch:{ zzqk -> 0x00d7 }
            int r14 = r0.zzd     // Catch:{ zzqk -> 0x00d7 }
            int r15 = r0.zzh     // Catch:{ zzqk -> 0x00d7 }
            boolean r0 = r1.zzae     // Catch:{ zzqk -> 0x00d7 }
            r16 = r0
            r10.zzd(r11, r12, r13, r14, r15, r16)     // Catch:{ zzqk -> 0x00d7 }
            r27.zzY()     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzf r0 = r1.zzU     // Catch:{ zzqk -> 0x00d7 }
            int r0 = r0.zza     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzpp r0 = r1.zzV     // Catch:{ zzqk -> 0x00d7 }
            if (r0 == 0) goto L_0x013c
            android.media.AudioTrack r6 = r1.zzu     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzqz.zza(r6, r0)     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzpo r0 = r1.zzw     // Catch:{ zzqk -> 0x00d7 }
            if (r0 == 0) goto L_0x013c
            com.google.android.gms.internal.ads.zzpp r6 = r1.zzV     // Catch:{ zzqk -> 0x00d7 }
            android.media.AudioDeviceInfo r6 = r6.zza     // Catch:{ zzqk -> 0x00d7 }
            r0.zzi(r6)     // Catch:{ zzqk -> 0x00d7 }
        L_0x013c:
            com.google.android.gms.internal.ads.zzpo r0 = r1.zzw     // Catch:{ zzqk -> 0x00d7 }
            if (r0 == 0) goto L_0x0149
            com.google.android.gms.internal.ads.zzrh r6 = new com.google.android.gms.internal.ads.zzrh     // Catch:{ zzqk -> 0x00d7 }
            android.media.AudioTrack r7 = r1.zzu     // Catch:{ zzqk -> 0x00d7 }
            r6.<init>(r7, r0)     // Catch:{ zzqk -> 0x00d7 }
            r1.zzx = r6     // Catch:{ zzqk -> 0x00d7 }
        L_0x0149:
            r6 = 1
            r1.zzJ = r6     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzql r0 = r1.zzq     // Catch:{ zzqk -> 0x00d7 }
            if (r0 == 0) goto L_0x0161
            com.google.android.gms.internal.ads.zzrd r6 = r1.zzs     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzqi r6 = r6.zza()     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzrs r0 = (com.google.android.gms.internal.ads.zzrs) r0     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzru r0 = r0.zza     // Catch:{ zzqk -> 0x00d7 }
            com.google.android.gms.internal.ads.zzqg r0 = r0.zzc     // Catch:{ zzqk -> 0x00d7 }
            r0.zzq(r6)     // Catch:{ zzqk -> 0x00d7 }
        L_0x0161:
            com.google.android.gms.internal.ads.zzri r0 = r1.zzm
            r0.zza()
            boolean r0 = r1.zzJ
            r6 = 0
            if (r0 == 0) goto L_0x0181
            long r10 = java.lang.Math.max(r6, r3)
            r1.zzK = r10
            r8 = 0
            r1.zzI = r8
            r1.zzJ = r8
            r1.zzQ(r3)
            boolean r0 = r1.zzS
            if (r0 == 0) goto L_0x0181
            r27.zzj()
        L_0x0181:
            com.google.android.gms.internal.ads.zzqs r0 = r1.zzj
            long r10 = r27.zzO()
            r0.zzj(r10)
            java.nio.ByteBuffer r8 = r1.zzM
            if (r8 != 0) goto L_0x037f
            java.nio.ByteOrder r8 = r28.order()
            java.nio.ByteOrder r10 = java.nio.ByteOrder.LITTLE_ENDIAN
            if (r8 != r10) goto L_0x0198
            r8 = 1
            goto L_0x0199
        L_0x0198:
            r8 = 0
        L_0x0199:
            com.google.android.gms.internal.ads.zzdd.zzd(r8)
            boolean r8 = r28.hasRemaining()
            if (r8 != 0) goto L_0x01a4
            r8 = 1
            return r8
        L_0x01a4:
            com.google.android.gms.internal.ads.zzrd r8 = r1.zzs
            int r10 = r8.zzc
            if (r10 == 0) goto L_0x02ee
            int r10 = r1.zzH
            if (r10 != 0) goto L_0x02ee
            int r8 = r8.zzg
            r10 = 20
            if (r8 == r10) goto L_0x02e3
            r10 = 30
            r11 = -2
            r12 = -1
            r13 = 1024(0x400, float:1.435E-42)
            if (r8 == r10) goto L_0x0254
            switch(r8) {
                case 5: goto L_0x0256;
                case 6: goto L_0x0256;
                case 7: goto L_0x0254;
                case 8: goto L_0x0254;
                case 9: goto L_0x023f;
                case 10: goto L_0x01ea;
                case 11: goto L_0x023c;
                case 12: goto L_0x023c;
                default: goto L_0x01bf;
            }
        L_0x01bf:
            r9 = 16
            switch(r8) {
                case 14: goto L_0x01ef;
                case 15: goto L_0x01ec;
                case 16: goto L_0x01ea;
                case 17: goto L_0x01d0;
                case 18: goto L_0x0256;
                default: goto L_0x01c4;
            }
        L_0x01c4:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unexpected audio encoding: "
            java.lang.String r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r8, r2)
            r0.<init>(r2)
            throw r0
        L_0x01d0:
            byte[] r8 = new byte[r9]
            int r10 = r28.position()
            r2.get(r8)
            r2.position(r10)
            com.google.android.gms.internal.ads.zzem r10 = new com.google.android.gms.internal.ads.zzem
            r10.<init>(r8, r9)
            com.google.android.gms.internal.ads.zzacw r8 = com.google.android.gms.internal.ads.zzacy.zzb(r10)
            int r8 = r8.zzc
        L_0x01e7:
            r11 = 1
            goto L_0x02e8
        L_0x01ea:
            r8 = r13
            goto L_0x01e7
        L_0x01ec:
            r8 = 512(0x200, float:7.175E-43)
            goto L_0x01e7
        L_0x01ef:
            int r8 = r28.position()
            int r10 = r28.limit()
            int r10 = r10 + -10
            r13 = r8
        L_0x01fa:
            if (r13 > r10) goto L_0x020d
            int r14 = r13 + 4
            int r14 = com.google.android.gms.internal.ads.zzex.zzj(r2, r14)
            r14 = r14 & r11
            r15 = -126718022(0xfffffffff8726fba, float:-1.966878E34)
            if (r14 != r15) goto L_0x020a
            int r13 = r13 - r8
            goto L_0x020e
        L_0x020a:
            int r13 = r13 + 1
            goto L_0x01fa
        L_0x020d:
            r13 = r12
        L_0x020e:
            if (r13 != r12) goto L_0x0212
            r8 = 0
            goto L_0x01e7
        L_0x0212:
            int r8 = r28.position()
            int r8 = r8 + r13
            int r8 = r8 + 7
            byte r8 = r2.get(r8)
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r10 = r28.position()
            int r10 = r10 + r13
            r11 = 187(0xbb, float:2.62E-43)
            if (r8 != r11) goto L_0x022b
            r8 = 9
            goto L_0x022d
        L_0x022b:
            r8 = 8
        L_0x022d:
            int r10 = r10 + r8
            byte r8 = r2.get(r10)
            int r8 = r8 >> 4
            r8 = r8 & 7
            r10 = 40
            int r8 = r10 << r8
            int r8 = r8 * r9
            goto L_0x01e7
        L_0x023c:
            r8 = 2048(0x800, float:2.87E-42)
            goto L_0x01e7
        L_0x023f:
            int r8 = r28.position()
            int r8 = com.google.android.gms.internal.ads.zzex.zzj(r2, r8)
            int r8 = com.google.android.gms.internal.ads.zzaeo.zzc(r8)
            if (r8 == r12) goto L_0x024e
            goto L_0x01e7
        L_0x024e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x0254:
            r8 = 0
            goto L_0x025b
        L_0x0256:
            int r8 = com.google.android.gms.internal.ads.zzacu.zza(r28)
            goto L_0x01e7
        L_0x025b:
            int r10 = r2.getInt(r8)
            r14 = -233094848(0xfffffffff21b4140, float:-3.0751398E30)
            if (r10 == r14) goto L_0x02e0
            int r10 = r2.getInt(r8)
            r14 = -398277519(0xffffffffe842c471, float:-3.6790512E24)
            if (r10 != r14) goto L_0x026f
            goto L_0x01ea
        L_0x026f:
            int r10 = r2.getInt(r8)
            r8 = 622876772(0x25205864, float:1.3907736E-16)
            if (r10 != r8) goto L_0x027c
            r8 = 4096(0x1000, float:5.74E-42)
            goto L_0x01e7
        L_0x027c:
            int r8 = r28.position()
            byte r10 = r2.get(r8)
            if (r10 == r11) goto L_0x02c7
            if (r10 == r12) goto L_0x02b5
            if (r10 == r9) goto L_0x02a1
            int r9 = r8 + 4
            int r8 = r8 + 5
            byte r9 = r2.get(r9)
            r10 = 1
            r9 = r9 & r10
            int r9 = r9 << 6
            byte r8 = r2.get(r8)
            r8 = r8 & 252(0xfc, float:3.53E-43)
            r10 = 2
        L_0x029d:
            int r8 = r8 >> r10
            r8 = r8 | r9
            r11 = 1
            goto L_0x02dc
        L_0x02a1:
            r10 = 2
            int r9 = r8 + 5
            byte r9 = r2.get(r9)
            r9 = r9 & 7
            int r9 = r9 << 4
            int r8 = r8 + 6
            byte r8 = r2.get(r8)
        L_0x02b2:
            r8 = r8 & 60
            goto L_0x029d
        L_0x02b5:
            r10 = 2
            int r9 = r8 + 4
            byte r9 = r2.get(r9)
            r9 = r9 & 7
            int r9 = r9 << 4
            int r8 = r8 + 7
            byte r8 = r2.get(r8)
            goto L_0x02b2
        L_0x02c7:
            r10 = 2
            int r9 = r8 + 4
            int r8 = r8 + 5
            byte r8 = r2.get(r8)
            r11 = 1
            r8 = r8 & r11
            int r8 = r8 << 6
            byte r9 = r2.get(r9)
            r9 = r9 & 252(0xfc, float:3.53E-43)
            int r9 = r9 >> r10
            r8 = r8 | r9
        L_0x02dc:
            int r8 = r8 + r11
            int r8 = r8 * 32
            goto L_0x02e8
        L_0x02e0:
            r11 = 1
            r8 = r13
            goto L_0x02e8
        L_0x02e3:
            r11 = 1
            int r8 = com.google.android.gms.internal.ads.zzaeq.zzb(r28)
        L_0x02e8:
            r1.zzH = r8
            if (r8 == 0) goto L_0x02ed
            goto L_0x02ee
        L_0x02ed:
            return r11
        L_0x02ee:
            com.google.android.gms.internal.ads.zzrf r8 = r1.zzz
            if (r8 == 0) goto L_0x0300
            boolean r8 = r27.zzaa()
            if (r8 != 0) goto L_0x02fa
            r8 = 0
            return r8
        L_0x02fa:
            r1.zzQ(r3)
            r8 = 0
            r1.zzz = r8
        L_0x0300:
            long r8 = r1.zzK
            com.google.android.gms.internal.ads.zzrd r10 = r1.zzs
            long r11 = r27.zzN()
            com.google.android.gms.internal.ads.zzry r13 = r1.zzf
            long r13 = r13.zzo()
            long r11 = r11 - r13
            com.google.android.gms.internal.ads.zzz r10 = r10.zza
            int r10 = r10.zzH
            long r10 = com.google.android.gms.internal.ads.zzex.zzt(r11, r10)
            long r10 = r10 + r8
            boolean r8 = r1.zzI
            if (r8 != 0) goto L_0x0338
            long r8 = r10 - r3
            long r8 = java.lang.Math.abs(r8)
            r12 = 200000(0x30d40, double:9.8813E-319)
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r8 <= 0) goto L_0x0338
            com.google.android.gms.internal.ads.zzql r8 = r1.zzq
            if (r8 == 0) goto L_0x0335
            com.google.android.gms.internal.ads.zzqm r9 = new com.google.android.gms.internal.ads.zzqm
            r9.<init>(r3, r10)
            r8.zza(r9)
        L_0x0335:
            r8 = 1
            r1.zzI = r8
        L_0x0338:
            boolean r8 = r1.zzI
            if (r8 == 0) goto L_0x0360
            boolean r8 = r27.zzaa()
            if (r8 != 0) goto L_0x0344
            r8 = 0
            return r8
        L_0x0344:
            r8 = 0
            long r9 = r3 - r10
            long r11 = r1.zzK
            long r11 = r11 + r9
            r1.zzK = r11
            r1.zzI = r8
            r1.zzQ(r3)
            com.google.android.gms.internal.ads.zzql r8 = r1.zzq
            if (r8 == 0) goto L_0x0360
            int r6 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r6 == 0) goto L_0x0360
            com.google.android.gms.internal.ads.zzrs r8 = (com.google.android.gms.internal.ads.zzrs) r8
            com.google.android.gms.internal.ads.zzru r6 = r8.zza
            r6.zzas()
        L_0x0360:
            com.google.android.gms.internal.ads.zzrd r6 = r1.zzs
            int r6 = r6.zzc
            if (r6 != 0) goto L_0x0371
            long r6 = r1.zzD
            int r8 = r28.remaining()
            long r8 = (long) r8
            long r6 = r6 + r8
            r1.zzD = r6
            goto L_0x037b
        L_0x0371:
            long r6 = r1.zzE
            int r8 = r1.zzH
            long r8 = (long) r8
            long r10 = (long) r5
            long r8 = r8 * r10
            long r8 = r8 + r6
            r1.zzE = r8
        L_0x037b:
            r1.zzM = r2
            r1.zzN = r5
        L_0x037f:
            r1.zzV(r3)
            java.nio.ByteBuffer r2 = r1.zzM
            boolean r2 = r2.hasRemaining()
            if (r2 != 0) goto L_0x0392
            r2 = 0
            r1.zzM = r2
            r2 = 0
            r1.zzN = r2
            r3 = 1
            return r3
        L_0x0392:
            r2 = 0
            r3 = 1
            long r4 = r27.zzO()
            boolean r0 = r0.zzi(r4)
            if (r0 == 0) goto L_0x03a9
            java.lang.String r0 = "DefaultAudioSink"
            java.lang.String r2 = "Resetting stalled audio track"
            com.google.android.gms.internal.ads.zzea.zzf(r0, r2)
            r27.zzg()
            return r3
        L_0x03a9:
            return r2
        L_0x03aa:
            r0 = move-exception
            r11.addSuppressed(r0)     // Catch:{ zzqk -> 0x00d7 }
        L_0x03ae:
            r27.zzS()     // Catch:{ zzqk -> 0x00d7 }
            throw r11     // Catch:{ zzqk -> 0x00d7 }
        L_0x03b2:
            boolean r2 = r0.zzb
            if (r2 != 0) goto L_0x03bd
            com.google.android.gms.internal.ads.zzri r2 = r1.zzm
            r2.zzb(r0)
            r2 = 0
            return r2
        L_0x03bd:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzro.zzy(java.nio.ByteBuffer, long, int):boolean");
    }

    public final boolean zzz() {
        if (zzab()) {
            return (Build.VERSION.SDK_INT < 29 || !this.zzu.isOffloadedPlayback() || !this.zzR) && this.zzj.zzg(zzO());
        }
        return false;
    }
}
