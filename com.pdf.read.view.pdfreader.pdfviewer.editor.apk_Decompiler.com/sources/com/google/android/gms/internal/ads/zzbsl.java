package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.provider.CalendarContract;
import android.text.TextUtils;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzv;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;

public final class zzbsl extends zzbsu {
    private final Map zza;
    /* access modifiers changed from: private */
    public final Context zzb;
    private final String zzc = zze("description");
    private final long zzd = zzd("start_ticks");
    private final long zze = zzd("end_ticks");
    private final String zzf = zze("summary");
    private final String zzg = zze(FirebaseAnalytics.Param.LOCATION);

    public zzbsl(zzcfg zzcfg, Map map) {
        super(zzcfg, "createCalendarEvent");
        this.zza = map;
        this.zzb = zzcfg.zzi();
    }

    private final long zzd(String str) {
        String str2 = (String) this.zza.get(str);
        if (str2 == null) {
            return -1;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    private final String zze(String str) {
        Map map = this.zza;
        return TextUtils.isEmpty((CharSequence) map.get(str)) ? "" : (String) map.get(str);
    }

    public final Intent zzb() {
        Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
        data.putExtra("title", this.zzc);
        data.putExtra("eventLocation", this.zzg);
        data.putExtra("description", this.zzf);
        long j = this.zzd;
        if (j > -1) {
            data.putExtra("beginTime", j);
        }
        long j2 = this.zze;
        if (j2 > -1) {
            data.putExtra(SDKConstants.PARAM_END_TIME, j2);
        }
        data.setFlags(268435456);
        return data;
    }

    public final void zzc() {
        Context context = this.zzb;
        if (context == null) {
            zzh("Activity context is not available.");
            return;
        }
        zzv.zzr();
        if (!new zzbcm(context).zzb()) {
            zzh("This feature is not available on the device.");
            return;
        }
        zzv.zzr();
        AlertDialog.Builder zzL = zzs.zzL(context);
        Resources zze2 = zzv.zzp().zze();
        zzL.setTitle(zze2 != null ? zze2.getString(R.string.s5) : "Create calendar event");
        zzL.setMessage(zze2 != null ? zze2.getString(R.string.s6) : "Allow Ad to create a calendar event?");
        zzL.setPositiveButton(zze2 != null ? zze2.getString(R.string.s3) : "Accept", new zzbsj(this));
        zzL.setNegativeButton(zze2 != null ? zze2.getString(R.string.s4) : "Decline", new zzbsk(this));
        zzL.create().show();
    }
}
