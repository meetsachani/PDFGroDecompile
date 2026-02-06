package com.bytedance.adsdk.ugeno.bTR;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

public class VH extends Handler {
    private final WeakReference<Is> Is;

    public interface Is {
        void Is(Message message);
    }

    public VH(Looper looper, Is is) {
        super(looper);
        this.Is = new WeakReference<>(is);
    }

    public void handleMessage(Message message) {
        Is is = this.Is.get();
        if (is != null && message != null) {
            is.Is(message);
        }
    }
}
