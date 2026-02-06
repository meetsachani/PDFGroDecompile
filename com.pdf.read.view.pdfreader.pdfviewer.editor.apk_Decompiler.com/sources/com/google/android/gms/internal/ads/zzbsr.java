package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzv;
import java.util.Map;

public final class zzbsr extends zzbsu {
    private final Map zza;
    /* access modifiers changed from: private */
    public final Context zzb;

    public zzbsr(zzcfg zzcfg, Map map) {
        super(zzcfg, "storePicture");
        this.zza = map;
        this.zzb = zzcfg.zzi();
    }

    public final void zzb() {
        Context context = this.zzb;
        if (context == null) {
            zzh("Activity context is not available");
            return;
        }
        zzv.zzr();
        if (!new zzbcm(context).zzc()) {
            zzh("Feature is not supported by the device.");
            return;
        }
        String str = (String) this.zza.get("iurl");
        if (TextUtils.isEmpty(str)) {
            zzh("Image url cannot be empty.");
        } else if (URLUtil.isValidUrl(str)) {
            String lastPathSegment = Uri.parse(str).getLastPathSegment();
            zzv.zzr();
            if (!TextUtils.isEmpty(lastPathSegment) && lastPathSegment.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)")) {
                Resources zze = zzv.zzp().zze();
                zzv.zzr();
                AlertDialog.Builder zzL = zzs.zzL(context);
                zzL.setTitle(zze != null ? zze.getString(R.string.s1) : "Save image");
                zzL.setMessage(zze != null ? zze.getString(R.string.s2) : "Allow Ad to store image in Picture gallery?");
                zzL.setPositiveButton(zze != null ? zze.getString(R.string.s3) : "Accept", new zzbsp(this, str, lastPathSegment));
                zzL.setNegativeButton(zze != null ? zze.getString(R.string.s4) : "Decline", new zzbsq(this));
                zzL.create().show();
                return;
            }
            zzh("Image type not recognized: ".concat(String.valueOf(lastPathSegment)));
        } else {
            zzh("Invalid image url: ".concat(String.valueOf(str)));
        }
    }
}
