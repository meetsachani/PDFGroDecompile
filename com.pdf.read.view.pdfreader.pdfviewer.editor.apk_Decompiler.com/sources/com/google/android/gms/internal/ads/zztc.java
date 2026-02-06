package com.google.android.gms.internal.ads;

import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.annotation.Nullable;

public final class zztc {
    public final zzti zza;
    public final MediaFormat zzb;
    public final zzz zzc;
    @Nullable
    public final Surface zzd;
    @Nullable
    public final MediaCrypto zze = null;
    @Nullable
    public final zztb zzf;

    private zztc(zzti zzti, MediaFormat mediaFormat, zzz zzz, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto, @Nullable zztb zztb) {
        this.zza = zzti;
        this.zzb = mediaFormat;
        this.zzc = zzz;
        this.zzd = surface;
        this.zzf = zztb;
    }

    public static zztc zza(zzti zzti, MediaFormat mediaFormat, zzz zzz, @Nullable MediaCrypto mediaCrypto, @Nullable zztb zztb) {
        return new zztc(zzti, mediaFormat, zzz, (Surface) null, (MediaCrypto) null, zztb);
    }

    public static zztc zzb(zzti zzti, MediaFormat mediaFormat, zzz zzz, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto) {
        return new zztc(zzti, mediaFormat, zzz, surface, (MediaCrypto) null, (zztb) null);
    }
}
