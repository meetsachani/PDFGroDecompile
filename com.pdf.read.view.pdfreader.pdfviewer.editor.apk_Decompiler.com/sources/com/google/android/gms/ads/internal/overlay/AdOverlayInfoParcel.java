package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzl;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzbiv;
import com.google.android.gms.internal.ads.zzbix;
import com.google.android.gms.internal.ads.zzbtj;
import com.google.android.gms.internal.ads.zzcaf;
import com.google.android.gms.internal.ads.zzcfg;
import com.google.android.gms.internal.ads.zzcwl;
import com.google.android.gms.internal.ads.zzded;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

@SafeParcelable.Class(creator = "AdOverlayInfoCreator")
@SafeParcelable.Reserved({1})
public final class AdOverlayInfoParcel extends AbstractSafeParcelable implements ReflectedParcelable {
    @NonNull
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new zzo();
    private static final AtomicLong zzy = new AtomicLong(0);
    /* access modifiers changed from: private */
    public static final ConcurrentHashMap zzz = new ConcurrentHashMap();
    @SafeParcelable.Field(id = 2)
    public final zzc zza;
    @SafeParcelable.Field(getter = "getAdClickListenerAsBinder", id = 3, type = "android.os.IBinder")
    public final zza zzb;
    @SafeParcelable.Field(getter = "getAdOverlayListenerAsBinder", id = 4, type = "android.os.IBinder")
    public final zzr zzc;
    @SafeParcelable.Field(getter = "getAdWebViewAsBinder", id = 5, type = "android.os.IBinder")
    public final zzcfg zzd;
    @SafeParcelable.Field(getter = "getAppEventGmsgListenerAsBinder", id = 6, type = "android.os.IBinder")
    public final zzbix zze;
    @SafeParcelable.Field(id = 7)
    @NonNull
    public final String zzf;
    @SafeParcelable.Field(id = 8)
    public final boolean zzg;
    @SafeParcelable.Field(id = 9)
    @NonNull
    public final String zzh;
    @SafeParcelable.Field(getter = "getLeaveApplicationListenerAsBinder", id = 10, type = "android.os.IBinder")
    public final zzad zzi;
    @SafeParcelable.Field(id = 11)
    public final int zzj;
    @SafeParcelable.Field(id = 12)
    public final int zzk;
    @SafeParcelable.Field(id = 13)
    @NonNull
    public final String zzl;
    @SafeParcelable.Field(id = 14)
    @NonNull
    public final VersionInfoParcel zzm;
    @SafeParcelable.Field(id = 16)
    @NonNull
    public final String zzn;
    @SafeParcelable.Field(id = 17)
    public final zzl zzo;
    @SafeParcelable.Field(getter = "getAdMetadataGmsgListenerAsBinder", id = 18, type = "android.os.IBinder")
    public final zzbiv zzp;
    @SafeParcelable.Field(id = 19)
    @NonNull
    public final String zzq;
    @SafeParcelable.Field(id = 24)
    @NonNull
    public final String zzr;
    @SafeParcelable.Field(id = 25)
    @NonNull
    public final String zzs;
    @SafeParcelable.Field(getter = "getAdFailedToShowEventEmitterAsBinder", id = 26, type = "android.os.IBinder")
    public final zzcwl zzt;
    @SafeParcelable.Field(getter = "getPhysicalClickListenerAsBinder", id = 27, type = "android.os.IBinder")
    public final zzded zzu;
    @SafeParcelable.Field(getter = "getOfflineUtilsAsBinder", id = 28, type = "android.os.IBinder")
    public final zzbtj zzv;
    @SafeParcelable.Field(id = 29)
    public final boolean zzw;
    @SafeParcelable.Field(id = 30)
    public final long zzx;

    public AdOverlayInfoParcel(zza zza2, zzr zzr2, zzbiv zzbiv, zzbix zzbix, zzad zzad, zzcfg zzcfg, boolean z, int i, String str, VersionInfoParcel versionInfoParcel, zzded zzded, zzbtj zzbtj, boolean z2) {
        this.zza = null;
        this.zzb = zza2;
        this.zzc = zzr2;
        this.zzd = zzcfg;
        this.zzp = zzbiv;
        this.zze = zzbix;
        this.zzf = null;
        this.zzg = z;
        this.zzh = null;
        this.zzi = zzad;
        this.zzj = i;
        this.zzk = 3;
        this.zzl = str;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = zzded;
        this.zzv = zzbtj;
        this.zzw = z2;
        this.zzx = zzy.getAndIncrement();
    }

    @Nullable
    public static AdOverlayInfoParcel zza(@NonNull Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            return (AdOverlayInfoParcel) bundleExtra.getParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
        } catch (Exception e) {
            if (!((Boolean) zzbd.zzc().zzb(zzbde.zzno)).booleanValue()) {
                return null;
            }
            zzv.zzp().zzw(e, "AdOverlayInfoParcel.getFromIntent");
            return null;
        }
    }

    @Nullable
    private static final IBinder zzc(Object obj) {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzno)).booleanValue()) {
            return null;
        }
        return ObjectWrapper.wrap(obj).asBinder();
    }

    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        Parcel parcel2 = parcel;
        int i2 = i;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel2, 2, this.zza, i2, false);
        zza zza2 = this.zzb;
        SafeParcelWriter.writeIBinder(parcel2, 3, zzc(zza2), false);
        zzr zzr2 = this.zzc;
        SafeParcelWriter.writeIBinder(parcel2, 4, zzc(zzr2), false);
        zzcfg zzcfg = this.zzd;
        SafeParcelWriter.writeIBinder(parcel2, 5, zzc(zzcfg), false);
        zzbix zzbix = this.zze;
        SafeParcelWriter.writeIBinder(parcel2, 6, zzc(zzbix), false);
        SafeParcelWriter.writeString(parcel2, 7, this.zzf, false);
        SafeParcelWriter.writeBoolean(parcel2, 8, this.zzg);
        SafeParcelWriter.writeString(parcel2, 9, this.zzh, false);
        zzad zzad = this.zzi;
        SafeParcelWriter.writeIBinder(parcel2, 10, zzc(zzad), false);
        SafeParcelWriter.writeInt(parcel2, 11, this.zzj);
        SafeParcelWriter.writeInt(parcel2, 12, this.zzk);
        SafeParcelWriter.writeString(parcel2, 13, this.zzl, false);
        SafeParcelWriter.writeParcelable(parcel2, 14, this.zzm, i2, false);
        SafeParcelWriter.writeString(parcel2, 16, this.zzn, false);
        SafeParcelWriter.writeParcelable(parcel2, 17, this.zzo, i2, false);
        zzbiv zzbiv = this.zzp;
        SafeParcelWriter.writeIBinder(parcel2, 18, zzc(zzbiv), false);
        SafeParcelWriter.writeString(parcel2, 19, this.zzq, false);
        SafeParcelWriter.writeString(parcel2, 24, this.zzr, false);
        SafeParcelWriter.writeString(parcel2, 25, this.zzs, false);
        zzcwl zzcwl = this.zzt;
        SafeParcelWriter.writeIBinder(parcel2, 26, zzc(zzcwl), false);
        zzded zzded = this.zzu;
        SafeParcelWriter.writeIBinder(parcel2, 27, zzc(zzded), false);
        zzbtj zzbtj = this.zzv;
        SafeParcelWriter.writeIBinder(parcel2, 28, zzc(zzbtj), false);
        SafeParcelWriter.writeBoolean(parcel2, 29, this.zzw);
        long j = this.zzx;
        SafeParcelWriter.writeLong(parcel2, 30, j);
        SafeParcelWriter.finishObjectHeader(parcel2, beginObjectHeader);
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzno)).booleanValue()) {
            zzz.put(Long.valueOf(j), new zzp(zza2, zzr2, zzcfg, zzbiv, zzbix, zzad, zzcwl, zzded, zzbtj, zzcaf.zzd.schedule(new zzq(j), (long) ((Integer) zzbd.zzc().zzb(zzbde.zznq)).intValue(), TimeUnit.SECONDS)));
        }
    }

    public AdOverlayInfoParcel(zza zza2, zzr zzr2, zzbiv zzbiv, zzbix zzbix, zzad zzad, zzcfg zzcfg, boolean z, int i, String str, String str2, VersionInfoParcel versionInfoParcel, zzded zzded, zzbtj zzbtj) {
        this.zza = null;
        this.zzb = zza2;
        this.zzc = zzr2;
        this.zzd = zzcfg;
        this.zzp = zzbiv;
        this.zze = zzbix;
        this.zzf = str2;
        this.zzg = z;
        this.zzh = str;
        this.zzi = zzad;
        this.zzj = i;
        this.zzk = 3;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = zzded;
        this.zzv = zzbtj;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(zza zza2, zzr zzr2, zzad zzad, zzcfg zzcfg, int i, VersionInfoParcel versionInfoParcel, String str, zzl zzl2, String str2, String str3, String str4, zzcwl zzcwl, zzbtj zzbtj, String str5) {
        this.zza = null;
        this.zzb = null;
        this.zzc = zzr2;
        this.zzd = zzcfg;
        this.zzp = null;
        this.zze = null;
        this.zzg = false;
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzaX)).booleanValue()) {
            this.zzf = null;
            this.zzh = null;
        } else {
            this.zzf = str2;
            this.zzh = str3;
        }
        this.zzi = null;
        this.zzj = i;
        this.zzk = 1;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = str;
        this.zzo = zzl2;
        this.zzq = str5;
        this.zzr = null;
        this.zzs = str4;
        this.zzt = zzcwl;
        this.zzu = null;
        this.zzv = zzbtj;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(zza zza2, zzr zzr2, zzad zzad, zzcfg zzcfg, boolean z, int i, VersionInfoParcel versionInfoParcel, zzded zzded, zzbtj zzbtj) {
        this.zza = null;
        this.zzb = zza2;
        this.zzc = zzr2;
        this.zzd = zzcfg;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = z;
        this.zzh = null;
        this.zzi = zzad;
        this.zzj = i;
        this.zzk = 2;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = zzded;
        this.zzv = zzbtj;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    @SafeParcelable.Constructor
    public AdOverlayInfoParcel(@SafeParcelable.Param(id = 2) zzc zzc2, @SafeParcelable.Param(id = 3) IBinder iBinder, @SafeParcelable.Param(id = 4) IBinder iBinder2, @SafeParcelable.Param(id = 5) IBinder iBinder3, @SafeParcelable.Param(id = 6) IBinder iBinder4, @SafeParcelable.Param(id = 7) String str, @SafeParcelable.Param(id = 8) boolean z, @SafeParcelable.Param(id = 9) String str2, @SafeParcelable.Param(id = 10) IBinder iBinder5, @SafeParcelable.Param(id = 11) int i, @SafeParcelable.Param(id = 12) int i2, @SafeParcelable.Param(id = 13) String str3, @SafeParcelable.Param(id = 14) VersionInfoParcel versionInfoParcel, @SafeParcelable.Param(id = 16) String str4, @SafeParcelable.Param(id = 17) zzl zzl2, @SafeParcelable.Param(id = 18) IBinder iBinder6, @SafeParcelable.Param(id = 19) String str5, @SafeParcelable.Param(id = 24) String str6, @SafeParcelable.Param(id = 25) String str7, @SafeParcelable.Param(id = 26) IBinder iBinder7, @SafeParcelable.Param(id = 27) IBinder iBinder8, @SafeParcelable.Param(id = 28) IBinder iBinder9, @SafeParcelable.Param(id = 29) boolean z2, @SafeParcelable.Param(id = 30) long j) {
        this.zza = zzc2;
        this.zzf = str;
        this.zzg = z;
        this.zzh = str2;
        this.zzj = i;
        this.zzk = i2;
        this.zzl = str3;
        this.zzm = versionInfoParcel;
        this.zzn = str4;
        this.zzo = zzl2;
        this.zzq = str5;
        this.zzr = str6;
        this.zzs = str7;
        this.zzw = z2;
        this.zzx = j;
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzno)).booleanValue()) {
            zzp zzp2 = (zzp) zzz.remove(Long.valueOf(j));
            if (zzp2 != null) {
                this.zzb = zzp2.zza;
                this.zzc = zzp2.zzb;
                this.zzd = zzp2.zzc;
                this.zzp = zzp2.zzd;
                this.zze = zzp2.zze;
                this.zzt = zzp2.zzg;
                this.zzu = zzp2.zzh;
                this.zzv = zzp2.zzi;
                this.zzi = zzp2.zzf;
                zzp2.zzj.cancel(false);
                return;
            }
            throw new NullPointerException("AdOverlayObjects is null");
        }
        this.zzb = (zza) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder));
        this.zzc = (zzr) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder2));
        this.zzd = (zzcfg) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder3));
        this.zzp = (zzbiv) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder6));
        this.zze = (zzbix) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder4));
        this.zzi = (zzad) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder5));
        this.zzt = (zzcwl) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder7));
        this.zzu = (zzded) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder8));
        this.zzv = (zzbtj) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder9));
    }

    public AdOverlayInfoParcel(zzc zzc2, zza zza2, zzr zzr2, zzad zzad, VersionInfoParcel versionInfoParcel, zzcfg zzcfg, zzded zzded, String str) {
        this.zza = zzc2;
        this.zzb = zza2;
        this.zzc = zzr2;
        this.zzd = zzcfg;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = false;
        this.zzh = null;
        this.zzi = zzad;
        this.zzj = -1;
        this.zzk = 4;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = str;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = zzded;
        this.zzv = null;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(zzr zzr2, zzcfg zzcfg, int i, VersionInfoParcel versionInfoParcel) {
        this.zzc = zzr2;
        this.zzd = zzcfg;
        this.zzj = 1;
        this.zzm = versionInfoParcel;
        this.zza = null;
        this.zzb = null;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = false;
        this.zzh = null;
        this.zzi = null;
        this.zzk = 1;
        this.zzl = null;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
        this.zzv = null;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(zzcfg zzcfg, VersionInfoParcel versionInfoParcel, String str, String str2, int i, zzbtj zzbtj) {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
        this.zzd = zzcfg;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = false;
        this.zzh = null;
        this.zzi = null;
        this.zzj = 14;
        this.zzk = 5;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = str;
        this.zzr = str2;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
        this.zzv = zzbtj;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }
}
