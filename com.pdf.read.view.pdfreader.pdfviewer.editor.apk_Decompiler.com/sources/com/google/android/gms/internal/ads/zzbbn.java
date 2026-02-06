package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.zzc;
import com.google.android.gms.ads.zzh;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.util.ArrayUtils;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class zzbbn extends zzc {
    public zzbbn(Context context, Looper looper, BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener baseOnConnectionFailedListener) {
        super(zzbwa.zza(context), looper, Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, baseConnectionCallbacks, baseOnConnectionFailedListener, (String) null);
    }

    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.cache.ICacheService");
        return queryLocalInterface instanceof zzbbq ? (zzbbq) queryLocalInterface : new zzbbq(iBinder);
    }

    public final Feature[] getApiFeatures() {
        return zzh.zzb;
    }

    public final String getServiceDescriptor() {
        return "com.google.android.gms.ads.internal.cache.ICacheService";
    }

    public final String getStartServiceAction() {
        return "com.google.android.gms.ads.service.CACHE";
    }

    public final boolean zzp() {
        return ((Boolean) zzbd.zzc().zzb(zzbde.zzcc)).booleanValue() && ArrayUtils.contains((T[]) getAvailableFeatures(), zzh.zza);
    }

    public final zzbbq zzq() throws DeadObjectException {
        return (zzbbq) getService();
    }
}
