package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.ironsource.d9;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzkh extends zzg implements zziy {
    public static final /* synthetic */ int zzd = 0;
    /* access modifiers changed from: private */
    public final zzdi zzA;
    private int zzB;
    private int zzC;
    private boolean zzD;
    private zzmh zzE;
    private zzmi zzF;
    private zzix zzG;
    private zzbd zzH;
    private zzat zzI;
    /* access modifiers changed from: private */
    @Nullable
    public Object zzJ;
    @Nullable
    private Surface zzK;
    private int zzL;
    private zzeo zzM;
    private zze zzN;
    private float zzO;
    /* access modifiers changed from: private */
    public boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private int zzS;
    private zzat zzT;
    private zzls zzU;
    private int zzV;
    private long zzW;
    private final zzjj zzX;
    private zzxc zzY;
    final zzze zzb;
    final zzbd zzc;
    private final zzdm zze = new zzdm(zzdj.zza);
    private final Context zzf;
    private final zzbh zzg;
    private final zzma[] zzh;
    private final zzma[] zzi;
    private final zzzd zzj;
    private final zzdt zzk;
    private final zzkt zzl;
    /* access modifiers changed from: private */
    public final zzdz zzm;
    private final CopyOnWriteArraySet zzn;
    private final zzbj zzo;
    private final List zzp;
    private final boolean zzq;
    /* access modifiers changed from: private */
    public final zzmo zzr;
    private final Looper zzs;
    private final zzzl zzt;
    private final zzdj zzu;
    private final zzkd zzv;
    private final zzke zzw;
    private final zzmm zzx;
    private final zzmn zzy;
    private final long zzz;

    static {
        zzaq.zzb("media3.exoplayer");
    }

    public zzkh(zziw zziw, @Nullable zzbh zzbh) {
        zzdj zzdj;
        zziw zziw2;
        zziw zziw3 = zziw;
        zzbh zzbh2 = zzbh;
        try {
            zzea.zze("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.0-alpha01] [" + zzex.zza + d9.i.e);
            this.zzf = zziw3.zza.getApplicationContext();
            this.zzr = (zzmo) zziw3.zzh.apply(zziw3.zzb);
            this.zzS = zziw3.zzj;
            this.zzN = zziw3.zzk;
            this.zzL = zziw3.zzl;
            this.zzP = false;
            this.zzz = zziw3.zzq;
            zzkd zzkd = new zzkd(this, (zzkg) null);
            this.zzv = zzkd;
            this.zzw = new zzke((zzkg) null);
            zzma[] zzac = zzceo.zzac(((zzip) zziw3.zzc).zza.zza, new Handler(zziw3.zzi), zzkd, zzkd, zzkd, zzkd);
            this.zzh = zzac;
            int length = zzac.length;
            this.zzi = new zzma[2];
            int i = 0;
            while (true) {
                zzma[] zzmaArr = this.zzi;
                int length2 = zzmaArr.length;
                if (i >= 2) {
                    break;
                }
                zzma zzma = this.zzh[i];
                zzmaArr[i] = null;
                i++;
            }
            zzzd zzzd = (zzzd) zziw3.zze.zza();
            this.zzj = zzzd;
            zziw.zza(((zziq) zziw3.zzd).zza);
            zzzp zzh2 = zzzp.zzh(((zzit) zziw3.zzg).zza);
            this.zzt = zzh2;
            this.zzq = zziw3.zzm;
            this.zzF = zziw3.zzn;
            this.zzE = zziw3.zzo;
            Looper looper = zziw3.zzi;
            this.zzs = looper;
            zzdj zzdj2 = zziw3.zzb;
            this.zzu = zzdj2;
            this.zzg = zzbh2;
            zzdz zzdz = new zzdz(looper, zzdj2, new zzji(this));
            this.zzm = zzdz;
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.zzn = copyOnWriteArraySet;
            this.zzp = new ArrayList();
            this.zzY = new zzxc(0);
            this.zzG = zzix.zza;
            int length3 = this.zzh.length;
            zzze zzze = new zzze(new zzme[2], new zzyw[2], zzbt.zza, (Object) null);
            this.zzb = zzze;
            this.zzo = new zzbj();
            zzbc zzbc = new zzbc();
            zzbc.zzc(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            zzzd.zzn();
            zzbc.zzd(29, true);
            zzbc.zzd(23, false);
            zzbc.zzd(25, false);
            zzbc.zzd(33, false);
            zzbc.zzd(26, false);
            zzbc.zzd(34, false);
            zzbd zze2 = zzbc.zze();
            this.zzc = zze2;
            zzbc zzbc2 = new zzbc();
            zzbc2.zzb(zze2);
            zzbc2.zza(4);
            zzbc2.zza(10);
            this.zzH = zzbc2.zze();
            this.zzk = zzdj2.zzd(looper, (Handler.Callback) null);
            zzjj zzjj = new zzjj(this);
            this.zzX = zzjj;
            this.zzU = zzls.zzh(zzze);
            this.zzr.zzT(zzbh2, looper);
            zzph zzph = new zzph(zziw3.zzt);
            Context context = this.zzf;
            zzma[] zzmaArr2 = this.zzh;
            CopyOnWriteArraySet copyOnWriteArraySet2 = copyOnWriteArraySet;
            zzph zzph2 = zzph;
            zzdz zzdz2 = zzdz;
            zzdj zzdj3 = zzdj2;
            Context context2 = context;
            Looper looper2 = looper;
            zzma[] zzmaArr3 = zzmaArr2;
            zzzp zzzp = zzh2;
            zzkt zzkt = new zzkt(context2, zzmaArr3, this.zzi, zzzd, zzze, (zzkx) zziw3.zzf.zza(), zzzp, 0, false, this.zzr, this.zzF, zziw3.zzu, zziw3.zzp, false, false, looper2, zzdj3, zzjj, zzph2, (zzlt) null, this.zzG, this.zzw);
            this.zzl = zzkt;
            Looper zze3 = zzkt.zze();
            this.zzO = 1.0f;
            zzat zzat = zzat.zza;
            this.zzI = zzat;
            this.zzT = zzat;
            this.zzV = -1;
            int i2 = zzcw.zza;
            this.zzQ = true;
            zzmo zzmo = this.zzr;
            zzmo.getClass();
            zzdz2.zzb(zzmo);
            zzzp.zzf(new Handler(looper2), this.zzr);
            copyOnWriteArraySet2.add(this.zzv);
            if (Build.VERSION.SDK_INT >= 31) {
                zziw2 = zziw;
                zzdj = zzdj3;
                zzdj.zzd(zzkt.zze(), (Handler.Callback) null).zzi(new zzjx(this.zzf, zziw2.zzr, this, zzph2));
            } else {
                zziw2 = zziw;
                zzdj = zzdj3;
            }
            zzdi zzdi = new zzdi((Object) null, zze3, looper2, zzdj, new zzjk(this));
            this.zzA = zzdi;
            zzdi.zzd(new zzjl(this));
            new zzhx(zziw2.zza, zze3, zziw2.zzi, this.zzv, zzdj);
            this.zzx = new zzmm(zziw2.zza, zze3, zzdj);
            this.zzy = new zzmn(zziw2.zza, zze3, zzdj);
            int i3 = zzo.zza;
            zzcd zzcd = zzcd.zza;
            this.zzM = zzeo.zza;
            zzkt.zzs(this.zzE);
            zzkt.zzq(this.zzN, false);
            zzad(1, 3, this.zzN);
            zzad(2, 4, Integer.valueOf(this.zzL));
            zzad(2, 5, 0);
            zzad(1, 9, Boolean.valueOf(this.zzP));
            zzad(6, 8, this.zzw);
            zzad(-1, 16, Integer.valueOf(this.zzS));
            this.zze.zzf();
        } catch (Throwable th) {
            this.zze.zzf();
            throw th;
        }
    }

    public static /* synthetic */ void zzJ(zzkh zzkh) {
        String str = zzex.zza;
        zzkh.zzA.zze(Integer.valueOf(zzcj.zzc(zzkh.zzf).generateAudioSessionId()));
    }

    public static /* synthetic */ void zzK(zzkh zzkh, zzkq zzkq) {
        boolean z;
        long j;
        int i = zzkh.zzB - zzkq.zzb;
        zzkh.zzB = i;
        boolean z2 = true;
        if (zzkq.zzc) {
            zzkh.zzC = zzkq.zzd;
            zzkh.zzD = true;
        }
        if (i == 0) {
            zzbl zzbl = zzkq.zza.zza;
            if (!zzkh.zzU.zza.zzo() && zzbl.zzo()) {
                zzkh.zzV = -1;
                zzkh.zzW = 0;
            }
            if (!zzbl.zzo()) {
                List zzw2 = ((zzly) zzbl).zzw();
                int size = zzw2.size();
                List list = zzkh.zzp;
                zzdd.zzf(size == list.size());
                for (int i2 = 0; i2 < zzw2.size(); i2++) {
                    ((zzkf) list.get(i2)).zzc((zzbl) zzw2.get(i2));
                }
            }
            boolean z3 = zzkh.zzD;
            long j2 = C.TIME_UNSET;
            if (z3) {
                if (zzkq.zza.zzb.equals(zzkh.zzU.zzb) && zzkq.zza.zzd == zzkh.zzU.zzs) {
                    z2 = false;
                }
                if (z2) {
                    if (zzbl.zzo() || zzkq.zza.zzb.zzb()) {
                        j = zzkq.zza.zzd;
                    } else {
                        zzls zzls = zzkq.zza;
                        zzvh zzvh = zzls.zzb;
                        j = zzls.zzd;
                        zzkh.zzW(zzbl, zzvh, j);
                    }
                    z = z2;
                    j2 = j;
                } else {
                    z = z2;
                }
            } else {
                z = false;
            }
            zzkh.zzD = false;
            zzkh.zzag(zzkq.zza, 1, z, zzkh.zzC, j2, -1, false);
        }
    }

    public static /* synthetic */ void zzL(zzkh zzkh, int i, int i2) {
        zzkh.zzai();
        Integer valueOf = Integer.valueOf(i2);
        zzkh.zzad(1, 10, valueOf);
        zzkh.zzad(2, 10, valueOf);
        zzjm zzjm = new zzjm(i2);
        zzdz zzdz = zzkh.zzm;
        zzdz.zzd(21, zzjm);
        zzdz.zzc();
    }

    public static /* bridge */ /* synthetic */ void zzP(zzkh zzkh, SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        zzkh.zzae(surface);
        zzkh.zzK = surface;
    }

    private final int zzS(zzls zzls) {
        zzbl zzbl = zzls.zza;
        return zzbl.zzo() ? this.zzV : zzbl.zzn(zzls.zzb.zza, this.zzo).zzc;
    }

    private final long zzT(zzls zzls) {
        zzvh zzvh = zzls.zzb;
        if (!zzvh.zzb()) {
            return zzex.zzv(zzU(zzls));
        }
        zzbl zzbl = zzls.zza;
        zzbl.zzn(zzvh.zza, this.zzo);
        long j = zzls.zzc;
        if (j != C.TIME_UNSET) {
            return zzex.zzv(0) + zzex.zzv(j);
        }
        long j2 = zzbl.zze(zzS(zzls), this.zza, 0).zzl;
        return zzex.zzv(0);
    }

    private final long zzU(zzls zzls) {
        zzbl zzbl = zzls.zza;
        if (zzbl.zzo()) {
            return zzex.zzs(this.zzW);
        }
        long j = zzls.zzs;
        zzvh zzvh = zzls.zzb;
        if (zzvh.zzb()) {
            return j;
        }
        zzW(zzbl, zzvh, j);
        return j;
    }

    private static long zzV(zzls zzls) {
        zzbk zzbk = new zzbk();
        zzbj zzbj = new zzbj();
        zzbl zzbl = zzls.zza;
        zzbl.zzn(zzls.zzb.zza, zzbj);
        long j = zzls.zzc;
        if (j != C.TIME_UNSET) {
            return j;
        }
        long j2 = zzbl.zze(zzbj.zzc, zzbk, 0).zzl;
        return 0;
    }

    private final long zzW(zzbl zzbl, zzvh zzvh, long j) {
        zzbl.zzn(zzvh.zza, this.zzo);
        return j;
    }

    @Nullable
    private final Pair zzX(zzbl zzbl, int i, long j) {
        if (zzbl.zzo()) {
            this.zzV = i;
            if (j == C.TIME_UNSET) {
                j = 0;
            }
            this.zzW = j;
            return null;
        }
        if (i == -1 || i >= zzbl.zzc()) {
            i = zzbl.zzg(false);
            long j2 = zzbl.zze(i, this.zza, 0).zzl;
            j = zzex.zzv(0);
        }
        return zzbl.zzl(this.zza, this.zzo, i, zzex.zzs(j));
    }

    private static zzls zzY(zzls zzls, int i) {
        zzls zzf2 = zzls.zzf(i);
        return (i == 1 || i == 4) ? zzf2.zza(false) : zzf2;
    }

    private final zzls zzZ(zzls zzls, zzbl zzbl, @Nullable Pair pair) {
        int i;
        zzbl zzbl2 = zzbl;
        Pair pair2 = pair;
        zzdd.zzd(zzbl.zzo() || pair2 != null);
        zzbl zzbl3 = zzls.zza;
        long zzT2 = zzT(zzls);
        zzls zzg2 = zzls.zzg(zzbl);
        if (zzbl.zzo()) {
            zzvh zzi2 = zzls.zzi();
            long zzs2 = zzex.zzs(this.zzW);
            zzls zzb2 = zzg2.zzc(zzi2, zzs2, zzs2, zzs2, 0, zzxk.zza, this.zzb, zzfyq.zzn()).zzb(zzi2);
            zzb2.zzq = zzb2.zzs;
            return zzb2;
        }
        zzvh zzvh = zzg2.zzb;
        Object obj = zzvh.zza;
        String str = zzex.zza;
        boolean z = !obj.equals(pair2.first);
        zzvh zzvh2 = z ? new zzvh(pair2.first, -1) : zzvh;
        long longValue = ((Long) pair2.second).longValue();
        long zzs3 = zzex.zzs(zzT2);
        if (!zzbl3.zzo()) {
            zzbl3.zzn(obj, this.zzo);
        }
        if (z || longValue < zzs3) {
            long j = longValue;
            zzvh zzvh3 = zzvh2;
            zzdd.zzf(!zzvh3.zzb());
            zzls zzb3 = zzg2.zzc(zzvh3, j, j, j, 0, z ? zzxk.zza : zzg2.zzh, z ? this.zzb : zzg2.zzi, z ? zzfyq.zzn() : zzg2.zzj).zzb(zzvh3);
            zzb3.zzq = j;
            return zzb3;
        } else if (i == 0) {
            int zza = zzbl2.zza(zzg2.zzk.zza);
            if (zza != -1) {
                zzbj zzbj = this.zzo;
                if (zzbl2.zzd(zza, zzbj, false).zzc == zzbl2.zzn(zzvh2.zza, zzbj).zzc) {
                    return zzg2;
                }
            }
            Object obj2 = zzvh2.zza;
            zzbj zzbj2 = this.zzo;
            zzbl2.zzn(obj2, zzbj2);
            long zzf2 = zzvh2.zzb() ? zzbj2.zzf(zzvh2.zzb, zzvh2.zzc) : zzbj2.zzd;
            zzls zzb4 = zzg2.zzc(zzvh2, zzg2.zzs, zzg2.zzs, zzg2.zzd, zzf2 - zzg2.zzs, zzg2.zzh, zzg2.zzi, zzg2.zzj).zzb(zzvh2);
            zzb4.zzq = zzf2;
            return zzb4;
        } else {
            zzvh zzvh4 = zzvh2;
            zzdd.zzf(!zzvh4.zzb());
            long max = Math.max(0, zzg2.zzr - (longValue - zzs3));
            long j2 = zzg2.zzq;
            if (zzg2.zzk.equals(zzvh)) {
                j2 = longValue + max;
            }
            zzls zzc2 = zzg2.zzc(zzvh4, longValue, longValue, longValue, max, zzg2.zzh, zzg2.zzi, zzg2.zzj);
            zzc2.zzq = j2;
            return zzc2;
        }
    }

    private final zzlw zzaa(zzlv zzlv) {
        int zzS2 = zzS(this.zzU);
        zzbl zzbl = this.zzU.zza;
        if (zzS2 == -1) {
            zzS2 = 0;
        }
        zzdj zzdj = this.zzu;
        zzkt zzkt = this.zzl;
        return new zzlw(zzkt, zzlv, zzbl, zzS2, zzdj, zzkt.zze());
    }

    /* access modifiers changed from: private */
    public final /* synthetic */ void zzab(zzkq zzkq) {
        this.zzk.zzi(new zzjo(this, zzkq));
    }

    /* access modifiers changed from: private */
    public final void zzac(int i, int i2) {
        if (i != this.zzM.zzb() || i2 != this.zzM.zza()) {
            this.zzM = new zzeo(i, i2);
            zzdz zzdz = this.zzm;
            zzdz.zzd(24, new zzjf(i, i2));
            zzdz.zzc();
            zzad(2, 14, new zzeo(i, i2));
        }
    }

    private final void zzad(int i, int i2, @Nullable Object obj) {
        zzma[] zzmaArr = this.zzh;
        int length = zzmaArr.length;
        for (int i3 = 0; i3 < 2; i3++) {
            zzma zzma = zzmaArr[i3];
            if (i == -1 || zzma.zzb() == i) {
                zzlw zzaa = zzaa(zzma);
                zzaa.zzf(i2);
                zzaa.zze(obj);
                zzaa.zzd();
            }
        }
        zzma[] zzmaArr2 = this.zzi;
        int length2 = zzmaArr2.length;
        for (int i4 = 0; i4 < 2; i4++) {
            zzma zzma2 = zzmaArr2[i4];
            if (zzma2 != null && (i == -1 || zzma2.zzb() == i)) {
                zzlw zzaa2 = zzaa(zzma2);
                zzaa2.zzf(i2);
                zzaa2.zze(obj);
                zzaa2.zzd();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void zzae(@Nullable Object obj) {
        Surface surface;
        Object obj2 = this.zzJ;
        boolean z = false;
        if (!(obj2 == null || obj2 == obj)) {
            z = true;
        }
        boolean zzx2 = this.zzl.zzx(obj, z ? this.zzz : C.TIME_UNSET);
        if (z && this.zzJ == (surface = this.zzK)) {
            surface.release();
            this.zzK = null;
        }
        this.zzJ = obj;
        if (!zzx2) {
            zzaf(zzin.zzd(new zzku(3), 1003));
        }
    }

    private final void zzaf(@Nullable zzin zzin) {
        zzls zzls = this.zzU;
        zzls zzb2 = zzls.zzb(zzls.zzb);
        zzb2.zzq = zzb2.zzs;
        zzb2.zzr = 0;
        zzls zzY2 = zzY(zzb2, 1);
        if (zzin != null) {
            zzY2 = zzY2.zze(zzin);
        }
        this.zzB++;
        this.zzl.zzu();
        zzag(zzY2, 0, false, 5, C.TIME_UNSET, -1, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x02a1  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x02c3  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x02cc  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x02df  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x02f9  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x030d  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x031d  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x033a  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x035e  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0373  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0389  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x03bc  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x03be  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x03c9  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x03ce  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x03f1  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x040c  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x0422  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x043d  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x043f  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x0458 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x0462 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x046e A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x0481 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x048d A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x04a5 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x04c8  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0148  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x014b  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0181  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0183  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0193  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0196  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01a5  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0248  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0279  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0294  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzag(com.google.android.gms.internal.ads.zzls r43, int r44, boolean r45, int r46, long r47, int r49, boolean r50) {
        /*
            r42 = this;
            r0 = r42
            r1 = r43
            r2 = r46
            com.google.android.gms.internal.ads.zzls r3 = r0.zzU
            r0.zzU = r1
            com.google.android.gms.internal.ads.zzbl r4 = r3.zza
            com.google.android.gms.internal.ads.zzbl r5 = r1.zza
            boolean r6 = r4.equals(r5)
            r7 = 1
            r6 = r6 ^ r7
            boolean r8 = r5.zzo()
            r10 = 3
            r11 = -1
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            r13 = 0
            if (r8 == 0) goto L_0x0033
            boolean r8 = r4.zzo()
            if (r8 == 0) goto L_0x0033
            android.util.Pair r8 = new android.util.Pair
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r8.<init>(r9, r12)
        L_0x002f:
            r7 = r45
            goto L_0x00cd
        L_0x0033:
            boolean r8 = r5.zzo()
            boolean r9 = r4.zzo()
            if (r8 == r9) goto L_0x0049
            android.util.Pair r8 = new android.util.Pair
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            r8.<init>(r9, r12)
            goto L_0x002f
        L_0x0049:
            com.google.android.gms.internal.ads.zzvh r8 = r3.zzb
            java.lang.Object r9 = r8.zza
            com.google.android.gms.internal.ads.zzbj r10 = r0.zzo
            com.google.android.gms.internal.ads.zzbj r9 = r4.zzn(r9, r10)
            int r9 = r9.zzc
            com.google.android.gms.internal.ads.zzbk r11 = r0.zza
            com.google.android.gms.internal.ads.zzbk r9 = r4.zze(r9, r11, r13)
            java.lang.Object r9 = r9.zzb
            com.google.android.gms.internal.ads.zzvh r15 = r1.zzb
            java.lang.Object r7 = r15.zza
            com.google.android.gms.internal.ads.zzbj r7 = r5.zzn(r7, r10)
            int r7 = r7.zzc
            com.google.android.gms.internal.ads.zzbk r7 = r5.zze(r7, r11, r13)
            java.lang.Object r7 = r7.zzb
            boolean r7 = r9.equals(r7)
            if (r7 != 0) goto L_0x009e
            if (r45 == 0) goto L_0x007e
            if (r2 != 0) goto L_0x007b
            r2 = 0
            r7 = 1
            r8 = 1
            goto L_0x008b
        L_0x007b:
            r7 = 1
            r8 = 1
            goto L_0x0080
        L_0x007e:
            r7 = 0
            r8 = 0
        L_0x0080:
            if (r7 == 0) goto L_0x0088
            r9 = 1
            if (r2 != r9) goto L_0x0088
            r7 = r8
            r8 = 2
            goto L_0x008b
        L_0x0088:
            if (r6 == 0) goto L_0x0098
            r8 = 3
        L_0x008b:
            android.util.Pair r9 = new android.util.Pair
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9.<init>(r10, r8)
            r8 = r9
            goto L_0x00cd
        L_0x0098:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x009e:
            if (r45 == 0) goto L_0x00bf
            if (r2 != 0) goto L_0x00bc
            long r7 = r8.zzd
            long r9 = r15.zzd
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 >= 0) goto L_0x00b9
            android.util.Pair r8 = new android.util.Pair
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r7 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
            r8.<init>(r2, r9)
            r2 = 0
            r7 = 1
            goto L_0x00cd
        L_0x00b9:
            r2 = 1
            r7 = 0
            goto L_0x00c1
        L_0x00bc:
            r7 = r2
            r2 = 1
            goto L_0x00c1
        L_0x00bf:
            r7 = r2
            r2 = 0
        L_0x00c1:
            android.util.Pair r8 = new android.util.Pair
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r8.<init>(r9, r12)
            r41 = r7
            r7 = r2
            r2 = r41
        L_0x00cd:
            java.lang.Object r9 = r8.first
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            java.lang.Object r8 = r8.second
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            if (r9 == 0) goto L_0x0100
            boolean r11 = r5.zzo()
            if (r11 != 0) goto L_0x00fa
            com.google.android.gms.internal.ads.zzvh r11 = r1.zzb
            java.lang.Object r11 = r11.zza
            com.google.android.gms.internal.ads.zzbj r12 = r0.zzo
            com.google.android.gms.internal.ads.zzbj r11 = r5.zzn(r11, r12)
            int r11 = r11.zzc
            com.google.android.gms.internal.ads.zzbk r12 = r0.zza
            com.google.android.gms.internal.ads.zzbk r5 = r5.zze(r11, r12, r13)
            com.google.android.gms.internal.ads.zzap r5 = r5.zzd
            goto L_0x00fb
        L_0x00fa:
            r5 = 0
        L_0x00fb:
            com.google.android.gms.internal.ads.zzat r11 = com.google.android.gms.internal.ads.zzat.zza
            r0.zzT = r11
            goto L_0x0101
        L_0x0100:
            r5 = 0
        L_0x0101:
            if (r9 != 0) goto L_0x010d
            java.util.List r11 = r3.zzj
            java.util.List r12 = r1.zzj
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x013e
        L_0x010d:
            com.google.android.gms.internal.ads.zzat r11 = r0.zzT
            com.google.android.gms.internal.ads.zzar r11 = r11.zza()
            java.util.List r12 = r1.zzj
            r15 = 0
        L_0x0116:
            int r10 = r12.size()
            if (r15 >= r10) goto L_0x0138
            java.lang.Object r10 = r12.get(r15)
            com.google.android.gms.internal.ads.zzav r10 = (com.google.android.gms.internal.ads.zzav) r10
            r13 = 0
        L_0x0123:
            int r14 = r10.zza()
            if (r13 >= r14) goto L_0x0133
            com.google.android.gms.internal.ads.zzau r14 = r10.zzb(r13)
            r14.zza(r11)
            r14 = 1
            int r13 = r13 + r14
            goto L_0x0123
        L_0x0133:
            r14 = 1
            int r15 = r15 + r14
            r13 = 0
            goto L_0x0116
        L_0x0138:
            com.google.android.gms.internal.ads.zzat r10 = r11.zzw()
            r0.zzT = r10
        L_0x013e:
            com.google.android.gms.internal.ads.zzbl r10 = r42.zzo()
            boolean r11 = r10.zzo()
            if (r11 == 0) goto L_0x014b
            com.google.android.gms.internal.ads.zzat r10 = r0.zzT
            goto L_0x0168
        L_0x014b:
            int r11 = r42.zze()
            com.google.android.gms.internal.ads.zzbk r12 = r0.zza
            r13 = 0
            com.google.android.gms.internal.ads.zzbk r10 = r10.zze(r11, r12, r13)
            com.google.android.gms.internal.ads.zzap r10 = r10.zzd
            com.google.android.gms.internal.ads.zzat r11 = r0.zzT
            com.google.android.gms.internal.ads.zzar r11 = r11.zza()
            com.google.android.gms.internal.ads.zzat r10 = r10.zzd
            r11.zzb(r10)
            com.google.android.gms.internal.ads.zzat r10 = r11.zzw()
        L_0x0168:
            com.google.android.gms.internal.ads.zzat r11 = r0.zzI
            boolean r11 = r10.equals(r11)
            r12 = 1
            r11 = r11 ^ r12
            r0.zzI = r10
            boolean r10 = r3.zzl
            boolean r12 = r1.zzl
            if (r10 == r12) goto L_0x017a
            r10 = 1
            goto L_0x017b
        L_0x017a:
            r10 = 0
        L_0x017b:
            int r12 = r3.zze
            int r13 = r1.zze
            if (r12 == r13) goto L_0x0183
            r12 = 1
            goto L_0x0184
        L_0x0183:
            r12 = 0
        L_0x0184:
            if (r12 != 0) goto L_0x0188
            if (r10 == 0) goto L_0x018b
        L_0x0188:
            r42.zzah()
        L_0x018b:
            boolean r13 = r3.zzg
            boolean r14 = r1.zzg
            if (r13 == r14) goto L_0x0193
            r13 = 1
            goto L_0x0194
        L_0x0193:
            r13 = 0
        L_0x0194:
            if (r6 == 0) goto L_0x01a3
            com.google.android.gms.internal.ads.zzdz r6 = r0.zzm
            com.google.android.gms.internal.ads.zziz r14 = new com.google.android.gms.internal.ads.zziz
            r15 = r44
            r14.<init>(r1, r15)
            r15 = 0
            r6.zzd(r15, r14)
        L_0x01a3:
            if (r7 == 0) goto L_0x02c3
            com.google.android.gms.internal.ads.zzbj r7 = new com.google.android.gms.internal.ads.zzbj
            r7.<init>()
            boolean r14 = r4.zzo()
            if (r14 != 0) goto L_0x01d8
            com.google.android.gms.internal.ads.zzvh r14 = r3.zzb
            java.lang.Object r14 = r14.zza
            r4.zzn(r14, r7)
            int r15 = r7.zzc
            int r17 = r4.zza(r14)
            com.google.android.gms.internal.ads.zzbk r6 = r0.zza
            r46 = r12
            r18 = r13
            r12 = 0
            com.google.android.gms.internal.ads.zzbk r4 = r4.zze(r15, r6, r12)
            java.lang.Object r4 = r4.zzb
            com.google.android.gms.internal.ads.zzap r6 = r6.zzd
            r20 = r4
            r22 = r6
            r23 = r14
            r21 = r15
            r24 = r17
            goto L_0x01e6
        L_0x01d8:
            r46 = r12
            r18 = r13
            r21 = r49
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = -1
        L_0x01e6:
            if (r2 != 0) goto L_0x020d
            com.google.android.gms.internal.ads.zzvh r4 = r3.zzb
            boolean r6 = r4.zzb()
            if (r6 == 0) goto L_0x01fd
            int r6 = r4.zzb
            int r4 = r4.zzc
            long r6 = r7.zzf(r6, r4)
            long r12 = zzV(r3)
            goto L_0x021f
        L_0x01fd:
            int r4 = r4.zze
            r6 = -1
            if (r4 == r6) goto L_0x020a
            com.google.android.gms.internal.ads.zzls r4 = r0.zzU
            long r6 = zzV(r4)
        L_0x0208:
            r12 = r6
            goto L_0x021f
        L_0x020a:
            long r6 = r7.zzd
            goto L_0x0208
        L_0x020d:
            com.google.android.gms.internal.ads.zzvh r4 = r3.zzb
            boolean r4 = r4.zzb()
            if (r4 == 0) goto L_0x021c
            long r6 = r3.zzs
            long r12 = zzV(r3)
            goto L_0x021f
        L_0x021c:
            long r6 = r3.zzs
            goto L_0x0208
        L_0x021f:
            com.google.android.gms.internal.ads.zzbf r4 = new com.google.android.gms.internal.ads.zzbf
            java.lang.String r14 = com.google.android.gms.internal.ads.zzex.zza
            com.google.android.gms.internal.ads.zzvh r14 = r3.zzb
            int r15 = r14.zzb
            int r14 = r14.zzc
            long r25 = com.google.android.gms.internal.ads.zzex.zzv(r6)
            long r27 = com.google.android.gms.internal.ads.zzex.zzv(r12)
            r19 = r4
            r29 = r15
            r30 = r14
            r19.<init>(r20, r21, r22, r23, r24, r25, r27, r29, r30)
            int r6 = r42.zze()
            com.google.android.gms.internal.ads.zzls r7 = r0.zzU
            com.google.android.gms.internal.ads.zzbl r7 = r7.zza
            boolean r7 = r7.zzo()
            if (r7 != 0) goto L_0x0279
            com.google.android.gms.internal.ads.zzls r7 = r0.zzU
            com.google.android.gms.internal.ads.zzvh r12 = r7.zzb
            java.lang.Object r12 = r12.zza
            com.google.android.gms.internal.ads.zzbl r7 = r7.zza
            com.google.android.gms.internal.ads.zzbj r13 = r0.zzo
            r7.zzn(r12, r13)
            com.google.android.gms.internal.ads.zzls r7 = r0.zzU
            com.google.android.gms.internal.ads.zzbl r7 = r7.zza
            int r7 = r7.zza(r12)
            com.google.android.gms.internal.ads.zzls r13 = r0.zzU
            com.google.android.gms.internal.ads.zzbl r13 = r13.zza
            com.google.android.gms.internal.ads.zzbk r14 = r0.zza
            r17 = r10
            r15 = r11
            r10 = 0
            com.google.android.gms.internal.ads.zzbk r13 = r13.zze(r6, r14, r10)
            java.lang.Object r10 = r13.zzb
            com.google.android.gms.internal.ads.zzap r11 = r14.zzd
            r34 = r7
            r30 = r10
            r32 = r11
            r33 = r12
            goto L_0x0284
        L_0x0279:
            r17 = r10
            r15 = r11
            r30 = 0
            r32 = 0
            r33 = 0
            r34 = -1
        L_0x0284:
            long r35 = com.google.android.gms.internal.ads.zzex.zzv(r47)
            com.google.android.gms.internal.ads.zzbf r7 = new com.google.android.gms.internal.ads.zzbf
            com.google.android.gms.internal.ads.zzls r10 = r0.zzU
            com.google.android.gms.internal.ads.zzvh r10 = r10.zzb
            boolean r10 = r10.zzb()
            if (r10 == 0) goto L_0x02a1
            com.google.android.gms.internal.ads.zzls r10 = r0.zzU
            long r10 = zzV(r10)
            long r10 = com.google.android.gms.internal.ads.zzex.zzv(r10)
            r37 = r10
            goto L_0x02a3
        L_0x02a1:
            r37 = r35
        L_0x02a3:
            com.google.android.gms.internal.ads.zzls r10 = r0.zzU
            com.google.android.gms.internal.ads.zzvh r10 = r10.zzb
            int r11 = r10.zzb
            int r10 = r10.zzc
            r29 = r7
            r31 = r6
            r39 = r11
            r40 = r10
            r29.<init>(r30, r31, r32, r33, r34, r35, r37, r39, r40)
            com.google.android.gms.internal.ads.zzdz r6 = r0.zzm
            com.google.android.gms.internal.ads.zzjs r10 = new com.google.android.gms.internal.ads.zzjs
            r10.<init>(r2, r4, r7)
            r2 = 11
            r6.zzd(r2, r10)
            goto L_0x02ca
        L_0x02c3:
            r17 = r10
            r15 = r11
            r46 = r12
            r18 = r13
        L_0x02ca:
            if (r9 == 0) goto L_0x02d7
            com.google.android.gms.internal.ads.zzdz r2 = r0.zzm
            com.google.android.gms.internal.ads.zzjt r4 = new com.google.android.gms.internal.ads.zzjt
            r4.<init>(r5, r8)
            r5 = 1
            r2.zzd(r5, r4)
        L_0x02d7:
            com.google.android.gms.internal.ads.zzin r2 = r3.zzf
            com.google.android.gms.internal.ads.zzin r4 = r1.zzf
            r5 = 10
            if (r2 == r4) goto L_0x02f3
            com.google.android.gms.internal.ads.zzdz r2 = r0.zzm
            com.google.android.gms.internal.ads.zzju r6 = new com.google.android.gms.internal.ads.zzju
            r6.<init>(r1)
            r2.zzd(r5, r6)
            if (r4 == 0) goto L_0x02f3
            com.google.android.gms.internal.ads.zzjv r4 = new com.google.android.gms.internal.ads.zzjv
            r4.<init>(r1)
            r2.zzd(r5, r4)
        L_0x02f3:
            com.google.android.gms.internal.ads.zzze r2 = r3.zzi
            com.google.android.gms.internal.ads.zzze r4 = r1.zzi
            if (r2 == r4) goto L_0x030b
            com.google.android.gms.internal.ads.zzzd r2 = r0.zzj
            java.lang.Object r4 = r4.zze
            r2.zzp(r4)
            com.google.android.gms.internal.ads.zzdz r2 = r0.zzm
            com.google.android.gms.internal.ads.zzjw r4 = new com.google.android.gms.internal.ads.zzjw
            r4.<init>(r1)
            r6 = 2
            r2.zzd(r6, r4)
        L_0x030b:
            if (r15 == 0) goto L_0x031b
            com.google.android.gms.internal.ads.zzat r2 = r0.zzI
            com.google.android.gms.internal.ads.zzdz r4 = r0.zzm
            com.google.android.gms.internal.ads.zzja r6 = new com.google.android.gms.internal.ads.zzja
            r6.<init>(r2)
            r2 = 14
            r4.zzd(r2, r6)
        L_0x031b:
            if (r18 == 0) goto L_0x0328
            com.google.android.gms.internal.ads.zzdz r2 = r0.zzm
            com.google.android.gms.internal.ads.zzjb r4 = new com.google.android.gms.internal.ads.zzjb
            r4.<init>(r1)
            r6 = 3
            r2.zzd(r6, r4)
        L_0x0328:
            if (r46 != 0) goto L_0x032c
            if (r17 == 0) goto L_0x0337
        L_0x032c:
            com.google.android.gms.internal.ads.zzdz r2 = r0.zzm
            com.google.android.gms.internal.ads.zzjc r4 = new com.google.android.gms.internal.ads.zzjc
            r4.<init>(r1)
            r6 = -1
            r2.zzd(r6, r4)
        L_0x0337:
            r2 = 4
            if (r46 == 0) goto L_0x0344
            com.google.android.gms.internal.ads.zzdz r4 = r0.zzm
            com.google.android.gms.internal.ads.zzjd r6 = new com.google.android.gms.internal.ads.zzjd
            r6.<init>(r1)
            r4.zzd(r2, r6)
        L_0x0344:
            r4 = 5
            if (r17 != 0) goto L_0x034d
            int r6 = r3.zzm
            int r7 = r1.zzm
            if (r6 == r7) goto L_0x0357
        L_0x034d:
            com.google.android.gms.internal.ads.zzdz r6 = r0.zzm
            com.google.android.gms.internal.ads.zzjh r7 = new com.google.android.gms.internal.ads.zzjh
            r7.<init>(r1)
            r6.zzd(r4, r7)
        L_0x0357:
            int r6 = r3.zzn
            int r7 = r1.zzn
            r8 = 6
            if (r6 == r7) goto L_0x0368
            com.google.android.gms.internal.ads.zzdz r6 = r0.zzm
            com.google.android.gms.internal.ads.zzjn r7 = new com.google.android.gms.internal.ads.zzjn
            r7.<init>(r1)
            r6.zzd(r8, r7)
        L_0x0368:
            boolean r6 = r3.zzj()
            boolean r7 = r43.zzj()
            r9 = 7
            if (r6 == r7) goto L_0x037d
            com.google.android.gms.internal.ads.zzdz r6 = r0.zzm
            com.google.android.gms.internal.ads.zzjq r7 = new com.google.android.gms.internal.ads.zzjq
            r7.<init>(r1)
            r6.zzd(r9, r7)
        L_0x037d:
            com.google.android.gms.internal.ads.zzbb r3 = r3.zzo
            com.google.android.gms.internal.ads.zzbb r6 = r1.zzo
            boolean r3 = r3.equals(r6)
            r6 = 12
            if (r3 != 0) goto L_0x0393
            com.google.android.gms.internal.ads.zzdz r3 = r0.zzm
            com.google.android.gms.internal.ads.zzjr r7 = new com.google.android.gms.internal.ads.zzjr
            r7.<init>(r1)
            r3.zzd(r6, r7)
        L_0x0393:
            com.google.android.gms.internal.ads.zzbd r1 = r0.zzH
            com.google.android.gms.internal.ads.zzbh r3 = r0.zzg
            com.google.android.gms.internal.ads.zzbd r7 = r0.zzc
            java.lang.String r10 = com.google.android.gms.internal.ads.zzex.zza
            boolean r10 = r3.zzx()
            r11 = r3
            com.google.android.gms.internal.ads.zzg r11 = (com.google.android.gms.internal.ads.zzg) r11
            com.google.android.gms.internal.ads.zzbl r12 = r11.zzo()
            boolean r13 = r12.zzo()
            if (r13 != 0) goto L_0x03be
            int r13 = r11.zze()
            com.google.android.gms.internal.ads.zzbk r14 = r11.zza
            r5 = 0
            com.google.android.gms.internal.ads.zzbk r12 = r12.zze(r13, r14, r5)
            boolean r5 = r12.zzh
            if (r5 == 0) goto L_0x03be
            r5 = 1
            goto L_0x03bf
        L_0x03be:
            r5 = 0
        L_0x03bf:
            com.google.android.gms.internal.ads.zzbl r6 = r11.zzo()
            boolean r12 = r6.zzo()
            if (r12 == 0) goto L_0x03ce
            r12 = -1
            r13 = 0
            r16 = 0
            goto L_0x03e5
        L_0x03ce:
            int r12 = r11.zze()
            r11.zzi()
            r11.zzw()
            r13 = 0
            int r6 = r6.zzk(r12, r13, r13)
            r12 = -1
            if (r6 == r12) goto L_0x03e3
            r16 = 1
            goto L_0x03e5
        L_0x03e3:
            r16 = r13
        L_0x03e5:
            com.google.android.gms.internal.ads.zzbl r6 = r11.zzo()
            boolean r14 = r6.zzo()
            if (r14 == 0) goto L_0x03f1
        L_0x03ef:
            r6 = r13
            goto L_0x0402
        L_0x03f1:
            int r14 = r11.zze()
            r11.zzi()
            r11.zzw()
            int r6 = r6.zzj(r14, r13, r13)
            if (r6 == r12) goto L_0x03ef
            r6 = 1
        L_0x0402:
            com.google.android.gms.internal.ads.zzbl r12 = r11.zzo()
            boolean r14 = r12.zzo()
            if (r14 != 0) goto L_0x0422
            int r14 = r11.zze()
            com.google.android.gms.internal.ads.zzbk r15 = r11.zza
            r8 = 0
            com.google.android.gms.internal.ads.zzbk r12 = r12.zze(r14, r15, r8)
            boolean r12 = r12.zzb()
            if (r12 == 0) goto L_0x0420
            r12 = 1
            goto L_0x0425
        L_0x0420:
            r12 = r13
            goto L_0x0425
        L_0x0422:
            r8 = 0
            goto L_0x0420
        L_0x0425:
            com.google.android.gms.internal.ads.zzbl r14 = r11.zzo()
            boolean r15 = r14.zzo()
            if (r15 != 0) goto L_0x043f
            int r15 = r11.zze()
            com.google.android.gms.internal.ads.zzbk r11 = r11.zza
            com.google.android.gms.internal.ads.zzbk r8 = r14.zze(r15, r11, r8)
            boolean r8 = r8.zzi
            if (r8 == 0) goto L_0x043f
            r9 = 1
            goto L_0x0440
        L_0x043f:
            r9 = r13
        L_0x0440:
            com.google.android.gms.internal.ads.zzbl r3 = r3.zzo()
            boolean r3 = r3.zzo()
            com.google.android.gms.internal.ads.zzbc r8 = new com.google.android.gms.internal.ads.zzbc
            r8.<init>()
            r8.zzb(r7)
            r7 = 1
            r11 = r10 ^ 1
            r8.zzd(r2, r11)
            if (r5 == 0) goto L_0x045c
            if (r10 != 0) goto L_0x045c
            r2 = r7
            goto L_0x045d
        L_0x045c:
            r2 = r13
        L_0x045d:
            r8.zzd(r4, r2)
            if (r16 == 0) goto L_0x0467
            if (r10 != 0) goto L_0x0467
            r2 = r7
        L_0x0465:
            r4 = 6
            goto L_0x0469
        L_0x0467:
            r2 = r13
            goto L_0x0465
        L_0x0469:
            r8.zzd(r4, r2)
            if (r3 != 0) goto L_0x0475
            if (r16 != 0) goto L_0x0478
            if (r12 == 0) goto L_0x0478
            if (r5 == 0) goto L_0x0475
            goto L_0x0478
        L_0x0475:
            r2 = r13
        L_0x0476:
            r4 = 7
            goto L_0x047c
        L_0x0478:
            if (r10 != 0) goto L_0x0475
            r2 = r7
            goto L_0x0476
        L_0x047c:
            r8.zzd(r4, r2)
            if (r6 == 0) goto L_0x0485
            if (r10 != 0) goto L_0x0485
            r2 = r7
            goto L_0x0486
        L_0x0485:
            r2 = r13
        L_0x0486:
            r4 = 8
            r8.zzd(r4, r2)
            if (r3 != 0) goto L_0x0494
            if (r6 != 0) goto L_0x0496
            if (r12 == 0) goto L_0x0494
            if (r9 == 0) goto L_0x0494
            goto L_0x0496
        L_0x0494:
            r9 = r13
            goto L_0x0499
        L_0x0496:
            if (r10 != 0) goto L_0x0494
            r9 = r7
        L_0x0499:
            r2 = 9
            r8.zzd(r2, r9)
            r2 = 10
            r8.zzd(r2, r11)
            if (r5 == 0) goto L_0x04ab
            if (r10 != 0) goto L_0x04ab
            r9 = r7
        L_0x04a8:
            r2 = 11
            goto L_0x04ad
        L_0x04ab:
            r9 = r13
            goto L_0x04a8
        L_0x04ad:
            r8.zzd(r2, r9)
            if (r5 == 0) goto L_0x04b7
            if (r10 != 0) goto L_0x04b7
        L_0x04b4:
            r2 = 12
            goto L_0x04b9
        L_0x04b7:
            r7 = r13
            goto L_0x04b4
        L_0x04b9:
            r8.zzd(r2, r7)
            com.google.android.gms.internal.ads.zzbd r2 = r8.zze()
            r0.zzH = r2
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x04d4
            com.google.android.gms.internal.ads.zzdz r1 = r0.zzm
            com.google.android.gms.internal.ads.zzjp r2 = new com.google.android.gms.internal.ads.zzjp
            r2.<init>(r0)
            r3 = 13
            r1.zzd(r3, r2)
        L_0x04d4:
            com.google.android.gms.internal.ads.zzdz r1 = r0.zzm
            r1.zzc()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkh.zzag(com.google.android.gms.internal.ads.zzls, int, boolean, int, long, int, boolean):void");
    }

    private final void zzah() {
        int zzg2 = zzg();
        if (zzg2 == 2 || zzg2 == 3) {
            zzai();
            boolean z = this.zzU.zzp;
            this.zzx.zza(zzv());
            this.zzy.zza(zzv());
            return;
        }
        this.zzx.zza(false);
        this.zzy.zza(false);
    }

    private final void zzai() {
        this.zze.zzb();
        Looper looper = this.zzs;
        if (Thread.currentThread() != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = zzex.zza;
            Locale locale = Locale.US;
            String OooO00o = C2371HISPj7KHQ7.OooO00o("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.zzQ) {
                zzea.zzg("ExoPlayerImpl", OooO00o, this.zzR ? null : new IllegalStateException());
                this.zzR = true;
                return;
            }
            throw new IllegalStateException(OooO00o);
        }
    }

    public final void zzA() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = zzex.zza;
        String zza = zzaq.zza();
        StringBuilder OooO0oo = OooOOO0.OooO0oo("Release ", hexString, " [AndroidXMedia3/1.8.0-alpha01] [", str, "] [");
        OooO0oo.append(zza);
        OooO0oo.append(d9.i.e);
        zzea.zze("ExoPlayerImpl", OooO0oo.toString());
        zzai();
        this.zzx.zza(false);
        this.zzy.zza(false);
        if (!this.zzl.zzw()) {
            zzdz zzdz = this.zzm;
            zzdz.zzd(10, new zzjg());
            zzdz.zzc();
        }
        this.zzm.zze();
        this.zzk.zzf((Object) null);
        zzzl zzzl = this.zzt;
        zzmo zzmo = this.zzr;
        zzzl.zzg(zzmo);
        zzls zzls = this.zzU;
        boolean z = zzls.zzp;
        zzls zzY2 = zzY(zzls, 1);
        this.zzU = zzY2;
        zzls zzb2 = zzY2.zzb(zzY2.zzb);
        this.zzU = zzb2;
        zzb2.zzq = zzb2.zzs;
        this.zzU.zzr = 0;
        zzmo.zzR();
        Surface surface = this.zzK;
        if (surface != null) {
            surface.release();
            this.zzK = null;
        }
        int i = zzcw.zza;
    }

    public final void zzB(zzmr zzmr) {
        zzai();
        this.zzr.zzS(zzmr);
    }

    public final void zzC(zzvj zzvj) {
        zzai();
        List singletonList = Collections.singletonList(zzvj);
        zzai();
        zzai();
        zzS(this.zzU);
        zzl();
        this.zzB++;
        List list = this.zzp;
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i = size - 1; i >= 0; i--) {
                list.remove(i);
            }
            this.zzY = this.zzY.zzh(0, size);
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < singletonList.size(); i2++) {
            zzlp zzlp = new zzlp((zzvj) singletonList.get(i2), this.zzq);
            arrayList.add(zzlp);
            list.add(i2, new zzkf(zzlp.zzb, zzlp.zza));
        }
        this.zzY = this.zzY.zzg(0, arrayList.size());
        zzly zzly = new zzly(list, this.zzY);
        if (zzly.zzo() || zzly.zzc() >= 0) {
            int zzg2 = zzly.zzg(false);
            zzls zzZ = zzZ(this.zzU, zzly, zzX(zzly, zzg2, C.TIME_UNSET));
            int i3 = zzZ.zze;
            if (!(zzg2 == -1 || i3 == 1)) {
                i3 = 4;
                if (!zzly.zzo() && zzg2 < zzly.zzc()) {
                    i3 = 2;
                }
            }
            zzls zzY2 = zzY(zzZ, i3);
            this.zzl.zzy(arrayList, zzg2, zzex.zzs(C.TIME_UNSET), this.zzY);
            zzag(zzY2, 0, !this.zzU.zzb.zza.equals(zzY2.zzb.zza) && !this.zzU.zza.zzo(), 4, zzU(zzY2), -1, false);
            return;
        }
        throw new zzaa(zzly, -1, C.TIME_UNSET);
    }

    @Nullable
    public final zzin zzF() {
        zzai();
        return this.zzU.zzf;
    }

    public final void zzb(int i, long j, int i2, boolean z) {
        zzai();
        if (i != -1) {
            zzdd.zzd(i >= 0);
            zzbl zzbl = this.zzU.zza;
            if (zzbl.zzo() || i < zzbl.zzc()) {
                this.zzr.zzv();
                this.zzB++;
                if (zzx()) {
                    zzea.zzf("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                    zzkq zzkq = new zzkq(this.zzU);
                    zzkq.zza(1);
                    this.zzX.zza.zzab(zzkq);
                    return;
                }
                zzls zzls = this.zzU;
                int i3 = zzls.zze;
                if (i3 == 3 || (i3 == 4 && !zzbl.zzo())) {
                    zzls = zzY(this.zzU, 2);
                }
                int zze2 = zze();
                zzls zzZ = zzZ(zzls, zzbl, zzX(zzbl, i, j));
                this.zzl.zzo(zzbl, i, zzex.zzs(j));
                zzag(zzZ, 0, true, 1, zzU(zzZ), zze2, false);
            }
        }
    }

    public final int zzc() {
        zzai();
        if (zzx()) {
            return this.zzU.zzb.zzb;
        }
        return -1;
    }

    public final int zzd() {
        zzai();
        if (zzx()) {
            return this.zzU.zzb.zzc;
        }
        return -1;
    }

    public final int zze() {
        zzai();
        int zzS2 = zzS(this.zzU);
        if (zzS2 == -1) {
            return 0;
        }
        return zzS2;
    }

    public final int zzf() {
        zzai();
        if (this.zzU.zza.zzo()) {
            return 0;
        }
        zzls zzls = this.zzU;
        return zzls.zza.zza(zzls.zzb.zza);
    }

    public final int zzg() {
        zzai();
        return this.zzU.zze;
    }

    public final int zzh() {
        zzai();
        return this.zzU.zzn;
    }

    public final int zzi() {
        zzai();
        return 0;
    }

    public final long zzj() {
        zzai();
        if (zzx()) {
            zzls zzls = this.zzU;
            return zzls.zzk.equals(zzls.zzb) ? zzex.zzv(this.zzU.zzq) : zzm();
        }
        zzai();
        if (this.zzU.zza.zzo()) {
            return this.zzW;
        }
        zzls zzls2 = this.zzU;
        long j = 0;
        if (zzls2.zzk.zzd != zzls2.zzb.zzd) {
            return zzex.zzv(zzls2.zza.zze(zze(), this.zza, 0).zzm);
        }
        long j2 = zzls2.zzq;
        if (this.zzU.zzk.zzb()) {
            zzls zzls3 = this.zzU;
            zzls3.zza.zzn(zzls3.zzk.zza, this.zzo).zzg(this.zzU.zzk.zzb);
        } else {
            j = j2;
        }
        zzls zzls4 = this.zzU;
        zzW(zzls4.zza, zzls4.zzk, j);
        return zzex.zzv(j);
    }

    public final long zzk() {
        zzai();
        return zzT(this.zzU);
    }

    public final long zzl() {
        zzai();
        return zzex.zzv(zzU(this.zzU));
    }

    public final long zzm() {
        zzai();
        if (!zzx()) {
            zzbl zzo2 = zzo();
            return zzo2.zzo() ? C.TIME_UNSET : zzex.zzv(zzo2.zze(zze(), this.zza, 0).zzm);
        }
        zzls zzls = this.zzU;
        zzvh zzvh = zzls.zzb;
        zzbl zzbl = zzls.zza;
        Object obj = zzvh.zza;
        zzbj zzbj = this.zzo;
        zzbl.zzn(obj, zzbj);
        return zzex.zzv(zzbj.zzf(zzvh.zzb, zzvh.zzc));
    }

    public final long zzn() {
        zzai();
        return zzex.zzv(this.zzU.zzr);
    }

    public final zzbl zzo() {
        zzai();
        return this.zzU.zza;
    }

    public final zzbt zzp() {
        zzai();
        return this.zzU.zzi.zzd;
    }

    public final void zzq() {
        zzai();
        zzls zzls = this.zzU;
        if (zzls.zze == 1) {
            zzls zze2 = zzls.zze((zzin) null);
            zzls zzY2 = zzY(zze2, true != zze2.zza.zzo() ? 2 : 4);
            this.zzB++;
            this.zzl.zzn();
            zzag(zzY2, 1, false, 5, C.TIME_UNSET, -1, false);
        }
    }

    public final void zzr(boolean z) {
        zzai();
        zzls zzls = this.zzU;
        int i = zzls.zzn;
        int i2 = 0;
        if (i == 1) {
            if (!z) {
                i = 1;
                i2 = 1;
            } else {
                i = 1;
            }
        }
        if (zzls.zzl != z || i != i2 || zzls.zzm != 1) {
            this.zzB++;
            zzls zzd2 = zzls.zzd(z, 1, i2);
            this.zzl.zzr(z, 1, i2);
            zzag(zzd2, 0, false, 5, C.TIME_UNSET, -1, false);
        }
    }

    public final void zzs(@Nullable Surface surface) {
        zzai();
        zzae(surface);
        int i = surface == null ? 0 : -1;
        zzac(i, i);
    }

    public final void zzt(float f) {
        zzai();
        String str = zzex.zza;
        float max = Math.max(0.0f, Math.min(f, 1.0f));
        if (this.zzO != max) {
            this.zzO = max;
            this.zzl.zzt(max);
            zzdz zzdz = this.zzm;
            zzdz.zzd(22, new zzje(max));
            zzdz.zzc();
        }
    }

    public final void zzu() {
        zzai();
        zzaf((zzin) null);
        new zzcw(zzfyq.zzn(), this.zzU.zzs);
    }

    public final boolean zzv() {
        zzai();
        return this.zzU.zzl;
    }

    public final boolean zzw() {
        zzai();
        return false;
    }

    public final boolean zzx() {
        zzai();
        return this.zzU.zzb.zzb();
    }

    public final int zzy() {
        zzai();
        int length = this.zzh.length;
        return 2;
    }

    public final void zzz(zzmr zzmr) {
        this.zzr.zzu(zzmr);
    }
}
