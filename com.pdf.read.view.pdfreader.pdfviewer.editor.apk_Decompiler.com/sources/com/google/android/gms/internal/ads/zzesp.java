package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.common.wrappers.Wrappers;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzesp implements zzeuc {
    private final ApplicationInfo zza;
    @Nullable
    private final PackageInfo zzb;
    private final Context zzc;

    public zzesp(ApplicationInfo applicationInfo, @Nullable PackageInfo packageInfo, Context context) {
        this.zza = applicationInfo;
        this.zzb = packageInfo;
        this.zzc = context;
    }

    public final int zza() {
        return 29;
    }

    public final C5537OooOoOO zzb() {
        String str;
        String str2;
        String str3;
        PackageManager.NameNotFoundException e;
        String str4;
        String str5 = this.zza.packageName;
        PackageInfo packageInfo = this.zzb;
        Integer valueOf = packageInfo == null ? null : Integer.valueOf(packageInfo.versionCode);
        String str6 = packageInfo == null ? null : packageInfo.versionName;
        try {
            Context context = this.zzc;
            zzfrw zzfrw = zzs.zza;
            str = String.valueOf(Wrappers.packageManager(context).getApplicationLabel(str5));
        } catch (PackageManager.NameNotFoundException unused) {
            str = null;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zznh)).booleanValue()) {
                try {
                    InstallSourceInfo DxDJysLV5r = this.zzc.getPackageManager().getInstallSourceInfo(str5);
                    if (DxDJysLV5r != null) {
                        str3 = DxDJysLV5r.getInstallingPackageName();
                        try {
                            if (TextUtils.isEmpty(str3)) {
                                zze.zza("No installing package name found");
                                str3 = null;
                            }
                            str4 = DxDJysLV5r.getInitiatingPackageName();
                            try {
                                if (TextUtils.isEmpty(str4)) {
                                    zze.zza("No initiating package name found");
                                    str2 = null;
                                    return zzgdn.zzh(new zzesq(str5, valueOf, str6, str, str3, str2));
                                }
                            } catch (PackageManager.NameNotFoundException e2) {
                                e = e2;
                                zzv.zzp().zzw(e, "PackageInfoSignalSource.getInstallSourceInfo");
                                str2 = str4;
                                return zzgdn.zzh(new zzesq(str5, valueOf, str6, str, str3, str2));
                            }
                        } catch (PackageManager.NameNotFoundException e3) {
                            e = e3;
                            str4 = null;
                            zzv.zzp().zzw(e, "PackageInfoSignalSource.getInstallSourceInfo");
                            str2 = str4;
                            return zzgdn.zzh(new zzesq(str5, valueOf, str6, str, str3, str2));
                        }
                        str2 = str4;
                        return zzgdn.zzh(new zzesq(str5, valueOf, str6, str, str3, str2));
                    }
                } catch (PackageManager.NameNotFoundException e4) {
                    str3 = null;
                    e = e4;
                    str4 = null;
                    zzv.zzp().zzw(e, "PackageInfoSignalSource.getInstallSourceInfo");
                    str2 = str4;
                    return zzgdn.zzh(new zzesq(str5, valueOf, str6, str, str3, str2));
                }
            }
        }
        str3 = null;
        str2 = null;
        return zzgdn.zzh(new zzesq(str5, valueOf, str6, str, str3, str2));
    }
}
