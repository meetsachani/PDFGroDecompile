package com.bytedance.sdk.openadsdk.core.PLq;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Set;

public class bTR {
    protected VastProperties EM;
    protected String Eq;
    protected boolean Is = false;
    private boolean bTR = false;
    private final AdSession eV;
    private final AdEvents rJU;
    protected int vDE = 0;

    public bTR(AdSession adSession, AdEvents adEvents, View view) {
        this.eV = adSession;
        this.rJU = adEvents;
        this.Eq = adSession.getAdSessionId();
        Is(view);
    }

    public void EM() {
        Is(3);
    }

    public void Eq() {
        Is(4);
    }

    public void Is(float f, boolean z) {
    }

    public void vDE(int i) {
    }

    public void Is(boolean z) {
    }

    public void vDE() {
        Is(1);
    }

    public void Is(boolean z, float f) {
    }

    public void Is(View view) {
        AdSession adSession;
        if (view != null && (adSession = this.eV) != null) {
            adSession.registerAdView(view);
        }
    }

    public void Is(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.eV;
        if (adSession != null) {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, (String) null);
        }
    }

    public boolean Is() {
        return this.Is;
    }

    public void Is(int i) {
        int i2;
        if (this.eV != null && this.rJU != null && eV.Eq()) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (i2 = this.vDE) != 0 && i2 != 4) {
                            this.eV.finish();
                            this.Is = false;
                        } else {
                            return;
                        }
                    } else if (!this.bTR) {
                        int i3 = this.vDE;
                        if (i3 == 1 || i3 == 2) {
                            this.rJU.impressionOccurred();
                            this.bTR = true;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else if (this.vDE == 0) {
                    this.eV.start();
                    if (this.EM == null) {
                        this.EM = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                    }
                    this.rJU.loaded(this.EM);
                    this.Is = true;
                    this.EM = null;
                } else {
                    return;
                }
            } else if (this.vDE == 0) {
                this.eV.start();
                this.rJU.loaded();
                this.Is = true;
            } else {
                return;
            }
            this.vDE = i;
        }
    }

    public void Is(Set<Pair<View, FriendlyObstructionPurpose>> set) {
        for (Pair next : set) {
            Is((View) next.first, (FriendlyObstructionPurpose) next.second);
        }
    }
}
