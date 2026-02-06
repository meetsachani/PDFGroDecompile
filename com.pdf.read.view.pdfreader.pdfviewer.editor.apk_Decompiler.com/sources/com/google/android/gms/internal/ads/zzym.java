package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Objects;
import oOOO0O0O.o000o000.DxDJysLV5r;

final class zzym {
    @Nullable
    private final Spatializer zza;
    private final boolean zzb;
    @Nullable
    private final Handler zzc;
    @Nullable
    private final Spatializer$OnSpatializerStateChangedListener zzd;

    public zzym(@Nullable Context context, zzyu zzyu) {
        AudioManager zzc2 = context == null ? null : zzcj.zzc(context);
        boolean z = false;
        if (zzc2 == null || zzex.zzN(context)) {
            this.zza = null;
            this.zzb = false;
            this.zzc = null;
            this.zzd = null;
            return;
        }
        Spatializer Wja3o2vx62 = zzc2.getSpatializer();
        this.zza = Wja3o2vx62;
        this.zzb = Wja3o2vx62.getImmersiveAudioLevel() != 0 ? true : z;
        zzyl zzyl = new zzyl(this, zzyu);
        this.zzd = zzyl;
        Looper myLooper = Looper.myLooper();
        zzdd.zzb(myLooper);
        Handler handler = new Handler(myLooper);
        this.zzc = handler;
        Wja3o2vx62.addOnSpatializerStateChangedListener(new zzyk(handler), zzyl);
    }

    public final void zza() {
        Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener;
        Handler handler;
        Spatializer spatializer = this.zza;
        if (spatializer != null && (spatializer$OnSpatializerStateChangedListener = this.zzd) != null && (handler = this.zzc) != null) {
            spatializer.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            handler.removeCallbacksAndMessages((Object) null);
        }
    }

    public final boolean zzb(zze zze, zzz zzz) {
        int i;
        String str = zzz.zzo;
        if (Objects.equals(str, MimeTypes.AUDIO_E_AC3_JOC)) {
            i = zzz.zzG;
            if (i == 16) {
                i = 12;
            }
        } else if (Objects.equals(str, "audio/iamf")) {
            i = zzz.zzG;
            if (i == -1) {
                i = 6;
            }
        } else if (Objects.equals(str, "audio/ac4")) {
            i = zzz.zzG;
            if (i == 18 || i == 21) {
                i = 24;
            }
        } else {
            i = zzz.zzG;
        }
        int zzi = zzex.zzi(i);
        if (zzi == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(zzi);
        int i2 = zzz.zzH;
        if (i2 != -1) {
            channelMask.setSampleRate(i2);
        }
        Spatializer spatializer = this.zza;
        spatializer.getClass();
        return DxDJysLV5r.eyd3OXAZgV(spatializer).canBeSpatialized(zze.zza().zza, channelMask.build());
    }

    public final boolean zzc() {
        Spatializer spatializer = this.zza;
        spatializer.getClass();
        return DxDJysLV5r.eyd3OXAZgV(spatializer).isAvailable();
    }

    public final boolean zzd() {
        Spatializer spatializer = this.zza;
        spatializer.getClass();
        return DxDJysLV5r.eyd3OXAZgV(spatializer).isEnabled();
    }

    public final boolean zze() {
        return this.zzb;
    }
}
