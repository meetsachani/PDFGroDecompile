package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import java.util.Set;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzero implements zzeuc {
    private final zzgdy zza;
    @Nullable
    private final ViewGroup zzb;
    private final Context zzc;
    private final Set zzd;

    public zzero(zzgdy zzgdy, @Nullable ViewGroup viewGroup, Context context, Set set) {
        this.zza = zzgdy;
        this.zzd = set;
        this.zzb = viewGroup;
        this.zzc = context;
    }

    public static /* synthetic */ zzerp zzc(zzero zzero) {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzgg)).booleanValue() && zzero.zzb != null && zzero.zzd.contains("banner")) {
            return new zzerp(Boolean.valueOf(zzero.zzb.isHardwareAccelerated()));
        }
        Boolean bool = null;
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzgh)).booleanValue() && zzero.zzd.contains("native")) {
            Context context = zzero.zzc;
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                Window window = activity.getWindow();
                if (window == null || (window.getAttributes().flags & 16777216) == 0) {
                    try {
                        boolean z = false;
                        if ((activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).flags & 512) != 0) {
                            z = true;
                        }
                        bool = Boolean.valueOf(z);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                } else {
                    bool = Boolean.TRUE;
                }
                return new zzerp(bool);
            }
        }
        return new zzerp((Boolean) null);
    }

    public final int zza() {
        return 22;
    }

    public final C5537OooOoOO zzb() {
        return this.zza.zzb(new zzern(this));
    }
}
