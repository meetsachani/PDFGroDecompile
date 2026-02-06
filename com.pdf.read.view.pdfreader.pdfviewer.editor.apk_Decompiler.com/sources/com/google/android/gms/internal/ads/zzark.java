package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import javax.net.ssl.SSLSocketFactory;

public final class zzark {
    @NonNull
    public static zzaqg zza(Context context, zzaqr zzaqr) {
        zzaqg zzaqg = new zzaqg(new zzaqz((zzaqy) new zzarj(context.getApplicationContext()), 5242880), zzaqr == null ? new zzaqs(new zzare((zzard) null, (SSLSocketFactory) null)) : new zzaqs(zzaqr), 4);
        zzaqg.zzd();
        return zzaqg;
    }
}
