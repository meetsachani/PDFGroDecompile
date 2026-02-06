package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.annotation.Nullable;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl;
import androidx.privacysandbox.ads.adservices.measurement.HISPj7KHQ7;
import java.util.Objects;
import oOOO0O0O.o00Oo.C2351Wja3o2vx62;
import oOOO0O0O.o00Oo0oO.C2373HISPj7KHQ7;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class zzedi {
    @Nullable
    private C2373HISPj7KHQ7 zza;
    private final Context zzb;

    public zzedi(Context context) {
        this.zzb = context;
    }

    public final C5537OooOoOO zza() {
        try {
            Context context = this.zzb;
            C8255OooO0o0.OooOOO0(context, "context");
            C2351Wja3o2vx62 HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(context);
            MeasurementManagerFutures$Api33Ext5JavaImpl measurementManagerFutures$Api33Ext5JavaImpl = HISPj7KHQ7 != null ? new MeasurementManagerFutures$Api33Ext5JavaImpl(HISPj7KHQ7) : null;
            this.zza = measurementManagerFutures$Api33Ext5JavaImpl;
            return measurementManagerFutures$Api33Ext5JavaImpl == null ? zzgdn.zzg(new IllegalStateException("MeasurementManagerFutures is null")) : measurementManagerFutures$Api33Ext5JavaImpl.HISPj7KHQ7();
        } catch (Exception e) {
            return zzgdn.zzg(e);
        }
    }

    public final C5537OooOoOO zzb(Uri uri, InputEvent inputEvent) {
        try {
            C2373HISPj7KHQ7 hISPj7KHQ7 = this.zza;
            Objects.requireNonNull(hISPj7KHQ7);
            return hISPj7KHQ7.Wja3o2vx62(uri, inputEvent);
        } catch (Exception e) {
            return zzgdn.zzg(e);
        }
    }
}
