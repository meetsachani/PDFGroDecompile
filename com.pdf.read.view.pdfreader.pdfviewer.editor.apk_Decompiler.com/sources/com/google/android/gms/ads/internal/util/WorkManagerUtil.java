package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.ads.internal.offline.buffering.zza;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2819BsUTWEAMAI;
import oOOO0O0O.o00o0Oo0.C2822OooO;
import oOOO0O0O.o00o0Oo0.C2844R7N8DF4OVS;
import oOOO0O0O.o00o0Oo0.C2846Wja3o2vx62;
import oOOO0O0O.o00o0Oo0.C2848eyd3OXAZgV;

@KeepForSdk
public class WorkManagerUtil extends zzbq {
    private static void zzb(Context context) {
        try {
            OooOOO0.o00ooo(context.getApplicationContext(), new C2846Wja3o2vx62(new C2264OooO0o0(13)));
        } catch (IllegalStateException unused) {
        }
    }

    public final void zze(@NonNull IObjectWrapper iObjectWrapper) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzb(context);
        try {
            OooOOO0 Ooooooo = OooOOO0.Ooooooo(context);
            Ooooooo.OooooOo();
            C2848eyd3OXAZgV eyd3oxazgv = new C2848eyd3OXAZgV();
            eyd3oxazgv.Wja3o2vx62(NetworkType.CONNECTED);
            Ooooooo.OooOo(new C2822OooO(OfflinePingSender.class).BsUTWEAMAI(eyd3oxazgv.HISPj7KHQ7()).HISPj7KHQ7("offline_ping_sender_work").Wja3o2vx62());
        } catch (IllegalStateException e) {
            zzo.zzk("Failed to instantiate WorkManager.", e);
        }
    }

    public final boolean zzf(@NonNull IObjectWrapper iObjectWrapper, @NonNull String str, @NonNull String str2) {
        return zzg(iObjectWrapper, new zza(str, str2, ""));
    }

    public final boolean zzg(IObjectWrapper iObjectWrapper, zza zza) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzb(context);
        C2848eyd3OXAZgV eyd3oxazgv = new C2848eyd3OXAZgV();
        eyd3oxazgv.Wja3o2vx62(NetworkType.CONNECTED);
        C2819BsUTWEAMAI HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7();
        C2844R7N8DF4OVS r7n8df4ovs = new C2844R7N8DF4OVS();
        r7n8df4ovs.DxDJysLV5r(ShareConstants.MEDIA_URI, zza.zza);
        r7n8df4ovs.DxDJysLV5r("gws_query_id", zza.zzb);
        r7n8df4ovs.DxDJysLV5r(CampaignEx.JSON_KEY_IMAGE_URL, zza.zzc);
        try {
            OooOOO0.Ooooooo(context).OooOo(new C2822OooO(OfflineNotificationPoster.class).BsUTWEAMAI(HISPj7KHQ7).R7N8DF4OVS(r7n8df4ovs.HISPj7KHQ7()).HISPj7KHQ7("offline_notification_work").Wja3o2vx62());
            return true;
        } catch (IllegalStateException e) {
            zzo.zzk("Failed to instantiate WorkManager.", e);
            return false;
        }
    }
}
