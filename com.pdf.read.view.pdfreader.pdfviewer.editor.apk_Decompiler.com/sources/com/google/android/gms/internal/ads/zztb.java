package com.google.android.gms.internal.ads;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.Iterator;

public final class zztb {
    private final HashSet zza;
    @Nullable
    private LoudnessCodecController zzb;

    public zztb() {
        throw null;
    }

    public final void zza(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController = this.zzb;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            zzdd.zzf(this.zza.add(mediaCodec));
        }
    }

    public final void zzb() {
        this.zza.clear();
        LoudnessCodecController loudnessCodecController = this.zzb;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    public final void zzc(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (this.zza.remove(mediaCodec) && (loudnessCodecController = this.zzb) != null) {
            loudnessCodecController.removeMediaCodec(mediaCodec);
        }
    }

    public final void zzd(int i) {
        LoudnessCodecController loudnessCodecController = this.zzb;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.zzb = null;
        }
        LoudnessCodecController eyd3OXAZgV = LoudnessCodecController.create(i, zzgef.zzc(), new zzsy(this));
        this.zzb = eyd3OXAZgV;
        Iterator it2 = this.zza.iterator();
        while (it2.hasNext()) {
            if (!eyd3OXAZgV.addMediaCodec((MediaCodec) it2.next())) {
                it2.remove();
            }
        }
    }

    public zztb(zzta zzta) {
        this.zza = new HashSet();
    }
}
