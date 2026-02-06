package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class D3 extends Lambda implements Function0 {
    public static final D3 a = new D3();

    public D3() {
        super(0);
    }

    public final Object invoke() {
        Context d = Kb.d();
        AudioManager audioManager = null;
        Object systemService = d != null ? d.getSystemService(MimeTypes.BASE_TYPE_AUDIO) : null;
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        }
        return Integer.valueOf(audioManager != null ? audioManager.getStreamMaxVolume(3) : 15);
    }
}
