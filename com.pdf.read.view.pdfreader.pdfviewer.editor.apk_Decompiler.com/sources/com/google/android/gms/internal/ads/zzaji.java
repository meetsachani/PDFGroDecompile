package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

final class zzaji {
    public final zzajp zza;
    public final zzajs zzb;
    public final zzafb zzc;
    @Nullable
    public final zzafc zzd;
    public int zze;

    public zzaji(zzajp zzajp, zzajs zzajs, zzafb zzafb) {
        this.zza = zzajp;
        this.zzb = zzajs;
        this.zzc = zzafb;
        this.zzd = MimeTypes.AUDIO_TRUEHD.equals(zzajp.zzg.zzo) ? new zzafc() : null;
    }
}
