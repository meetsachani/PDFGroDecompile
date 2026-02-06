package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;

public class zzaz extends IOException {
    public final boolean zza;
    public final int zzb;

    public zzaz(@Nullable String str, @Nullable Throwable th, boolean z, int i) {
        super(str, th);
        this.zza = z;
        this.zzb = i;
    }

    public static zzaz zza(@Nullable String str, @Nullable Throwable th) {
        return new zzaz(str, th, true, 1);
    }

    public static zzaz zzb(@Nullable String str, @Nullable Throwable th) {
        return new zzaz(str, th, true, 0);
    }

    public static zzaz zzc(@Nullable String str) {
        return new zzaz(str, (Throwable) null, false, 1);
    }

    public final String getMessage() {
        String message = super.getMessage();
        String concat = message != null ? message.concat(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR) : "";
        boolean z = this.zza;
        int i = this.zzb;
        return concat + "{contentIsMalformed=" + z + ", dataType=" + i + "}";
    }
}
