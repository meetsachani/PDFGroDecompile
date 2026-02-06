package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.client.zzr;
import com.google.android.gms.ads.internal.util.client.zzs;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

public final class zzbxh {
    @Nullable
    public static final zzbwv zza(Context context, String str, zzbpq zzbpq) {
        try {
            IBinder zze = ((zzbwz) zzs.zzb(context, "com.google.android.gms.ads.rewarded.ChimeraRewardedAdCreatorImpl", new zzbxg())).zze(ObjectWrapper.wrap(context), str, zzbpq, ModuleDescriptor.MODULE_VERSION);
            if (zze == null) {
                return null;
            }
            IInterface queryLocalInterface = zze.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
            return queryLocalInterface instanceof zzbwv ? (zzbwv) queryLocalInterface : new zzbwt(zze);
        } catch (zzr e) {
            e = e;
            zzo.zzl("#007 Could not call remote method.", e);
            return null;
        } catch (RemoteException e2) {
            e = e2;
            zzo.zzl("#007 Could not call remote method.", e);
            return null;
        }
    }
}
