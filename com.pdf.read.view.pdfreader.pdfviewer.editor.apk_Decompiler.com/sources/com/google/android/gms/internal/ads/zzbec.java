package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.Objects;
import oOOO0O0O.o000oOoO.C1669eyd3OXAZgV;

final class zzbec extends C1669eyd3OXAZgV {
    final /* synthetic */ zzbed zza;

    public zzbec(zzbed zzbed) {
        Objects.requireNonNull(zzbed);
        this.zza = zzbed;
    }

    public final void onNavigationEvent(int i, @Nullable Bundle bundle) {
        this.zza.zze(i);
    }
}
