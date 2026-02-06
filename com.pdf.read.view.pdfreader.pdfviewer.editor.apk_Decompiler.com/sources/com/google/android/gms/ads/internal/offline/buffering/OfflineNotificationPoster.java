package com.google.android.gms.ads.internal.offline.buffering;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbpm;
import com.google.android.gms.internal.ads.zzbtj;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import oOOO0O0O.o00o0Oo0.C2824OooO0O0;
import oOOO0O0O.o00o0Oo0.C2828OooO0o0;

@KeepForSdk
public class OfflineNotificationPoster extends Worker {
    private final zzbtj zza;

    public OfflineNotificationPoster(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.zza = zzbb.zza().zzo(context, new zzbpm());
    }

    @NonNull
    public final C2828OooO0o0 doWork() {
        try {
            this.zza.zzj(ObjectWrapper.wrap(getApplicationContext()), new zza(getInputData().Wja3o2vx62(ShareConstants.MEDIA_URI), getInputData().Wja3o2vx62("gws_query_id"), getInputData().Wja3o2vx62(CampaignEx.JSON_KEY_IMAGE_URL)));
            return C2828OooO0o0.HISPj7KHQ7();
        } catch (RemoteException unused) {
            return new C2824OooO0O0();
        }
    }
}
