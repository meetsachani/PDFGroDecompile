package com.bytedance.sdk.component.Da.Is;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.zN;
import java.lang.ref.WeakReference;

public class vDE extends zN implements Eq {
    private final HandlerThread vDE;

    public vDE(HandlerThread handlerThread, zN.Is is) {
        super(handlerThread.getLooper(), is);
        this.vDE = handlerThread;
    }

    public void Is() {
        removeCallbacksAndMessages((Object) null);
        WeakReference<zN.Is> weakReference = this.Is;
        if (weakReference != null) {
            weakReference.clear();
            this.Is = null;
        }
    }

    public void vDE() {
        HandlerThread handlerThread = this.vDE;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    public void Is(zN.Is is) {
        this.Is = new WeakReference<>(is);
    }
}
