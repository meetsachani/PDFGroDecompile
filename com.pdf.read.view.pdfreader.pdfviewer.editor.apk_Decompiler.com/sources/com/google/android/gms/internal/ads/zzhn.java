package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

final class zzhn {
    private final MediaCodec.CryptoInfo zza;
    private final MediaCodec.CryptoInfo.Pattern zzb = new MediaCodec.CryptoInfo.Pattern(0, 0);

    public /* synthetic */ zzhn(MediaCodec.CryptoInfo cryptoInfo, zzho zzho) {
        this.zza = cryptoInfo;
    }

    public static /* bridge */ /* synthetic */ void zza(zzhn zzhn, int i, int i2) {
        MediaCodec.CryptoInfo.Pattern pattern = zzhn.zzb;
        pattern.set(i, i2);
        zzhn.zza.setPattern(pattern);
    }
}
