package com.bytedance.sdk.openadsdk.core.PLq;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;

public class VH extends bTR {
    @NonNull
    private final MediaEvents eV;
    private boolean rJU;

    public VH(@NonNull AdSession adSession, @NonNull AdEvents adEvents, @NonNull View view, @NonNull MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.eV = mediaEvents;
    }

    public void Is(boolean z, float f) {
        if (z) {
            this.EM = VastProperties.createVastPropertiesForSkippableMedia(f, true, Position.STANDALONE);
        } else {
            this.EM = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        }
        Is(2);
    }

    public void vDE(int i) {
        if (Is()) {
            switch (i) {
                case 0:
                    this.eV.pause();
                    return;
                case 1:
                    this.eV.resume();
                    return;
                case 2:
                case 14:
                    this.eV.skipped();
                    return;
                case 4:
                    this.eV.bufferStart();
                    return;
                case 5:
                    this.eV.bufferFinish();
                    return;
                case 6:
                    this.eV.firstQuartile();
                    return;
                case 7:
                    this.eV.midpoint();
                    return;
                case 8:
                    this.eV.thirdQuartile();
                    return;
                case 9:
                    this.eV.complete();
                    return;
                case 10:
                    this.eV.playerStateChange(PlayerState.FULLSCREEN);
                    return;
                case 11:
                    this.eV.playerStateChange(PlayerState.NORMAL);
                    return;
                case 12:
                    this.eV.volumeChange(this.rJU ? 0.0f : 1.0f);
                    return;
                case 13:
                    this.eV.adUserInteraction(InteractionType.CLICK);
                    return;
                default:
                    return;
            }
        }
    }

    public void Is(float f, boolean z) {
        if (Is()) {
            this.eV.start(f, z ? 0.0f : 1.0f);
        }
    }

    public void Is(boolean z) {
        this.rJU = z;
        vDE(12);
    }
}
