package com.inmobi.media;

import android.view.ViewTreeObserver;
import com.inmobi.ads.InMobiAudio;

public final class W4 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ InMobiAudio a;

    public W4(InMobiAudio inMobiAudio) {
        this.a = inMobiAudio;
    }

    public final void onGlobalLayout() {
        try {
            InMobiAudio inMobiAudio = this.a;
            inMobiAudio.f = C6083y2.b(((float) inMobiAudio.getMeasuredWidth()) / N3.b());
            InMobiAudio inMobiAudio2 = this.a;
            inMobiAudio2.g = C6083y2.b(((float) inMobiAudio2.getMeasuredHeight()) / N3.b());
            if (this.a.b()) {
                this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        } catch (Exception unused) {
            I6.a((byte) 1, "InMobiAudio", "InMobiAudio$1.onGlobalLayout() handler threw unexpected error");
        }
    }
}
