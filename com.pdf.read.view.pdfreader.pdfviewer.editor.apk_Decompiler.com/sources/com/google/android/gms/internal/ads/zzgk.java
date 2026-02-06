package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

public class zzgk extends IOException {
    public final int zza;

    public zzgk(int i) {
        this.zza = i;
    }

    public zzgk(@Nullable String str, int i) {
        super(str);
        this.zza = i;
    }

    public zzgk(@Nullable String str, @Nullable Throwable th, int i) {
        super(str, th);
        this.zza = i;
    }

    public zzgk(@Nullable Throwable th, int i) {
        super(th);
        this.zza = i;
    }
}
