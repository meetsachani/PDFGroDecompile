package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzed;
import com.google.android.gms.ads.internal.client.zzfa;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.ironsource.d9;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzdit {
    private int zza;
    @Nullable
    private zzed zzb;
    @Nullable
    private zzbgi zzc;
    @Nullable
    private View zzd;
    @Nullable
    private List zze;
    private List zzf = Collections.emptyList();
    @Nullable
    private zzfa zzg;
    @Nullable
    private Bundle zzh;
    @Nullable
    private zzcfg zzi;
    @Nullable
    private zzcfg zzj;
    @Nullable
    private zzcfg zzk;
    @Nullable
    private zzedh zzl;
    @Nullable
    private C5537OooOoOO zzm;
    @Nullable
    private zzcak zzn;
    @Nullable
    private View zzo;
    @Nullable
    private View zzp;
    @Nullable
    private IObjectWrapper zzq;
    private double zzr;
    @Nullable
    private zzbgp zzs;
    @Nullable
    private zzbgp zzt;
    @Nullable
    private String zzu;
    private final C0787OooOOo zzv = new C0787OooOOo();
    private final C0787OooOOo zzw = new C0787OooOOo();
    private float zzx;
    @Nullable
    private String zzy;

    @Nullable
    public static zzdit zzag(zzbqb zzbqb) {
        try {
            zzdis zzak = zzak(zzbqb.zzg(), (zzbqf) null);
            zzbgi zzh2 = zzbqb.zzh();
            String zzo2 = zzbqb.zzo();
            List zzr2 = zzbqb.zzr();
            String zzm2 = zzbqb.zzm();
            Bundle zzf2 = zzbqb.zzf();
            String zzn2 = zzbqb.zzn();
            IObjectWrapper zzl2 = zzbqb.zzl();
            String zzq2 = zzbqb.zzq();
            String zzp2 = zzbqb.zzp();
            double zze2 = zzbqb.zze();
            zzbgp zzi2 = zzbqb.zzi();
            zzdit zzdit = new zzdit();
            zzdit.zza = 2;
            zzdit.zzb = zzak;
            zzdit.zzc = zzh2;
            zzdit.zzd = (View) zzam(zzbqb.zzj());
            zzdit.zzZ("headline", zzo2);
            zzdit.zze = zzr2;
            zzdit.zzZ("body", zzm2);
            zzdit.zzh = zzf2;
            zzdit.zzZ("call_to_action", zzn2);
            zzdit.zzo = (View) zzam(zzbqb.zzk());
            zzdit.zzq = zzl2;
            zzdit.zzZ(d9.h.U, zzq2);
            zzdit.zzZ("price", zzp2);
            zzdit.zzr = zze2;
            zzdit.zzs = zzi2;
            return zzdit;
        } catch (RemoteException e) {
            int i = zze.zza;
            zzo.zzk("Failed to get native ad from app install ad mapper", e);
            return null;
        }
    }

    @Nullable
    public static zzdit zzah(zzbqc zzbqc) {
        try {
            zzdis zzak = zzak(zzbqc.zzf(), (zzbqf) null);
            zzbgi zzg2 = zzbqc.zzg();
            String zzo2 = zzbqc.zzo();
            List zzp2 = zzbqc.zzp();
            String zzm2 = zzbqc.zzm();
            Bundle zze2 = zzbqc.zze();
            String zzn2 = zzbqc.zzn();
            IObjectWrapper zzk2 = zzbqc.zzk();
            String zzl2 = zzbqc.zzl();
            zzbgp zzh2 = zzbqc.zzh();
            zzdit zzdit = new zzdit();
            zzdit.zza = 1;
            zzdit.zzb = zzak;
            zzdit.zzc = zzg2;
            zzdit.zzd = (View) zzam(zzbqc.zzi());
            zzdit.zzZ("headline", zzo2);
            zzdit.zze = zzp2;
            zzdit.zzZ("body", zzm2);
            zzdit.zzh = zze2;
            zzdit.zzZ("call_to_action", zzn2);
            zzdit.zzo = (View) zzam(zzbqc.zzj());
            zzdit.zzq = zzk2;
            zzdit.zzZ(d9.h.F0, zzl2);
            zzdit.zzt = zzh2;
            return zzdit;
        } catch (RemoteException e) {
            int i = zze.zza;
            zzo.zzk("Failed to get native ad from content ad mapper", e);
            return null;
        }
    }

    @Nullable
    public static zzdit zzai(zzbqb zzbqb) {
        try {
            return zzal(zzak(zzbqb.zzg(), (zzbqf) null), zzbqb.zzh(), (View) zzam(zzbqb.zzj()), zzbqb.zzo(), zzbqb.zzr(), zzbqb.zzm(), zzbqb.zzf(), zzbqb.zzn(), (View) zzam(zzbqb.zzk()), zzbqb.zzl(), zzbqb.zzq(), zzbqb.zzp(), zzbqb.zze(), zzbqb.zzi(), (String) null, 0.0f);
        } catch (RemoteException e) {
            int i = zze.zza;
            zzo.zzk("Failed to get native ad assets from app install ad mapper", e);
            return null;
        }
    }

    @Nullable
    public static zzdit zzaj(zzbqc zzbqc) {
        try {
            return zzal(zzak(zzbqc.zzf(), (zzbqf) null), zzbqc.zzg(), (View) zzam(zzbqc.zzi()), zzbqc.zzo(), zzbqc.zzp(), zzbqc.zzm(), zzbqc.zze(), zzbqc.zzn(), (View) zzam(zzbqc.zzj()), zzbqc.zzk(), (String) null, (String) null, -1.0d, zzbqc.zzh(), zzbqc.zzl(), 0.0f);
        } catch (RemoteException e) {
            int i = zze.zza;
            zzo.zzk("Failed to get native ad assets from content ad mapper", e);
            return null;
        }
    }

    @Nullable
    private static zzdis zzak(@Nullable zzed zzed, @Nullable zzbqf zzbqf) {
        if (zzed == null) {
            return null;
        }
        return new zzdis(zzed, zzbqf);
    }

    private static zzdit zzal(@Nullable zzed zzed, zzbgi zzbgi, @Nullable View view, String str, List list, String str2, Bundle bundle, String str3, @Nullable View view2, IObjectWrapper iObjectWrapper, @Nullable String str4, @Nullable String str5, double d, zzbgp zzbgp, @Nullable String str6, float f) {
        zzdit zzdit = new zzdit();
        zzdit.zza = 6;
        zzdit.zzb = zzed;
        zzdit.zzc = zzbgi;
        zzdit.zzd = view;
        String str7 = str;
        zzdit.zzZ("headline", str);
        zzdit.zze = list;
        String str8 = str2;
        zzdit.zzZ("body", str2);
        zzdit.zzh = bundle;
        String str9 = str3;
        zzdit.zzZ("call_to_action", str3);
        zzdit.zzo = view2;
        zzdit.zzq = iObjectWrapper;
        String str10 = str4;
        zzdit.zzZ(d9.h.U, str4);
        String str11 = str5;
        zzdit.zzZ("price", str5);
        zzdit.zzr = d;
        zzdit.zzs = zzbgp;
        zzdit.zzZ(d9.h.F0, str6);
        zzdit.zzR(f);
        return zzdit;
    }

    @Nullable
    private static Object zzam(@Nullable IObjectWrapper iObjectWrapper) {
        if (iObjectWrapper == null) {
            return null;
        }
        return ObjectWrapper.unwrap(iObjectWrapper);
    }

    @Nullable
    public static zzdit zzt(zzbqf zzbqf) {
        try {
            return zzal(zzak(zzbqf.zzj(), zzbqf), zzbqf.zzk(), (View) zzam(zzbqf.zzm()), zzbqf.zzs(), zzbqf.zzv(), zzbqf.zzq(), zzbqf.zzi(), zzbqf.zzr(), (View) zzam(zzbqf.zzn()), zzbqf.zzo(), zzbqf.zzu(), zzbqf.zzt(), zzbqf.zze(), zzbqf.zzl(), zzbqf.zzp(), zzbqf.zzf());
        } catch (RemoteException e) {
            int i = zze.zza;
            zzo.zzk("Failed to get native ad assets from unified ad mapper", e);
            return null;
        }
    }

    @Nullable
    public final synchronized String zzA() {
        return this.zzu;
    }

    @Nullable
    public final synchronized String zzB() {
        return zzF("headline");
    }

    @Nullable
    public final synchronized String zzC() {
        return this.zzy;
    }

    @Nullable
    public final synchronized String zzD() {
        return zzF("price");
    }

    @Nullable
    public final synchronized String zzE() {
        return zzF(d9.h.U);
    }

    @Nullable
    public final synchronized String zzF(String str) {
        return (String) this.zzw.get(str);
    }

    @Nullable
    public final synchronized List zzG() {
        return this.zze;
    }

    public final synchronized List zzH() {
        return this.zzf;
    }

    public final synchronized void zzI() {
        try {
            zzcfg zzcfg = this.zzi;
            if (zzcfg != null) {
                zzcfg.destroy();
                this.zzi = null;
            }
            zzcfg zzcfg2 = this.zzj;
            if (zzcfg2 != null) {
                zzcfg2.destroy();
                this.zzj = null;
            }
            zzcfg zzcfg3 = this.zzk;
            if (zzcfg3 != null) {
                zzcfg3.destroy();
                this.zzk = null;
            }
            C5537OooOoOO oooOoOO = this.zzm;
            if (oooOoOO != null) {
                oooOoOO.cancel(false);
                this.zzm = null;
            }
            zzcak zzcak = this.zzn;
            if (zzcak != null) {
                zzcak.cancel(false);
                this.zzn = null;
            }
            this.zzl = null;
            this.zzv.clear();
            this.zzw.clear();
            this.zzb = null;
            this.zzc = null;
            this.zzd = null;
            this.zze = null;
            this.zzh = null;
            this.zzo = null;
            this.zzp = null;
            this.zzq = null;
            this.zzs = null;
            this.zzt = null;
            this.zzu = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzJ(zzbgi zzbgi) {
        this.zzc = zzbgi;
    }

    public final synchronized void zzK(String str) {
        this.zzu = str;
    }

    public final synchronized void zzL(@Nullable zzfa zzfa) {
        this.zzg = zzfa;
    }

    public final synchronized void zzM(zzbgp zzbgp) {
        this.zzs = zzbgp;
    }

    public final synchronized void zzN(String str, zzbgc zzbgc) {
        if (zzbgc == null) {
            this.zzv.remove(str);
        } else {
            this.zzv.put(str, zzbgc);
        }
    }

    public final synchronized void zzO(zzcfg zzcfg) {
        this.zzj = zzcfg;
    }

    public final synchronized void zzP(List list) {
        this.zze = list;
    }

    public final synchronized void zzQ(zzbgp zzbgp) {
        this.zzt = zzbgp;
    }

    public final synchronized void zzR(float f) {
        this.zzx = f;
    }

    public final synchronized void zzS(List list) {
        this.zzf = list;
    }

    public final synchronized void zzT(zzcfg zzcfg) {
        this.zzk = zzcfg;
    }

    public final synchronized void zzU(C5537OooOoOO oooOoOO) {
        this.zzm = oooOoOO;
    }

    public final synchronized void zzV(@Nullable String str) {
        this.zzy = str;
    }

    public final synchronized void zzW(zzedh zzedh) {
        this.zzl = zzedh;
    }

    public final synchronized void zzX(zzcak zzcak) {
        this.zzn = zzcak;
    }

    public final synchronized void zzY(double d) {
        this.zzr = d;
    }

    public final synchronized void zzZ(String str, @Nullable String str2) {
        if (str2 == null) {
            this.zzw.remove(str);
        } else {
            this.zzw.put(str, str2);
        }
    }

    public final synchronized double zza() {
        return this.zzr;
    }

    public final synchronized void zzaa(int i) {
        this.zza = i;
    }

    public final synchronized void zzab(zzed zzed) {
        this.zzb = zzed;
    }

    public final synchronized void zzac(View view) {
        this.zzo = view;
    }

    public final synchronized void zzad(zzcfg zzcfg) {
        this.zzi = zzcfg;
    }

    public final synchronized void zzae(View view) {
        this.zzp = view;
    }

    public final synchronized boolean zzaf() {
        return this.zzj != null;
    }

    public final synchronized float zzb() {
        return this.zzx;
    }

    public final synchronized int zzc() {
        return this.zza;
    }

    public final synchronized Bundle zzd() {
        try {
            if (this.zzh == null) {
                this.zzh = new Bundle();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.zzh;
    }

    @Nullable
    public final synchronized View zze() {
        return this.zzd;
    }

    @Nullable
    public final synchronized View zzf() {
        return this.zzo;
    }

    @Nullable
    public final synchronized View zzg() {
        return this.zzp;
    }

    @Nullable
    public final synchronized C0787OooOOo zzh() {
        return this.zzv;
    }

    public final synchronized C0787OooOOo zzi() {
        return this.zzw;
    }

    @Nullable
    public final synchronized zzed zzj() {
        return this.zzb;
    }

    @Nullable
    public final synchronized zzfa zzk() {
        return this.zzg;
    }

    @Nullable
    public final synchronized zzbgi zzl() {
        return this.zzc;
    }

    @Nullable
    public final zzbgp zzm() {
        List list = this.zze;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Object obj = this.zze.get(0);
        if (obj instanceof IBinder) {
            return zzbgo.zzh((IBinder) obj);
        }
        return null;
    }

    @Nullable
    public final synchronized zzbgp zzn() {
        return this.zzs;
    }

    @Nullable
    public final synchronized zzbgp zzo() {
        return this.zzt;
    }

    @Nullable
    public final synchronized zzcak zzp() {
        return this.zzn;
    }

    @Nullable
    public final synchronized zzcfg zzq() {
        return this.zzj;
    }

    @Nullable
    public final synchronized zzcfg zzr() {
        return this.zzk;
    }

    @Nullable
    public final synchronized zzcfg zzs() {
        return this.zzi;
    }

    @Nullable
    public final synchronized zzedh zzu() {
        return this.zzl;
    }

    @Nullable
    public final synchronized IObjectWrapper zzv() {
        return this.zzq;
    }

    @Nullable
    public final synchronized C5537OooOoOO zzw() {
        return this.zzm;
    }

    @Nullable
    public final synchronized String zzx() {
        return zzF(d9.h.F0);
    }

    @Nullable
    public final synchronized String zzy() {
        return zzF("body");
    }

    @Nullable
    public final synchronized String zzz() {
        return zzF("call_to_action");
    }
}
