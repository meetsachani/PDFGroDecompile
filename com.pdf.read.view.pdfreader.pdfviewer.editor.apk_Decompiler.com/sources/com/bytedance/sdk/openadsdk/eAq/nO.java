package com.bytedance.sdk.openadsdk.eAq;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

public class nO {
    private boolean Eq = false;
    private final AudioManager Is;
    private int vDE = -1;

    public nO(Context context) {
        this.Is = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
    }

    public int Is() {
        return this.vDE;
    }

    public void Is(boolean z) {
        Is(z, false);
    }

    public void Is(boolean z, boolean z2) {
        if (this.Is != null) {
            int i = 0;
            if (z) {
                int bTR = DeviceUtils.bTR();
                if (bTR != 0) {
                    this.vDE = bTR;
                } else if (!z2) {
                    return;
                }
                Is(3, 0, 0);
                this.Eq = true;
                return;
            }
            int i2 = this.vDE;
            if (i2 == 0) {
                i2 = DeviceUtils.VH() / 15;
            } else {
                if (i2 == -1) {
                    if (z2) {
                        i2 = DeviceUtils.VH() / 15;
                    } else {
                        return;
                    }
                }
                this.vDE = -1;
                Is(3, i2, i);
                this.Eq = true;
            }
            i = 1;
            this.vDE = -1;
            Is(3, i2, i);
            this.Eq = true;
        }
    }

    private void Is(int i, int i2, int i3) {
        try {
            this.Is.setStreamVolume(i, i2, i3);
        } catch (Throwable unused) {
        }
    }
}
