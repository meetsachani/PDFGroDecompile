package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zza;

public interface zzccb extends zzcgs, zzcgv, zzbna {
    Context getContext();

    void setBackgroundColor(int i);

    void zzA(int i);

    void zzB(int i);

    void zzC(zzcgi zzcgi);

    void zzdi();

    int zzf();

    int zzg();

    int zzh();

    @Nullable
    Activity zzi();

    @Nullable
    zza zzj();

    @Nullable
    zzbdq zzk();

    zzbdr zzl();

    VersionInfoParcel zzm();

    @Nullable
    zzcbq zzn();

    @Nullable
    zzcdn zzo(String str);

    @Nullable
    zzcgi zzq();

    @Nullable
    String zzr();

    String zzs();

    void zzt(String str, zzcdn zzcdn);

    void zzv(boolean z, long j);

    void zzw();

    void zzx(int i);

    void zzy(int i);

    void zzz(boolean z);
}
