package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

public final class zzcj {
    @Nullable
    private static AudioManager zza;

    public static int zza(AudioManager audioManager, zzch zzch) {
        return audioManager.abandonAudioFocusRequest(zzch.zza());
    }

    public static int zzb(AudioManager audioManager, zzch zzch) {
        return audioManager.requestAudioFocus(zzch.zza());
    }

    public static synchronized AudioManager zzc(Context context) {
        synchronized (zzcj.class) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    zza = null;
                }
                AudioManager audioManager = zza;
                if (audioManager != null) {
                    return audioManager;
                }
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    if (myLooper != Looper.getMainLooper()) {
                        zzdm zzdm = new zzdm(zzdj.zza);
                        zzde.zza().execute(new zzci(applicationContext, zzdm));
                        zzdm.zzb();
                        AudioManager audioManager2 = zza;
                        audioManager2.getClass();
                        return audioManager2;
                    }
                }
                AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                zza = audioManager3;
                audioManager3.getClass();
                return audioManager3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void zzd(Context context, zzdm zzdm) {
        zza = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        zzdm.zzf();
    }
}
