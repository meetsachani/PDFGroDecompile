package com.google.android.gms.internal.ads;

import android.os.Build;
import android.os.ext.SdkExtensions;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzv;

public final class zzeob implements zzeub {
    private final Integer zza;

    private zzeob(Integer num) {
        this.zza = num;
    }

    public static /* bridge */ /* synthetic */ zzeob zzc(VersionInfoParcel versionInfoParcel) {
        if (!((Boolean) zzbd.zzc().zzb(zzbde.zzkx)).booleanValue()) {
            return new zzeob((Integer) null);
        }
        zzv.zzr();
        int i = 0;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
                if (((Boolean) zzbd.zzc().zzb(zzbde.zzkA)).booleanValue()) {
                    if (versionInfoParcel.clientJarVersion >= ((Integer) zzbd.zzc().zzb(zzbde.zzkz)).intValue() && i2 >= 31 && SdkExtensions.getExtensionVersion(31) >= 9) {
                        i = SdkExtensions.getExtensionVersion(31);
                    }
                }
                return new zzeob(Integer.valueOf(i));
            }
            i = SdkExtensions.getExtensionVersion(1000000);
            return new zzeob(Integer.valueOf(i));
        } catch (Exception e) {
            zzv.zzp().zzw(e, "AdUtil.getAdServicesExtensionVersion");
        }
    }

    public final /* synthetic */ void zza(Object obj) {
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Integer num = this.zza;
        zzcva zzcva = (zzcva) obj;
        if (num != null) {
            zzcva.zza.putInt("aos", num.intValue());
        }
    }
}
