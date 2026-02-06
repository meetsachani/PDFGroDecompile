package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

public class zN extends Handler {
    protected WeakReference<Is> Is;

    public interface Is {
        void Is(Message message);
    }

    public zN(Is is) {
        if (is != null) {
            this.Is = new WeakReference<>(is);
        }
    }

    public void handleMessage(Message message) {
        Is is;
        WeakReference<Is> weakReference = this.Is;
        if (weakReference != null && (is = weakReference.get()) != null && message != null) {
            is.Is(message);
        }
    }

    public zN(Looper looper, Is is) {
        super(looper);
        if (is != null) {
            this.Is = new WeakReference<>(is);
        }
    }
}
