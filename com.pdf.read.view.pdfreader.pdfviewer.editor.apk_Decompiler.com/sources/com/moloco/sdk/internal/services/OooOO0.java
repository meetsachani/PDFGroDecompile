package com.moloco.sdk.internal.services;

import android.content.Context;
import android.media.AudioManager;
import com.moloco.sdk.internal.MolocoLogger;
import oOOO0O0O.o000OOo0.Wja3o2vx62;

public final class OooOO0 {
    public final AudioManager HISPj7KHQ7;

    public OooOO0(Context context) {
        AudioManager audioManager;
        try {
            audioManager = (AudioManager) Wja3o2vx62.getSystemService(context.getApplicationContext(), AudioManager.class);
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "AudioService", "couldn't get android.media.AudioManager service", e, false, 8, (Object) null);
            audioManager = null;
        }
        this.HISPj7KHQ7 = audioManager;
    }
}
