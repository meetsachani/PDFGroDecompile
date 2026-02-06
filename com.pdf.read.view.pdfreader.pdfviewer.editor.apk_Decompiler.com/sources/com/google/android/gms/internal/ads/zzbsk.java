package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import java.util.Objects;

final class zzbsk implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbsl zza;

    public zzbsk(zzbsl zzbsl) {
        Objects.requireNonNull(zzbsl);
        this.zza = zzbsl;
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        this.zza.zzh("Operation denied by user.");
    }
}
